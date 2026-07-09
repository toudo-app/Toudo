package com.toudo.feature.auth

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.toudo.core.domain.model.BaseUser
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ToudoAuthActivity: AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onStop() {
        super.onStop()
    }

    override fun onStart() {
        super.onStart()
    }

    fun handleSuccessfulLogin(currentUser: BaseUser) {
//        val successfullLoginIntent = Intent("snrgy.application.VIEW", Uri.parse("snrgy//mainActivity/homeFragment"))
        val successfullLoginIntent =
            Intent("snrgy.application.VIEW", Uri.parse("com.snrgy.snrgyhealth://mainActivity/home"))
        val bundle = Bundle()
//        bundle.putParcelable("userData", currentUser)
        successfullLoginIntent.putExtras(bundle)
        startActivity(successfullLoginIntent)
        finish()
    }
}