package com.example.diceroller;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // ربط عناصر XML مع Java
    private ActivityMainBinding binding;

    // إنشاء مولد الأرقام العشوائية
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // تفعيل ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // عند الضغط على صورة النرد
        binding.diceImage.setOnClickListener(v -> rollDice());

        // عند الضغط على زر رمي النرد
        binding.btnRoll.setOnClickListener(v -> rollDice());
    }

    // دالة تنفيذ عملية رمي النرد
    private void rollDice() {

        // توليد رقم عشوائي من 1 إلى 6
        int diceNumber = random.nextInt(6) + 1;

        // تغيير صورة النرد حسب الرقم الناتج
        switch (diceNumber) {

            case 1:
                binding.diceImage.setImageResource(R.drawable.dice_one);
                break;

            case 2:
                binding.diceImage.setImageResource(R.drawable.dice_two);
                break;

            case 3:
                binding.diceImage.setImageResource(R.drawable.dice_three);
                break;

            case 4:
                binding.diceImage.setImageResource(R.drawable.dice_four);
                break;

            case 5:
                binding.diceImage.setImageResource(R.drawable.dice_five);
                break;

            case 6:
                binding.diceImage.setImageResource(R.drawable.dice_six);
                break;
        }

        // تحديث الرقم الظاهر للمستخدم
        binding.tvResult.setText("You rolled: " + diceNumber);

        // تحديث وصف الصورة
        binding.diceImage.setContentDescription(
                "Dice showing " + diceNumber
        );
    }
}