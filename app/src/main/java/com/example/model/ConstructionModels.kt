package com.example.model

enum class AppTab(val route: String) {
    HOME("home"),
    ESSENTIALS("essentials"),
    ONLINE("online"),
    TIPS("tips")
}

enum class EssentialsSubTab {
    MATERIALS,
    DOCUMENTS,
    CALCULATOR
}

enum class TipsSubTab {
    BEST_PRACTICES,
    CHECKLIST,
    MISTAKES
}

enum class TipCategory(val label: String) {
    ALL("सबै"),
    SAFETY("भूकम्प/जग"),
    QUALITY("गुणस्तर"),
    BUDGET("बचत"),
    LIGHT_AIR("घाम र हावा"),
    UTILITY("बिजुली/पानी")
}

enum class ChecklistPhase(val title: String, val subtitle: String) {
    PLANNING("चरण १: जग्गा र कागजात", "सुरु गर्नुअघिको तयारी"),
    ONLINE_PERMIT("चरण २: अनलाइन नक्सा पास", "e-BPS र सरकारी प्रक्रिया"),
    STRUCTURE("चरण ३: जग, पिलर र ढलान", "मुख्य बलियो संरचना"),
    FINISHING("चरण ४: फिनिशिङ र घर सर्ने", "सजावट र अन्तिम हस्तान्तरण"),
    CUSTOM("मेरा थप कामहरू", "तपाईंले थप्नुभएको सूची")
}

enum class AreaUnit(val label: String) {
    SQ_FT("वर्गफिट (Sq.Ft)"),
    ANNA("आना (Anna)")
}

enum class FinishTier(
    val label: String,
    val description: String,
    val ratePerSqFtNpr: Int
) {
    ECONOMY(
        label = "सामान्य",
        description = "मजबुत, टिकाउ र मितव्ययी फिनिशिङ",
        ratePerSqFtNpr = 3200
    ),
    STANDARD(
        label = "मध्यम (लोकप्रिय)",
        description = "राम्रो टायल, मोदुलर किचन र आकर्षक रङ",
        ratePerSqFtNpr = 4100
    ),
    PREMIUM(
        label = "प्रिमियम",
        description = "मार्बल/पार्केट, UPVC, प्रिमियम फिटिङ",
        ratePerSqFtNpr = 5400
    )
}

data class MaterialItem(
    val id: String,
    val name: String,
    val englishTag: String,
    val category: String,
    val usageSummary: String,
    val qualityCheck: String,
    val bestChoiceTip: String,
    val approxUnit: String,
    val searchKeywords: String
)

data class DocumentItem(
    val id: String,
    val title: String,
    val whereToGet: String,
    val whyNeeded: String,
    val isMandatory: Boolean,
    val tip: String,
    val searchKeywords: String
)

data class EbpsStep(
    val id: String,
    val stepNumber: Int,
    val title: String,
    val shortSummary: String,
    val portalRole: String,
    val requiredDocs: List<String>,
    val estimatedDays: String,
    val proTip: String
)

data class OnlineServiceItem(
    val id: String,
    val title: String,
    val englishTag: String,
    val category: String,
    val portalUrl: String,
    val portalDisplay: String,
    val summary: String,
    val uploadsNeeded: List<String>,
    val estimatedTime: String,
    val feeNote: String,
    val cautionNote: String,
    val searchKeywords: String
)

data class BestPracticeTip(
    val id: String,
    val title: String,
    val category: TipCategory,
    val whatToDo: String,
    val benefitHighlight: String,
    val detailedSteps: List<String>,
    val searchKeywords: String
)

data class MistakePair(
    val id: String,
    val topic: String,
    val wrongWay: String,
    val rightWay: String,
    val impactNote: String
)

data class ChecklistTask(
    val id: String,
    val title: String,
    val detail: String,
    val phase: ChecklistPhase,
    val isCustom: Boolean = false
)

data class CostEstimate(
    val totalBuiltUpSqFt: Double,
    val totalCostNpr: Long,
    val structureCostNpr: Long,
    val masonryPlasterCostNpr: Long,
    val finishingCostNpr: Long,
    val electricalPlumbingCostNpr: Long,
    val contingencyCostNpr: Long,
    val cementBags: Int,
    val steelTons: Double,
    val bricksCount: Int,
    val sandTippers: Double,
    val aggregateTippers: Double
)

sealed class DetailSheetContent {
    data class Material(val item: MaterialItem) : DetailSheetContent()
    data class Document(val item: DocumentItem) : DetailSheetContent()
    data class OnlineService(val item: OnlineServiceItem) : DetailSheetContent()
    data class Tip(val item: BestPracticeTip) : DetailSheetContent()
    data class Step(val item: EbpsStep) : DetailSheetContent()
}

sealed class SearchResultItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val badge: String
) {
    class MaterialResult(val item: MaterialItem) : SearchResultItem(
        id = "mat_${item.id}",
        title = item.name,
        subtitle = item.usageSummary,
        badge = "सामग्री"
    )
    class DocumentResult(val item: DocumentItem) : SearchResultItem(
        id = "doc_${item.id}",
        title = item.title,
        subtitle = item.whereToGet,
        badge = "कागजात"
    )
    class OnlineResult(val item: OnlineServiceItem) : SearchResultItem(
        id = "on_${item.id}",
        title = item.title,
        subtitle = item.summary,
        badge = "अनलाइन"
    )
    class TipResult(val item: BestPracticeTip) : SearchResultItem(
        id = "tip_${item.id}",
        title = item.title,
        subtitle = item.benefitHighlight,
        badge = "उत्तम टिप्स"
    )
}
