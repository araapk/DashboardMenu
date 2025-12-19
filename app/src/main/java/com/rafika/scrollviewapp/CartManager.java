package com.rafika.scrollviewapp;

import java.util.ArrayList;

public class CartManager {

    private static ArrayList<Menu> cartList = new ArrayList<>();

    // tambah item dgn qty
    public static void addToCart(Menu menu) {
        for (Menu m : cartList) {
            if (m.getName().equals(menu.getName())) {
                m.setQty(m.getQty() + menu.getQty());
                return;
            }
        }
        // pastikan qty sudah ditetapkan pada object menu sebelum menambah
        if (menu.getQty() <= 0) menu.setQty(1);
        cartList.add(menu);
    }

    public static ArrayList<Menu> getCart() {
        return cartList;
    }

    public static void increaseQty(int position) {
        cartList.get(position).setQty(cartList.get(position).getQty() + 1);
    }

    public static void decreaseQty(int position) {
        Menu m = cartList.get(position);
        if (m.getQty() > 1) {
            m.setQty(m.getQty() - 1);
        } else {
            cartList.remove(position);
        }
    }

    public static void removeItem(int position) {
        cartList.remove(position);
    }

    public static int getTotalPrice() {
        int total = 0;
        for (Menu menu : cartList) {
            String price = menu.getPrice()
                    .replace("Rp", "")
                    .replace(".", "")
                    .replace(" ", "")
                    .trim();
            if (price.isEmpty()) continue;
            try {
                total += Integer.parseInt(price) * menu.getQty();
            } catch (NumberFormatException e) {
                // jika format price tidak valid, lewati
            }
        }
        return total;
    }

    public static void clearCart() {
        cartList.clear();
    }
}
