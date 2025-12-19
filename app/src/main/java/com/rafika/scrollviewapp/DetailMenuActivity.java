package com.rafika.scrollviewapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailMenuActivity extends AppCompatActivity {

    int qty = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_menu);

        // Ambil data
        String menuName = getIntent().getStringExtra("MENU_NAME");
        int menuImage = getIntent().getIntExtra("MENU_IMAGE", R.drawable.nasigoreng);
        String menuDescription = getIntent().getStringExtra("MENU_DESCRIPTION");
        String menuPrice = getIntent().getStringExtra("MENU_PRICE");

        // View
        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView tvDetailName = findViewById(R.id.tvDetailName);
        TextView tvDetailDescription = findViewById(R.id.tvDetailDescription);
        TextView tvDetailPrice = findViewById(R.id.tvDetailPrice);
        TextView tvQty = findViewById(R.id.tvQtyDetail);

        ImageView btnMinus = findViewById(R.id.btnMinusDetail);
        ImageView btnPlus = findViewById(R.id.btnPlusDetail);
        Button btnAddToCart = findViewById(R.id.btnAddToCart);
        Button btnBack = findViewById(R.id.btnBack);

        // Set Data
        imgDetail.setImageResource(menuImage);
        tvDetailName.setText(menuName);
        tvDetailDescription.setText(menuDescription);
        tvDetailPrice.setText(menuPrice);

        // Tombol tambah qty
        btnPlus.setOnClickListener(v -> {
            qty++;
            tvQty.setText(String.valueOf(qty));
        });

        // Tombol kurangi qty
        btnMinus.setOnClickListener(v -> {
            if (qty > 1) qty--;
            tvQty.setText(String.valueOf(qty));
        });

        // Tombol kembali
        btnBack.setOnClickListener(v -> finish());

        // Tambahkan ke keranjang
        btnAddToCart.setOnClickListener(v -> {
            Menu menu = new Menu(menuImage, menuName, menuDescription, menuPrice, "");
            menu.setQty(qty); // set jumlah

            CartManager.addToCart(menu);

            Toast.makeText(DetailMenuActivity.this,
                    qty + " item ditambahkan ke keranjang!",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
