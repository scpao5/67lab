package com.sbby.sslab.chemistry

/**
 * The shared chemistry engine. Pure Kotlin (plus Gson, bundled with Minecraft),
 * so it compiles identically on every supported MC version and loader.
 */
object ChemicalEngine {
    private val elements = LinkedHashMap<String, ChemElement>()
    private val substances = LinkedHashMap<String, ChemSubstance>()
    private val reactions = LinkedHashMap<String, ChemReaction>()

    private var bootstrapped = false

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

    /** Look up a substance by its cleaned chemical formula (e.g. "KMnO4"). */
    fun substanceByFormula(formula: String): ChemSubstance? =
        substances.values.firstOrNull { it.formula == formula }

    fun allElements(): Collection<ChemElement> = elements.values
    fun allSubstances(): Collection<ChemSubstance> = substances.values
    fun allReactions(): Collection<ChemReaction> = reactions.values

    /** All reactions that can proceed when these substances are present. */
    fun reactionsFor(substanceIds: Collection<String>): List<ChemReaction> =
        reactions.values.filter { r -> r.reactants.keys.isNotEmpty() && r.reactants.keys.all { it in substanceIds } }

    /** Populate the engine from the bundled chemistry data. */
    fun bootstrap() {
        if (bootstrapped) return
        bootstrapped = true
        ChemDataLoader.loadFromResources()
    }
}
