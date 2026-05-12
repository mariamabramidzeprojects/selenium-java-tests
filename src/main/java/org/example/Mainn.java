package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Mainn {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // პროდუქტების სია და ფასები
        List<String> products = new ArrayList<>(Arrays.asList("banani", "vashvli", "kartofili"));
        int[] prices = {100, 50, 30};

        // მომხმარებლის ასაკი
        System.out.print("Sheiyvanet tkveni asaki: ");
        int age = sc.nextInt();
        sc.nextLine(); // Scanner-ის ახალი ხაზის გასუფთავება

        // პროდუქტის შეყვანა
        System.out.print("Sheiyvanet produqtis saxeli: ");
        String chosenProduct = sc.nextLine();

        // პროდუქტის ინდექსის მოძებნა
        int index = products.indexOf(chosenProduct);

        if (index == -1) {
            System.out.println("არასწორი პროდუქტი!");
            return;
        }

        // ფასის გამოთვლა
        int finalPrice = prices[index];
        if (age > 65) {
            finalPrice = finalPrice - (finalPrice * 20 / 100);
        }

        System.out.println("პროდუქტის ფასი: " + finalPrice);
    }
}