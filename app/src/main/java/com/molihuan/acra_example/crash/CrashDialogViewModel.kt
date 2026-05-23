package com.molihuan.acra_example.crash

import android.app.Activity
import android.content.SharedPreferences
import android.widget.Toast
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import com.molihuan.acra_example.MainActivity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.acra.ACRA
import org.acra.dialog.CrashReportDialogHelper
import org.acra.prefs.SharedPreferencesFactory

class CrashDialogViewModel : ViewModel() {

    private lateinit var helper: CrashReportDialogHelper
    private lateinit var sp: SharedPreferences

    private var _uiState = MutableStateFlow(CrashDialogState(contactInfo = ""))
    val uiState = _uiState.asStateFlow()

    fun init(activity: Activity) {
        runCatching {
            helper = CrashReportDialogHelper(activity.application, activity.intent)
            sp = SharedPreferencesFactory(activity.applicationContext, helper.config).create()
        }.onFailure { activity.finish() }

        // 初始化contactInfo
        val contactInfo = sp.getString(ACRA.PREF_USER_EMAIL_ADDRESS, "") ?: ""
        updateContactInfo(contactInfo)
    }

    fun sendCrash(activity: Activity, contactInfo: String, comment: String) {
        // 保存联系方式
        sp.edit { putString(ACRA.PREF_USER_EMAIL_ADDRESS, contactInfo) }

        runCatching {
            helper.sendCrash(comment, contactInfo)
        }.onFailure {
            it.printStackTrace()
        }
        Toast.makeText(activity, "感谢您的反馈", Toast.LENGTH_SHORT).show()
        goMainActivity(activity)
    }

    fun cancelSendCrash(activity: Activity) {
        helper.cancelReports()
        goMainActivity(activity)
    }

    fun goMainActivity(activity: Activity) {
        MainActivity.go(activity)
        activity.finish()
    }

    fun updateContactInfo(contactInfo: String) {
        _uiState.update {
            it.copy(contactInfo = contactInfo)
        }
    }

}

data class CrashDialogState(
    val contactInfo: String,
)
