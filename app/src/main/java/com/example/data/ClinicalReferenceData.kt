package com.example.data

import com.example.ui.theme.Amber100
import com.example.ui.theme.Amber200
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber600
import com.example.ui.theme.Amber800
import com.example.ui.theme.Amber900
import com.example.ui.theme.Emerald700
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo800
import com.example.ui.theme.Medical100
import com.example.ui.theme.Medical50
import com.example.ui.theme.Medical600
import com.example.ui.theme.Medical800
import com.example.ui.theme.Purple200
import com.example.ui.theme.Purple50
import com.example.ui.theme.Purple600
import com.example.ui.theme.Purple800
import com.example.ui.theme.Rose200
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose600
import com.example.ui.theme.Rose700
import com.example.ui.theme.Rose800
import com.example.ui.theme.Rose900
import com.example.ui.theme.SkyCare200
import com.example.ui.theme.SkyCare50
import com.example.ui.theme.SkyCare600
import com.example.ui.theme.SkyCare700
import com.example.ui.theme.SkyCare800
import com.example.ui.theme.SkyCare900
import com.example.ui.theme.Slate800

object ClinicalReferenceData {
    val quickVitals: Map<VitalGroup, List<VitalItem>> = mapOf(
        VitalGroup.NEONATE to listOf(
            VitalItem("النبض (Pulse)", "110 - 160", "نبضة/دقيقة", VitalIconType.HEART, Rose600, Rose50),
            VitalItem("التنفس (RR)", "30 - 60", "نَفَس/دقيقة", VitalIconType.LUNGS, SkyCare600, SkyCare50),
            VitalItem("ضغط الدم (BP)", "60-80 / 35-50", "mmHg", VitalIconType.PRESSURE, Indigo600, Indigo50),
            VitalItem("الحرارة (Temp)", "36.5 - 37.5", "°C", VitalIconType.TEMP, Amber600, Amber50)
        ),
        VitalGroup.INFANT to listOf(
            VitalItem("النبض (Pulse)", "100 - 150", "نبضة/دقيقة", VitalIconType.HEART, Rose600, Rose50),
            VitalItem("التنفس (RR)", "30 - 50", "نَفَس/دقيقة", VitalIconType.LUNGS, SkyCare600, SkyCare50),
            VitalItem("ضغط الدم (BP)", "70-100 / 50-65", "mmHg", VitalIconType.PRESSURE, Indigo600, Indigo50),
            VitalItem("الحرارة (Temp)", "36.5 - 37.5", "°C", VitalIconType.TEMP, Amber600, Amber50)
        ),
        VitalGroup.ADULT to listOf(
            VitalItem("النبض (Pulse)", "60 - 100", "نبضة/دقيقة", VitalIconType.HEART, Rose600, Rose50),
            VitalItem("التنفس (RR)", "12 - 20", "نَفَس/دقيقة", VitalIconType.LUNGS, SkyCare600, SkyCare50),
            VitalItem("ضغط الدم (BP)", "100-120 / 60-80", "mmHg", VitalIconType.PRESSURE, Indigo600, Indigo50),
            VitalItem("الحرارة (Temp)", "36.5 - 37.2", "°C", VitalIconType.TEMP, Amber600, Amber50)
        )
    )

    val dailyFluids: List<FluidRequirement> = listOf(
        FluidRequirement("اليوم 1", "60 ml/kg"),
        FluidRequirement("اليوم 2", "80 ml/kg"),
        FluidRequirement("اليوم 3", "100 ml/kg"),
        FluidRequirement("اليوم 4", "120 ml/kg"),
        FluidRequirement("اليوم 5", "140 ml/kg"),
        FluidRequirement("اليوم 6", "150 ml/kg"),
        FluidRequirement("اليوم 7+", "150-160")
    )

