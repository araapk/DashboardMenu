package com.rafika.scrollviewapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class CheckoutActivity extends AppCompatActivity {

    LinearLayout checkoutContainer;
    TextView tvCheckoutTotal;
    Button btnConfirmOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        checkoutContainer = findViewById(R.id.checkoutContainer);
        tvCheckoutTotal = findViewById(R.id.tvCheckoutTotal);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);

        loadCheckoutItems();
        updateTotal();

        btnConfirmOrder.setOnClickListener(v -> {
            Toast.makeText(this, "Pesanan berhasil dikonfirmasi!", Toast.LENGTH_LONG).show();
            CartManager.clearCart();
            finish(); // kembali ke menu sebelumnya
        });
    }

    private void loadCheckoutItems() {
        checkoutContainer.removeAllViews();

        for (Menu menu : CartManager.getCart()) {
            TextView tv = new TextView(this);
            tv.setText(menu.getQty() + "x " + menu.getName() + " - " + menu.getPrice());
            tv.setTextSize(16f);
            tv.setPadding(0, 10, 0, 10);
            checkoutContainer.addView(tv);
        }
    }

    private void updateTotal() {
        int total = CartManager.getTotalPrice();
        tvCheckoutTotal.setText("Total: Rp " + total);
    }
}
