package com.rafika.scrollviewapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class CartActivity extends AppCompatActivity {

    LinearLayout cartContainer;
    TextView tvTotalPrice;
    Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartContainer = findViewById(R.id.cartContainer);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);

        // Muat isi keranjang
        loadCart();
        updateTotal();

        // Ketika Checkout → pindah ke CheckoutActivity
        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
            startActivity(intent);
        });
    }

    private void loadCart() {
        cartContainer.removeAllViews();

        for (int i = 0; i < CartManager.getCart().size(); i++) {
            int position = i;
            Menu menu = CartManager.getCart().get(i);

            View itemView = getLayoutInflater().inflate(R.layout.item_cart, null);

            TextView tvName = itemView.findViewById(R.id.tvItemName);
            TextView tvQty = itemView.findViewById(R.id.tvItemQty);
            TextView tvPrice = itemView.findViewById(R.id.tvItemPrice);
            View btnPlusView = itemView.findViewById(R.id.btnPlus);
            View btnMinusView = itemView.findViewById(R.id.btnMinus);
            Button btnDelete = itemView.findViewById(R.id.btnDelete);

            tvName.setText(menu.getName());
            tvQty.setText(String.valueOf(menu.getQty()));
            tvPrice.setText(menu.getPrice());

            // Tombol tambah qty
            btnPlusView.setOnClickListener(v -> {
                CartManager.increaseQty(position);
                loadCart();
                updateTotal();
            });

            // Tombol kurangi qty
            btnMinusView.setOnClickListener(v -> {
                CartManager.decreaseQty(position);
                loadCart();
                updateTotal();
            });

            // Tombol hapus item
            btnDelete.setOnClickListener(v -> {
                CartManager.removeItem(position);
                loadCart();
                updateTotal();
            });

            cartContainer.addView(itemView);
        }
    }

    private void updateTotal() {
        int total = CartManager.getTotalPrice();
        tvTotalPrice.setText("Total: Rp " + total);
    }
}
