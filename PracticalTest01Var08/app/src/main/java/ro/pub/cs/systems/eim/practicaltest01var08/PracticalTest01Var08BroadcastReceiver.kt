package ro.pub.cs.systems.eim.practicaltest01var08

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast

class PracticalTest01Var08BroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        // This method is called when the BroadcastReceiver is receiving an Intent broadcast.
        Log.d("BROADCAST RECEIVER", "BROADCAST RECEIVER GOT MESSAGE")
        val data = intent.extras
        if (data != null) {
            val message = data.getString("MESSAGE")
            Log.d("BROADCAST RECEIVER", "Received broadcast with message: $message")
        }
    }
}