    val nicuEquipment: List<NicuEquipmentItem> = listOf(
        NicuEquipmentItem(
            title = "الحضانة (Incubator)",
            description = "الحفاظ على حرارة الطفل 36.5°-37.5°C، ضبط الرطوبة، وتثبيت مجس الحرارة (Skin Probe) على البطن أو الكبد.",
            containerColor = Medical50,
            borderColor = Medical100,
            titleColor = Medical800
        ),
        NicuEquipmentItem(
            title = "العلاج الضوئي (Phototherapy)",
            description = "تغطية العينين والأعضاء التناسلية، تغيير وضعية الطفل كل ساعتين، وزيادة السوائل ومراقبة الحرارة.",
            containerColor = Amber50,
            borderColor = Amber100,
            titleColor = Amber800
        ),
        NicuEquipmentItem(
            title = "CPAP والتنفس الصناعي",
            description = "فحص الحاجز الأنفي لمنع التقرحات، ترطيب الهواء، مراقبة SpO2 (90%-95%)، والتشفيط عند الحاجة فقط بضغط 60-80 mmHg.",
            containerColor = Indigo50,
            borderColor = Indigo100,
            titleColor = Indigo800
        )
    )

    val nicuMedications: List<NicuMedication> = listOf(
        NicuMedication("Ampicillin", "مضاد حيوي", "يُعطى ببطء وريدياً مع مراقبة التحسس ووظائف الكلى."),
        NicuMedication("Gentamicin", "مضاد حيوي", "متابعة مستوى الدواء بالدم ووظائف الكلى والسمع."),
        NicuMedication("Caffeine Citrate", "منبه للتنفس", "لعلاج انقطاع النفس للمبتسرين؛ راقب النبض والارتجاع."),
        NicuMedication("Surfactant", "منشط للرئة", "يُعطى عبر ETT لـ RDS؛ تجنب التشفيط لـ 1-2 ساعة بعده."),
        NicuMedication("Vancomycin", "مضاد حيوي", "يُضخ ببطء شديد (≥ 60 دقيقة) لمنع متلازمة الرجل الأحمر."),
        NicuMedication("Dopamine", "داعم للضغط", "مضخة دقيقة، مراقبة الضغط ومكان الحقن لمنع Extravasation.")
    )

    val pediatricRedFlags: List<RedFlagItem> = listOf(
        RedFlagItem(
            title = "صعوبة التنفس",
            description = "سرعة تنفس، سحب الصدر للداخل، زرقة الشفتين، أو أصوات أنين مستمرة.",
            iconType = RedFlagIconType.LUNGS,
            containerColor = Rose50,
            borderColor = Rose200,
            titleColor = Rose900,
            textColor = Rose800,
            iconColor = Rose600
        ),
        RedFlagItem(
            title = "ارتفاع الحرارة الشديد",
            description = "أي حرارة ≥ 38°C عند رضيع أقل من 3 أشهر، أو تشنجات حرارية.",
            iconType = RedFlagIconType.FEVER,
            containerColor = Amber50,
            borderColor = Amber200,
            titleColor = Amber900,
            textColor = Amber800,
            iconColor = Amber600
        ),
        RedFlagItem(
            title = "علامات الجفاف",
            description = "غور اليافوخ أو العينين، جفاف الفم، بكاء بدون دموع، وقلة الحفاضات المبللة.",
            iconType = RedFlagIconType.DEHYDRATION,
            containerColor = SkyCare50,
            borderColor = SkyCare200,
            titleColor = SkyCare900,
            textColor = SkyCare800,
            iconColor = SkyCare600
        ),
        RedFlagItem(
            title = "تغيّر الوعي والنشاط",
            description = "خمول شديد، صعوبة الإيقاظ، رفض كامل للرضاعة، أو تيبس بالرقبة.",
            iconType = RedFlagIconType.CONSCIOUSNESS,
            containerColor = Purple50,
            borderColor = Purple200,
            titleColor = Purple800,
            textColor = Purple800,
            iconColor = Purple600
        )
    )

