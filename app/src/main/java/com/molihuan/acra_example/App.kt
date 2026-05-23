package com.molihuan.acra_example

import android.app.Application
import android.content.Context
import com.molihuan.acra_example.crash.CrashDialogActivity
import org.acra.config.dialog
import org.acra.config.httpSender
import org.acra.data.StringFormat
import org.acra.ktx.initAcra
import org.acra.sender.HttpSender
import kotlin.jvm.java

class App : Application() {
    override fun onCreate() {
        super.onCreate()
    }

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        initAcra {
            buildConfigClass = BuildConfig::class.java
            reportFormat = StringFormat.JSON
            dialog {
                title = "异常崩溃"
                text = "为了快速修复这个问题,您可以将错误信息发送给开发者"
                positiveButtonText = "发送"
                negativeButtonText = getString(android.R.string.cancel)
                commentPrompt = "您使用哪个功能崩溃,具体的操作步骤是什么?"
                emailPrompt = "请输入联系方式"
                resIcon = android.R.drawable.ic_dialog_alert
                //optional, defaults to @android:style/Theme.Dialog
                resTheme = android.R.style.Theme_Translucent_NoTitleBar_Fullscreen
                //allows other customization
//                reportDialogClass = org.acra.dialog.CrashReportDialog::class.java
                reportDialogClass = CrashDialogActivity::class.java
            }
            httpSender {
                //required. Https recommended
                uri = "http://u87c6f94.natappfree.cc/api/crash"
                httpMethod = HttpSender.Method.POST
                dropReportsOnTimeout = false
                //defaults to false. Recommended if your backend supports it
                compress = false
            }
        }
    }
}