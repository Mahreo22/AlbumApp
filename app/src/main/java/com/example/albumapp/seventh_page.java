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

public class seventh_page extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private ImageButton playPauseBtn;
    private TextView currentTime, totalTime, lyricsText;
    private ImageView figure;

    private Handler handler = new Handler();

    // 🔹 PAGE 7 LYRICS
    // 🔹 PAGE 11 LYRICS (Wheels on the Bus - poem7.mp3)
    private String[] lyrics = {
            // Verse 1
            "The wheels on the bus go 'round and 'round",
            "'Round and 'round, 'round and 'round",
            "The wheels on the bus go 'round and 'round",
            "All through the town",

            // Verse 2
            "The doors on the bus go open and shut",
            "Open and shut, open and shut",
            "The doors on the bus go open and shut",
            "All through the town",

            // Verse 3
            "The wipers on the bus go swish, swish, swish",
            "Swish, swish, swish, swish, swish, swish",
            "The wipers on the bus go swish, swish, swish",
            "All through the town",

            // Verse 4
            "The signals on the bus go blink, blink, blink",
            "Blink, blink, blink, blink, blink, blink",
            "The signals on the bus go blink, blink, blink",
            "All through the town",

            // Verse 5
            "The horn on the bus goes beep, beep, beep",
            "Beep, beep, beep, beep, beep, beep",
            "The horn on the bus goes beep, beep, beep",
            "All through the town",

            // Verse 6
            "The motor on the bus goes vroom, vroom, vroom",
            "Vroom, vroom, vroom, vroom, vroom, vroom",
            "The motor on the bus goes vroom, vroom, vroom",
            "All through the town",

            // Verse 7
            "The people on the bus go up and down",
            "Up and down, up and down",
            "The people on the bus go up and down",
            "All through the town",

            // Verse 8
            "The babies on the bus go, \"Wah, wah, wah\"",
            "\"Wah, wah, wah, wah, wah, wah\"",
            "The babies on the bus go, \"Wah, wah, wah\"",
            "All through the town",

            // Verse 9
            "The mommies on the bus go, \"Shh, shh, shh\"",
            "\"Shh, shh, shh, shh, shh, shh\"",
            "The mommies on the bus go, \"Shh, shh, shh\"",
            "All through the town",

            // Verse 10
            "The daddies on the bus go, \"I love you\"",
            "\"I love you, I love you\"",
            "The daddies on the bus go, \"I love you\"",
            "All through the town",

            // Chorus
            "The wheels on the bus go 'round and 'round",
            "'Round and 'round, 'round and 'round",
            "The wheels on the bus go 'round and 'round",
            "All through the town"
    };


    // 🔹 Accurate Lyrics Timing (Matches audio entry)
    private int[] lyricTimes = {
            // Verse 1
            28120, 31920, 35370, 39740,

            // Verse 2
            42980, 47360, 50700, 55100,

            // Verse 3
            58420, 62620, 66020, 70420,

            // Verse 4
            73740, 78040, 81420, 85760,

            // Verse 5
            89140, 95300, 96750, 101200,

            // Verse 6
            104540, 108740, 112160, 116480,

            // Verse 7
            119760, 124240, 127500, 131900,

            // Verse 8
            135200, 139440, 142840, 147180,

            // Verse 9
            150560, 154830, 158160, 162560,

            // Verse 10
            165440, 170200, 173580, 177940,

            // Chorus
            185040, 189360, 192740, 197140
    };


    private int currentLyricIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seventh_page);

        // -------- Navigation --------
        findViewById(R.id.prevbtn7).setOnClickListener(v -> {
            startActivity(new Intent(this, sixth_page.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        findViewById(R.id.nextbtn7).setOnClickListener(v -> {
            startActivity(new Intent(this, eight_page.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
        });

        findViewById(R.id.back7).setOnClickListener(v -> {
            startActivity(new Intent(this, content_section.class));
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });

        // -------- Views --------
        playPauseBtn = findViewById(R.id.pause7);
        seekBar = findViewById(R.id.seekBar7);
        currentTime = findViewById(R.id.time7);
        totalTime = findViewById(R.id.timer7);
        lyricsText = findViewById(R.id.lyrics7);


        lyricsText.setText("");

        // -------- MediaPlayer --------
        mediaPlayer = MediaPlayer.create(this, R.raw.poem7);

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
