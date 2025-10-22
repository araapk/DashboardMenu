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
    private Button btnAll, btnFood, btnDrink;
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

        // Inisialisasi data menu
        initMenuData();

        // Default tampil semua menu
        showAllMenu();

        // setOnClickListener → trigger function
        btnAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAllMenu();
            }
        });

        btnFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFoodMenu();
            }
        });

        btnDrink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDrinkMenu();
            }
        });
    }

    private void initMenuData() {
        menuList = new ArrayList<>();

        // Data Makanan
        menuList.add(new Menu(
                R.drawable.nasigoreng,
                "Nasi Goreng",
                "Nasi goreng dengan bumbu rempah pilihan, dilengkapi telur mata sapi, acar, dan kerupuk. Cita rasa gurih dan sedikit pedas yang menggugah selera.",
                "Rp 20.000",
                "food"
        ));

        menuList.add(new Menu(
                R.drawable.nasigoreng,
                "Nasi Goreng Spesial",
                "Nasi goreng istimewa dengan topping ayam suwir, sosis, bakso, telur mata sapi, dan kerupuk. Porsi lebih besar dan rasa lebih kaya.",
                "Rp 28.000",
                "food"
        ));

        menuList.add(new Menu(
                R.drawable.mieayam,
                "Mie Ayam",
                "Mie kuning kenyal dengan topping ayam cincang berbumbu khas, sayuran segar, dan kuah kaldu ayam yang gurih. Disajikan dengan pangsit goreng.",
                "Rp 18.000",
                "food"
        ));

        menuList.add(new Menu(
                R.drawable.mieayam,
                "Mie Ayam Spesial",
                "Mie ayam dengan porsi jumbo, topping ayam lebih banyak, bakso, pangsit rebus dan goreng, serta kuah kaldu yang lebih kental dan gurih.",
                "Rp 25.000",
                "food"
        ));

        // Data Minuman
        menuList.add(new Menu(
                R.drawable.esteh,
                "Es Teh Manis",
                "Teh manis segar dengan es batu yang sempurna untuk menghilangkan dahaga. Rasa manis pas dan tidak berlebihan, cocok untuk menemani santap.",
                "Rp 5.000",
                "drink"
        ));

        menuList.add(new Menu(
                R.drawable.jusalpukat,
                "Jus Alpukat",
                "Jus alpukat segar tanpa bahan pengawet, dibuat dari alpukat pilihan yang matang sempurna. Tekstur creamy dan rasa manis alami yang menyegarkan.",
                "Rp 15.000",
                "drink"
        ));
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

    // Dipanggil dari atribut onClick di XML (btnSpecial)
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
        textView.setTextColor(getResources().getColor(android.R.color.black));
        textView.setPadding(8, 8, 8, 8);

        itemLayout.addView(imageView);
        itemLayout.addView(textView);

        // Tambahan OnClickListener untuk Intent ke DetailMenuActivity
        itemLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DetailMenuActivity.class);
                intent.putExtra("MENU_NAME", menu.getName());
                intent.putExtra("MENU_IMAGE", menu.getImage());
                intent.putExtra("MENU_DESCRIPTION", menu.getDescription());
                intent.putExtra("MENU_PRICE", menu.getPrice());
                startActivity(intent);
            }
        });

        menuContainer.addView(itemLayout);
    }
}