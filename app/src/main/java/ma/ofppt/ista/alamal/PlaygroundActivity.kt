package ma.ofppt.ista.alamal

import android.os.Bundle
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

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
//        etape 3 toggle
//        val materialSwitch = findViewById<MaterialSwitch>(R.id.swSilence)
//        val toggleSwitch = findViewById<ToggleButton>(R.id.tglClim)
//        val txtEtat = findViewById<TextView>(R.id.txtEtat)
//
//        materialSwitch.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                txtEtat.text = "mode silence on"
//            } else {
//                txtEtat.text = "mode silence off"
//            }
//        }
//        toggleSwitch.setOnCheckedChangeListener { _, isChecked ->
//            if (isChecked) {
//                txtEtat.text = "climatisation on"
//            } else {
//                txtEtat.text = "climatisation off"
//            }
//        }
//spinner
//        val sp01 = findViewById<Spinner>(R.id.spPoste)
//        val txtPos = findViewById<TextView>(R.id.txtPose)
//
//        sp01.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
//            override fun onItemSelected(
//                parent: AdapterView<*>?, view: View?, position: Int, id: Long
//            ) {
//                val tmpText = parent?.getItemAtPosition(position).toString()
//                txtPos.text = "vous avez choisi : $tmpText"
//            }
//
//            override fun onNothingSelected(parent: AdapterView<*>?) {
//                TODO("Not yet implemented")
//            }
//        }
//        //00 acceder au elements par id
//        val sp02 = findViewById<Spinner>(R.id.spPosteCode)
//        val txtPos2 = findViewById<TextView>(R.id.txtPoseCode)
//        //01 liste des choix
//        var postes = arrayListOf<String>("post1", "post2", "post3")
//        val listepostesFromRessources = resources.getStringArray(R.array.s02_postes).toList()
//        //02 delarer un adaptateur et et adapter la list
//        val adapter01 =
//            ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, postes)
//        val adapter02 = ArrayAdapter<String>(
//            this, android.R.layout.simple_spinner_dropdown_item, listepostesFromRessources
//        )
//        //utiliser ladapteur dans le spinner
//        sp02.adapter = adapter01
//        //04
//        sp02.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
//            override fun onItemSelected(
//                parent: AdapterView<*>?, view: View?, position: Int, id: Long
//            ) {
//                txtPos2.text = parent?.getItemAtPosition(position).toString()
//            }
//
//            override fun onNothingSelected(parent: AdapterView<*>?) {
//                txtPos2.text = "aucun poste choisi"
//            }
//        }
//        val btnvider = findViewById<Button>(R.id.btnVider)
//        btnvider.setOnClickListener {
//            adapter01.clear()
//        }
//menu2
//        val textDeContext = findViewById<TextView>(R.id.txt_poste3)
//        registerForContextMenu(textDeContext)

//        val txtRes = findViewById<TextView>(R.id.txtResa)
//        val txtAction = findViewById<TextView>(R.id.txtAction)
//        txtRes.setOnClickListener {
//            txtRes.isSelected = true
//            startSupportActionMode(ClassDeCallBck(txtRes, txtAction))
//        }
        //popup_memu
        val img = findViewById<ImageButton>(R.id.btnPlus)
        val txtImg = findViewById<TextView>(R.id.txtPopup)
        img.setOnClickListener {
            val popup = PopupMenu(this, img)
            popup.menuInflater.inflate(R.menu.s02_menu_popup, popup.menu)
            popup.setOnMenuItemClickListener {item ->
                when (item.itemId) {
                    R.id.popup_message -> txtImg.text = "Envoyer un message"
                    R.id.popup_ticket -> txtImg.text = "Imprimer le ticket"
                }



                popup.show()
                true
            }
        }

        //menu1
//    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
//        menuInflater.inflate(R.menu.s02_menu_principal, menu)
//        return true
//    }
//
//    override fun onOptionsItemSelected(item: MenuItem): Boolean {
//        val t = findViewById<TextView>(R.id.txtMenu)
//        when (item.itemId) {
//            R.id.menu_trifs -> t.text = "Voila les trifs"
//            R.id.menu_aide -> t.text = "Appeler 070809019"
//            R.id.menu_apropos -> t.text = "Nous sommes CyberCafe"
//        }
//        return true
//    }
        //menu2
//    override fun onCreateContextMenu(
//        menu: ContextMenu?,
//        v: View?,
//        menuInfo: ContextMenu.ContextMenuInfo?
//    ) {
//        menuInflater.inflate(R.menu.s02_menu_poste, menu)
//    }
//
//    override fun onContextItemSelected(item: MenuItem): Boolean {
//        val textAffichage = findViewById<TextView>(R.id.txtContexte)
//        when (item.itemId) {
//            R.id.poste_prolonger -> textAffichage.text = "vous aver prolonger avec succes"
//            R.id.poste_liberer -> textAffichage.text = "vous aver liberer avec succes"
//
//        }
//        return true
//    }

    }
}
//menu3

//class ClassDeCallBck(val txtResa: TextView, val txtAction: TextView) : ActionMode.Callback {
//    override fun onCreateActionMode(
//        mode: ActionMode?, menu: Menu?
//    ): Boolean {
//        mode?.menuInflater?.inflate(R.menu.s02_menu_action, menu)
//        return true
//    }
//
//    override fun onPrepareActionMode(
//        mode: ActionMode?, menu: Menu?
//    ): Boolean {
//        return false
//    }
//
//    override fun onActionItemClicked(
//        mode: ActionMode?, item: MenuItem?
//    ): Boolean {
//        txtAction.text = "Selected: ${item?.title}"
//        mode?.finish()
//        return false
//    }
//
//
//    override fun onDestroyActionMode(mode: ActionMode?) {
//        txtRes.isSelected = true
//        return
//    }
//}
