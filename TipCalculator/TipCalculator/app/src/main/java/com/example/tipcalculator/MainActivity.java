package com.example.tipcalculator;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tipcalculator.databinding.ActivityMainBinding;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // عند الضغط على زر الحساب
        binding.btnCalculate.setOnClickListener(v -> calculateTip());
    }

    // حساب البقشيش والإجمالي ونصيب كل شخص
    private void calculateTip() {

        // قراءة قيمة الفاتورة
        String billText = binding.etBillAmount.getText()
                .toString().trim().replace(',', '.');

        // قراءة عدد الأشخاص
        String peopleText = binding.etPeopleCount.getText()
                .toString().trim();

        // التأكد من إدخال قيمة الفاتورة
        if (billText.isEmpty()) {
            binding.etBillAmount.setError("أدخلي قيمة الفاتورة");
            return;
        }

        // التأكد من إدخال عدد الأشخاص
        if (peopleText.isEmpty()) {
            binding.etPeopleCount.setError("أدخلي عدد الأشخاص");
            return;
        }

        double billAmount;
        int peopleCount;

        try {
            billAmount = Double.parseDouble(billText);
            peopleCount = Integer.parseInt(peopleText);
        } catch (NumberFormatException e) {
            binding.etBillAmount.setError("أدخلي أرقاماً صحيحة");
            return;
        }

        // التحقق من صحة القيم
        if (billAmount <= 0) {
            binding.etBillAmount.setError(
                    "يجب أن تكون قيمة الفاتورة أكبر من صفر");
            return;
        }

        if (peopleCount <= 0) {
            binding.etPeopleCount.setError(
                    "يجب أن يكون عدد الأشخاص أكبر من صفر");
            return;
        }

        // تحديد نسبة البقشيش
        int selectedId =
                binding.rgTipPercentage.getCheckedRadioButtonId();

        double tipPercentage;

        if (selectedId == binding.rb10.getId()) {
            tipPercentage = 0.10;
        } else if (selectedId == binding.rb20.getId()) {
            tipPercentage = 0.20;
        } else {
            tipPercentage = 0.15;
        }

        // حساب قيمة البقشيش
        double tipAmount = billAmount * tipPercentage;

        // تقريب البقشيش إلى العدد الصحيح الأعلى عند التفعيل
        if (binding.switchRoundUp.isChecked()) {
            tipAmount = Math.ceil(tipAmount);
        }

        // حساب الإجمالي
        double totalAmount = billAmount + tipAmount;

        // حساب نصيب كل شخص
        double amountPerPerson = totalAmount / peopleCount;

        // عرض النتائج
        binding.tvTipResult.setText(
                "قيمة البقشيش: " + formatAmount(tipAmount) + " ₪");

        binding.tvTotalResult.setText(
                "الإجمالي مع البقشيش: " +
                        formatAmount(totalAmount) + " ₪");

        binding.tvPersonResult.setText(
                "نصيب كل شخص: " +
                        formatAmount(amountPerPerson) + " ₪");
    }

    // تنسيق المبالغ إلى منزلتين عشريتين
    private String formatAmount(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}