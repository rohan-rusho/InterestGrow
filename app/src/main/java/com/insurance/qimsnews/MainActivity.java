package com.insurance.qimsnews;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText inputPrincipal, inputRate, inputTime;
    private TextView textResultPlaceholder, textResult;
    private Button btnCalculate, btnShare, btnCopy;
    private CardView resultCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputPrincipal = findViewById(R.id.inputPrincipal);
        inputRate = findViewById(R.id.inputRate);
        inputTime = findViewById(R.id.inputTime);
        textResultPlaceholder = findViewById(R.id.textResultPlaceholder);
        textResult = findViewById(R.id.textResult);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        resultCard = findViewById(R.id.resultCard);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateInterest();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });
    }

    private void calculateInterest() {
        String principalStr = inputPrincipal.getText().toString().trim();
        String rateStr = inputRate.getText().toString().trim();
        String timeStr = inputTime.getText().toString().trim();

        if (principalStr.isEmpty() || rateStr.isEmpty() || timeStr.isEmpty()) {
            Toast.makeText(this, "Please enter all values", Toast.LENGTH_SHORT).show();
            return;
        }

        double principal = Double.parseDouble(principalStr);
        double rate = Double.parseDouble(rateStr);
        double time = Double.parseDouble(timeStr);

        double amount = principal * Math.pow((1 + rate / 100), time);
        double ci = amount - principal;

        String result = "Compound Interest = " + String.format("%.2f", ci);
        textResult.setText(result);
        textResultPlaceholder.setVisibility(View.GONE);
        textResult.setVisibility(View.VISIBLE);

        btnShare.setVisibility(View.VISIBLE);
        btnCopy.setVisibility(View.VISIBLE);
    }

    private void shareResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            Intent shareIntent = new Intent();
            shareIntent.setAction(Intent.ACTION_SEND);
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Compound Interest: " + result);
            shareIntent.setType("text/plain");
            startActivity(Intent.createChooser(shareIntent, "Share via"));
        }
    }

    private void copyResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Compound Interest", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Result copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }
}