package com.cpsc322.hw3appdev

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    public var previous_num = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //////////////////////////////////////////////////////////////////
        // Numbers.
        //////////////////////////////////////////////////////////////////
        val calcText = findViewById<TextView>(R.id.calcText)
        findViewById<Button>(R.id.num0).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("0"); } }
        findViewById<Button>(R.id.num1).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("1"); } }
        findViewById<Button>(R.id.num2).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("2"); } }
        findViewById<Button>(R.id.num3).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("3"); } }
        findViewById<Button>(R.id.num4).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("4"); } }
        findViewById<Button>(R.id.num5).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("5"); } }
        findViewById<Button>(R.id.num6).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("6"); } }
        findViewById<Button>(R.id.num7).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("7"); } }
        findViewById<Button>(R.id.num8).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("8"); } }
        findViewById<Button>(R.id.num9).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("9"); } }

        // save the previous number, unless there is one, then do divides.
        findViewById<Button>(R.id.divide).setOnClickListener {
            // conduct whatever operation we want to do.
            // clear previous operation.
            if (previous_num != "") {
                // get numbers
                val currentNumber = calcText.text.toString().toDouble()
                val prevNumber = previous_num.toDouble()

                // conduct operations

            }
            // empty, save the previous one.
            else {

            }
        }
    }

    fun addOperation(currButton : Button ,) {

    }
}