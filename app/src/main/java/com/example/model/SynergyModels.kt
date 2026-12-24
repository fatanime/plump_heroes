package com.example.model

import com.example.i18n.tr
import kotlin.math.roundToInt

data class ArtifactSetBonus(
    val setTag: String,
    val piecesCount: Int,
    val bonusAtk: Int,
    val bonusArmor: Int,
    val bonusHp: Int,
    val titleRu: String,
    val titleEn: String
)

data class ElementSynergy(
    val id: String,
    val symbol: String,
    val titleRu: String,
    val titleEn: String,
    val descriptionRu: String,
    val descriptionEn: String,
    val atkMultiplier: Double = 0.0,
    val armorMultiplier: Double = 0.0,
    val hpMultiplier: Double = 0.0,
    val isHarmony: Boolean = false
)

fun resolveArtifactSetDisplayName(setTag: String): Pair<String, String> = when (setTag.uppercase()) {
    "HUNTER_SET" -> "Охотник" to "Hunter"
    "NORTH_SET" -> "Север" to "North"
    "PYRO_SET" -> "Пламя" to "Pyro"
    "WITCH_SET" -> "Ведьма" to "Witch"
    "VALKYRIE_SET" -> "Валькирия" to "Valkyrie"
    "HEALER_SET" -> "Роща" to "Grove"
    "JESTER_SET" -> "Шутихи" to "Jesters"
    "QUEEN_SET" -> "Роза" to "Crimson Rose"
    "LIGHT_SET" -> "Свет" to "Light"
    "FROST_SET" -> "Мерзлота" to "Frost"
    "DEMON_SET" -> "Бездна" to "Abyss"
    "BAKER_SET" -> "Очаг" to "Hearth"
    else -> setTag to setTag
}

/**
 * Computes active 2-piece or 3-piece Artifact Set bonus for a heroine's equipped artifacts.
 * Returns null if fewer than 2 equipped items share the same setTag.
 */
fun computeArtifactSetBonus(equippedArtifacts: List<Artifact>): ArtifactSetBonus? {
    if (equippedArtifacts.size < 2) return null
    val bestGroup = equippedArtifacts
        .filter { !it.setTag.isNullOrBlank() }
        .groupBy { it.setTag!!.uppercase() }
        .maxByOrNull { it.value.size }
        ?: return null
    val count = bestGroup.value.size
    if (count < 2) return null

    val tag = bestGroup.key
    val rawAtk = bestGroup.value.sumOf { it.atkBonus.coerceAtLeast(0) }
    val rawArmor = bestGroup.value.sumOf { it.armorBonus.coerceAtLeast(0) }
    val rawHp = bestGroup.value.sumOf { it.hpBonus.coerceAtLeast(0) }
    val (nameRu, nameEn) = resolveArtifactSetDisplayName(tag)

    return if (count >= 3) {
        ArtifactSetBonus(
            setTag = tag,
            piecesCount = 3,
            bonusAtk = (rawAtk * 0.25).roundToInt().coerceAtLeast(5),
            bonusArmor = (rawArmor * 0.25).roundToInt().coerceAtLeast(4),
            bonusHp = (rawHp * 0.25).roundToInt().coerceAtLeast(14),
            titleRu = "Комплект «$nameRu» (3/3)",
            titleEn = "$nameEn Set (3/3)"
        )
    } else {
        ArtifactSetBonus(
            setTag = tag,
            piecesCount = 2,
            bonusAtk = (rawAtk * 0.15).roundToInt().coerceAtLeast(2),
            bonusArmor = (rawArmor * 0.12).roundToInt().coerceAtLeast(1),
            bonusHp = (rawHp * 0.15).roundToInt().coerceAtLeast(6),
            titleRu = "Комплект «$nameRu» (2/3)",
            titleEn = "$nameEn Set (2/3)"
        )
    }
}

/**
 * Computes active team-wide Elemental Synergies for a 4-hero squad.
 * - 4 distinct elements => Elemental Harmony (+10% ATK / HP / Armor)
 * - 2+ matching elements => specialized elemental bonus (tier boosted at 3+)
 */
