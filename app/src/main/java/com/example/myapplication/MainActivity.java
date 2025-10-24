package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    RadioGroup g1, g2, g3, g4, g5;
    RadioButton q1Correct, q2Correct, q3Correct, q4Correct, q5Correct;
    Button btnSubmit;
    TextView txt;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        g1 = findViewById(R.id.g1);
        g2 = findViewById(R.id.g2);
        g3 = findViewById(R.id.g3);
        g4 = findViewById(R.id.g4);
        g5 = findViewById(R.id.g5);
        txt = findViewById(R.id.txt);
        q1Correct = findViewById(R.id.q1Correct);
        q2Correct = findViewById(R.id.q2Correct);
        q3Correct = findViewById(R.id.q3Correct);
        q4Correct = findViewById(R.id.q4Correct);
        q5Correct = findViewById(R.id.q5Correct);

        btnSubmit = findViewById(R.id.btn);

        btnSubmit.setOnClickListener(v -> {


            int score = 0;
            int selected1 = g1.getCheckedRadioButtonId();
            int selected2 = g2.getCheckedRadioButtonId();
            int selected3 = g3.getCheckedRadioButtonId();
            int selected4 = g4.getCheckedRadioButtonId();
            int selected5 = g5.getCheckedRadioButtonId();

            if (selected1 == q1Correct.getId())
                score++;
            if (selected2 == q2Correct.getId())
                score++;
            if (selected3 == q3Correct.getId())
                score++;
            if (selected4 == q4Correct.getId())
                score++;
            if (selected5 == q5Correct.getId())
                score++;

            txt.setText("Your Score is: " + score);
            Toast.makeText(this, "Your score " + score + "/5", Toast.LENGTH_LONG).show();

        });
    }
}
