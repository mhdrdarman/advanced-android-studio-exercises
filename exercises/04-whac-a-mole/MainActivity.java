package com.example.whacamole;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    RelativeLayout Relative_mole_mesh;
    Button BTN_mole_mesh_start;
    ImageView IMG_mole_mesh;
    TextView TV_mole_mesh_score;

    int[] img_pos = {R.id.ImgMole,
            R.id.ImgHole1, R.id.ImgHole2, R.id.ImgHole3,
            R.id.ImgHole4, R.id.ImgHole5, R.id.ImgHole6,
            R.id.ImgHole7, R.id.ImgHole8, R.id.ImgHole9
    };

    Random random = new Random();
    int pos_rnd_mole_mesh;
    Timer Timer_Play_Game_Mole_Mesh;
    int score_mole_mesh = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        DisplayMetrics displayMetrics = new DisplayMetrics();

        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int width = displayMetrics.widthPixels;

        for (int i = 0; i < 10; i++) {
            findViewById(img_pos[i]).getLayoutParams().width = (width-10) / 3;
            findViewById(img_pos[i]).getLayoutParams().height = (width-10) / 3;
        }

        Tv_Score = findViewById(R.id.TvScore);

        Relative_1 = findViewById(R.id.Relative1);
        Relative_1.setOnClickListener(v -> {

            Score_Mole_Mesh(false);

        });

        Img_Mole = findViewById(R.id.ImgMole);
        Img_Mole.setOnClickListener(v -> {

            Score_Mole_Mesh(true);

        });

        Btn_Start = findViewById(R.id.BtnStart);
        Btn_Start.setOnClickListener(v -> {

            score = 0;
            Tv_Score.setText("0");

            Timer_Play = new Timer();
            Timer_Play.schedule(new TimerTask() {
                @Override
                public void run() {

                    random_Hole = random.nextInt(9) + 1;

                    Img_Mole.setX(findViewById(img_pos[random_Hole]).getX());
                    Img_Mole.setY(findViewById(img_pos[random_Hole]).getY());

                }
            }, 0, 1000);

            Btn_Start.setEnabled(false);
            Img_Mole.setEnabled(true);

        });
    }

    private void Score_Mole_Mesh(boolean scoreType) {

        if (scoreType) {
            if (score < 10) score++;
        } else {
            if (score > 0) score--;
        }

        Tv_Score.setText(String.valueOf(score));

        if (score == 10) {

            Timer_Play.cancel();
            Btn_Start.setEnabled(true);
            Img_Mole.setEnabled(false);

        }
    }
}
