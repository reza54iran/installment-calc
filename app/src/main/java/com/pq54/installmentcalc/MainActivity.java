package com.pq54.installmentcalc;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    EditText etAmount, etRate, etMonths;
    Button btnCalc;
    TextView tvResult, tvTitle, tvLblAmount, tvLblRate, tvLblMonths;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAmount = findViewById(R.id.etAmount);
        etRate = findViewById(R.id.etRate);
        etMonths = findViewById(R.id.etMonths);
        btnCalc = findViewById(R.id.btnCalc);
        tvResult = findViewById(R.id.tvResult);
        tvTitle = findViewById(R.id.tvTitle);
        tvLblAmount = findViewById(R.id.tvLblAmount);
        tvLblRate = findViewById(R.id.tvLblRate);
        tvLblMonths = findViewById(R.id.tvLblMonths);

        Typeface font = Typeface.createFromAsset(getAssets(), "b_nazanin.ttf");
        tvTitle.setTypeface(font);
        tvLblAmount.setTypeface(font);
        tvLblRate.setTypeface(font);
        tvLblMonths.setTypeface(font);
        etAmount.setTypeface(font);
        etRate.setTypeface(font);
        etMonths.setTypeface(font);
        btnCalc.setTypeface(font);
        tvResult.setTypeface(font);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate();
            }
        });
    }

    private void calculate() {
        String sAmount = etAmount.getText().toString().trim();
        String sRate = etRate.getText().toString().trim();
        String sMonths = etMonths.getText().toString().trim();

        if (sAmount.isEmpty() || sRate.isEmpty() || sMonths.isEmpty()) {
            Toast.makeText(this, "لطفاً همه مقادیر را وارد کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount, rate;
        int months;
        try {
            amount = Double.parseDouble(sAmount);
            rate = Double.parseDouble(sRate);
            months = Integer.parseInt(sMonths);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "مقادیر وارد شده نامعتبر هستند", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amount <= 0 || rate < 0 || months <= 0) {
            Toast.makeText(this, "مقادیر باید مثبت باشند", Toast.LENGTH_SHORT).show();
            return;
        }

        double monthlyRate = rate / 12.0 / 100.0;
        double monthly;
        if (monthlyRate == 0) {
            monthly = amount / months;
        } else {
            double factor = Math.pow(1 + monthlyRate, months);
            monthly = amount * monthlyRate * factor / (factor - 1);
        }

        double totalPaid = monthly * months;
        double totalInterest = totalPaid - amount;

        NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
        nf.setMaximumFractionDigits(0);

        String result = "قسط ماهانه: " + nf.format(monthly) + " تومان\n"
                + "مجموع سود: " + nf.format(totalInterest) + " تومان\n"
                + "مجموع پرداختی: " + nf.format(totalPaid) + " تومان";

        tvResult.setText(result);
    }
}