    val vaccineSchedule: List<VaccineScheduleRow> = listOf(
        VaccineScheduleRow("عند الولادة", "الدرن (BCG) + الكبدي ب الجرعة الصفرية + شلل الأطفال (فموي)"),
        VaccineScheduleRow("2 - 4 - 6 أشهر", "الخماسي (DPT + HepB + Hib) + شلل الأطفال + المكورات الرئوية/الروتا"),
        VaccineScheduleRow("9 أشهر", "شلل الأطفال (فموي) + جرعة فيتامين أ"),
        VaccineScheduleRow("12 شهراً", "الثلاثي الفيروسي (MMR: الحصبة، النكاف، الحصبة الألمانية)"),
        VaccineScheduleRow("18 شهراً", "جرعة منشطة للثلاثي (DPT) + شلل الأطفال + MMR الثانية")
    )

    val developmentalMilestones: List<MilestoneItem> = listOf(
        MilestoneItem("m_2_3", "2-3 أشهر:", "يبتسم اجتماعياً ويرفع رأسه قليلاً عند النوم على بطنه."),
        MilestoneItem("m_4_6", "4-6 أشهر:", "يتدحرج من البطن للظهر ويمسك الألعاب بيديه."),
        MilestoneItem("m_6_9", "6-9 أشهر:", "يجلس بدون مساعدة ويبدأ في الزحف والمناغاة."),
        MilestoneItem("m_12", "12 شهراً:", "يقف مستنداً، يمشي بمساعدة، ويقول بابا/ماما."),
        MilestoneItem("m_18", "18 شهراً:", "يمشي بمفرده ويشرب من الكوب."),
        MilestoneItem("m_24", "24 شهراً:", "يجري، يصعد السلم، ويكوّن جملة من كلمتين.")
    )

    val vitalComparison: List<VitalComparisonRow> = listOf(
        VitalComparisonRow("حديثي الولادة", "110 - 160", "30 - 60", "60-80 / 35-50", "36.5 - 37.5", Medical800),
        VitalComparisonRow("الرضع", "100 - 150", "30 - 50", "70-100 / 50-65", "36.5 - 37.5", SkyCare800),
        VitalComparisonRow("الأطفال", "70 - 120", "18 - 30", "90-115 / 55-75", "36.5 - 37.5", Indigo800),
        VitalComparisonRow("البالغين", "60 - 100", "12 - 20", "100-120 / 60-80", "36.5 - 37.2", Slate800)
    )

    val clinicalSkills: List<ClinicalSkill> = listOf(
        ClinicalSkill(
            id = "iv_cannula",
            title = "تركيب الكانيولا الوريدية (IV Cannulation)",
            accentColor = Medical600,
            steps = listOf(
                "اختر الوريد الطرفي المناسب (مقاس 24G صفراء للمواليد، 22G زرقاء للبالغين، 20G وردية للمحاليل والدم).",
                "طهّر بمسحة كحولية 70% بحركة دائرية من الداخل للخارج واتركها تجف تماماً.",
                "أدخل الكانيولا بزاوية 15°-30°، وعند ظهور الدم ادفع القسطرة واسحب الإبرة، ثم ثبّت واكتب التاريخ."
            )
        ),
        ClinicalSkill(
            id = "hand_hygiene",
            title = "اللحظات الخمس لنظافة الأيدي (5 Moments)",
            accentColor = SkyCare600,
            isGrid = true,
            steps = listOf(
                "1. قبل ملامسة المريض",
                "2. قبل أي إجراء معقم",
                "3. بعد خطر التعرض للسوائل",
                "4. بعد ملامسة المريض",
                "5. بعد ملامسة محيط المريض"
            )
        ),
        ClinicalSkill(
            id = "order_of_draw",
            title = "ترتيب سحب أنابيب الدم (Order of Draw)",
            accentColor = Rose600,
            steps = listOf(
                "1. زجاجة مزرعة الدم (Blood Culture)",
                "2. الأزرق (السيولة PT/INR)",
                "3. الأحمر/الأصفر (الكيمياء)",
                "4. الأخضر (Heparin)",
                "5. البنفسجي (CBC - EDTA)"
            )
        )
    )

