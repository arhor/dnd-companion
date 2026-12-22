package io.github.arhor.dnd.companion.domain

class SingleClass(
    var level: Int,
    var classCode: Int,
    var archetypeCode: Int,
    featureACodesCount: Int,
    featureBCodesCount: Int,
    featureACodes: MutableList<String>,
    featureBCodes: MutableList<String>
) {
    val featureA: MutableList<Int?> = ArrayList()
    val featureB: MutableList<Int?> = ArrayList()

    constructor(classCode: Int) : this(
        level = 1,
        classCode = classCode,
        archetypeCode = -1,
        featureACodesCount = 0,
        featureBCodesCount = 0,
        featureACodes = mutableListOf<String>(),
        featureBCodes = mutableListOf<String>(),
    )

    init {
        for (i in 0..<featureACodesCount) {
            val featureACode = featureACodes.getOrNull(i)?.toIntOrNull() ?: -1
            if (featureACode >= 0) {
                featureA.add(featureACode)
            }
        }

        for (i in 0..<featureBCodesCount) {
            val featureBCode = featureBCodes.getOrNull(i)?.toIntOrNull() ?: -1
            if (featureBCode >= 0) {
                featureB.add(featureBCode)
            }
        }
    }

    fun printLevel(classNames: Array<String?>): String =
        if (level >= 1) {
            "${classNames[classCode]} $level"
        } else {
            ""
        }
}
