package com.example.simplewebbrowser;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText Txt_1;
    Button Btn_1;
    WebView Web_1;
    String Get_URL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Txt_1 = findViewById(R.id.Txt1);
        Web_1 = findViewById(R.id.Web1);

        Txt_1.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if ((event.getAction() == KeyEvent.ACTION_DOWN)
                        && (keyCode == KeyEvent.KEYCODE_ENTER)) {

                    OpenURLinWebView();
                    return true;
                }
                return false;
            }
        });

        Btn_1 = findViewById(R.id.Btn1);

        Btn_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OpenURLinWebView();
            }
        });
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void OpenURLinWebView() {
        Get_URL = Txt_1.getText().toString().trim();
        Web_1.setWebViewClient(new WebViewClient());

        WebSettings webSettings = Web_1.getSettings();
        webSettings.setJavaScriptEnabled(true);

        if (Get_URL.contains("https://")
                || Get_URL.contains("http://")) {

            Web_1.loadUrl(Get_URL);

        } else if (Get_URL.substring(0, 4) == "www."
                || Get_URL.substring(Get_URL.length() - 4, Get_URL.length()) == ".com"
                || Get_URL.substring(Get_URL.length() - 4, Get_URL.length()) == ".net"
                || Get_URL.substring(Get_URL.length() - 4, Get_URL.length()) == ".org"
                || Get_URL.substring(Get_URL.length() - 3, Get_URL.length()) == ".co"
                || Get_URL.substring(Get_URL.length() - 6, Get_URL.length()) == ".co.ir"
                || Get_URL.substring(Get_URL.length() - 3, Get_URL.length()) == ".ir") {

            Web_1.loadUrl("https://" + Get_URL);

        } else {

            Web_1.loadUrl("https://www.google.com/search?q=" + Get_URL);

        }
    }
}
