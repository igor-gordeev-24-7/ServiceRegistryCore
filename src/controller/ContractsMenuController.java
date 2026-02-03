package controller;

import model.ContractStatus;
import model.impl.Client;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static controller.ClientsMenuController.scanner;

public class ContractsMenuController {
    public ContractsController contractsController;
    private ClientsController clientsController;


    public ContractsMenuController() {
        this.contractsController = new ContractsController();
        this.clientsController = new ClientsController();
    }

    public void showContractMenu() {
        boolean back = false;



        while (!back) {
            System.out.println("\n--- МЕНЮ КОНТРАКТОВ ---");
            System.out.println("1 - Создать контракт");
            System.out.println("2 - Удалить контракт");
            System.out.println("3 - Показать все контракты");
            System.out.println("4 - Найти контракт");
            System.out.println("5 - Редактировать контракт");
            System.out.println("9 - Назад в главное меню");

            String choice = scanner.next();

            switch (choice) {
                case "1":
                    System.out.println("Введите номер контракта");
                    String contractNumber = scanner.next();

                    System.out.println("\n--- Доступные клиенты ---");
                    String allClientsInfo = clientsController.getAllClientsInfo();
                    System.out.println(allClientsInfo);

                    System.out.println("\nВведите код клиента для привязки договора: ");
                    String clientCode = scanner.next().trim();

                    Client client = clientsController.getClientByCode(clientCode);
                    if (client == null) {
                        System.out.println(" Клиент с кодом '" + clientCode + "' не найден!");
                        break;
                    }

                    System.out.println("Выберите один из вариантов статуса: ACTIVE, PENDING, CANCELLED");
                    System.out.println("1 - ACTIVE");
                    System.out.println("2 - PENDING");
                    System.out.println("3 - CANCELLED");

                    String statusChoice = scanner.next();

                    ContractStatus contractStatus = switch (statusChoice) {
                        case "1" -> ContractStatus.ACTIVE;
                        case "2" -> ContractStatus.PENDING;
                        case "3" -> ContractStatus.CANCELLED;
                        default -> {
                            System.out.println("Неверный выбор, установлен ACTIVE по умолчанию");
                            yield ContractStatus.ACTIVE;
                        }
                    };

                    BigDecimal amount = null;
                    while (amount == null) {
                        System.out.println("Введите сумму договора: ");
                        String amountInput = scanner.next();

                        try {
                            amount = new BigDecimal(amountInput);
                            if (amount.compareTo(BigDecimal.ZERO) < 0) {
                                System.out.println(" Сумма должна быть больше 0");
                                amount = null;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println(" Неверный формат суммы! Пример: 1000.50");
                        }

                    }

                    LocalDate startDate = null;
                    LocalDate endDate = null;
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

                    while (endDate == null) {
                        try {
                            if (startDate == null) {
                                System.out.print("Введите дату начала (dd.mm.yyyy): ");
                                String startInput = scanner.next();
                                startDate = LocalDate.parse(startInput, formatter);
                            }

                            System.out.print("Введите дату окончания (dd.mm.yyyy): ");
                            String endInput = scanner.next();
                            endDate = LocalDate.parse(endInput, formatter);

                            if (endDate.isBefore(startDate)) {
                                System.out.println("Ошибка: дата окончания раньше даты начала!");
                                System.out.println("Попробуйте снова");
                                endDate = null;
                            }
                        } catch (Exception e) {
                            System.out.println("Ошибка формата! Пример: 15.05.2024");
                            endDate = null;
                        }
                    }

                    System.out.println("\n=== ПОДТВЕРЖДЕНИЕ ===");
                    System.out.println("Номер контракта: " + contractNumber);
                    System.out.println("Клиент: " + client.getFullName() + " (код: " + clientCode + ")");
                    System.out.println("Статус: " + contractStatus);
                    System.out.println("Сумма: " + amount);
                    System.out.println("Период: " + startDate.format(formatter) + " - " + endDate.format(formatter));

                    System.out.print("\nСоздать договор? (y/n): ");
                    String confirm = scanner.next();

                    if (confirm.equals("y")) {
                        contractsController.createContract(
                                contractNumber,
                                client,
                                contractStatus,
                                amount,
                                startDate,
                                endDate
                        );

                        System.out.println("Договор успешно создан");
                    } else {
                        System.out.println("Создание договора отменено");
                        break;
                    }
                    break;

                case "2":
                    System.out.println("\n--- Доступные контракты ---");
                    System.out.println(contractsController.getAllContractsInfo());

                    System.out.println("\n Введите номер контракта для удаления");
                    String contractNumberForRemove = scanner.next();

                    contractsController.deleteContractWithConfirmation(contractNumberForRemove);
                    break;

                case "3":
                    System.out.println(contractsController.getAllContractsInfo());
                    break;

                case "4":
                    System.out.println("Введите номер контракта для поиска");
                    System.out.println(contractsController.getAllClientInfoByContractNumber(scanner.next()));
                    break;

                case "5":
                    System.out.println("\n=== РЕДАКТИРОВАНИЕ КОНТРАКТА ===");

                    System.out.println("--- Доступные контракты ---");
                    System.out.println(contractsController.getAllContractsInfo());

                    System.out.print("\nВведите номер контракта для редактирования: ");
                    String editContractNumber = scanner.next().trim();

                    System.out.println("\nРедактируемый контракт: " + editContractNumber);

                    boolean editing = true;
                    while (editing) {
                        System.out.println("\n--- ЧТО РЕДАКТИРОВАТЬ? ---");
                        System.out.println("1 - Статус контракта");
                        System.out.println("2 - Сумму контракта");
                        System.out.println("3 - Дату окончания");
                        System.out.println("9 - Завершить редактирование");
                        System.out.println("0 - Отмена");

                        System.out.print("Ваш выбор: ");
                        String editChoice = scanner.next();

                        switch (editChoice) {
                            case "1":
                                System.out.println("Выберите новый статус:");
                                System.out.println("1 - ACTIVE");
                                System.out.println("2 - PENDING");
                                System.out.println("3 - CANCELLED");
                                System.out.print("Ваш выбор: ");

                                String newStatusChoice = scanner.next();
                                ContractStatus newStatus;

                                switch (newStatusChoice) {
                                    case "1" -> newStatus = ContractStatus.ACTIVE;
                                    case "2" -> newStatus = ContractStatus.PENDING;
                                    case "3" -> newStatus = ContractStatus.CANCELLED;
                                    default -> {
                                        System.out.println("Неверный выбор, статус не изменен");
                                        continue;
                                    }
                                }

                                System.out.println("Статус обновлен на: " + newStatus);
                                break;

                            case "2":
                                System.out.print("Введите новую сумму контракта: ");
                                String newAmountInput = scanner.next();

                                try {
                                    BigDecimal newAmount = new BigDecimal(newAmountInput);
                                    if (newAmount.compareTo(BigDecimal.ZERO) <= 0) {
                                        System.out.println("Сумма должна быть больше 0");
                                    } else {
                                        System.out.println("Сумма обновлена: " + newAmount);
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Неверный формат суммы!");
                                }
                                break;

                            case "3":
                                System.out.print("Введите новую дату окончания (dd.mm.yyyy): ");
                                String newEndDateInput = scanner.next();

                                try {
                                    LocalDate newEndDate = LocalDate.parse(newEndDateInput,
                                            DateTimeFormatter.ofPattern("dd.MM.yyyy"));

                                    System.out.println("Дата окончания обновлена: " + newEndDate);
                                } catch (Exception e) {
                                    System.out.println("Ошибка формата даты!");
                                }
                                break;

                            case "9":
                                System.out.print("Сохранить изменения? (y/n): ");
                                String saveConfirm = scanner.next();
                                if (saveConfirm.equalsIgnoreCase("y")) {
                                    System.out.println("Изменения сохранены!");
                                } else {
                                    System.out.println("Изменения отменены");
                                }
                                editing = false;
                                break;

                            case "0":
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
