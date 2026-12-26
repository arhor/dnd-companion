package io.github.arhor.dnd.companion.ui

object Ability : Iterable<Int> {
    const val STR = 0
    const val DEX = 1
    const val CON = 2
    const val INT = 3
    const val WIS = 4
    const val CHA = 5

    override fun iterator(): Iterator<Int> = iterator {
        yield(STR)
        yield(DEX)
        yield(CON)
        yield(INT)
        yield(WIS)
        yield(CHA)
    }
}

object Cleric {

    const val CODE = 0

    object Domain {
        const val KNOWLEDGE = 0
        const val LIFE = 1
        const val LIGHT = 2
        const val NATURE = 3
        const val TEMPEST = 4
        const val TRICKERY = 5
        const val WAR = 6
        const val DEATH = 7
        const val ARCANA = 8
    }
}

object Fighter {

    const val CODE = 1

    object Archetype {
        const val CHAMPION = 0
        const val BATTLE_MASTER = 1
        const val ELDRITCH_KNIGHT = 2
        const val BANNERET = 3
    }
}

object Rogue {

    const val CODE = 2

    object Archetype {
        const val THIEF = 0
        const val ASSASSIN = 1
        const val TRICKSTER = 2
        const val MASTERMIND = 3
        const val SWASHBUCKLER = 4
    }
}

object Wizard {

    const val CODE = 3

    object Archetype {
        const val ABJURATION = 0
        const val CONJURATION = 1
        const val DIVINATION = 2
        const val ENCHANTMENT = 3
        const val EVOCATION = 4
        const val ILLUSION = 5
        const val NECROMANCY = 6
        const val TRANSMUTATION = 7
        const val BLADESINGER = 8
    }
}

object Barbarian {

    const val CODE = 4

    object Archetype {
        const val BERSERKER = 0
        const val TOTEM_WARRIOR = 1
        const val BATTLERAGER = 2
    }
}

object Bard {

    const val CODE = 5

    object Archetype {
        const val LORE = 0
        const val VALOR = 1
    }
}

object Druid {

    const val CODE = 6

    object Archetype {
        const val LAND = 0
        const val MOON = 1
    }
}

object Monk {

    const val CODE = 7

    object Archetype {
        const val OPEN_HAND = 0
        const val SHADOW = 1
        const val ELEMENTS = 2
        const val LONG_DEATH = 3
        const val SUN_SOUL = 4
    }
}

object Paladin {

    const val CODE = 8

    object Archetype {
        const val DEVOTION = 0
        const val ANCIENTS = 1
        const val VENGEANCE = 2
        const val OATHBREAKER = 3
        const val CROWN = 4
    }
}

object Ranger {

    const val CODE = 9

    object Archetype {
        const val HUNTER = 0
        const val BEAST_MASTER = 1
    }
}

object Sorcerer {

    const val CODE = 10

    object Archetype {
        const val DRACONIC = 0
        const val WILD_MAGIC = 1
        const val STORM = 2
    }
}

object Warlock {

    const val CODE = 11

    object Archetype {
        const val ARCHFEY = 0
        const val FIEND = 1
        const val GREAT_OLD_ONE = 2
        const val UNDEAD = 3
    }
}
