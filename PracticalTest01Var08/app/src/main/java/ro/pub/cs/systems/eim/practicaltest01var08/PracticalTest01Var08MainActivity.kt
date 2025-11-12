package ro.pub.cs.systems.eim.practicaltest01var08

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PracticalTest01Var08MainActivity : AppCompatActivity() {
    private lateinit var riddleText: EditText
    private lateinit var answerText: EditText
    private lateinit var playButton: Button

    private lateinit var startForResult: ActivityResultLauncher<Intent>
    private var playerAnswerText = ""

    inner class ButtonListener: View.OnClickListener{
        override fun onClick(v: View?) {
            var riddleValue = riddleText.text.toString()
            var answerValue = answerText.text.toString()

            if(riddleValue.isNotEmpty() && answerValue.isNotEmpty()){
                val intent = Intent(this@PracticalTest01Var08MainActivity,
                    PracticalTest01Var08PlayActivity::class.java).apply {
                        putExtra("riddle", riddleValue)
                    putExtra("answer", answerValue)
                }
                startForResult.launch(intent)
            }
        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_var08_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        riddleText = findViewById(R.id.riddleText)
        answerText = findViewById(R.id.answerText)

        playButton = findViewById(R.id.playButton)
        playButton.setOnClickListener(ButtonListener())

        startForResult = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if(data != null) {
                playerAnswerText = data.getStringExtra("answer").toString()
            }
            if (result.resultCode == Activity.RESULT_OK) {
                val duration = Toast.LENGTH_LONG
                val text = "Victory"
                val toast = Toast.makeText(this, text, duration)
                toast.show()
            }
            if (result.resultCode == Activity.RESULT_CANCELED) {
                val duration = Toast.LENGTH_LONG
                val text = "Fail"
                val toast = Toast.makeText(this, text, duration)
                toast.show()
            }
        }
        if((savedInstanceState != null) && (savedInstanceState.getString("answer") != null)){
            if(playerAnswerText.equals(answerText)){
                val duration = Toast.LENGTH_LONG
                val text = "Victory"
                val toast = Toast.makeText(this, text, duration)
                toast.show()
                Log.w("RESTORE", "Victory")
            } else {
                val duration = Toast.LENGTH_LONG
                val text = "Fail"
                val toast = Toast.makeText(this, text, duration)
                toast.show()
                Log.w("RESTORE", "Fail")
            }
        }

    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("answer", playerAnswerText)
    }
}