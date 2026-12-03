package com.example.rgbcolorpicker;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView Tv_1;

    SeekBar Seek_R, Seek_G, Seek_B;

    int color_R = 0,
        color_G = 0,
        color_B = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Tv_1 = findViewById(R.id.Tv1);

        Seek_R = findViewById(R.id.Seek_R);
        Seek_R.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress,
                                                  boolean fromUser) {

                        color_R = progress;
                        Tv_1.setBackgroundColor(Color.rgb(color_R, color_G, color_B));

                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }

                });

        Seek_G = findViewById(R.id.Seek_G);
        Seek_G.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress,
                                                  boolean fromUser) {

                        color_G = progress;
                        Tv_1.setBackgroundColor(Color.rgb(color_R, color_G, color_B));

                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }

                });

        Seek_B = findViewById(R.id.Seek_B);
        Seek_B.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int progress,
                                                  boolean fromUser) {

                        color_B = progress;
                        Tv_1.setBackgroundColor(Color.rgb(color_R, color_G, color_B));

                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }

                });

    }
}
