package com.example.albumapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class third_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    private Handler handler = new Handler();

    // 🔹 PAGE 3 LYRICS
    private String[] lyrics = {
            // Intro
            "Baby shark, doo-doo-doo-doo-doo-doo",
            "Baby shark, doo-doo-doo-doo-doo-doo",
            "Baby shark, doo-doo-doo-doo-doo-doo",
            "Baby shark",

            // Verse 1
            "Mommy shark, doo-doo-doo-doo-doo-doo",
            "Mommy shark, doo-doo-doo-doo-doo-doo",
            "Mommy shark, doo-doo-doo-doo-doo-doo",
            "Mommy shark",

            // Verse 2
            "Daddy shark, doo-doo-doo-doo-doo-doo",
            "Daddy shark, doo-doo-doo-doo-doo-doo",
            "Daddy shark, doo-doo-doo-doo-doo-doo",
            "Daddy shark",

            // Verse 3
            "Grandma shark, doo-doo-doo-doo-doo-doo",
            "Grandma shark, doo-doo-doo-doo-doo-doo",
            "Grandma shark, doo-doo-doo-doo-doo-doo",
            "Grandma shark",

            // Verse 4
            "Grandpa shark, doo-doo-doo-doo-doo-doo",
            "Grandpa shark, doo-doo-doo-doo-doo-doo",
            "Grandpa shark, doo-doo-doo-doo-doo-doo",
            "Grandpa shark",

            // Chorus 1
            "Let's go hunt, doo-doo-doo-doo-doo-doo",
            "Let's go hunt, doo-doo-doo-doo-doo-doo",
            "Let's go hunt, doo-doo-doo-doo-doo-doo",
            "Let's go hunt",

            // Chorus 2
            "Run away, doo-doo-doo-doo-doo-doo",
            "Run away, doo-doo-doo-doo-doo-doo",
            "Run away, doo-doo-doo-doo-doo-doo",
            "Run away",

            // Chorus 3
            "Safe at last, doo-doo-doo-doo-doo-doo",
            "Safe at last, doo-doo-doo-doo-doo-doo",
            "Safe at last, doo-doo-doo-doo-doo-doo",
            "Safe at last",

            // Outro
            "It's the end, doo-doo-doo-doo-doo-doo",
            "It's the end, doo-doo-doo-doo-doo-doo",
            "It's the end, doo-doo-doo-doo-doo-doo",
            "It's the end"
    };


    // 🔹 Lyrics timing (start at 0:05)
    private int[] lyricTimes = {
            // Intro
            9800,   // 00:09.80
            12460,  // 00:12.46
            14540,  // 00:14.54
            16620,  // 00:16.62

            // Verse 1
            18180,  // 00:18.18
            20820,  // 00:20.82
            22880,  // 00:22.88
            24940,  // 00:24.94

            // Verse 2
            26560,  // 00:26.56
            29160,  // 00:29.16
            31260,  // 00:31.26
            33340,  // 00:33.34

            // Verse 3
            34840,  // 00:34.84
            37500,  // 00:37.50
            39560,  // 00:39.56
            41620,  // 00:41.62

            // Verse 4
            43260,  // 00:43.26
            45840,  // 00:45.84
            47880,  // 00:47.88
            49980,  // 00:49.98

            // Chorus 1
            51580,  // 00:51.58
            54160,  // 00:54.16
            56240,  // 00:56.24
            58320,  // 00:58.32

            // Chorus 2
            59940,  // 00:59.94
            62400,  // 01:02.40
            64280,  // 01:04.28
            66200,  // 01:06.20

            // Chorus 3
            69580,  // 01:09.58
            72260,  // 01:12.26
            74360,  // 01:14.36
            76400,  // 01:16.40

            // Outro
            78100,  // 01:18.10
            80620,  // 01:20.62
            82680,  // 01:22.68
            84780   // 01:24.78
    };



    private int currentLyricIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third_page);

        // -------- Navigation --------
        findViewById(R.id.prevbtn3).setOnClickListener(v -> {
            startActivity(new Intent(this, second_page.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        findViewById(R.id.nextbtn3).setOnClickListener(v -> {
            startActivity(new Intent(this, fourth_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back3).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause3);
        seekBar = findViewById(R.id.seekBar3);
        currentTime = findViewById(R.id.time3);
        totalTime = findViewById(R.id.timer3);
        lyricsText = findViewById(R.id.lyrics3);


        lyricsText.setText("");

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem3);

        seekBar.setMax(mediaPlayer.getDuration());
        totalTime.setText(formatTime(mediaPlayer.getDuration()));
        currentTime.setText("0:00");

        // -------- Play / Pause --------
        playPauseBtn.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                playPauseBtn.setImageResource(android.R.drawable.ic_media_play);
                handler.removeCallbacksAndMessages(null);
            } else {
                mediaPlayer.start();
                playPauseBtn.setImageResource(android.R.drawable.ic_media_pause);
                updateSeekBar();
                updateLyrics();
            }
        });

        // -------- SeekBar --------
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                    currentTime.setText(formatTime(progress));
                    moveFigure(progress);
                    updateLyricsImmediate();
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // -------- Song End --------
        mediaPlayer.setOnCompletionListener(mp -> resetSong());
    }

    // -------- SeekBar Sync --------
    private void updateSeekBar() {
        if (mediaPlayer == null) return;

        int pos = mediaPlayer.getCurrentPosition();
        seekBar.setProgress(pos);
        currentTime.setText(formatTime(pos));
        moveFigure(pos);

        if (mediaPlayer.isPlaying()) {
            handler.postDelayed(this::updateSeekBar, 200);
        }
    }

    // -------- Lyrics Sync --------
    private void updateLyrics() {
        if (!mediaPlayer.isPlaying()) return;

        int pos = mediaPlayer.getCurrentPosition();
        int index = getLyricIndex(pos);

        if (index != currentLyricIndex && index != -1) {
            currentLyricIndex = index;
            final int safeIndex = index;

            lyricsText.animate().alpha(0f).setDuration(200).withEndAction(() -> {
                lyricsText.setText(lyrics[safeIndex]);
                lyricsText.animate().alpha(1f).setDuration(200).start();
            }).start();
        }

        handler.postDelayed(this::updateLyrics, 200);
    }

    private void updateLyricsImmediate() {
        int pos = mediaPlayer.getCurrentPosition();
        int index = getLyricIndex(pos);

        if (index != currentLyricIndex && index != -1) {
            currentLyricIndex = index;
            lyricsText.setAlpha(0f);
            lyricsText.setText(lyrics[index]);
            lyricsText.animate().alpha(1f).setDuration(200).start();
        }
    }

    private int getLyricIndex(int pos) {
        for (int i = lyricTimes.length - 1; i >= 0; i--) {
            if (pos >= lyricTimes[i]) return i;
        }
        return -1;
    }

    // -------- Reset --------
    private void resetSong() {
        handler.removeCallbacksAndMessages(null);
        mediaPlayer.seekTo(0);
        seekBar.setProgress(0);
        currentTime.setText("0:00");
        lyricsText.setText("");
        playPauseBtn.setImageResource(android.R.drawable.ic_media_play);
        currentLyricIndex = -1;
        resetMovingFigure();
    }

    // -------- Helpers --------
    private void moveFigure(int position) {
        if (figure == null || seekBar.getWidth() == 0) return;
        float fraction = (float) position / seekBar.getMax();
        float x = seekBar.getX() + fraction * seekBar.getWidth();
        figure.setX(x - figure.getWidth() / 2f);
    }

    private void resetMovingFigure() {
        if (figure != null) {
            figure.setX(seekBar.getX() - figure.getWidth() / 2f);
        }
    }

    private String formatTime(int millis) {
        int minutes = (millis / 1000) / 60;
        int seconds = (millis / 1000) % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
