package example.implicitintentapp

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val webButton = findViewById<Button>(R.id.webButton)
        val shareButton = findViewById<Button>(R.id.shareButton)
        val emailButton = findViewById<Button>(R.id.emailButton)

        // Open Web Page
        webButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://www.google.com")
            startActivity(intent)
        }

        // Share Text
        shareButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "Hello! This is shared from my Android App.")
            startActivity(Intent.createChooser(intent, "Share using"))
        }

        // Send Email
        emailButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:")
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("example@gmail.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Greetings")
            intent.putExtra(Intent.EXTRA_TEXT, "Hello from my Android App!")
            startActivity(intent)
        }
    }
}