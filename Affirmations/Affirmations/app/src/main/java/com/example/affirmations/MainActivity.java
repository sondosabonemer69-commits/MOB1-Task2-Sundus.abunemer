package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmations.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private List<String> affirmationList;

    private AffirmationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // إنشاء قائمة العبارات الإيجابية
        createAffirmations();

        // تحديد طريقة عرض القائمة بشكل عمودي
        binding.rvAffirmations.setLayoutManager(
                new LinearLayoutManager(this));

        // إنشاء Adapter وربطه بالبيانات
        adapter = new AffirmationAdapter(affirmationList);

        // ربط Adapter مع RecyclerView
        binding.rvAffirmations.setAdapter(adapter);
    }

    // إضافة العبارات إلى القائمة
    private void createAffirmations() {

        affirmationList = new ArrayList<>();

        affirmationList.add("أنا قادرة على تحقيق أهدافي.");
        affirmationList.add("كل يوم فرصة جديدة للنجاح.");
        affirmationList.add("أؤمن بنفسي وبقدراتي.");
        affirmationList.add("أنا أستحق السعادة والنجاح.");
        affirmationList.add("خطواتي الصغيرة تصنع فرقاً كبيراً.");
        affirmationList.add("أتعلم من أخطائي وأصبح أقوى.");
        affirmationList.add("أواجه التحديات بثقة وشجاعة.");
        affirmationList.add("أنا فخورة بكل إنجاز أحققه.");
        affirmationList.add("المستقبل يحمل لي فرصاً جميلة.");
        affirmationList.add("أستطيع الوصول إلى ما أطمح إليه.");
        affirmationList.add("أختار التفاؤل والأمل كل يوم.");
        affirmationList.add("أنا أملك القوة للبدء من جديد.");
    }
}