package ma.ofppt.ista.alamal

import android.os.Bundle
import android.widget.TextView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.materialswitch.MaterialSwitch

// MODE COURS (Playground) : écran VIDE pour tester en direct les exemples montrés en cours.
// Écrivez le layout dans res/layout/activity_playground.xml et le code Kotlin ci-dessous, dans onCreate.
class PlaygroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playground)
//  etape 1 checkbox
//        val imp = findViewById<CheckBox>(R.id.chkImpression)
//        val cas = findViewById<CheckBox>(R.id.chkCasque)
//        val scan = findViewById<CheckBox>(R.id.chkScanner)
//        val btn = findViewById<Button>(R.id.btntotal)
//        val txtTotale = findViewById<TextView>(R.id.txtTotal)
//
//        btn.setOnClickListener {
//            var prix = 0
//            var option = 0
//            if (imp.isChecked) {
//                prix += 2
//                option++
//            }
//            if (cas.isChecked) {
//                prix += 2
//                option++
//            }
//            if (scan.isChecked) {
//                prix += 2
//                option++
//            }
//            txtTotale.text = "$option option(s) : $prix DH"
//        }
        //etape 2 radiobox
//        val grpForfait = findViewById<RadioGroup>(R.id.grpForfait)
//        val txtForfait = findViewById<TextView>(R.id.txtForfait)
//
//        grpForfait.setOnCheckedChangeListener { _, checkedId ->
//            when (checkedId) {
//                R.id.rad30 -> txtForfait.text = "Forfait 30 min : 6 DH"
//                R.id.rad60 -> txtForfait.text = "Forfait 1 heure : 10 DH"
//                R.id.rad120 -> txtForfait.text = "Forfait 2 heures : 18 DH"
//            }
//        }
        val materialSwitch = findViewById<MaterialSwitch>(R.id.swSilence)
        val toggleSwitch = findViewById<ToggleButton>(R.id.tglClim)
        val txtEtat = findViewById<TextView>(R.id.txtEtat)

        materialSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                txtEtat.text = "mode silence on"
            } else {
                txtEtat.text = "mode silence off"
            }
        }
        toggleSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                txtEtat.text = "climatisation on"
            } else {
                txtEtat.text = "climatisation off"
            }
        }


    }


}
