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

public class second_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    private Handler handler = new Handler();

    // 🔹 PAGE 2 LYRICS
    private String[] lyrics = {
            // Verse 1
            "Humpty Dumpty sat on a wall,",
            "Humpty Dumpty had a great fall.",
            "All the king's horses and all the king's men,",
            "Couldn't put Humpty together again.",
            " ",

            // Chorus 1
            "Humpty Dumpty sat on a wall,",
            "Humpty Dumpty had a great fall.",
            "All the king's horses and all the king's men,",
            "Couldn't put Humpty together again.",
            " ",

            // Verse 2
            "Humpty Dumpty sat on a wall,",
            "Humpty Dumpty had a great fall.",
            "All the king's horses and all the king's men,",
            "Couldn't put Humpty together again.",
            " ",

            // Chorus 2
            "Humpty Dumpty sat on a wall,",
            "Humpty Dumpty had a great fall.",
            " ",
    };


    // 🔹 Lyrics timing (start at 0:05)
    private int[] lyricTimes = {
            // Verse 1
                 // 00:00.00
            18000,   // 00:20.04
            21050,   // 00:26.05
            25200,
            28000,
            33000,// 00:29.40

            // Chorus 1
            48290,   // 00:48.29
            49140,   // 00:49.14
            55190,   // 00:55.19
            58550,
            62000,// 00:58.55

            // Verse 2
            90300,   // 01:30.30
            91160,   // 01:31.16
            97190,   // 01:37.19
            100570,  // 01:40.57
            108000,

            // Chorus 2
            116890,  // 01:56.89
            119440   // 01:59.44
    };


    private int currentLyricIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second_page);

        // -------- Navigation --------
        findViewById(R.id.prevbtn2).setOnClickListener(v -> {
            startActivity(new Intent(this, first_page.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        findViewById(R.id.nextbtn2).setOnClickListener(v -> {
            startActivity(new Intent(this, third_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back2).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause2);
        seekBar = findViewById(R.id.seekBar2);
        currentTime = findViewById(R.id.time2);
        totalTime = findViewById(R.id.timer2);
        lyricsText = findViewById(R.id.lyrics2);


        lyricsText.setText("");

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem2);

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
