package eniso.gte2.jawlaapp

import android.content.Intent
import android.icu.text.DateFormat
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import eniso.gte2.jawlaapp.databinding.ActivityAuthenticationBinding
import eniso.gte2.jawlaapp.databinding.ActivityWelcomeBinding
import java.util.Date

class AuthenticationActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //private lateinit var binding: ActivityAuthenticationBinding
        val binding = ActivityAuthenticationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val d= Date()
        val di= DateFormat.getDateInstance(DateFormat.LONG)
        val df=di.format(d)
        val ti=DateFormat.getTimeInstance(DateFormat.LONG)
        val tf=ti.format(d)
        binding.textViewDate.text=df+"/n"+tf


       /* ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/


        binding.loginbtn.setOnClickListener {
            val login = binding.loginet.text.toString()
            val password = binding.passwordet.text.toString()

            if (password == "gte2${login.uppercase()}") {
                Toast.makeText(this, "Les identifiants sont valides.", Toast.LENGTH_LONG).show()
                val pointOfInterestIntent = Intent(this, PointOfInterestDetailActivity::class.java)
                startActivity(pointOfInterestIntent)
            } else {
                Toast.makeText(this, "Échec d'authentification : identifiant non reconnu.", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
