/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.joysistvi.loadreg;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

    static Scanner scanner = new Scanner(System.in);
    static boolean keepRunning = true;

    public static void main(String[] args) {

        if (!validateUSSD()) {
            return;
        }

        while (keepRunning) {
            clearScreen();

            System.out.println("\n* Load Registration *");
            System.out.println("[1] Go+");
            System.out.println("[2] Go");
            System.out.println("[3] GoEXTRA");
            System.out.println("[4] UNLI 5G");
            System.out.println("[5] GoUNLI");
            System.out.println("[0] Exit Program");
            System.out.print("Choose: ");

            int choice = readIntSafe();

            switch (choice) {
                case 1:
                    clearScreen();
                    goPlusMenu();
                    break;
                case 2:
                    clearScreen();
                    goMenu();
                    break;
                case 3:
                    clearScreen();
                    goExtraMenu();
                    break;
                case 4:
                    clearScreen();
                    unli5GMenu();
                    break;
                case 5:
                    clearScreen();
                    goUnliMenu();
                    break;
                case 0:
                    clearScreen();
                    System.out.println("\nThank you for using Globe Services!");
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    pause();
            }
        }
        scanner.close();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static boolean validateUSSD() {
        while (true) {
            clearScreen();
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code (or type Q to quit): ");
            String ussdCode = scanner.nextLine().trim();

            if (ussdCode.equalsIgnoreCase("Q")) {
                System.out.println("Goodbye!");
                return false;
            }
            if (ussdCode.equals("*143#")) {
                return true;
            }
            System.out.println("Invalid USSD Code! Try again.");
            pause();
        }
    }

    public static int readIntSafe() {
        while (true) {
            try {
                int num = scanner.nextInt();
                scanner.nextLine();
                return num;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Enter a number: ");
                scanner.nextLine();
            }
        }
    }

    public static void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public static void displayMainMenu() {
        System.out.println("\n* Load Registration *");
        System.out.println("[1] Go+");
        System.out.println("[2] Go");
        System.out.println("[3] GoEXTRA");
        System.out.println("[4] UNLI 5G");
        System.out.println("[5] GoUnli");
        System.out.print("Choose: ");
    }

    public static void goPlusMenu() {
        System.out.println("\nGo+ Promos");
        System.out.println("[1] Go+99");
        System.out.println("[2] Go+129");
        System.out.println("[3] Go+149");
        System.out.print("Choose: ");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                confirmSubscription(
                        "Go+99",
                        "Congratulations! You are now subscribed to Go+99 with 8GB data for 7 days."
                );
                break;
            case 2:
                confirmSubscription(
                        "Go+129",
                        "Congratulations! You are now subscribed to Go+129 with 12GB data."
                );
                break;
            case 3:
                confirmSubscription(
                        "Go+149",
                        "Congratulations! You are now subscribed to Go+149 with 20GB data."
                );
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    public static void goMenu() {
        System.out.println("\nGo Promos");
        System.out.println("[1] GoSurf30");
        System.out.println("[2] GoSurf50");
        System.out.println("[3] GoSurf99");
        System.out.print("Choose: ");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                confirmSubscription(
                        "GoSurf30",
                        "Congratulations! You are subscribed to GoSurf30 with 350 MB Data (300 MB for all sites + 50 MB for apps) Valid for 2 Days."
                );
                break;
            case 2:
                confirmSubscription(
                        "GoSurf50",
                        "Congratulations! You are subscribed to GoSurf50 with 5GB data for 3 days."
                );
                break;
            case 3:
                confirmSubscription(
                        "GoSurf99",
                        "Congratulations! You are subscribed to GoSurf99 with 8GB data for 7 days."
                );
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    public static void goExtraMenu() {
        System.out.println("\nGoEXTRA Promos");
        System.out.println("[1] GoEXTRA20");
        System.out.println("[2] GoEXTRA50");
        System.out.print("Choose: ");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                confirmSubscription(
                        "GoEXTRA20",
                        "Congratulations! You are subscribed to GoEXTRA20 for 1 day."
                );
                break;
            case 2:
                confirmSubscription(
                        "GoEXTRA50",
                        "Congratulations! You are subscribed to GoEXTRA50 with 2GB data for 1 day."
                );
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    public static void unli5GMenu() {
        System.out.println("\nUNLI 5G Promos");
        System.out.println("[1] Unli 5G 50");
        System.out.println("[2] Unli 5G 59");
        System.out.println("[3] Unli 5G 80");
        System.out.println("[4] Go5G TURBO 50");
        System.out.print("Choose: ");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                confirmSubscription(
                        "Unli 5G 50",
                        "Congratulations! You are subscribed to Unli 5G 50 Unlimited 5G data + 2 GB data for all sites for 2 days."
                );
                break;
            case 2:
                confirmSubscription(
                        "Unli 5G 59",
                        "Congratulations! You are subscribed to Unli 5G 59 with Unlimited 5G data + 2 GB data for all sites for 2 days."
                );
                break;
            case 3:
                confirmSubscription(
                     "Unli 5G 80",
                      "Congratulations! You are subscribed to Unli 5G 80 with Unlimited 5G data + 2 GB data for all sites + Unlimited calls & texts to all networks for 2 days."
                );
                break;
            case 4:
                confirmSubscription(
                        "Go5G TURBO 50",
                        "Congratulations! You are subscribed to Go5G TURBO 50 with High-speed boosted Unlimited 5G data + 3 GB data for all sites for 1 day."
                );
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    public static void goUnliMenu() {
        System.out.println("\nGoUnli Promos");
        System.out.println("[1] GoUNLI20 (₱20 / 1 Day)");
        System.out.println("[2] GoUNLI30 (₱30 / 2 Days)");
        System.out.println("[3] GoUNLI50 (₱50 / 3 Days)");
        System.out.println("[4] GoUNLI95 (₱95 / 7 Days)");
        System.out.println("[5] GoUNLI180 (₱180 / 15 Days)");
        System.out.println("[6] GoUNLI350 (₱350 / 30 Days)");
        System.out.print("Choose: ");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                confirmSubscription(
                        "GoUNLI20 (₱20 / 1 Day)",
                        "Congratulations! You are subscribed to GoUNLI20 (₱20 / 1 Day) with Unli all-net calls & texts + 50 MB data."
                );
                break;
            case 2:
                confirmSubscription(
                        "GoUNLI30 (₱30 / 2 Days)",
                        "Congratulations! You are subscribed to GoUNLI30 (₱30 / 2 Days) with Unli all-net calls & texts + 100 MB data."
                );
                break;
            case 3:
                confirmSubscription(
                     "GoUNLI50 (₱50 / 3 Days)",
                      "Congratulations! You are subscribed to GoUNLI50 (₱50 / 3 Days) with Unli all-net calls & texts + 500 MB data."
                );
                break;
            case 4:
                confirmSubscription(
                        "GoUNLI95 (₱95 / 7 Days)",
                        "Congratulations! You are subscribed to GoUNLI95 (₱95 / 7 Days) with Unli all-net calls & texts + 1 GB data."
                );
                break;
            case 5:
                confirmSubscription(
                        "GoUNLI180 (₱180 / 15 Days)",
                        "Congratulations! You are subscribed to GoUNLI180 (₱180 / 15 Days): Unli all-net calls & texts + 2 GB data."
                );
                break;
            case 6:
                confirmSubscription(
                        "GoUNLI350 (₱350 / 30 Days)",
                        "Congratulations! You are subscribed to GoUNLI350 (₱350 / 30 Days) with Unli all-net calls & texts + 3 GB data."
                );
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }

    public static void confirmSubscription(String promoName, String successMessage) {
        System.out.println("\nAre you sure you want to subscribe to " + promoName + "?");
        System.out.println("[1] Subscribe");
        System.out.println("[2] Back");
        System.out.println("[3] Exit");

        int choice = readIntSafe();

        switch (choice) {
            case 1:
                System.out.println("\n" + successMessage);
                pause();
                keepRunning = false;
                break;
            case 2:
                System.out.println("Returning...");
                break;
            case 3:
                clearScreen();
                System.out.println("\nThank you!");
                keepRunning = false;
                break;
            default:
                System.out.println("Invalid Choice!");
                pause();
        }
    }
}