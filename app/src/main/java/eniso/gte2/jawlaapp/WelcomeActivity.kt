package eniso.gte2.jawlaapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import eniso.gte2.jawlaapp.databinding.ActivityMainBinding
import eniso.gte2.jawlaapp.databinding.ActivityWelcomeBinding
import android.content.Intent

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
       /* setContentView(R.layout.activity_welcome)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
        Toast.makeText(this,"cette application est developpe par Ryma Guaddes",Toast.LENGTH_LONG).show()
        val binding = ActivityWelcomeBinding.inflate( layoutInflater)
        setContentView(binding.root)
        binding.startBtn.setOnClickListener {
           val authenticationIntent = Intent(this, AuthenticationActivity::class.java)
            startActivity(authenticationIntent)


        }
    }
}