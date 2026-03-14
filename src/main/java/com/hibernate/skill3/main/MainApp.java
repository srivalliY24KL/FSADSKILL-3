package com.hibernate.skill3.main;

import com.hibernate.skill3.entity.Product;
import com.hibernate.skill3.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        // ─────────────────────────────────────────────
        // TASK 2: Insert 5–8 Product Records
        // ─────────────────────────────────────────────
        insertProducts();

        // ─────────────────────────────────────────────
        // TASK 3: Sort by Price
        // ─────────────────────────────────────────────
        sortByPriceAscending();
        sortByPriceDescending();

        // ─────────────────────────────────────────────
        // TASK 4: Sort by Quantity (Highest First)
        // ─────────────────────────────────────────────
        sortByQuantityDesc();

        // ─────────────────────────────────────────────
        // TASK 5: Pagination
        // ─────────────────────────────────────────────
        paginationFirst3();
        paginationNext3();

        // ─────────────────────────────────────────────
        // TASK 6: Aggregate Functions
        // ─────────────────────────────────────────────
        countAllProducts();
        countProductsWithQuantityGreaterThanZero();
        countProductsGroupedByDescription();
        findMinMaxPrice();

        // ─────────────────────────────────────────────
        // TASK 7: GROUP BY Description
        // ─────────────────────────────────────────────
        groupByDescription();

        // ─────────────────────────────────────────────
        // TASK 8: WHERE — Filter by Price Range
        // ─────────────────────────────────────────────
        filterByPriceRange(200, 1000);

        // ─────────────────────────────────────────────
        // TASK 9: LIKE Queries
        // ─────────────────────────────────────────────
        likeStartingWith("A");
        likeEndingWith("e");
        likeContaining("Pro");
        likeExactLength(5);

        HibernateUtil.shutdown();
    }

    // ══════════════════════════════════════════════════════
    // TASK 2 — Insert Products
    // ══════════════════════════════════════════════════════
    private static void insertProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Check if records already exist to avoid duplicates on re-run
        long count = (long) session.createQuery("SELECT COUNT(p) FROM Product p").uniqueResult();
        if (count == 0) {
            session.save(new Product("Apple iPhone 15",   "Electronics",  79999.00, 50));
            session.save(new Product("Samsung TV 55",     "Electronics",  54999.00, 20));
            session.save(new Product("Adidas Shoes",      "Footwear",     3999.00,  100));
            session.save(new Product("Nike Cap",          "Apparel",      799.00,   200));
            session.save(new Product("ProBook Laptop",    "Electronics",  65000.00, 15));
            session.save(new Product("Kindle Reader",     "Electronics",  9999.00,  0));
            session.save(new Product("Asus Monitor",      "Electronics",  18500.00, 30));
            session.save(new Product("Arrow Shirt",       "Apparel",      1299.00,  75));

            System.out.println("\n✅ TASK 2: 8 Product records inserted successfully.\n");
        } else {
            System.out.println("\nℹ️  Products already exist in DB. Skipping insert.\n");
        }

        tx.commit();
        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 3a — Sort by Price Ascending
    // ══════════════════════════════════════════════════════
    private static void sortByPriceAscending() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 3a: Products Sorted by Price (Ascending)");

        String hql = "FROM Product p ORDER BY p.price ASC";
        List<Product> products = session.createQuery(hql, Product.class).list();
        products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 3b — Sort by Price Descending
    // ══════════════════════════════════════════════════════
    private static void sortByPriceDescending() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 3b: Products Sorted by Price (Descending)");

        String hql = "FROM Product p ORDER BY p.price DESC";
        List<Product> products = session.createQuery(hql, Product.class).list();
        products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 4 — Sort by Quantity (Highest First)
    // ══════════════════════════════════════════════════════
    private static void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 4: Products Sorted by Quantity (Highest First)");

        String hql = "FROM Product p ORDER BY p.quantity DESC";
        List<Product> products = session.createQuery(hql, Product.class).list();
        products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 5a — Pagination: First 3 Products
    // ══════════════════════════════════════════════════════
    private static void paginationFirst3() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 5a: Pagination — First 3 Products");

        String hql = "FROM Product p ORDER BY p.id ASC";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setFirstResult(0);   // Start from record 0
        query.setMaxResults(3);    // Fetch 3 records

        query.list().forEach(System.out::println);
        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 5b — Pagination: Next 3 Products
    // ══════════════════════════════════════════════════════
    private static void paginationNext3() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 5b: Pagination — Next 3 Products");

        String hql = "FROM Product p ORDER BY p.id ASC";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setFirstResult(3);   // Skip first 3 records
        query.setMaxResults(3);    // Fetch next 3 records

        query.list().forEach(System.out::println);
        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 6a — Count Total Products
    // ══════════════════════════════════════════════════════
    private static void countAllProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 6a: Count Total Number of Products");

        String hql = "SELECT COUNT(p) FROM Product p";
        Long count = (Long) session.createQuery(hql).uniqueResult();
        System.out.println("Total Products: " + count);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 6b — Count Products Where quantity > 0
    // ══════════════════════════════════════════════════════
    private static void countProductsWithQuantityGreaterThanZero() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 6b: Count Products Where Quantity > 0");

        String hql = "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0";
        Long count = (Long) session.createQuery(hql).uniqueResult();
        System.out.println("Products with Quantity > 0: " + count);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 6c — Count Products Grouped by Description
    // ══════════════════════════════════════════════════════
    private static void countProductsGroupedByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 6c: Count Products Grouped by Description");

        String hql = "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";
        List<Object[]> results = session.createQuery(hql).list();
        for (Object[] row : results) {
            System.out.println("Category: " + row[0] + " | Count: " + row[1]);
        }

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 6d — Min and Max Price
    // ══════════════════════════════════════════════════════
    private static void findMinMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 6d: Minimum and Maximum Price");

        String hql = "SELECT MIN(p.price), MAX(p.price) FROM Product p";
        Object[] result = (Object[]) session.createQuery(hql).uniqueResult();
        System.out.println("Minimum Price : ₹" + result[0]);
        System.out.println("Maximum Price : ₹" + result[1]);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 7 — GROUP BY Description
    // ══════════════════════════════════════════════════════
    private static void groupByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 7: Products Grouped by Description (Category)");

        String hql = "SELECT p.description, COUNT(p), MIN(p.price), MAX(p.price) " +
                     "FROM Product p GROUP BY p.description ORDER BY p.description";
        List<Object[]> results = session.createQuery(hql).list();
        System.out.printf("%-15s | %-5s | %-12s | %-12s%n", "Category", "Count", "Min Price", "Max Price");
        System.out.println("─".repeat(55));
        for (Object[] row : results) {
            System.out.printf("%-15s | %-5s | %-12s | %-12s%n",
                    row[0], row[1], "₹" + row[2], "₹" + row[3]);
        }

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 8 — WHERE: Filter by Price Range
    // ══════════════════════════════════════════════════════
    private static void filterByPriceRange(double minPrice, double maxPrice) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 8: Products with Price Between ₹" + minPrice + " and ₹" + maxPrice);

        String hql = "FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice ORDER BY p.price";
        List<Product> products = session.createQuery(hql, Product.class)
                .setParameter("minPrice", minPrice)
                .setParameter("maxPrice", maxPrice)
                .list();
        products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 9a — LIKE: Names Starting With Certain Letters
    // ══════════════════════════════════════════════════════
    private static void likeStartingWith(String prefix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 9a: Products Whose Name Starts With '" + prefix + "'");

        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        List<Product> products = session.createQuery(hql, Product.class)
                .setParameter("pattern", prefix + "%")
                .list();
        if (products.isEmpty()) System.out.println("No products found.");
        else products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 9b — LIKE: Names Ending With Certain Letters
    // ══════════════════════════════════════════════════════
    private static void likeEndingWith(String suffix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 9b: Products Whose Name Ends With '" + suffix + "'");

        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        List<Product> products = session.createQuery(hql, Product.class)
                .setParameter("pattern", "%" + suffix)
                .list();
        if (products.isEmpty()) System.out.println("No products found.");
        else products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 9c — LIKE: Names Containing a Substring
    // ══════════════════════════════════════════════════════
    private static void likeContaining(String substring) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 9c: Products Whose Name Contains '" + substring + "'");

        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        List<Product> products = session.createQuery(hql, Product.class)
                .setParameter("pattern", "%" + substring + "%")
                .list();
        if (products.isEmpty()) System.out.println("No products found.");
        else products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // TASK 9d — LIKE: Names With Exact Character Length
    // ══════════════════════════════════════════════════════
    private static void likeExactLength(int length) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        printHeader("TASK 9d: Products Whose Name Has Exactly " + length + " Characters");

        // Each underscore '_' matches exactly 1 character
        String pattern = "_".repeat(length);
        String hql = "FROM Product p WHERE p.name LIKE :pattern";
        List<Product> products = session.createQuery(hql, Product.class)
                .setParameter("pattern", pattern)
                .list();
        if (products.isEmpty()) System.out.println("No products found with exactly " + length + " characters.");
        else products.forEach(System.out::println);

        session.close();
    }

    // ══════════════════════════════════════════════════════
    // Helper — Print Section Header
    // ══════════════════════════════════════════════════════
    private static void printHeader(String title) {
        System.out.println("\n" + "═".repeat(65));
        System.out.println("  " + title);
        System.out.println("═".repeat(65));
    }
}