    val abgTable: List<AbgRow> = listOf(
        AbgRow("حماض تنفسي", "↓", "↑", "طبيعي / ↑", Rose700),
        AbgRow("قلاء تنفسي", "↑", "↓", "طبيعي / ↓", SkyCare700),
        AbgRow("حماض أيضي", "↓", "طبيعي / ↓", "↓", Amber800),
        AbgRow("قلاء أيضي", "↑", "طبيعي / ↑", "↑", Emerald700)
    )

    val ivFluids: List<IvFluidRow> = listOf(
        IvFluidRow("NS 0.9%", "تعويض السوائل، الصدمة، ونقل الدم (Isotonic)."),
        IvFluidRow("RL", "الجفاف، الحروق، وبعد الجراحة (Isotonic)."),
        IvFluidRow("D10W", "المحلول الأساسي لحديثي الولادة وهبوط السكر."),
        IvFluidRow("D5 1/2 NS", "سوائل محافظة للأطفال بعد اليوم الأول.")
    )

    val docFormats: List<DocFormatCard> = listOf(
        DocFormatCard(
            title = "ملاحظات التمريض: SOAP",
            accentColor = Medical800,
            items = listOf(
                "S (Subjective):" to "شكوى المريض الكلامية.",
                "O (Objective):" to "العلامات الحيوية والملاحظات الموضوعية.",
                "A (Assessment):" to "التقييم التمريضي للحالة.",
                "P (Plan):" to "خطة الرعاية والتدخلات المنفذة."
            )
        ),
        DocFormatCard(
            title = "ملاحظات التمريض: DAR",
            accentColor = SkyCare800,
            items = listOf(
                "D (Data):" to "البيانات الذاتية والموضوعية المرتبطة بالمشكلة.",
                "A (Action):" to "التدخل التمريضي المنفذ.",
                "R (Response):" to "استجابة المريض بعد التدخل."
            )
        )
    )

