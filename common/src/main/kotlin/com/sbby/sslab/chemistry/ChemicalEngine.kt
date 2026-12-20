package com.sbby.sslab.chemistry

/**
 * The shared chemistry engine. Pure Kotlin, no Minecraft API involved, so it
 * compiles identically on every supported MC version and loader.
 */
object ChemicalEngine {
    private val elements = LinkedHashMap<String, ChemElement>()
    private val substances = LinkedHashMap<String, ChemSubstance>()
    private val reactions = LinkedHashMap<String, ChemReaction>()

    fun register(element: ChemElement) {
        elements[element.symbol] = element
    }

    fun register(substance: ChemSubstance) {
        substances[substance.id] = substance
    }

    fun register(reaction: ChemReaction) {
        reactions[reaction.id] = reaction
    }

    fun element(symbol: String): ChemElement? = elements[symbol]
    fun substance(id: String): ChemSubstance? = substances[id]
    fun reaction(id: String): ChemReaction? = reactions[id]

    fun allElements(): Collection<ChemElement> = elements.values
    fun allSubstances(): Collection<ChemSubstance> = substances.values
    fun allReactions(): Collection<ChemReaction> = reactions.values

    /** All reactions that can proceed when these substances are present. */
    fun reactionsFor(substanceIds: Collection<String>): List<ChemReaction> =
        reactions.values.filter { r -> r.reactants.keys.all { it in substanceIds } }

    /** Populate the engine with the built-in Pre-alpha content. */
    fun bootstrap() {
        if (substances.isNotEmpty()) return

        // A handful of elements
        register(ChemElement("K", "钾", 39.10))
        register(ChemElement("Mn", "锰", 54.94))
        register(ChemElement("O", "氧", 16.00))
        register(ChemElement("Cl", "氯", 35.45))
        register(ChemElement("H", "氢", 1.008))
        register(ChemElement("S", "硫", 32.06))

        // Pre-alpha substances (ids match the texture file names)
        register(ChemSubstance("kmno4", "高锰酸钾", "KMnO4", Phase.SOLID))
        register(ChemSubstance("mno2", "二氧化锰", "MnO2", Phase.SOLID))
        register(ChemSubstance("kclo3", "氯酸钾", "KClO3", Phase.SOLID))
        register(ChemSubstance("h2o", "蒸馏水", "H2O", Phase.LIQUID))
        register(ChemSubstance("h2so4_dilute", "稀硫酸", "H2SO4", Phase.LIQUID))
        register(ChemSubstance("co2", "二氧化碳", "CO2", Phase.GAS))
        register(ChemSubstance("o2", "氧气", "O2", Phase.GAS))

        // Heating potassium permanganate to produce oxygen
        register(
            ChemReaction(
                id = "kmno4_heat",
                chineseName = "加热高锰酸钾制氧气",
                reactants = mapOf("kmno4" to 2),
                products = mapOf("o2" to 1),
                condition = "加热",
            )
        )
    }
}
