package ru.vsu.cs.oop.g132.tachik_v_o;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GalleryOptimizer optimizer = new GalleryOptimizer();

        System.out.println("=== Photo Gallery Optimizer ===");

        System.out.print("Enter the path to the folder with photos: ");
        String source = scanner.nextLine().trim();

        System.out.print("Enter the path to the folder where to put it: ");
        String target = scanner.nextLine().trim();

        System.out.print("Delete duplicate photos? (true/false): ");
        boolean deleteDup = scanner.nextBoolean();

        try {
            optimizer.optimize(source, target, deleteDup);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}