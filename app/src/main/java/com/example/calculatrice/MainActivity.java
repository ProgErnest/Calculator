package com.example.calculatrice;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.calculatrice.databinding.ActivityMainBinding;
import com.google.android.material.button.MaterialButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    private TextView resultScreen;
    private String currentInput = "0";
    private Double accumulator = null;
    private String operator = null;

    boolean startNewInput = true;
    private boolean errorState;
//    private ActivityMainBinding binding;
    private final DecimalFormat df = new DecimalFormat("0.############");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //initialisation de la vue
//        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(R.layout.activity_main);
        resultScreen = findViewById(R.id.resultScreen);

        setClick(R.id.btn0);
        setClick(R.id.btn1);
        setClick(R.id.btn2);
        setClick(R.id.btn3);
        setClick(R.id.btn4);
        setClick(R.id.btn5);

        setClick(R.id.btn6);
        setClick(R.id.btn7);
        setClick(R.id.btn8);
        setClick(R.id.btn9);
        setClick(R.id.btnFloat);

        setClick(R.id.btnPlus);
        setClick(R.id.btnMinus);
        setClick(R.id.btnTime);
        setClick(R.id.btnDiv);
        setClick(R.id.btnNegative);

        setClick(R.id.btnClear);
        setClick(R.id.btnEqual);
        show("0");
    }
    private void setClick(int id) {
        MaterialButton b = findViewById(id);
        b.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        if(v == null) return;
        int id = v.getId();
        if(errorState && (v.getId() != R.id.btnClear)) return;
        if (id == R.id.btnClear) {
            clearAll();
            return;
        }
        if (id == R.id.btnEqual){
            onEqual();
            return;
        }
        if (id == R.id.btnPlus){
            onOperator("+");
            return;
        }
        if (id == R.id.btnMinus){
            onOperator("-");
            return;
        }
        if (id == R.id.btnTime){
            onOperator("*");
            return;
        }
        if (id == R.id.btnDiv){
            onOperator("/");
            return;
        }
        if (id == R.id.btnFloat){
            onDot();
            return;
        }
        if (id == R.id.btnNegative){
            onToggleSign();
            return;
        }

        if (v instanceof MaterialButton){
            String text = ((MaterialButton) v).getText().toString();
            if (text.length() == 1 && Character.isDigit(text.charAt(0))){
                onDigit(text);
            }
        }

    }

    private void onDigit(String digit) {
        if (startNewInput){
            currentInput = digit;
            startNewInput = false;
        }else{
            if(currentInput.equals("0")){
                currentInput = digit;
            }else{
                currentInput += digit;
            }
        }
        show(currentInput);
    }

    public void onDot(){
        if (startNewInput){
            currentInput = "0.";
            startNewInput = false;
            show(currentInput);
            return;
        }
        if (!currentInput.contains(".")){
            currentInput += ".";
            show(currentInput);
            return;
        }


    }

    public void onToggleSign(){
        if (startNewInput){
            currentInput = resultScreen.getText().toString();
            startNewInput = false;
        }
        if (currentInput.startsWith("-")){
            currentInput = currentInput.substring(1);
        }else{
            currentInput = "-" + currentInput;
        }
        show(currentInput);

    }
    public void onOperator(String op){

        if(startNewInput && accumulator!=null){
            operator = op;
            return;
        }
        double inputValue = safeParse(currentInput);
        if (accumulator==null){
            accumulator = inputValue;
        }else if (operator!=null){
            try{
                accumulator = applyOp(accumulator,inputValue,operator);
            }catch (ArithmeticException e){
                show("Error");
            }
        }
        show(format(accumulator));
        operator = op;
        startNewInput = true;
    }
    private void onEqual(){
        if(operator==null){
            show(currentInput);
            startNewInput=true;
        }
        if (startNewInput){
            return;
        }
        double inputValue = safeParse(currentInput);
        try{
            accumulator = applyOp(accumulator,inputValue,operator);
        }catch (ArithmeticException e){
            show("Error");
        }
        show(format(accumulator));
        operator = null;
        startNewInput = true;
    }
    private void clearAll(){
        currentInput = "0";
        accumulator = null;
        operator = null;
        startNewInput = true;
        errorState=false;
        show("0");
    }
    private void show(String text){
        resultScreen.setText(text);
    }
    private double safeParse(String text){
        try{
            return Double.parseDouble(text);
        }catch (NumberFormatException e){
            return 0.0;
        }
    }
    public String format(Double value){
        if(value == null){
            return "0";
        }
        return df.format(value);
    }
    public double applyOp(double a, double b, String op){
        switch (op){
            case "+":
                return a+b;
            case "-":
                return  a-b;
            case "*":
                return a*b;
            case "/":
                if (b==0){
                    throw new ArithmeticException("Division by zero");
                }
                return  a/b;
            default:
                return b;

        }
    }
    public void ShowError(String message){
        errorState = true;
        accumulator = null;
        operator = null;
        startNewInput = true;
        show(message);
    }

}