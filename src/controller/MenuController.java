package controller;
import java.util.Scanner;

public class MenuController {
    private final Scanner scanner = new Scanner(System.in);
    private final ClientsMenuController clientsMenuController;
    private final ContractsMenuController contractsMenuController;

    public MenuController() {
        this.clientsMenuController = new ClientsMenuController();
        this.contractsMenuController = new ContractsMenuController();
    }

    public void start() {
        boolean exit = false;

        while (!exit) {
            exit = showMainMenu();
        }

        scanner.close();
        System.out.println("Программа завершена");
    }

    private boolean showMainMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1 - Работа с клиентами");
        System.out.println("2 - Работа с контрактами");
        System.out.println("3 - Отчеты");
        System.out.println("0 - Выйти из программы");

        String choice = scanner.next();

        switch (choice) {
            case "1":
                clientsMenuController.showClientMenu();
                return false;
            case "2":
                contractsMenuController.showContractMenu();
                return false;
        };
        return true;
    }
}
