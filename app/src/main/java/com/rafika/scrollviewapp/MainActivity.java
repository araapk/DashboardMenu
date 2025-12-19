package com.rafika.scrollviewapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private LinearLayout menuContainer;
    private Button btnAll, btnFood, btnDrink, btnCart;
    private ArrayList<Menu> menuList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Refer by ID
        menuContainer = findViewById(R.id.menuContainer);
        btnAll = findViewById(R.id.btnAll);
        btnFood = findViewById(R.id.btnFood);
        btnDrink = findViewById(R.id.btnDrink);
        btnCart = findViewById(R.id.btnCart);

        // Inisialisasi data
        initMenuData();

        // Tampilkan semua menu
        showAllMenu();

        // Tombol kategori
        btnAll.setOnClickListener(v -> showAllMenu());
        btnFood.setOnClickListener(v -> showFoodMenu());
        btnDrink.setOnClickListener(v -> showDrinkMenu());

        // Tombol cart
        btnCart.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, CartActivity.class);
            startActivity(i);
        });
    }

    private void initMenuData() {
        menuList = new ArrayList<>();

        menuList.add(new Menu(R.drawable.nasigoreng, "Nasi Goreng",
                "Nasi goreng rempah.", "Rp 20.000", "food"));

        menuList.add(new Menu(R.drawable.nasigoreng, "Nasi Goreng Spesial",
                "Nasi goreng topping lengkap.", "Rp 28.000", "food"));

        menuList.add(new Menu(R.drawable.mieayam, "Mie Ayam",
                "Mie ayam gurih.", "Rp 18.000", "food"));

        menuList.add(new Menu(R.drawable.mieayam, "Mie Ayam Spesial",
                "Porsi jumbo.", "Rp 25.000", "food"));

        menuList.add(new Menu(R.drawable.esteh, "Es Teh Manis",
                "Teh manis segar.", "Rp 5.000", "drink"));

        menuList.add(new Menu(R.drawable.jusalpukat, "Jus Alpukat",
                "Creamy dan manis alami.", "Rp 15.000", "drink"));
    }

    private void showAllMenu() {
        menuContainer.removeAllViews();
        for (Menu menu : menuList) {
            addMenuItem(menu);
        }
    }

    private void showFoodMenu() {
        menuContainer.removeAllViews();
        for (Menu menu : menuList) {
            if (menu.getCategory().equals("food")) {
                addMenuItem(menu);
            }
        }
    }

    private void showDrinkMenu() {
        menuContainer.removeAllViews();
        for (Menu menu : menuList) {
            if (menu.getCategory().equals("drink")) {
                addMenuItem(menu);
            }
        }
    }

    // Tombol special
    public void showSpecialMenu(View v) {
        menuContainer.removeAllViews();
        for (Menu menu : menuList) {
            if (menu.getName().contains("Spesial")) {
                addMenuItem(menu);
            }
        }
    }

    private void addMenuItem(final Menu menu) {
        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.VERTICAL);
        itemLayout.setPadding(0, 0, 0, 24);

        ImageView imageView = new ImageView(this);
        imageView.setImageResource(menu.getImage());
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 400));

        TextView textView = new TextView(this);
        textView.setText(menu.getName());
        textView.setTextSize(16f);
        textView.setPadding(8, 8, 8, 8);

        itemLayout.addView(imageView);
        itemLayout.addView(textView);

        itemLayout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DetailMenuActivity.class);
            intent.putExtra("MENU_NAME", menu.getName());
            intent.putExtra("MENU_IMAGE", menu.getImage());
            intent.putExtra("MENU_DESCRIPTION", menu.getDescription());
            intent.putExtra("MENU_PRICE", menu.getPrice());
            startActivity(intent);
        });

        menuContainer.addView(itemLayout);
    }
}