    val kramerZones: List<KramerZone> = listOf(
        KramerZone(1, "المنطقة 1: الوجه والرقبة فقط", "4 - 6 mg/dL", "اصفرار خفيف في الوجه والرقبة، يوصى بالمتابعة والرضاعة المستمرة."),
        KramerZone(2, "المنطقة 2: الصدر وأعلى البطن (حتى السرة)", "6 - 8 mg/dL", "يمتد للصدر وأعلى البطن، يُنصح بإجراء تحليل دم (TSB)."),
        KramerZone(3, "المنطقة 3: أسفل البطن والفخذين", "8 - 12 mg/dL", "يمتد لأسفل البطن والفخذين، قد يحتاج علاجاً ضوئياً."),
        KramerZone(4, "المنطقة 4: الذراعين وأسفل الساقين", "12 - 15 mg/dL", "يمتد للذراعين والساقين، يحتاج تحليل فوري وعلاج ضوئي (Phototherapy)."),
        KramerZone(5, "المنطقة 5: راحتي اليدين وأخمص القدمين", "> 15 mg/dL", "خطر مرتفع جداً، يتطلب تدخلاً طبياً عاجلاً لتجنب تأثير الصفراء على المخ.")
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 1,
            question = "1. ما هو المقاس الأنسب للكانيولا الوريدية لحديثي الولادة والأطفال الصغار؟",
            options = listOf("18G (خضراء)", "20G (وردية)", "22G (زرقاء)", "24G (صفراء)"),
            correctIndex = 3,
            explanation = "الكانيولا الصفراء 24G هي الأصغر والأنسب لأوردة حديثي الولادة الدقيقة."
        ),
        QuizQuestion(
            id = 2,
            question = "2. درجة مقياس أبغار (8) عند الدقيقة الأولى تعني:",
            options = listOf("إنعاش قلبي رئوي فوري", "حالة ممتازة ومستقرة (Normal)", "نقص أكسجين متوسط", "حالة حرجة"),
            correctIndex = 1,
            explanation = "الدرجة 7 إلى 10 تعني أن المولود مستقر ويحتاج للرعاية الروتينية والتدفئة فقط."
        ),
        QuizQuestion(
            id = 3,
            question = "3. أي أنبوب يُستخدم لإجراء تحليل صورة الدم الكاملة (CBC)؟",
            options = listOf("الأزرق (Citrate)", "البنفسجي (EDTA)", "الأحمر (Plain)", "زجاجة مزرعة الدم"),
            correctIndex = 1,
            explanation = "الأنبوب البنفسجي يحتوي على EDTA المانعة للتجلط وتحافظ على خلايا الدم."
        ),
        QuizQuestion(
            id = 4,
            question = "4. ما أولوية الرعاية عند وضع مولود تحت العلاج الضوئي (Phototherapy)؟",
            options = listOf("تغطية العينين والأعضاء التناسلية", "تقليل الرضاعة", "دهن كريمات على الجلد", "إطفاء الجهاز كل ساعة"),
            correctIndex = 0,
            explanation = "يجب حماية العينين والأعضاء التناسلية وتغيير وضعية الطفل وزيادة السوائل."
        ),
        QuizQuestion(
            id = 5,
            question = "5. أي علامة تُعد من علامات الخطر عند رضيع عمره شهران؟",
            options = listOf("النوم المتقطع", "ارتفاع الحرارة إلى 38.2°C", "الرضاعة كل 3 ساعات", "البكاء عند الجوع"),
            correctIndex = 1,
            explanation = "أي حرارة ≥ 38°C لدى رضيع أقل من 3 أشهر تُعد طارئاً طبياً فورياً."
        ),
        QuizQuestion(
            id = 6,
            question = "6. في قراءة ABG: إذا كان pH=7.28 و PaCO2=55 و HCO3=24، فالتشخيص هو:",
            options = listOf("حماض أيضي", "حماض تنفسي (Respiratory Acidosis)", "قلاء تنفسي", "قلاء أيضي"),
            correctIndex = 1,
            explanation = "انخفاض pH مع ارتفاع PaCO2 يدل على حماض تنفسي."
        ),
        QuizQuestion(
            id = 7,
            question = "7. ما الإجراء الممنوع تماماً عند إنعاش مولود مصاب بفتق الحجاب الحاجز (CDH)؟",
            options = listOf("تركيب أنبوب حنجري ETT", "التنفس اليدوي بالقناع (Bag-mask)", "تركيب أنبوب معدي NGT", "التدفئة"),
            correctIndex = 1,
            explanation = "Bag-mask يدفع الهواء للأمعاء داخل الصدر فيزيد الضغط على الرئتين."
        ),
        QuizQuestion(
            id = 8,
            question = "8. الدواء الأساسي لعلاج انقطاع النفس للمبتسرين (Apnea of Prematurity) هو:",
            options = listOf("Ampicillin", "Caffeine Citrate", "Surfactant", "Vancomycin"),
            correctIndex = 1,
            explanation = "سترات الكافيين هي المنبه الأساسي لمركز التنفس عند المبتسرين."
        ),
        QuizQuestion(
            id = 9,
            question = "9. العلامة الكلاسيكية لتضيق البواب الضخامي (Pyloric Stenosis) هي:",
            options = listOf("إسهال مائي", "قيء قذفي غير مصفر", "براز دموي", "عدم خروج العقي"),
            correctIndex = 1,
            explanation = "لأن الانسداد قبل الإثني عشر، يكون القيء قذفياً ولا يحتوي على عصارة صفراوية."
        ),
        QuizQuestion(
            id = 10,
            question = "10. عند العناية بانشقاق جدار البطن (Gastroschisis) قبل الجراحة نغطي الأمعاء بـ:",
            options = listOf("شاش جاف فقط", "شاش معقم مبلل بمحلول ملح دافئ وكيس بلاستيكي", "كريم فقط", "كمادات باردة"),
            correctIndex = 1,
            explanation = "الغطاء الرطب الدافئ والكيس البلاستيكي يحميان الأمعاء من الجفاف والعدوى."
        )
    )
}
