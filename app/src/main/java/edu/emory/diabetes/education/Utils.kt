package edu.emory.diabetes.education

import android.content.Context
import android.content.Intent
import android.net.Uri

object Utils {

    fun launchUrl(context: Context, url: String) {
        val browserUrl = Uri.parse(url)
        val intent = Intent(Intent.ACTION_VIEW, browserUrl)
        context.startActivity(Intent.createChooser(intent, "Choose Browser"))
    }
}
