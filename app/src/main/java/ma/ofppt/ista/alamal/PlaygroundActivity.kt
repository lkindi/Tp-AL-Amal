package ma.ofppt.ista.alamal

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.FloatingWindow
import com.google.android.material.floatingactionbutton.FloatingActionButton

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

//        val zone = findViewById<LinearLayout>(R.id.main)
//        val txtJour = TextView(this)
//        txtJour.text = "message du jour"
//        txtJour.textSize= 24f
//        txtJour.setTextColor(Color.parseColor("#C0392B"))
//        txtJour.setMinLines(3)
//        txtJour.append("\nWi-Fi gratuit pour les etudiants")
//        txtJour.append("\nde 9 h a 12 h !")
//
//        zone.addView(txtJour)
//        val img = findViewById<ImageView>(R.id.imgLogo)
//        val txt = findViewById<TextView>(R.id.txtInfo)
//        img.setOnClickListener {
//            txt.text = "8 postes ,Imprimante et scanner"
//        }

//        val btn = findViewById<Button>(R.id.btnimprimer)
//        val txt = findViewById<TextView>(R.id.txtpages)
//        var prix = 0
//        var nbrPages = 0
//        btn.setOnClickListener {
//            prix += 2
//            nbrPages ++
//            txt.text = "$nbrPages pages : $prix DH"
//        }
//        var numclient = 0
//        val fabNouveau = findViewById<View>(R.id.fabNouveau)
//        val txtClients = findViewById<TextView>(R.id.textClients)
//        fabNouveau.setOnClickListener {
//
//            numclient++
//            txtClients.text = " clients present :$numclient"
//        }
        val btnEnter = findViewById<View>(R.id.btnEntrer)
        val txtClients = findViewById<TextView>(R.id.txtInfo)
        val editTxt = findViewById<EditText>(R.id.edtPrenom)
        val btnFloat = findViewById<FloatingActionButton>(R.id.fabNouveau)


        btnEnter.setOnClickListener {
            if (editTxt.text.toString().trim().isEmpty() ) {
                editTxt.error = "Entrer votre prenom"
                editTxt.requestFocus()
            }else {
                txtClients.text = "Bienvenue ${editTxt.text.toString()} ,acceder au post n 8"
            }

        }
        btnFloat.setOnClickListener {
            txtClients.text=null
            editTxt.text=null
            editTxt.error=null
            editTxt.clearFocus()
        }

       }
//    var numco = 0
//    var prix = 0
//
//    fun commandeCafe (view: android.view.View){
//
//        prix += 5
//        numco += 1
//        val txt = findViewById<TextView>(R.id.textCommande)
//        txt.text = "le nombre commander = $numco ($prix dh)"
//
//    }

}
