package com.example.a25_05_2026_assignment4_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtDisplay;

    Button btnPlus, btnSub, btnMultiplication, btnDivision, btnModulus, btnAnswer;
    Button btnClear, btnBack;
    Button btnOne, btnTwo, btnThree, btnFour, btnFive, btnSix;
    Button btnSeven, btnEight, btnNine, btnZero, btnZeroZero, btnDot;

    double num1 = 0;
    String operator = "";
    boolean startNewNumber = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);

        btnClear = findViewById(R.id.btnClear);
        btnBack = findViewById(R.id.btnBack);

        btnPlus = findViewById(R.id.btnPlus);
        btnSub = findViewById(R.id.btnSub);
        btnMultiplication = findViewById(R.id.btnMultiplication);
        btnDivision = findViewById(R.id.btnDivision);
        btnModulus = findViewById(R.id.btnModulus);

        btnOne = findViewById(R.id.btnOne);
        btnTwo = findViewById(R.id.btnTwo);
        btnThree = findViewById(R.id.btnThree);
        btnFour = findViewById(R.id.btnFour);
        btnFive = findViewById(R.id.btnFive);
        btnSix = findViewById(R.id.btnSix);
        btnSeven = findViewById(R.id.btnSeven);
        btnEight = findViewById(R.id.btnEight);
        btnNine = findViewById(R.id.btnNine);

        btnZero = findViewById(R.id.btnZero);
        btnZeroZero = findViewById(R.id.btnZeroZero);
        btnDot = findViewById(R.id.btnDot);

        btnAnswer = findViewById(R.id.btnAnswer);

        btnOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("1");
            }
        });

        btnTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("2");
            }
        });

        btnThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("3");
            }
        });

        btnFour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("4");
            }
        });

        btnFive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("5");
            }
        });

        btnSix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("6");
            }
        });

        btnSeven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("7");
            }
        });

        btnEight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("8");
            }
        });

        btnNine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("9");
            }
        });

        btnZero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("0");
            }
        });

        btnZeroZero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber("00");
            }
        });

        btnDot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                appendNumber(".");
            }
        });        btnPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setOperator("+");
            }
        });

        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setOperator("-");
            }
        });

        btnMultiplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setOperator("*");
            }
        });

        btnDivision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setOperator("/");
            }
        });

        btnModulus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setOperator("%");
            }
        });

        btnAnswer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateResult();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtDisplay.setText("0");
                num1 = 0;
                operator = "";
                startNewNumber = false;
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String text = txtDisplay.getText().toString();

                if (text.length() > 1) {
                    text = text.substring(0, text.length() - 1);
                    txtDisplay.setText(text);
                } else {
                    txtDisplay.setText("0");
                }

            }
        });

    }

    public void appendNumber(String number) {

        if (startNewNumber) {
            txtDisplay.setText(number);
            startNewNumber = false;
        }
        else {

            if (txtDisplay.getText().toString().equals("0") && !number.equals(".")) {
                txtDisplay.setText(number);
            }
            else {
                txtDisplay.append(number);
            }

        }

    }

    public void setOperator(String op) {

        if (!txtDisplay.getText().toString().equals("")) {

            num1 = Double.parseDouble(txtDisplay.getText().toString());
            operator = op;
            startNewNumber = true;

        }

    }

    public void calculateResult() {

        if (operator.equals("")) {
            return;
        }

        double num2 = Double.parseDouble(txtDisplay.getText().toString());
        double answer = 0;

        if (operator.equals("+")) {
            answer = num1 + num2;
        }
        else if (operator.equals("-")) {
            answer = num1 - num2;
        }
        else if (operator.equals("*")) {
            answer = num1 * num2;
        }
        else if (operator.equals("/")) {

            if (num2 == 0) {
                txtDisplay.setText("Error");
                operator = "";
                startNewNumber = true;
                return;
            }

            answer = num1 / num2;
        }
        else if (operator.equals("%")) {
            answer = num1 % num2;
        }

        if (answer == (int) answer) {
            txtDisplay.setText(String.valueOf((int) answer));
        }
        else {
            txtDisplay.setText(String.valueOf(answer));
        }

        operator = "";
        startNewNumber = true;

    }

}