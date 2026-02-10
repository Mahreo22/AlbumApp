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

public class eight_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    private Handler handler = new Handler();

    // 🔹 PAGE 8 LYRICS
    // 🔹 PAGE 10 LYRICS (Line-by-line sync)
    private String[] lyrics = {
            "Hickory dickory dock.",
            "The mouse ran up the clock.",
            "The clock struck one.",
            "The mouse ran down.",
            "Hickory dickory dock.",

            "Hickory dickory dock.",
            "The mouse ran up the clock.",
            "The clock struck two.",
            "The mouse said \"Whoa!\"",
            "Hickory dickory dock.",

            "Hickory dickory dock.",
            "The mouse ran up the clock.",
            "The clock struck three.",
            "The mouse said \"Whee!\"",
            "Hickory dickory dock.",

            "Hickory dickory dock.",
            "The mouse ran up the clock.",
            "The clock struck four.",
            "The mouse said \"No more!\"",
            "Hickory dickory dock.",
            " "
    };

    // 🔹 Accurate Lyrics Timing (Matches 20 lines)
    private int[] lyricTimes = {
            5280,  7540,  9920, 11720, 13040,    // Verse 1
            15520, 17660, 20100, 22520, 23860,  // Verse 2
            26280, 28440, 30820, 33840, 35320,  // Verse 3
            37640, 39840, 42220, 45820, 47160,49000   // Verse 4
    };

    private int currentLyricIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eight_page);

        // -------- Navigation --------
        findViewById(R.id.prevbtn8).setOnClickListener(v -> {
            startActivity(new Intent(this, seventh_page.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        findViewById(R.id.nextbtn8).setOnClickListener(v -> {
            startActivity(new Intent(this, ninth_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back8).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause8);
        seekBar = findViewById(R.id.seekBar8);
        currentTime = findViewById(R.id.time8);
        totalTime = findViewById(R.id.timer8);
        lyricsText = findViewById(R.id.lyrics8);

        lyricsText.setText("");

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem8);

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
