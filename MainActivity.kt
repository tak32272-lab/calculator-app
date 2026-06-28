package com.example.calculator_app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private var currentNumber: String = ""
    private var operator: String = ""
    private var firstOperand: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)

        val buttons = arrayOf(
            R.id.button0, R.id.button1, R.id.button2, R.id.button3, R.id.button4,
            R.id.button5, R.id.button6, R.id.button7, R.id.button8, R.id.button9,
            R.id.buttonDot, R.id.buttonClear, R.id.buttonPlus, R.id.buttonMinus,
            R.id.buttonMultiply, R.id.buttonDivide, R.id.buttonEquals
        )

        buttons.forEach { id ->
            findViewById<Button>(id).setOnClickListener { onButtonClick(it as Button) }
        }
    }

    private fun onButtonClick(button: Button) {
        val buttonText = button.text.toString()

        when (buttonText) {
            in "0".."9", "." -> {
                currentNumber += buttonText
                resultTextView.text = currentNumber
            }
            "+", "-", "*", "/" -> {
                if (currentNumber.isNotEmpty()) {
                    firstOperand = currentNumber.toDouble()
                    operator = buttonText
                    currentNumber = ""
                }
            }
            "=" -> {
                if (currentNumber.isNotEmpty() && operator.isNotEmpty()) {
                    val secondOperand = currentNumber.toDouble()
                    val result = calculate(firstOperand, secondOperand, operator)
                    resultTextView.text = result.toString()
                    currentNumber = result.toString()
                    operator = ""
                }
            }
            "C" -> {
                currentNumber = ""
                operator = ""
                firstOperand = 0.0
                resultTextView.text = "0"
            }
        }
    }

    private fun calculate(operand1: Double, operand2: Double, op: String): Double {
        return when (op) {
            "+" -> operand1 + operand2
            "-" -> operand1 - operand2
            "*" -> operand1 * operand2
            "/" -> if (operand2 != 0.0) operand1 / operand2 else Double.NaN
            else -> 0.0
        }
    }
}
