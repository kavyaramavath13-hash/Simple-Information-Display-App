package project.kavyac2

import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorText: TextView

    private val eiffelTowerImageUrl =
        "https://www.aparisguide.com/eiffeltower/eiffel-tower003.jpg"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.parisImageView)
        progressBar = findViewById(R.id.imageProgressBar)
        errorText = findViewById(R.id.imageErrorText)

        loadEiffelTowerImage()
        setupLinks()
    }

    private fun loadEiffelTowerImage() {
        progressBar.visibility = View.VISIBLE
        errorText.visibility = View.GONE

        Picasso.get()
            .load(eiffelTowerImageUrl)
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.holo_red_dark)
            .into(imageView, object : Callback {

                override fun onSuccess() {
                    progressBar.visibility = View.GONE
                    Toast.makeText(
                        this@MainActivity,
                        "Image loaded successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                override fun onError(e: Exception?) {
                    progressBar.visibility = View.GONE
                    errorText.visibility = View.VISIBLE
                    errorText.text = "Failed to load image. Tap to retry"

                    errorText.setOnClickListener {
                        loadEiffelTowerImage()
                    }

                    Toast.makeText(
                        this@MainActivity,
                        "Check your internet connection",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }

    private fun setupLinks() {
        val officialWebsite = findViewById<TextView>(R.id.officialWebsite)
        val wikipediaLink = findViewById<TextView>(R.id.wikipediaLink)
        val tourismLink = findViewById<TextView>(R.id.tourismLink)

        val textViews = listOf(officialWebsite, wikipediaLink, tourismLink)

        textViews.forEach { textView ->
            Linkify.addLinks(textView, Linkify.WEB_URLS)
            textView.movementMethod = LinkMovementMethod.getInstance()
        }
    }
}
