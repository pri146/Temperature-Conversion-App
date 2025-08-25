package com.view.temperatureconversionapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editTextTemperature;
    RadioGroup radioGroup;
    RadioButton radioCtoF, radioFtoC;
    Button buttonConvert;
    TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        editTextTemperature = findViewById(R.id.editTextTemperature);
        radioGroup = findViewById(R.id.radioGroup);
        radioCtoF = findViewById(R.id.radioCtoF);
        radioFtoC = findViewById(R.id.radioFtoC);
        buttonConvert = findViewById(R.id.buttonConvert);
        textViewResult = findViewById(R.id.textViewResult);

        buttonConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String input = editTextTemperature.getText().toString();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter a value", Toast.LENGTH_SHORT).show();
                    return;
                }

                double temp = Double.parseDouble(input);
                double result;

                if (radioCtoF.isChecked()) {
                    result = (temp * 9/5) + 32;
                    textViewResult.setText(temp + " °C = " + result + " °F");
                } else if (radioFtoC.isChecked()) {
                    result = (temp - 32) * 5/9;
                    textViewResult.setText(temp + " °F = " + result + " °C");
                }
            }
        });
    }
}
