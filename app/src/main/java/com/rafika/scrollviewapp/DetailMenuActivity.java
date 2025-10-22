package com.rafika.scrollviewapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_menu);

        // Ambil data dari Intent
        String menuName = getIntent().getStringExtra("MENU_NAME");
        int menuImage = getIntent().getIntExtra("MENU_IMAGE", R.drawable.nasigoreng);
        String menuDescription = getIntent().getStringExtra("MENU_DESCRIPTION");
        String menuPrice = getIntent().getStringExtra("MENU_PRICE");

        // Set ke UI
        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailDescription = findViewById(R.id.tvDetailDescription);
        TextView tvDetailPrice = findViewById(R.id.tvDetailPrice);
        Button btnBack = findViewById(R.id.btnBack);

        imgDetail.setImageResource(menuImage);
        tvDetailName.setText(menuName);
        tvDetailDescription.setText(menuDescription);
        tvDetailPrice.setText(menuPrice);

        // Tombol kembali
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Tutup activity ini, kembali ke MainActivity
            }
        });
    }
}