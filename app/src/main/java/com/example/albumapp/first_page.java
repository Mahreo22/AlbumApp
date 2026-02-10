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

public class first_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    private Handler handler = new Handler();

    // 🔹 PAGE 1 LYRICS
    private String[] lyrics = {
            // Verse 1
            "Old Macdonald had a farm, E-I-E-I-O",
            "And on his farm he had some pigs, E-I-E-I-O",
            "With a oink here and a oink there",
            "Here a oink there a oink",
            "Everywhere a oink-oink",
            "Old Macdonald had a farm, E-I-E-I-O.",

            // Verse 2
            "Old Macdonald had a farm, E-I-E-I-O",
            "And on his farm he had some sheep, E-I-E-I-O",
            "With a \"baa, baa\" here and a \"baa, baa\" there",
            "Here a \"baa\" there a \"baa\"",
            "Everywhere a \"baa, baa\"",
            "Old Macdonald had a farm, E-I-E-I-O.",

            // Verse 3
            "Old Macdonald had a farm, E-I-E-I-O",
            "And on his farm he had some cows, E-I-E-I-O",
            "With a \"moo-moo\" here and a \"moo-moo\" there",
            "Here a \"moo\" there a \"moo\"",
            "Everywhere a \"moo-moo\"",
            "Old Macdonald had a farm, E-I-E-I-O.",

            // Verse 4
            "Old MacDonald had a farm, E-I-E-I-O",
            "And on his farm he had a horse, E-I-E-I-O",
            "With a neigh-neigh here and a neigh-neigh there",
            "Here a neigh, there a neigh, everywhere neigh-neigh",
            "Old MacDonald had a farm, E-I-E-I-O",

            // Verse 5
            "Old MacDonald had a farm, E-I-E-I-O",
            "And on his farm he had a duck, E-I-E-I-O",
            "With a moo-moo here and a quack-quack there",
            "Here a quack, there a quack, everywhere quack-quack",
            "Old MacDonald had a farm, E-I-E-I-O",

            // Verse 6
            "Old MacDonald had a farm, E-I-E-I-O!",
            "And on that farm he had a chicken, E-I-E-I-O!",
            "With a cluck-cluck here, and a cluck-cluck there,",
            "Here a cluck, there a cluck, everywhere a cluck-cluck,",
            "Old MacDonald had a farm, E-I-E-I-O!"
    };

    // 🔹 Lyrics timing (start at 0:05)
    private int[] lyricTimes = {
            // Intro
            8000,     // 00:00.08
            13210,  // 00:13.21
            18010,  // 00:18.01
            20650,  // 00:20.65
            21940,  // 00:21.94
            23140,  // 00:23.14

            // Verse 1
            30260,  // 00:30.26
            34800,  // 00:34.80
            39590,  // 00:39.59
            42320,  // 00:42.32
            43570,  // 00:43.57
            44740,  // 00:44.74

            // Verse 2
            51970,  // 00:51.97
            56810,  // 00:56.81
            61180,  // 01:01.18
            68710,  // 01:08.71
            72750,  // 01:12.75
            73490,  // 01:13.49

            // Verse 3
            77010,  // 01:17.01
            78000,  // 01:18.00
            82790,  // 01:22.79
            85480,  // 01:25.48
            87880,  // 01:27.88

            // Verse 4
            95040,  // 01:35.04
            99580,  // 01:39.58
            104360, // 01:44.36
            107070, // 01:47.07
            109500, // 01:49.50

            // Verse 5
            116690, // 01:56.69
            121220, // 02:01.22
            125930, // 02:05.93
            128670, // 02:08.67
            131109  // 02:11.09
    };



    private int currentLyricIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_page);

        // -------- Navigation --------
        findViewById(R.id.nextbtn1).setOnClickListener(v -> {
            startActivity(new Intent(this, second_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back1).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause1);
        seekBar = findViewById(R.id.seekBar1);
        currentTime = findViewById(R.id.time1);
        totalTime = findViewById(R.id.timer1);
        lyricsText = findViewById(R.id.lyrics1);


        lyricsText.setText("");

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem1);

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