fun computeSquadElementSynergies(deckHeroes: List<HeroCard>): List<ElementSynergy> {
    if (deckHeroes.size < 2) return emptyList()
    val counts = deckHeroes.groupingBy { it.element }.eachCount()
    val synergies = mutableListOf<ElementSynergy>()

    if (deckHeroes.size >= 4 && counts.size >= 4) {
        synergies += ElementSynergy(
            id = "harmony_4",
            symbol = "✨",
            titleRu = "Гармония Стихий (4)",
            titleEn = "Elemental Harmony (4)",
            descriptionRu = "+10% АТК, ОЗ и Брони всему отряду",
            descriptionEn = "+10% ATK, HP & Armor to squad",
            atkMultiplier = 0.10,
            armorMultiplier = 0.10,
            hpMultiplier = 0.10,
            isHarmony = true
        )
        return synergies
    }

    counts.forEach { (element, count) ->
        if (count >= 2) {
            val isTier3 = count >= 3
            synergies += when (element) {
                Element.STEEL -> ElementSynergy(
                    id = "steel_$count",
                    symbol = element.symbol,
                    titleRu = "Сталь ($count)",
                    titleEn = "Steel ($count)",
                    descriptionRu = if (isTier3) "+15% Брони, +10% ОЗ" else "+8% Брони, +5% ОЗ",
                    descriptionEn = if (isTier3) "+15% Armor, +10% HP" else "+8% Armor, +5% HP",
                    armorMultiplier = if (isTier3) 0.15 else 0.08,
                    hpMultiplier = if (isTier3) 0.10 else 0.05
                )
                Element.MAGIC -> ElementSynergy(
                    id = "magic_$count",
                    symbol = element.symbol,
                    titleRu = "Магия ($count)",
                    titleEn = "Magic ($count)",
                    descriptionRu = if (isTier3) "+15% АТК" else "+8% АТК",
                    descriptionEn = if (isTier3) "+15% ATK" else "+8% ATK",
                    atkMultiplier = if (isTier3) 0.15 else 0.08
                )
                Element.BLIGHT -> ElementSynergy(
                    id = "blight_$count",
                    symbol = element.symbol,
                    titleRu = "Скверна ($count)",
                    titleEn = "Blight ($count)",
                    descriptionRu = if (isTier3) "+12% АТК, +12% ОЗ" else "+6% АТК, +6% ОЗ",
                    descriptionEn = if (isTier3) "+12% ATK, +12% HP" else "+6% ATK, +6% HP",
                    atkMultiplier = if (isTier3) 0.12 else 0.06,
                    hpMultiplier = if (isTier3) 0.12 else 0.06
                )
                Element.LIGHT -> ElementSynergy(
                    id = "light_$count",
                    symbol = element.symbol,
                    titleRu = "Свет ($count)",
                    titleEn = "Light ($count)",
                    descriptionRu = if (isTier3) "+16% ОЗ, +8% Брони" else "+10% ОЗ, +4% Брони",
                    descriptionEn = if (isTier3) "+16% HP, +8% Armor" else "+10% HP, +4% Armor",
                    armorMultiplier = if (isTier3) 0.08 else 0.04,
                    hpMultiplier = if (isTier3) 0.16 else 0.10
                )
            }
        }
    }
    return synergies
}

fun applyElementSynergiesToStats(
    atk: Int,
    armor: Int,
    hp: Int,
    synergies: List<ElementSynergy>
): Triple<Int, Int, Int> {
    if (synergies.isEmpty()) return Triple(atk, armor, hp)
    val atkMult = 1.0 + synergies.sumOf { it.atkMultiplier }
    val armorMult = 1.0 + synergies.sumOf { it.armorMultiplier }
    val hpMult = 1.0 + synergies.sumOf { it.hpMultiplier }
    return Triple(
        (atk * atkMult).roundToInt().coerceAtLeast(1),
        (armor * armorMult).roundToInt().coerceAtLeast(0),
        (hp * hpMult).roundToInt().coerceAtLeast(5)
    )
}

fun formatArtifactSetBonusLabel(bonus: ArtifactSetBonus): String {
    return tr(
        "${bonus.titleRu}: +${bonus.bonusAtk} АТК, +${bonus.bonusArmor} БР, +${bonus.bonusHp} ОЗ",
        "${bonus.titleEn}: +${bonus.bonusAtk} ATK, +${bonus.bonusArmor} ARM, +${bonus.bonusHp} HP"
    )
}
