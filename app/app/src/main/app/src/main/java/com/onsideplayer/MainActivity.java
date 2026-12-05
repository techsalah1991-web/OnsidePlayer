package com.onsideplayer;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.VideoView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private VideoView videoView;
    private EditText urlInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 40, 20, 20);

        android.widget.TextView title = new android.widget.TextView(this);
        title.setText("ONSIDE PLAYER");
        title.setTextSize(26);
        title.setGravity(17);
        layout.addView(title);

        urlInput = new EditText(this);
        urlInput.setHint("ضع رابط البث M3U8");
        layout.addView(urlInput);

        Button playButton = new Button(this);
        playButton.setText("تشغيل");
        layout.addView(playButton);

        videoView = new VideoView(this);
        layout.addView(videoView,
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 600));

        playButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();

            if (url.isEmpty()) {
                Toast.makeText(this,
                    "أدخل رابط البث أولا",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            videoView.setVideoPath(url);
            videoView.start();
        });

        setContentView(layout);
    }
                }
