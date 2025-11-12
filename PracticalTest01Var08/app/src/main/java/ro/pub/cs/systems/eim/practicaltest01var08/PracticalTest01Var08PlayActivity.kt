package ro.pub.cs.systems.eim.practicaltest01var08

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PracticalTest01Var08PlayActivity : AppCompatActivity() {
    private lateinit var riddlePlayText: EditText
    private lateinit var answerPlayText: EditText
    private lateinit var checkButton : Button
    private lateinit var backButton : Button
    private lateinit var correctAnswer: String
    private var serviceStarted = false
    private lateinit var broadcastReceiver : PracticalTest01Var08BroadcastReceiver




    inner class ButtonListener: View.OnClickListener{
        override fun onClick(v: View?) {
            if(v?.id == R.id.checkButton) {
                var playerAnswer = answerPlayText.text.toString()
                val returnIntent = Intent().apply{
                    putExtra("answer", playerAnswer)
                }
                if(playerAnswer.equals(correctAnswer)) {
                    setResult(RESULT_OK, returnIntent)
                } else {
                    setResult(RESULT_CANCELED, returnIntent)
                }
                finish()
            }
            if(v?.id == R.id.backButton) {
                val returnIntent = Intent()
                setResult(RESULT_CANCELED, returnIntent)
                finish()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_var08_play)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        riddlePlayText = findViewById(R.id.riddlePlayText)
        answerPlayText = findViewById(R.id.answerPlayText)

        checkButton = findViewById(R.id.checkButton)
        checkButton.setOnClickListener(ButtonListener())

        backButton = findViewById(R.id.backButton)
        backButton.setOnClickListener(ButtonListener())

        val data = intent.extras
        if(data != null) {
            riddlePlayText.setText(data.getString("riddle"))
            correctAnswer = data.getString("answer").toString()
        }

        broadcastReceiver = PracticalTest01Var08BroadcastReceiver()

        val intent = Intent(this, PracticalTest01Var08Service::class.java)
        startService(intent)
        serviceStarted = true

    }
    override fun onDestroy() {
        if (serviceStarted == true) {
            val intent = Intent(
                this@PracticalTest01Var08PlayActivity,
                PracticalTest01Var08Service::class.java
            )
            stopService(intent)
        }
        super.onDestroy()
    }

    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    override fun onResume() {
        super.onResume()
        val intentFilter = IntentFilter().apply {
            addAction(Constants.ACTION) // aici adaugam toate actiunile
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(broadcastReceiver, intentFilter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            registerReceiver(broadcastReceiver, intentFilter)
        }
        Log.d("[PLAY]", "BroadcastReceiver registered!")
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(broadcastReceiver)
    }



}