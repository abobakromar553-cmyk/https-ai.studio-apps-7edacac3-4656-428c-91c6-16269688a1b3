package com.example.data

import androidx.compose.ui.graphics.Color

enum class AppTab(
    val shortLabel: String,
    val fullLabel: String,
    val isPrimaryBottomNav: Boolean
) {
    DASHBOARD("الرئيسية", "الرئيسية", true),
    NCP("الخطط", "مولّد الخطط التمريضية", true),
    SURGERY("الجراحة", "جراحة المواليد", true),
    NICU("الحضانات", "الحضانات (NICU)", true),
    PEDIATRICS("الأطفال", "رعاية الأطفال", false),
    GENERAL("العام", "التمريض العام", false),
    CALCULATORS("الحاسبات", "الحاسبات الطبية", true),
    QUIZ("الاختبارات", "الاختبارات", false)
}

enum class VitalGroup(val label: String) {
    NEONATE("حديثي الولادة"),
    INFANT("الرضع"),
    ADULT("البالغين")
}

data class VitalItem(
    val label: String,
    val value: String,
    val unit: String,
    val iconType: VitalIconType,
    val accentColor: Color,
    val containerColor: Color
)

enum class VitalIconType {
    HEART, LUNGS, PRESSURE, TEMP
}

data class NandaDiagnosis(
    val id: Int,
    val specialty: String,
    val arTitle: String,
    val enTitle: String,
    val cause: String
) {
    fun toCarePlan(): NursingCarePlan = NursingCarePlan(
        id = id,
        specialty = specialty,
        arTitle = arTitle,
        enTitle = enTitle,
        nandaStatement = "$enTitle related to $cause.",
        assessment = "ذاتي: شكوى المريض أو ملاحظات الوالدين المرتبطة بـ ($arTitle).\nموضوعي: قياس العلامات الحيوية الكاملة، الفحص السريري المركز، ومتابعة التحاليل المناسبة لتخصص ($specialty).",
        goals = "1. استقرار العلامات الحيوية ضمن المعدل الطبيعي للعمر.\n2. تحسن أو زوال علامات ($arTitle) خلال 24-48 ساعة.\n3. خلو المريض من أي مضاعفات أو علامات خطر.",
        interventions = "1. تقييم حالة المريض ومراقبة العلامات الحيوية بانتظام وتوثيق التغيرات.\n2. تطبيق البروتوكول الطبي والتدخلات الخاصة بـ ($arTitle) وفق أوامر الطبيب.\n3. الالتزام الصارم بمكافحة العدوى (غسل اليدين والتعقيم).\n4. إعطاء الأدوية والسوائل الموصوفة في مواعيدها بدقة ومراقبة الاستجابة.\n5. توعية المريض/الوالدين بخطة الرعاية وعلامات الخطر.",
        evaluation = "تحسن الحالة السريرية للمريض، استقرار العلامات الحيوية، وتحقيق الأهداف التمريضية المخطط لها."
    )
}

data class NursingCarePlan(
    val id: Int,
    val specialty: String,
    val arTitle: String,
    val enTitle: String,
    val nandaStatement: String,
    val assessment: String,
    val goals: String,
    val interventions: String,
    val evaluation: String
) {
    companion object {
        fun customFor(input: String): NursingCarePlan {
            val clean = input.trim()
            return NursingCarePlan(
                id = -1,
                specialty = "خطة مخصصة ذكية (Custom Smart NCP)",
                arTitle = "خطة تمريضية لحالة: $clean",
                enTitle = "Custom Nursing Care Plan: $clean",
                nandaStatement = "Impaired Health Maintenance / Risk for Complications related to $clean.",
                assessment = "ذاتي: جمع التاريخ المرضي والشكوى الرئيسية المتعلقة بـ ($clean).\nموضوعي: قياس العلامات الحيوية الكاملة، الفحص السريري، ومراجعة التحاليل والأشعة.",
                goals = "1. استقرار الحالة السريرية والعلامات الحيوية خلال 24 ساعة.\n2. السيطرة على الأعراض المرتبطة بـ ($clean) وتقليل خطر المضاعفات.\n3. إظهار المريض أو الوالدين فهماً واضحاً لخطة العلاج وعلامات الخطر.",
                interventions = "1. المراقبة اللصيقة للعلامات الحيوية وتقييم تطور حالة ($clean) في كل شيفت.\n2. إعطاء الأدوية والسوائل الوريدية الموصوفة حسب الجرعة والوقت الدقيق.\n3. توفير الراحة والوضعية المناسبة وتطبيق إجراءات مكافحة العدوى.\n4. حساب السوائل الداخلة والخارجة (I/O) ومتابعة الفحوصات المخبرية.\n5. إبلاغ الطبيب فوراً عند ظهور أي علامات خطر.",
                evaluation = "تحسن أعراض ($clean)، استقرار العلامات الحيوية، وعدم حدوث مضاعفات."
            )
        }
    }
}

