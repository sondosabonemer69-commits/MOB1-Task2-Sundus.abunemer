package com.example.courseslist;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.courseslist.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private List<Course> courseList;
    private CourseAdapter courseAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        courseList = new ArrayList<>();

        addCourses();

        binding.rvCourses.setLayoutManager(
                new GridLayoutManager(this, 2)
        );

        courseAdapter = new CourseAdapter(this, courseList);

        binding.rvCourses.setAdapter(courseAdapter);
    }

    private void addCourses() {

        courseList.add(new Course(
                "برمجة تطبيقات أندرويد",
                "18 درسًا",
                R.drawable.course_android_programming,
                "تعرّفي على أساسيات برمجة تطبيقات أندرويد باستخدام Java، وتعلمي إنشاء واجهات التطبيقات والتعامل مع مكوناتها."
        ));

        courseList.add(new Course(
                "تصميم UX/UI",
                "15 درسًا",
                R.drawable.course_ux_ui_design,
                "تعلمي تصميم تجارب المستخدم وواجهات التطبيقات، من دراسة احتياجات المستخدم إلى بناء نماذج التصميم."
        ));

        courseList.add(new Course(
                "القيادة والإدارة",
                "12 درسًا",
                R.drawable.course_leadership,
                "اكتسبي مهارات القيادة وإدارة الفرق واتخاذ القرارات وتنظيم العمل لتحقيق الأهداف."
        ));

        courseList.add(new Course(
                "التسويق الرقمي",
                "16 درسًا",
                R.drawable.course_digital_marketing,
                "تعرفي على التسويق عبر المنصات الرقمية وصناعة المحتوى وإدارة الحملات التسويقية."
        ));

        courseList.add(new Course(
                "الأمن السيبراني",
                "20 درسًا",
                R.drawable.course_cybersecurity,
                "اكتشفي أساسيات حماية الأنظمة والشبكات والبيانات والتعرف على التهديدات الأمنية."
        ));

        courseList.add(new Course(
                "الذكاء الاصطناعي",
                "14 درسًا",
                R.drawable.course_artificial_intelligence,
                "تعرفي على مفاهيم الذكاء الاصطناعي وتعلم الآلة واستخداماتها في الحياة العملية."
        ));

        courseList.add(new Course(
                "إدارة المشاريع",
                "10 دروس",
                R.drawable.course_project_management,
                "تعلمي كيفية تخطيط المشاريع وتنظيم الموارد ومتابعة مراحل التنفيذ وتقييم النتائج."
        ));

        courseList.add(new Course(
                "تطوير الويب",
                "22 درسًا",
                R.drawable.course_web_development,
                "تعلمي أساسيات تطوير مواقع الويب باستخدام HTML وCSS وJavaScript."
        ));

        courseList.add(new Course(
                "التصميم الغرافيكي",
                "17 درسًا",
                R.drawable.course_graphic_design,
                "تعرفي على مبادئ التصميم البصري وتنسيق الألوان والخطوط وإنشاء التصاميم الإبداعية."
        ));

        courseList.add(new Course(
                "العمل الحر",
                "11 درسًا",
                R.drawable.course_freelancing,
                "تعلمي أساسيات العمل المستقل وبناء معرض أعمالك والتعامل مع العملاء."
        ));

        courseList.add(new Course(
                "إدارة الوقت",
                "9 دروس",
                R.drawable.course_time_management,
                "اكتسبي مهارات تنظيم الوقت وتحديد الأولويات وزيادة الإنتاجية."
        ));

        courseList.add(new Course(
                "تطوير الذات",
                "13 درسًا",
                R.drawable.course_self_development,
                "اكتشفي طرق تطوير مهاراتك الشخصية وتعزيز الثقة بالنفس وتحقيق الأهداف."
        ));
    }
}