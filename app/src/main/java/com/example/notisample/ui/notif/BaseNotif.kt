package com.example.notisample.ui.notif

import android.util.Log
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BaseNotif() {
    Text(text = "普通通知",
        style = androidx.compose.material3.MaterialTheme.typography.titleMedium,
    )
    Button(
        onClick = {
            ViewModelImpl.sendBaseNotif()
        },
    ) {
        Text(text = "发个基础通知")
    }

Button(
    onClick = {
        ViewModelImpl.sendFullScreenNotif()
    },
) {
    Text(text = "发个全屏通知-FSI")
}

}

@Preview
@Composable
fun BaseNotifPreview() {
    Column() {
        BaseNotif()
    }
}