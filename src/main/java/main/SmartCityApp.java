package main;

import model.Citizen;
import dao.CitizenDAO;

import java.util.Scanner;
public class SmartCityApp {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CitizenDAO citizenDAO = new CitizenDAO();

        while (true) {
            System.out.println("=== Smart City Management ===");
            System.out.println("1. Add Citizen");
            System.out.println("2. View All Citizens");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    Citizen c = new Citizen();
                    c.setName(name);
                    c.setAddress(address);
                    c.setPhone(phone);

                    citizenDAO.addCitizen(c);
                    System.out.println("Citizen Added!");
                    break;

                case 2:
                    System.out.println("All Citizens:");
                    for (Citizen citizen : citizenDAO.getAllCitizens()) {
                        System.out.println(citizen.getId() + ": " + citizen.getName() + ", " + citizen.getAddress() + ", " + citizen.getPhone());
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
