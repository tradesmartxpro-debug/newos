package com.lazylauncher

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val listView = ListView(this)
        setContentView(listView)

        val pm = packageManager
        val intent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        val apps = pm.queryIntentActivities(intent, 0)
            .sortedBy { it.loadLabel(pm).toString().lowercase() }

        val appNames = apps.map { it.loadLabel(pm).toString() }

        listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, appNames)
        listView.setOnItemClickListener { _, _, position, _ ->
            val packageName = apps[position].activityInfo.packageName
            val launchIntent = pm.getLaunchIntentForPackage(packageName)
            if (launchIntent != null) {
                startActivity(launchIntent)
            }
        }
    }

    override fun onBackPressed() {
        // హోమ్ స్క్రీన్ నుండి బ్యాక్ వెళ్లకుండా ఆపుతుంది
    }
}
