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

        val edtNomConnu = findViewById<EditText>(R.id.edtNomConnu)
        val edtTelConnu = findViewById<EditText>(R.id.edtTelConnu)
        val txtInfo = findViewById<TextView>(R.id.txtInfo)
        txtInfo.text = "Edt du nom : ${edtNomConnu.isFocusable}"+"\nTxt dinfo : ${txtInfo.isFocusable}\n"



        edtTelConnu.requestFocus()

    }








}