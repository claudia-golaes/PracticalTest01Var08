package ro.pub.cs.systems.eim.practicaltest01var08

import android.content.Intent
import android.os.Bundle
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
    }
}