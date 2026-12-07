package ru.vsu.cs.oop.g132.tachik_v_o;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GalleryOptimizer optimizer = new GalleryOptimizer();

        System.out.println("=== Оптимизатор галереи фотографий ===");

        System.out.print("Введите путь к папке с фото: ");
        String source = scanner.nextLine().trim();

        System.out.print("Введите путь к папке, куда раскладывать: ");
        String target = scanner.nextLine().trim();

        System.out.print("Удалять одинаковые фото? (true/false): ");
        boolean deleteDup = scanner.nextBoolean();

        try {
            optimizer.optimize(source, target, deleteDup);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}