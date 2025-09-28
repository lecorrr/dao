package Jdbc1;

import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ApartmentDAO dao = new ApartmentDAO();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("---------------------");
                System.out.println("1: add flat");
                System.out.println("2: view apartments");
                System.out.println("3: filter by price range");
                System.out.println("4: filter by min area");
                System.out.println("q: quit");
                System.out.println("---------------------");
                System.out.print("Choose option: ");
                String q = sc.nextLine().trim();

                switch (q) {
                    case "1":
                        System.out.print("Enter district: ");
                        String district = sc.nextLine();

                        System.out.print("Enter address: ");
                        String address = sc.nextLine();

                        System.out.print("Enter area: ");
                        double area = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter rooms: ");
                        int rooms = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        Apartment app = new Apartment(district, address, area, rooms, price);
                        dao.insert(app);
                        System.out.println("Inserted: " + app);
                        break;

                    case "2":
                        dao.findAll().forEach(System.out::println);
                        break;

                    case "3":
                        System.out.print("Enter min price: ");
                        double minPrice = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter max price: ");
                        double maxPrice = Double.parseDouble(sc.nextLine());

                        dao.getByPriceRange(minPrice, maxPrice).forEach(System.out::println);
                        break;

                    case "4":
                        System.out.print("Enter min area: ");
                        double minArea = Double.parseDouble(sc.nextLine());

                        dao.getByArea(minArea).forEach(System.out::println);
                        break;

                    case "q":
                        System.out.println("Goodbye!");
                        return;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