enum class DiseaseDiagramType {
    ESOPHAGEAL_ATRESIA,
    TEF,
    CDH,
    INGUINAL_HERNIA,
    GASTROSCHISIS,
    OMPHALOCELE,
    PYLORIC_STENOSIS,
    INTUSSUSCEPTION,
    IMPERFORATE_ANUS,
    HIRSCHSPRUNG,
    MENINGOMYELOCELE,
    SURGICAL_NEC,
    MALROTATION,
    DUODENAL_ATRESIA,
    JEJUNOILEAL_ATRESIA,
    BILIARY_ATRESIA,
    TESTIS_TORSION,
    CHOANAL_ATRESIA,
    CYSTIC_HYGROMA,
    SCT,
    BLADDER_EXSTROPHY,
    MEGACOLON,
    CLOACAL_ANOMALY,
    CHOLEDOCHAL_CLE
}

data class SurgicalDisease(
    val id: Int,
    val title: String,
    val eng: String,
    val badge: String,
    val diagramType: DiseaseDiagramType,
    val definition: String,
    val classicSigns: String,
    val preOp: String,
    val postOp: String,
    val redFlags: String
)

data class ApgarState(
    val appearance: Int = 2,
    val pulse: Int = 2,
    val grimace: Int = 2,
    val activity: Int = 2,
    val respiration: Int = 2
) {
    val total: Int get() = appearance + pulse + grimace + activity + respiration
}

data class FluidRequirement(
    val dayLabel: String,
    val amount: String
)

data class NicuEquipmentItem(
    val title: String,
    val description: String,
    val containerColor: Color,
    val borderColor: Color,
    val titleColor: Color
)

data class NicuMedication(
    val name: String,
    val category: String,
    val nursingNotes: String
)

data class RedFlagItem(
    val title: String,
    val description: String,
    val iconType: RedFlagIconType,
    val containerColor: Color,
    val borderColor: Color,
    val titleColor: Color,
    val textColor: Color,
    val iconColor: Color
)

enum class RedFlagIconType {
    LUNGS, FEVER, DEHYDRATION, CONSCIOUSNESS
}

data class VaccineScheduleRow(
    val age: String,
    val vaccines: String
)

data class MilestoneItem(
    val id: String,
    val ageLabel: String,
    val description: String
)

data class VitalComparisonRow(
    val group: String,
    val pulse: String,
    val respRate: String,
    val bloodPressure: String,
    val temp: String,
    val labelColor: Color
)

data class ClinicalSkill(
    val id: String,
    val title: String,
    val accentColor: Color,
    val steps: List<String>,
    val isGrid: Boolean = false
)

data class AbgRow(
    val condition: String,
    val ph: String,
    val paco2: String,
    val hco3: String,
    val labelColor: Color
)

data class IvFluidRow(
    val fluid: String,
    val usage: String
)

data class DocFormatCard(
    val title: String,
    val accentColor: Color,
    val items: List<Pair<String, String>>
)

data class KramerZone(
    val zone: Int,
    val label: String,
    val range: String,
    val note: String
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
