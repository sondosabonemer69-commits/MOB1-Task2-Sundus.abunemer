package com.example.lemonade;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lemonade.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private int currentStep = 0;
    private int squeezeCount = 0;
    private int requiredSqueezes;

    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        requiredSqueezes = random.nextInt(3) + 2;

        binding.ivLemon.setOnClickListener(v -> performAction());
    }

    // تنفيذ المرحلة الحالية عند الضغط على الصورة
    private void performAction() {

        switch (currentStep) {

            case 0:
                // اختيار الليمونة
                currentStep = 1;

                binding.ivLemon.setImageResource(
                        R.drawable.lemon_selected);

                binding.tvDescription.setText(
                        "رائع! اضغط على الليمونة لعصرها.");

                break;

            case 1:
                // عصر الليمونة
                squeezeCount++;

                if (squeezeCount >= requiredSqueezes) {

                    currentStep = 2;

                    binding.ivLemon.setImageResource(
                            R.drawable.lemon_squeezed);

                    binding.tvDescription.setText(
                            "أحسنت! انتهينا من عصر الليمونة. اضغط للمتابعة.");

                } else {

                    binding.tvDescription.setText(
                            "استمر في العصر! بقي " +
                                    (requiredSqueezes - squeezeCount) +
                                    " ضغطات.");

                }

                break;

            case 2:
                // ظهور كوب العصير الممتلئ
                currentStep = 3;

                binding.ivLemon.setImageResource(
                        R.drawable.lemon_drink);

                binding.tvDescription.setText(
                        "أصبح العصير جاهزاً! اضغط لشربه.");

                break;

            case 3:
                // شرب العصير وظهور الكوب الفارغ
                currentStep = 4;

                binding.ivLemon.setImageResource(
                        R.drawable.lemon_empty);

                binding.tvDescription.setText(

                        "هل أعجبك طعمه ! اضغط للبدء بعمل كأس أخر.");

                break;

            case 4:
                // العودة إلى شجرة الليمون
                currentStep = 0;

                squeezeCount = 0;

                requiredSqueezes = random.nextInt(3) + 2;

                binding.ivLemon.setImageResource(
                        R.drawable.lemon_tree);

                binding.tvDescription.setText(
                        "أهلاً بك! هيا نحضّر عصير الليمون.");

                break;
        }
    }
}