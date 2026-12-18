package com.example.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.data.ApgarState
import com.example.data.AppTab
import com.example.data.ClinicalReferenceData
import com.example.data.KramerZone
import com.example.data.NandaData
import com.example.data.NandaDiagnosis
import com.example.data.NursingCarePlan
import com.example.data.SurgicalDisease
import com.example.data.SurgeryData
import com.example.data.VitalGroup
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

data class NursingUiState(
    val activeTab: AppTab = AppTab.DASHBOARD,
    val selectedVitalGroup: VitalGroup = VitalGroup.NEONATE,
    // NANDA Generator
    val nandaSearchQuery: String = "",
    val selectedNandaSpecialty: String = "الكل",
    val activeCarePlan: NursingCarePlan = NandaData.diagnoses.first().toCarePlan(),
    val patientName: String = "",
    val patientBed: String = "",
    val patientNotes: String = "",
    // Surgery
    val surgerySearchQuery: String = "",
    // NICU Apgar
    val apgarState: ApgarState = ApgarState(),
    // Pediatrics Milestones (persisted)
    val checkedMilestones: Set<String> = emptySet(),
    // Calculators
    val doseWeight: String = "10",
    val doseMgKg: String = "15",
    val doseConcMg: String = "120",
    val doseConcMl: String = "5",
    val ivVolume: String = "500",
    val ivHours: String = "8",
    val ivDropFactor: Int = 20,
    val bmiWeight: String = "70",
    val bmiHeight: String = "170",
    val selectedKramerZone: Int = 1,
    // Quiz
    val quizAnswers: Map<Int, Int> = emptyMap()
) {
    val filteredNandaList: List<NandaDiagnosis>
        get() {
            val q = nandaSearchQuery.trim().lowercase(Locale.ROOT)
            return NandaData.diagnoses.filter { item ->
                val matchSpec = selectedNandaSpecialty == "الكل" || item.specialty == selectedNandaSpecialty
                val matchQ = q.isEmpty() ||
                    item.arTitle.lowercase(Locale.ROOT).contains(q) ||
                    item.enTitle.lowercase(Locale.ROOT).contains(q) ||
                    item.specialty.lowercase(Locale.ROOT).contains(q) ||
                    item.cause.lowercase(Locale.ROOT).contains(q)
                matchSpec && matchQ
            }
        }

    val filteredSurgeryDiseases: List<SurgicalDisease>
        get() {
            val q = surgerySearchQuery.trim().lowercase(Locale.ROOT)
            return SurgeryData.diseases.filter { d ->
                q.isEmpty() ||
                    d.title.lowercase(Locale.ROOT).contains(q) ||
                    d.eng.lowercase(Locale.ROOT).contains(q) ||
                    d.definition.lowercase(Locale.ROOT).contains(q)
            }
        }

    val dosageTotalMg: Double
        get() = (doseWeight.toDoubleOrNull() ?: 0.0) * (doseMgKg.toDoubleOrNull() ?: 0.0)

    val dosageTotalMl: Double
        get() {
            val cmg = doseConcMg.toDoubleOrNull() ?: 0.0
            val cml = doseConcMl.toDoubleOrNull() ?: 0.0
            return if (cmg > 0) (dosageTotalMg * cml) / cmg else 0.0
        }

    val ivGttPerMin: Int?
        get() {
            val vol = ivVolume.toDoubleOrNull() ?: 0.0
            val hr = ivHours.toDoubleOrNull() ?: 0.0
            return if (vol > 0 && hr > 0) kotlin.math.round((vol * ivDropFactor) / (hr * 60.0)).toInt() else null
        }

    val ivMlPerHr: Double?
        get() {
            val vol = ivVolume.toDoubleOrNull() ?: 0.0
            val hr = ivHours.toDoubleOrNull() ?: 0.0
            return if (vol > 0 && hr > 0) vol / hr else null
        }

    val bmiValue: Double?
        get() {
            val w = bmiWeight.toDoubleOrNull() ?: 0.0
            val h = bmiHeight.toDoubleOrNull() ?: 0.0
            return if (w > 0 && h > 0) {
                val hM = h / 100.0
                w / (hM * hM)
            } else null
        }

    val activeKramerZone: KramerZone
        get() = ClinicalReferenceData.kramerZones.firstOrNull { it.zone == selectedKramerZone }
            ?: ClinicalReferenceData.kramerZones.first()

    val quizCorrectCount: Int
        get() = quizAnswers.count { (qIndex, selectedOption) ->
            ClinicalReferenceData.quizQuestions.getOrNull(qIndex)?.correctIndex == selectedOption
        }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("almajd_nursing_prefs", Context.MODE_PRIVATE)
    private val milestonesKey = "checked_milestones"

    private val _uiState = MutableStateFlow(
        NursingUiState(
            checkedMilestones = prefs.getStringSet(milestonesKey, emptySet())?.toSet() ?: emptySet()
        )
    )
    val uiState: StateFlow<NursingUiState> = _uiState.asStateFlow()

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun selectVitalGroup(group: VitalGroup) {
        _uiState.update { it.copy(selectedVitalGroup = group) }
    }

    // NANDA Generator actions
    fun updateNandaSearch(query: String) {
        _uiState.update { it.copy(nandaSearchQuery = query) }
    }

    fun selectNandaSpecialty(specialty: String) {
        _uiState.update { it.copy(selectedNandaSpecialty = specialty) }
    }

    fun selectNandaDiagnosis(diagnosis: NandaDiagnosis) {
        _uiState.update { it.copy(activeCarePlan = diagnosis.toCarePlan()) }
    }

    fun generateCustomCarePlan(): Boolean {
        val q = _uiState.value.nandaSearchQuery.trim()
        if (q.isEmpty()) return false
        _uiState.update { it.copy(activeCarePlan = NursingCarePlan.customFor(q)) }
        return true
    }

    fun updatePatientName(value: String) {
        _uiState.update { it.copy(patientName = value) }
    }

    fun updatePatientBed(value: String) {
        _uiState.update { it.copy(patientBed = value) }
    }

    fun updatePatientNotes(value: String) {
        _uiState.update { it.copy(patientNotes = value) }
    }

    fun formatCurrentPlanText(): String {
        val state = _uiState.value
        val plan = state.activeCarePlan
        return buildString {
            appendLine("تمريض المجد • BakrOmar - خطة تمريضية (Nursing Care Plan)")
            appendLine()
            appendLine(
                "المريض: ${state.patientName.ifBlank { "---" }} | العمر/السرير: ${state.patientBed.ifBlank { "---" }} | ملاحظات: ${state.patientNotes.ifBlank { "---" }}"
            )
            appendLine()
            appendLine("التخصص: ${plan.specialty}")
            appendLine("العنوان: ${plan.arTitle} (${plan.enTitle})")
            appendLine("التشخيص (NANDA): ${plan.nandaStatement}")
            appendLine()
            appendLine("1. التقييم: ${plan.assessment}")
            appendLine()
            appendLine("2. الأهداف: ${plan.goals}")
            appendLine()
            appendLine("3. التدخلات:\n${plan.interventions}")
            appendLine()
            append("4. التقييم النهائي: ${plan.evaluation}")
        }
    }

    // Surgery
    fun updateSurgerySearch(query: String) {
        _uiState.update { it.copy(surgerySearchQuery = query) }
    }

    // Apgar
    fun setApgarScore(criterion: String, score: Int) {
        _uiState.update { state ->
            val current = state.apgarState
            val updated = when (criterion) {
                "appearance" -> current.copy(appearance = score)
                "pulse" -> current.copy(pulse = score)
                "grimace" -> current.copy(grimace = score)
                "activity" -> current.copy(activity = score)
                "respiration" -> current.copy(respiration = score)
                else -> current
            }
            state.copy(apgarState = updated)
        }
    }

    fun resetApgar() {
        _uiState.update { it.copy(apgarState = ApgarState()) }
    }

    // Milestones
    fun toggleMilestone(id: String) {
        _uiState.update { state ->
            val updated = state.checkedMilestones.toMutableSet().apply {
                if (contains(id)) remove(id) else add(id)
            }.toSet()
            prefs.edit().putStringSet(milestonesKey, updated).apply()
            state.copy(checkedMilestones = updated)
        }
    }

    // Calculators
    fun updateDoseWeight(v: String) = _uiState.update { it.copy(doseWeight = v) }
    fun updateDoseMgKg(v: String) = _uiState.update { it.copy(doseMgKg = v) }
    fun updateDoseConcMg(v: String) = _uiState.update { it.copy(doseConcMg = v) }
    fun updateDoseConcMl(v: String) = _uiState.update { it.copy(doseConcMl = v) }

    fun updateIvVolume(v: String) = _uiState.update { it.copy(ivVolume = v) }
    fun updateIvHours(v: String) = _uiState.update { it.copy(ivHours = v) }
    fun updateIvDropFactor(factor: Int) = _uiState.update { it.copy(ivDropFactor = factor) }

    fun updateBmiWeight(v: String) = _uiState.update { it.copy(bmiWeight = v) }
    fun updateBmiHeight(v: String) = _uiState.update { it.copy(bmiHeight = v) }

    fun selectKramerZone(zone: Int) = _uiState.update { it.copy(selectedKramerZone = zone) }

    // Quiz
    fun selectQuizAnswer(questionIndex: Int, optionIndex: Int) {
        _uiState.update { state ->
            if (state.quizAnswers.containsKey(questionIndex)) state
            else state.copy(quizAnswers = state.quizAnswers + (questionIndex to optionIndex))
        }
    }

    fun resetQuiz() {
        _uiState.update { it.copy(quizAnswers = emptyMap()) }
    }
}
