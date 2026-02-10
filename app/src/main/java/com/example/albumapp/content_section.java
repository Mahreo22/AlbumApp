package com.example.albumapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class content_section extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_content_section);

        TextView poem1 = findViewById(R.id.rhyme1);
        TextView poem2 = findViewById(R.id.rhyme2);
        TextView poem3 = findViewById(R.id.rhyme3);
        TextView poem4 = findViewById(R.id.rhyme4);
        TextView poem5 = findViewById(R.id.rhyme5);
        TextView poem6 = findViewById(R.id.rhyme6);
        TextView poem7 = findViewById(R.id.rhyme7);
        TextView poem8 = findViewById(R.id.rhyme8);
        TextView poem9 = findViewById(R.id.rhyme9);
        TextView poem10 = findViewById(R.id.rhyme10);


        poem1.setOnClickListener(v ->
                startActivity(new Intent(this, first_page.class)));

        poem2.setOnClickListener(v ->
                startActivity(new Intent(this, second_page.class)));

        poem3.setOnClickListener(v ->
                startActivity(new Intent(this, third_page.class)));

        poem4.setOnClickListener(v ->
                startActivity(new Intent(this, fourth_page.class)));

        poem5.setOnClickListener(v ->
                startActivity(new Intent(this, fifth_page.class)));

        poem6.setOnClickListener(v ->
                startActivity(new Intent(this, sixth_page.class)));

        poem7.setOnClickListener(v ->
                startActivity(new Intent(this, seventh_page.class)));

        poem8.setOnClickListener(v ->
                startActivity(new Intent(this, eight_page.class)));

        poem9.setOnClickListener(v ->
                startActivity(new Intent(this, ninth_page.class)));

        poem10.setOnClickListener(v ->
                startActivity(new Intent(this, tenth_page.class)));
    }
}
