package ro.pub.cs.systems.eim.practicaltest01var08

import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.util.Log

class ProcessingThread(val context : Context, val playerAnswer: String) : Thread() {
    companion object {
        var isRunning = false
    }

    override fun run() {
        while(isRunning) {
            // de completat cu ce trimiterea unui broadcast
            val length = playerAnswer.length
            val random = (1..length).random()
            var message : String
            message = ""
            for(c in playerAnswer){
                message = message + "*"
            }

            val intent = Intent(Constants.ACTION).apply {
                setPackage(context.packageName) // !!!FOARTE IMPORTANT
                putExtra("MESSAGE", message)
            }

            Log.d("SERVICE:", "MESSAGE SENT")
            context.sendBroadcast(intent)
            sleepThread()
        }
    }

    fun sleepThread() {
        sleep(5000)
    }
    fun stopThread() {
        isRunning = false
    }
}
class PracticalTest01Var08Service : Service() {

    private lateinit var processingThread : ProcessingThread

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    override fun onCreate() {
        processingThread.start()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("SERVICE:", "STARTING SERVICE")
        if(intent != null){
            val data = intent.extras
            if(data != null){
                val playerAnswer = data.getString("answer").toString()
                processingThread = ProcessingThread(this@PracticalTest01Var08Service, playerAnswer)
                if(ProcessingThread.isRunning == false){
                    ProcessingThread.isRunning = true
                    processingThread.start()
                }
            }
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        Log.d("SERVICE:", "STOPPING THREAD")
        processingThread.stopThread()
    }
}