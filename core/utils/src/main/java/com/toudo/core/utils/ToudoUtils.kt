package com.toudo.core.utils

import android.content.Context
import android.os.Vibrator
import android.view.View
import android.view.inputmethod.InputMethodManager

fun vibrateEffect(context: Context) {
    val vibe = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
//    vibe.vibrate(VibrationEffect.createOneShot(100, 100))
}

fun hideKeyBoard(context: Context, view: View) {
    val inputManager = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    inputManager.hideSoftInputFromWindow(view.windowToken, 0)
}