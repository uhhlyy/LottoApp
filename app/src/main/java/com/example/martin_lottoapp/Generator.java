package com.example.martin_lottoapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;

public class Generator {

    public static ArrayList<Integer> generateWinningNumbers() {
        HashSet<Integer> numbers = new HashSet<>();
        Random rand = new Random();

        while (numbers.size() < 6) {
            numbers.add(rand.nextInt(42) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(numbers);
        Collections.sort(list);
        return list;
    }

    public static String checkPrize(ArrayList<Integer> userNumbers, ArrayList<Integer> winningNumbers) {
        int matches = 0;
        for (int num : userNumbers) {
            if (winningNumbers.contains(num)) matches++;
        }

        switch (matches) {
            case 4:
                return "₱20,000.00";
            case 5:
                return "₱50,000.00";
            case 6:
                return "🎉 JACKPOT! YOU’VE WON ₱1,000,000.00 🎉";
            default:
                return "Better Luck Next Time!";
        }
    }
}
