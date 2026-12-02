package ma.ofppt.ista.alamal


import android.graphics.Color
import android.os.Bundle
import android.text.InputType.TYPE_CLASS_TEXT
import android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
import android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
import android.view.View


import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText

import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity



class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val currentFoc = currentFocus
        val txtQuel = findViewById<TextView>(R.id.txtQuel)
      if (currentFoc is EditText){
          txtQuel.text = "Element De Focus : ${currentFoc.hint}"
      }else{
          txtQuel.text = "Element De Focus : ---"
      }


    }








}