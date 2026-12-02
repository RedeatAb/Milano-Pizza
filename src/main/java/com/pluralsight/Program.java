package com.pluralsight;
import com.pluralsight.models.*;
public class Program {
    public static void main(String[] args) {
        Topping pizza1 = new Meat("Marinara" , false);
        Topping pizza2 = new Meat("Mozzarella" ,true);

        System.out.println(pizza1 + " on 16\": $" + pizza1.getPrice(16));
        System.out.println(pizza2 + " on 12\": $" + pizza2.getPrice(12));

    }
}
