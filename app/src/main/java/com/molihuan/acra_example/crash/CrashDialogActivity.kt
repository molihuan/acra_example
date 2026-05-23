package com.molihuan.acra_example.crash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.molihuan.acra_example.ui.theme.Acra_exampleTheme
import org.acra.annotation.OpenAPI

@OpenAPI
class CrashDialogActivity : ComponentActivity() {
    private val vm: CrashDialogViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vm.init(this)
        setContent {
            Acra_exampleTheme {
                val uiState by vm.uiState.collectAsState()

                CrashDialog(
                    contactInfo = uiState.contactInfo,
                    {
                        vm.updateContactInfo(it)
                    },
                    { contactInfo, comment ->
                        vm.sendCrash(this, contactInfo, comment)
                    },
                    {
                        vm.cancelSendCrash(this)
                    }, {
                        vm.goMainActivity(this)
                    }
                )
            }
        }
    }
}


@Composable
private fun CrashDialog(
    contactInfo: String,
    onContactInfoChange: (v: String) -> Unit,
    sendCrash: (contactInfo: String, comment: String) -> Unit,
    cancelSendCrash: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(onDismissRequest = {}) {
        CrashDialogBody(
            contactInfo = contactInfo,
            onContactInfoChange = onContactInfoChange,
            sendCrash,
            cancelSendCrash
        )
    }
}

@Composable
private fun CrashDialogBody(
    contactInfo: String,
    onContactInfoChange: (v: String) -> Unit,
    sendCrash: (contactInfo: String, comment: String) -> Unit,
    cancelSendCrash: () -> Unit,
) {
    var comment by remember { mutableStateOf("") }

    val localContactInfo by rememberUpdatedState(contactInfo)

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(Color.White, RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .padding(15.dp)
    ) {
        Text(
            "异常崩溃",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp)
        )
        Spacer(modifier = Modifier.height(15.dp))
        Text("为了快速修复这个问题,您可以将错误信息发送给开发者")


        Text(
            "您使用哪个功能崩溃,具体的操作步骤是什么?",
            modifier = Modifier.padding(vertical = 12.dp)
        )

        OutlinedTextField(
            value = comment,
            onValueChange = {
                comment = it
            },
            maxLines = 10,
            placeholder = { Text("请描述您的操作步骤") }
        )

        Text("请输入联系方式", modifier = Modifier.padding(vertical = 10.dp))
        OutlinedTextField(
            value = contactInfo,
            onValueChange = onContactInfoChange,
            singleLine = true
        )

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 25.dp, bottom = 8.dp)
        ) {
            Text(
                "发送",
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = {
                        sendCrash(localContactInfo, comment)
                    })
            )
            Text(
                "取消",
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        cancelSendCrash()
                    }
            )
        }
    }
}


@Preview
@Composable
private fun CrashDialogPreview() {
    Acra_exampleTheme {
        CrashDialogBody("ml", {}, { _, _ -> }, {})
    }
}