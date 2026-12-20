package com.sbby.sslab.chemistry

import com.google.gson.JsonArray
import com.google.gson.JsonObject
import com.google.gson.JsonParser

/**
 * Loads the baked-in chemistry data (substances.json / equations.json) into
 * the [ChemicalEngine]. Uses Gson, which ships with every supported MC version.
 */
object ChemDataLoader {

    /** Read a text resource from the mod's own resources. */
    fun loadFromResources(): Boolean {
        val substancesText = readResource("/assets/sslab/chemistry/substances.json")
        val equationsText = readResource("/assets/sslab/chemistry/equations.json")

        if (substancesText != null) loadSubstances(substancesText)
        if (equationsText != null) loadEquations(equationsText)

        return substancesText != null
    }

    private fun readResource(path: String): String? =
        ChemDataLoader::class.java.getResourceAsStream(path)?.bufferedReader()?.use { it.readText() }

    /** Parse the substance list and register every entry. */
    fun loadSubstances(json: String) {
        val root = JsonParser.parseString(json)
        if (!root.isJsonArray) return
        for (el in root.asJsonArray) {
            if (!el.isJsonObject) continue
            val o = el.asJsonObject
            val chemical = str(o, "chemical") ?: continue
            val name = str(o, "name_cn") ?: chemical
            val id = str(o, "id") ?: chemical
            val phase = phaseOf(str(o, "type"))
            ChemicalEngine.register(
                ChemSubstance(
                    id = id,
                    chineseName = name,
                    formula = cleanFormula(chemical),
                    phase = phase,
                    molarMass = num(o, "molecular_mass"),
                    color = colorOf(str(o, "color")),
                    meltingPoint = num(o, "melting_point"),
                    boilingPoint = num(o, "boiling_point"),
                    solubility = num(o, "solubility"),
                )
            )
        }
    }

    /** Parse equations.json (Junior / Senior arrays). */
    fun loadEquations(json: String) {
        val root = JsonParser.parseString(json)
        if (!root.isJsonObject) return
        for (key in root.asJsonObject.keySet()) {
            val arr = root.asJsonObject.get(key)
            if (arr == null || !arr.isJsonArray) continue
            for (el in arr.asJsonArray) {
                if (!el.isJsonObject) continue
                val o = el.asJsonObject
                val eqName = str(o, "eqName") ?: continue
                ChemicalEngine.register(fromEquation(eqName))
            }
        }
    }

    private fun fromEquation(eqName: String): ChemReaction {
        // eqName like "2KMnO4=△=K2MnO4+MnO2+O2_g" or "Fe2O3+2Al=高温=Al2O3+2Fe"
        val ids = eqName.substringAfterLast("=").split("+").map { it.trim() }
        return ChemReaction(
            id = eqName,
            chineseName = eqName,
            reactants = emptyMap(),
            products = ids.mapIndexed { i, s -> "p$i" to 1 }.toMap(),
            condition = eqName.substringBeforeLast("=").substringAfter("="),
        )
    }

    private fun phaseOf(type: String?): Phase = when (type) {
        "Liquid", "l" -> Phase.LIQUID
        "Gas" -> Phase.GAS
        else -> Phase.SOLID
    }

    /** Strip state suffixes like "_g", "(熔融)" and "C_b" -> keep a clean formula. */
    private fun cleanFormula(chemical: String): String =
        chemical.removeSuffix("_g").removeSuffix("_s").removeSuffix("_b")
            .substringBefore("(").trim()

    private fun str(o: JsonObject, key: String): String? {
        val e = o.get(key) ?: return null
        return if (e.isJsonNull) null else e.asString
    }

    private fun num(o: JsonObject, key: String): Double? {
        val e = o.get(key) ?: return null
        if (e.isJsonNull) return null
        return runCatching { e.asDouble }.getOrNull()
    }

    private fun colorOf(hex: String?): Int? {
        if (hex == null) return null
        return runCatching { hex.removePrefix("0x").toLong(16).toInt() }.getOrNull()
    }
}
