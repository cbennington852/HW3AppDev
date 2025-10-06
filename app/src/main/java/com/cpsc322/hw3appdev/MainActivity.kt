package com.cpsc322.hw3appdev

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    public var previous_num = ""

    lateinit var currentOperation : (Double, Double) -> Double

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
        findViewById<Button>(R.id.decimal).setOnClickListener {calcText.text = buildString { append(calcText.text.toString()); append("."); } }

        // add a comment
        //////////////////////////////////////////////////////////////////
        // Calculator buttons
        //////////////////////////////////////////////////////////////////
        // :: means member refrence signature.
        addOperation(calcText , findViewById<Button>(R.id.divide) ,
            {num1: Double , num2 : Double -> num2 / num1 }
        )
        addOperation(calcText , findViewById<Button>(R.id.multiply) ,
            {num1: Double , num2 : Double -> num1 * num2}
        )
        addOperation(calcText , findViewById<Button>(R.id.subtract) ,
            {num1: Double , num2 : Double -> num2 - num1}
        )
        addOperation(calcText , findViewById<Button>(R.id.add) ,
            {num1: Double , num2 : Double -> num1 + num2}
        )
        findViewById<Button>(R.id.equal).setOnClickListener {equals()}
        findViewById<Button>(R.id.del).setOnClickListener { calcText.text = calcText.text.toString().dropLast(1) }
        findViewById<Button>(R.id.random).setOnClickListener { calcText.text =  Random.nextDouble(0.0, 100.0).toString()}
        findViewById<Button>(R.id.square).setOnClickListener {
            calcText.text = (calcText.text.toString().toDouble() * calcText.text.toString().toDouble()).toString();
        }
        findViewById<Button>(R.id.negate).setOnClickListener {
            calcText.text = (calcText.text.toString().toDouble() * -1.0).toString();
        }

    }

    fun equals() {
        //save the current operator... and then see what result is on the equal's click.
        // conduct whatever operation we want to do.
        val calcText = findViewById<TextView>(R.id.calcText)

        // clear previous operation.
        if (previous_num != "" && calcText.text.toString() != "") {
            // get numbers
            val currentNumber = calcText.text.toString().toDouble()
            val prevNumber = previous_num.toDouble()

            // conduct operations
            val result = currentOperation(currentNumber , prevNumber)

            // display result.
            calcText.text = result.toString()

            // clear previous
            previous_num = ""
        }
        // empty, save the previous one.
        else {
            previous_num = calcText.text.toString()
            calcText.text = ""
        }
    }

    /**
     * Adds a button to perform a operation for the nums.
     */
    fun addOperation(calcText : TextView, currButton : Button ,operation : (Double, Double) -> Double) {
        Log.d("Previous num" , previous_num)
        //Log.d("Current oepration" , currentOperation.toString())
        Log.d("Curr text" , calcText.toString())
        // save the previous number, unless there is one, then do divides.
        currButton.setOnClickListener {
            // set prev as current .. clear current
            previous_num = calcText.text.toString()
            calcText.text = ""
            // set the current operation to this.
            currentOperation = operation
        }
    }
}