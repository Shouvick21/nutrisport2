package com.nutrisport.ui.utils

import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import dev.gitlive.firebase.storage.File

actual class PhotoPicker {
    private var openPhotoPicker = mutableStateOf(false)

    actual fun open() {
        openPhotoPicker.value = true
    }
    actual fun close() {
        openPhotoPicker.value = false
    }

    @Composable
    actual fun InitializePhotoPicker(onImageSelect: (File?) -> Unit) {
        val openPhotoPickerState = remember { openPhotoPicker}
        val photoPicker = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.PickVisualMedia()
        ) {uri ->
            if(uri != null){
                onImageSelect(File(uri))
                openPhotoPicker.value = false
            }else{
                onImageSelect(null)
            }
        }
        LaunchedEffect(openPhotoPickerState.value) {
            Log.d("TAG", "InitializePhotoPicker: Launch effect run ->  ")
            if(openPhotoPickerState.value){
                photoPicker.launch(
                    PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            }
        }
    }
}