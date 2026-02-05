package com.example.pr18_23101_fi

import android.R
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    protected override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById(R.id.btn1).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson48Activity::class.java
                )
            )
        })
        findViewById(R.id.btn2).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson49Activity::class.java
                )
            )
        })
        findViewById(R.id.btn3).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson50Activity::class.java
                )
            )
        })
        findViewById(R.id.btn4).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson51Activity::class.java
                )
            )
        })
        findViewById(R.id.btn5).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson52Activity::class.java
                )
            )
        })
        findViewById(R.id.btn6).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson53Activity::class.java
                )
            )
        })
        findViewById(R.id.btn7).setOnClickListener({ v ->
            startActivity(
                Intent(
                    this,
                    Lesson54Activity::class.java
                )
            )
        })
    }
}