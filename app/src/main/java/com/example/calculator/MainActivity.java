package com.example.calculator;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Layout;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String expression = "";
    String expression1 = "";
    char previous = '#';
    char oper;
    String fullExpression = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



        Button add = findViewById(R.id.add);
        Button sub = findViewById(R.id.minus);
        Button multi = findViewById(R.id.multiply);
        Button equal = findViewById(R.id.equal);
        Button clear = findViewById(R.id.clear);
        Button div = findViewById(R.id.divide);
        Button delete = findViewById(R.id.delete);
        Button decimal = findViewById(R.id.decimal);
        Button button0 = findViewById(R.id.button0);
        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        Button button4 = findViewById(R.id.button4);
        Button button5 = findViewById(R.id.button5);
        Button button6 = findViewById(R.id.button6);
        Button button7 = findViewById(R.id.button7);
        Button button8 = findViewById(R.id.button8);
        Button button9 = findViewById(R.id.button9);
        Button more = findViewById(R.id.more);
        Button percent = findViewById(R.id.percent);


        TextView result = findViewById(R.id.textView2);
        TextView show = findViewById(R.id.textView);


        Button convert = findViewById(R.id.convert);
        convert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, converter.class);
                startActivity(i);
            }
        });





        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(previous == '+' || previous == '-' || previous == '/' || previous == '*' || previous == '%'){
                    expression = expression.substring(0, expression.length()-1);
                }
                previous = '+';
                expression1 = expression;

                oper = '+';
                fullExpression = fullExpression + previous;


                show.setText(fullExpression);
                expression ="";







            }

        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(previous == '+' || previous == '-' || previous == '/' || previous == '*' || previous == '%'){
                    expression = expression.substring(0, expression.length()-1);
                }
                previous = '-';
                expression1 = expression;
                oper ='-';

                fullExpression = fullExpression + previous;
                show.setText(fullExpression);

                expression = "";


            }
        });

        multi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(previous == '+' || previous == '-' || previous == '/' || previous == '*' || previous == '%'){
                    expression = expression.substring(0, expression.length()-1);
                }
                previous = '*';
                expression1 = expression;
                oper = '*';


                fullExpression = fullExpression + previous;
                show.setText(fullExpression);
                expression ="";


            }
        });

        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(previous == '+' || previous == '-' || previous == '/' || previous == '*' || previous == '%'){
                    expression = expression.substring(0, expression.length()-1);
                }
                previous = '/';
                expression1 = expression;
                oper = '/';
                fullExpression = fullExpression + previous;

                show.setText(expression + previous);

                expression = "";


            }
        });

        equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                show.setText(fullExpression);

                String results = String.valueOf(PostfixEvaluation.evaluateInfix(fullExpression));


                result.setText(results);


            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                char previous = '#';
                fullExpression =" ";
                show.setText(fullExpression);

            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if(fullExpression.length() != 0) {
                    fullExpression = fullExpression.substring(0, fullExpression.length() - 1);
                }else {
                    Toast.makeText(MainActivity.this, "No item remain", Toast.LENGTH_SHORT).show();
                }

                previous = fullExpression.charAt(fullExpression.length()-1);
                show.setText(fullExpression);

            }
        });

        more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(MainActivity.this, "Not avilable", Toast.LENGTH_SHORT).show();
            }
        });

        percent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(previous == '+' || previous == '-' || previous == '/' || previous == '*' || previous == '%'){
                    expression = expression.substring(0, expression.length()-1);
                }
                previous = '%';
                expression1 = expression;

                fullExpression = expression+previous;

                show.setText(fullExpression);


            }
        });

        button0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                expression = expression + "0";
               previous = '#';
               fullExpression = fullExpression + "0";

                show.setText(fullExpression);

            }
        });

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "1";
                previous = '#';
                fullExpression += "1";

                show.setText(fullExpression);


            }
        });


        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "2";
                previous = '#';
                fullExpression += "2";

                show.setText(fullExpression);


            }
        });


        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "3";
                previous = '#';
                fullExpression += "3";

                show.setText(fullExpression);

            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "4";
                previous = '#';

                fullExpression += "4";

                show.setText(fullExpression);


            }
        });

        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "5";
                previous = '#';

                fullExpression += "5";

                show.setText(fullExpression);


            }
        });

        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "6";
                previous = '#';

                fullExpression += "6";

                show.setText(fullExpression);


            }
        });

        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "7";
                previous = '#';

                fullExpression += "7";

                show.setText(fullExpression);

            }
        });

        button8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "8";
                previous = '#';

                fullExpression += "8";

                show.setText(fullExpression);

            }
        });

        button9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                expression = expression + "9";
                previous = '#';

                fullExpression += "9";

                show.setText(fullExpression);


            }
        });

        decimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "work In Progress", Toast.LENGTH_SHORT).show();


            }
        });











    }

    public static String evaluate(String exp1, String exp2, char oper) {

        double ans1 = 0;
        double val1 = Double.parseDouble(exp1);
        double val2 = Double.parseDouble(exp2);
        String ans;
        switch (oper) {
            case '+':
                ans1 = val1 + val2;
                break;
            case '-':
                ans1 = (val1 - val2);
                break;
            case '*':
                ans1 = val1 * val2;
                break;
            case '/':
                ans1 = (val2 / val1);
                break;
            case '%':
                ans1 = val1%val2;
                break;

            default:
                ans1 = 0 ;
        }
        ans = String.valueOf(ans1);

        return ans;
    }
}