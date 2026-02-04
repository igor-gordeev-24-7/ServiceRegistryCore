package controller;

import model.ClientStatus;
import model.impl.Client;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;



public class ClientsMenuController {
    static Scanner scanner = new Scanner(System.in);
    private ClientsController clientsController;

    public ClientsMenuController() {
        this.clientsController = new ClientsController();
    }

    public void showClientMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- МЕНЮ КЛИЕНТОВ ---");
            System.out.println("1 - Добавить клиента");
            System.out.println("2 - Удалить клиента");
            System.out.println("3 - Показать всех клиентов");
            System.out.println("4 - Найти клиента");
            System.out.println("5 - Редактировать клиента");
            System.out.println("9 - Назад в главное меню");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    System.out.println("Введите имя");
                    String name = scanner.next();

                    System.out.println("Введите Фамилию");
                    String lastName = scanner.next();

                    System.out.println("Введите clientCode");
                    String clientCode = scanner.next();

                    System.out.println("Введите дату рождения в формате dd.mm.yyyy");
                    String birthDateInput = scanner.next();

                    DateTimeFormatter formatterDate = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate birthDate = LocalDate.parse(birthDateInput, formatterDate);

                    System.out.println("Введите дату регистрации в формате dd.mm.yyyy");
                    String registrationDateInput = scanner.next();

                    DateTimeFormatter formatterRegistration = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    LocalDate registrationDate = LocalDate.parse(registrationDateInput, formatterRegistration);

                    System.out.println("Выберите один из вариантов статуса: ACTIVE, INACTIVE, BLOCKED");
                    System.out.println("1 - ACTIVE");
                    System.out.println("2 - INACTIVE");
                    System.out.println("3 - BLOCKED");

                    String statusChoice = scanner.next();

                    ClientStatus clientStatus = switch (statusChoice) {
                        case "1" -> ClientStatus.ACTIVE;
                        case "2" -> ClientStatus.INACTIVE;
                        case "3" -> ClientStatus.BLOCKED;
                        default -> {
                            System.out.println("Неверный выбор, установлен ACTIVE по умолчанию");
                            yield ClientStatus.ACTIVE;
                        }
                    };

                    clientsController.addClient(name, lastName, clientCode, birthDate, registrationDate, clientStatus);
                    System.out.println("Пользователь добавлен");

                    break;
                case "2":
                    System.out.println("Введите код клиента для удаления");
                    clientsController.deleteClientByClientCode(scanner.next());
                    break;

                case "3":
                    System.out.println(clientsController.getAllClientsInfo());
                    break;

                case "4":
                    System.out.println("Введите имя клиента для поиска");
                    System.out.println(clientsController.getClientsByFirstName(scanner.next()));
                    break;

                case "5":
                    System.out.println("\n=== РЕДАКТИРОВАНИЕ КЛИЕНТА ===");

                    System.out.println("--- Доступные клиенты ---");
                    System.out.println(clientsController.getAllClientsInfo());

                    System.out.print("\nВведите код клиента для редактирования: ");
                    String editClientCode = scanner.next();

                    Client clientToEdit = clientsController.getClientByCode(editClientCode);

                    if (clientToEdit == null) {
                        System.out.println("Клиент с кодом '" + editClientCode + "' не найден");
                        break;
                    }

                    System.out.println("\nРедактируемый клиент:");
                    System.out.println("Имя: " + clientToEdit.getFirstName());
                    System.out.println("Фамилия: " + clientToEdit.getLastName());
                    System.out.println("Статус: " + clientToEdit.getStatus());
                    System.out.println("Дата рождения: " + clientToEdit.getBirthDate());
                    System.out.println("Дата регистрации: " + clientToEdit.getRegistrationDate());

                    boolean editing = true;
                    while (editing) {
                        System.out.println("\n--- ЧТО РЕДАКТИРОВАТЬ? ---");
                        System.out.println("1 - Имя");
                        System.out.println("2 - Фамилию");
                        System.out.println("3 - Статус");
                        System.out.println("4 - Дата рождения");
                        System.out.println("5 - Дата регистрации");
                        System.out.println("9 - Завершить редактирование");
                        System.out.println("0 - Отмена");

                        System.out.print("Ваш выбор: ");
                        String editChoice = scanner.next();

                        switch (editChoice) {
                            case "1":
                                System.out.print("Введите новое имя (текущее: " + clientToEdit.getFirstName() + "): ");
                                String newFirstName = scanner.next();
                                clientToEdit.setFirstName(newFirstName);
                                System.out.println("Имя обновлено");
                                break;

                            case "2":
                                System.out.print("Введите новую фамилию (текущая: " + clientToEdit.getLastName() + "): ");
                                String newLastName = scanner.next();
                                clientToEdit.setLastName(newLastName);
                                System.out.println("Фамилия обновлена");
                                break;

                            case "3":
                                System.out.println("Выберите новый статус:");
                                System.out.println("1 - ACTIVE");
                                System.out.println("2 - INACTIVE");
                                System.out.println("3 - BLOCKED");
                                System.out.print("Ваш выбор: ");

                                String newStatusChoice = scanner.next();
                                ClientStatus newStatus;

                                switch (newStatusChoice) {
                                    case "1" -> newStatus = ClientStatus.ACTIVE;
                                    case "2" -> newStatus = ClientStatus.INACTIVE;
                                    case "3" -> newStatus = ClientStatus.BLOCKED;
                                    default -> {
                                        System.out.println("Неверный выбор, статус не изменен");
                                        continue;
                                    }
                                }

                                clientToEdit.setStatus(newStatus);
                                System.out.println("Статус обновлен на: " + newStatus);
                                break;

                            case "4":
                                System.out.print("Введите новую дату рождения (dd.mm.yyyy): ");
                                String newBirthDateInput = scanner.next();
                                try {
                                    LocalDate newBirthDate = LocalDate.parse(newBirthDateInput,
                                            DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                                    clientToEdit.setBirthDate(newBirthDate);
                                    System.out.println("Дата рождения обновлена");
                                } catch (Exception e) {
                                    System.out.println("Ошибка формата даты!");
                                }
                                break;

                            case "5":
                                System.out.print("Введите новую дату регистрации (dd.mm.yyyy): ");
                                String newRegDateInput = scanner.next();
                                try {
                                    LocalDate newRegDate = LocalDate.parse(newRegDateInput,
                                            DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                                    clientToEdit.setRegistrationDate(newRegDate);
                                    System.out.println("Дата регистрации обновлена");
                                } catch (Exception e) {
                                    System.out.println("Ошибка формата даты!");
                                }
                                break;

                            case "9":
                                System.out.print("Сохранить изменения? (y/n): ");
                                String saveConfirm = scanner.next();
                                if (saveConfirm.equalsIgnoreCase("y")) {
                                    // Вызвать метод сохранения в контроллере
                                    clientsController.updateClient(clientToEdit);
                                    System.out.println("Изменения сохранены!");
                                } else {
                                    System.out.println("Изменения отменены");
                                }
                                editing = false;
                                break;

                            case "0": // Отмена без сохранения
                                System.out.println("Редактирование отменено");
                                editing = false;
                                break;

                            default:
                                System.out.println("Неверный выбор");
                        }
                    }
                    break;

                case "9":
                    back = true;
            }
        }

    }
}
