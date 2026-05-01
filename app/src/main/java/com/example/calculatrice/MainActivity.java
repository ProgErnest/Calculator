package com.example.calculatrice;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import com.example.calculatrice.databinding.ActivityMainBinding;
import com.google.android.material.button.MaterialButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    double number1;
    char operator;
    boolean isNewOperator = true;
    private ActivityMainBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //initialisation de la vue
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupNumbers();
        setupOperators();
    }

    private void setupNumbers(){
        View.OnClickListener listener= view -> {
            MaterialButton button = (MaterialButton) view;
            String currentText = binding.resultScreen.getText().toString();

            if(isNewOperator){
                binding.resultScreen.setText(button.getText());
            }else{
                binding.resultScreen.setText(currentText + button.getText());
            }
            isNewOperator = false;
        };
        // On lie le listener à chaque bouton
        binding.btn0.setOnClickListener(listener);
        binding.btn1.setOnClickListener(listener);
        binding.btn2.setOnClickListener(listener);
        binding.btn3.setOnClickListener(listener);
        binding.btn4.setOnClickListener(listener);
        binding.btn5.setOnClickListener(listener);
        binding.btn6.setOnClickListener(listener);
        binding.btn7.setOnClickListener(listener);
        binding.btn8.setOnClickListener(listener);
        binding.btn9.setOnClickListener(listener);
    }

    private void setupOperators(){
        View.OnClickListener opListener= view -> {
            MaterialButton button = (MaterialButton) view;
            String currentText = binding.resultScreen.getText().toString();
            number1 = Double.parseDouble(binding.resultScreen.getText().toString());
            operator = button.getText().toString().charAt(0);
            isNewOperator = true;
            binding.resultScreen.setText(currentText + button.getText());

        };

        binding.btnPlus.setOnClickListener(opListener);
        binding.btnMinus.setOnClickListener(opListener);
        binding.btnTime.setOnClickListener(opListener);
        binding.btnDiv.setOnClickListener(opListener);
        binding.btnEqual.setOnClickListener( v->{
            double number2 = Double.parseDouble(binding.resultScreen.getText().toString());
            double result = 0;
            switch (operator){
                case '+':
                    result = number1 + number2;
                    break;
                case '-':
                    result = number1 - number2;
                    break;
                case '*':
                    result = number1 * number2;
                    break;
                case '/':
                    if (number2 != 0) {
                        result = number1 / number2;
                    } else {
                        binding.resultScreen.setText("Erreur");
                        return; // On arrête la fonction ici
                    }
                    break;
            }
            binding.resultScreen.setText(String.valueOf(result));
            isNewOperator = true;
        });
        binding.btnClear.setOnClickListener(v->{
            binding.resultScreen.setText("0");
            isNewOperator = true;
        });


    }
}