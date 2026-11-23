package ma.ofppt.ista.alamal

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)

        val imp = findViewById<CheckBox>(R.id.chkImpression)
        val cas = findViewById<CheckBox>(R.id.chkCasque)
        val scan = findViewById<CheckBox>(R.id.chkScanner)
        val btn = findViewById<Button>(R.id.btntotal)
        val txtTotale = findViewById<TextView>(R.id.txtTotal)

        btn.setOnClickListener {
            var prix = 0
            var option = 0
            if (imp.isChecked) {
                prix += 2
                option++
            }
            if (cas.isChecked) {
                prix += 2
                option++
            }
            if (scan.isChecked) {
                prix += 2
                option++
            }
            txtTotale.text = "$option option(s) : $prix DH"
        }


    }


}
