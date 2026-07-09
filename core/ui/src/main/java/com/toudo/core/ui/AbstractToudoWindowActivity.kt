package com.toudo.core.ui

import android.view.inputmethod.InputMethodManager
import android.widget.Toast

abstract class AbstractToudoWindowActivity: AbstractToudoBaseActivity() {

    protected fun showSoftKeyboard() {
        val view = currentFocus
        if (view != null) {
            val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.showSoftInputFromInputMethod(view.windowToken, 0)
        }
    }

    protected fun hideSoftKeyboard() {
        val view = window.decorView.rootView
        if (view != null) {
            val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            inputMethodManager.hideSoftInputFromWindow(view.windowToken, 0)
        }
    }

    protected fun setHomeAsUpEnabled(isEnabled: Boolean) {
        supportActionBar?.setDisplayHomeAsUpEnabled(isEnabled)
    }

    protected fun showToast(message: String) {
        Toast
            .makeText(applicationContext, message, Toast.LENGTH_LONG)
            .show()
    }

}