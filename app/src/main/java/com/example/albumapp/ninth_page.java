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

public class ninth_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private Handler handler = new Handler();
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    // -------- Lyrics --------
    private String[] lyrics = {
            "Baa, baa, black sheep,",
            "Have you any wool?",
            "Yes sir, yes sir,",
            "Three bags full",
            "One for the master",
            "One for the dame",
            "And one for the little boy",
            "Who lives down the lane"
    };

    // -------- Timestamps in milliseconds --------
    private int[] lyricTimes = {
            4000, 6000, 8000, 10000, 12000, 14000, 16000,19000
    };

    private int displayedLyricIndex = -1; // Currently displayed lyric

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ninth_page);

        // -------- Navigation --------
        findViewById(R.id.prevbtn9).setOnClickListener(v -> {
            startActivity(new Intent(this, eight_page.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        findViewById(R.id.nextbtn9).setOnClickListener(v -> {
            startActivity(new Intent(this, tenth_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back9).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause9);
        seekBar = findViewById(R.id.seekBar9);
        currentTime = findViewById(R.id.time9);
        totalTime = findViewById(R.id.timer9);
        lyricsText = findViewById(R.id.lyrics9);

        // Start empty
        lyricsText.setText("");
        lyricsText.setAlpha(1f);

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem9);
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

        // -------- SeekBar Drag --------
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

        // -------- Completion Listener --------
        mediaPlayer.setOnCompletionListener(mp -> resetSong());
    }

    // -------- SeekBar & Timer Update --------
    private void updateSeekBar() {
        if (mediaPlayer == null) return;

        int current = mediaPlayer.getCurrentPosition();
        seekBar.setProgress(current);
        currentTime.setText(formatTime(current));
        moveFigure(current);

        if (mediaPlayer.isPlaying()) {
            handler.postDelayed(this::updateSeekBar, 150); // update frequently for smooth sync
        }
    }

    // -------- Get current lyric index dynamically --------
    private int getCurrentLyricIndex(int currentPosition) {
        for (int i = lyricTimes.length - 1; i >= 0; i--) {
            if (currentPosition >= lyricTimes[i]) {
                return i;
            }
        }
        return -1; // no lyric yet
    }

    // -------- Update lyrics with fade animation --------
    private void updateLyrics() {
        if (mediaPlayer == null) return;

        int current = mediaPlayer.getCurrentPosition();
        int index = getCurrentLyricIndex(current);

        if (index != -1 && index != displayedLyricIndex) {
            displayedLyricIndex = index;
            final int finalIndex = index;
            lyricsText.animate().alpha(0f).setDuration(200).withEndAction(() -> {
                lyricsText.setText(lyrics[finalIndex]);
                lyricsText.animate().alpha(1f).setDuration(200).start();
            }).start();
        }

        if (mediaPlayer.isPlaying()) {
            handler.postDelayed(this::updateLyrics, 150);
        }
    }

    // -------- Update lyrics immediately during SeekBar drag --------
    private void updateLyricsImmediate() {
        if (mediaPlayer == null) return;

        int current = mediaPlayer.getCurrentPosition();
        int index = getCurrentLyricIndex(current);

        if (index != -1 && index != displayedLyricIndex) {
            displayedLyricIndex = index;
            final int finalIndex = index;
            lyricsText.setAlpha(0f);
            lyricsText.setText(lyrics[finalIndex]);
            lyricsText.animate().alpha(1f).setDuration(200).start();
        }
    }

    // -------- Reset Song --------
    private void resetSong() {
        handler.removeCallbacksAndMessages(null);
        mediaPlayer.seekTo(0);
        seekBar.setProgress(0);
        currentTime.setText("0:00");
        playPauseBtn.setImageResource(android.R.drawable.ic_media_play);
        resetMovingFigure();
        displayedLyricIndex = -1;
        lyricsText.setText("");
        lyricsText.setAlpha(1f);
    }

    // -------- Helpers --------
    private String formatTime(int millis) {
        int minutes = (millis / 1000) / 60;
        int seconds = (millis / 1000) % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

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
