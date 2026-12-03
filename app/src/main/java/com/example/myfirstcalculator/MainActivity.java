package com.example.myfirstcalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // تعریف اشیاء در بخش جاوا
    Button Btn_1, Btn_2, Btn_3, Btn_4;
    EditText Txt_1, Txt_2;
    TextView Tv_1;

    // تعریف متغیرهای عددی
    int num1, num2, result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // معرفی ویوها به اشیاء
        Btn_1 = findViewById(R.id.Btn1);
        Btn_2 = findViewById(R.id.Btn2);
        Btn_3 = findViewById(R.id.Btn3);
        Btn_4 = findViewById(R.id.Btn4);

        Txt_1 = findViewById(R.id.Txt1);
        Txt_2 = findViewById(R.id.Txt2);

        Tv_1 = findViewById(R.id.Tv1);

        // رویداد کلیک دکمه بعلاوه
        Btn_1.setOnClickListener(v -> {
            // تبدیل متن تکست باکس به حالت عددی
            num1 = Integer.parseInt(String.valueOf(Txt_1.getText()));
            num2 = Integer.parseInt(String.valueOf(Txt_2.getText()));
            result = num1 + num2;

            // تبدیل عدد به متن و تنظیم نتیجه محاسبه در تکست ویو
            Tv_1.setText(String.valueOf(result));
        });

        // رویداد کلیک دکمه منها
        Btn_2.setOnClickListener(v -> {
            num1 = Integer.parseInt(String.valueOf(Txt_1.getText()));
            num2 = Integer.parseInt(String.valueOf(Txt_2.getText()));
            result = num1 - num2;

            Tv_1.setText(String.valueOf(result));
        });

        // رویداد کلیک دکمه ضربدر
        Btn_3.setOnClickListener(v -> {
            num1 = Integer.parseInt(String.valueOf(Txt_1.getText()));
            num2 = Integer.parseInt(String.valueOf(Txt_2.getText()));
            result = num1 * num2;

            Tv_1.setText(String.valueOf(result));
        });

        // رویداد کلیک دکمه تقسیم
        Btn_4.setOnClickListener(v -> {
            num1 = Integer.parseInt(String.valueOf(Txt_1.getText()));
            num2 = Integer.parseInt(String.valueOf(Txt_2.getText()));
            result = num1 / num2;

            Tv_1.setText(String.valueOf(result));
        });
    }
}
