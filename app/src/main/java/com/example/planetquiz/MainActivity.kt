package com.example.planetquiz
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.planetquiz.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var b: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, QuestionsFragment.newInstance())
                .commit()
        }
    }
}
