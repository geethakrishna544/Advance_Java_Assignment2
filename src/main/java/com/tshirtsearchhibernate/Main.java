package com.tshirtsearchhibernate;

import com.tshirtsearchhibernate.service.SearchService;
import com.tshirtsearchhibernate.watcher.FileWatcher;
import com.tshirtsearchhibernate.dao.HibernateUtil;
import com.tshirtsearchhibernate.store.DummyStore; // placeholder to ensure package exists

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        Properties prop = new Properties();
        try (InputStream in = Main.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) prop.load(in);
        } catch (Exception e) {
            System.err.println("Could not load config.properties: " + e.getMessage());
        }
        String dir = prop.getProperty("csv.directory", "./data");
        int interval = Integer.parseInt(prop.getProperty("file.check.interval", "30"));

        // Start watcher
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        FileWatcher watcher = new FileWatcher(dir);
        scheduler.scheduleAtFixedRate(watcher, 0, interval, TimeUnit.SECONDS);

        Scanner sc = new Scanner(System.in);
        SearchService service = new SearchService();

        System.out.println("Welcome to Hibernate T-Shirt Search. Type 'exit' to quit at any prompt.");

        while (true) {
            System.out.print("Color (or blank): "); String color = toNull(sc.nextLine()); if (exit(color)) break;
            System.out.print("Size (or blank): "); String size = toNull(sc.nextLine()); if (exit(size)) break;
            System.out.print("Gender (M/F or blank): "); String gender = toNull(sc.nextLine()); if (exit(gender)) break;
            System.out.print("Min Price (or blank): "); Double min = parseDouble(sc.nextLine());
            System.out.print("Max Price (or blank): "); Double max = parseDouble(sc.nextLine());
            System.out.print("Output preference (price/rating/price_rating): "); String pref = toNull(sc.nextLine()); if (exit(pref)) break;
            System.out.print("Use relevance ranking? (y/n): "); String rel = sc.nextLine().trim();

            boolean relevance = "y".equalsIgnoreCase(rel);
            List<com.tshirtsearchhibernate.model.TShirt> results = service.search(color, size, gender, min, max, pref, relevance);

            if (results.isEmpty()) {
                System.out.println("No T-shirts found matching your criteria.");
            } else {
                results.forEach(System.out::println);
            }

            System.out.print("Search again? (y/n): "); String again = sc.nextLine();
            if (!"y".equalsIgnoreCase(again)) break;
        }

        scheduler.shutdownNow();
        HibernateUtil.shutdown();
        System.out.println("Goodbye."); 
    }

    private static String toNull(String s) {
        if (s == null) return null;
        s = s.trim();
        return s.isEmpty() ? null : s;
    }

    private static boolean exit(String s) {
        return s != null && s.equalsIgnoreCase("exit");
    }

    private static Double parseDouble(String s) {
        try {
            s = s.trim();
            if (s.isEmpty()) return null;
            return Double.parseDouble(s);
        } catch (Exception e) { return null; }
    }
}