package controller;

import model.ContractStatus;
import model.impl.Client;
import model.impl.Contract;
import repository.ContractsRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Контроллер для управления операциями с контрактами в системе.
 * Предоставляет бизнес-логику и UI-интерфейс для работы с контрактами.
 * Является частью архитектуры MVC (Model-View-Controller).
 *
 * Основные обязанности:
 * - Создание новых контрактов с валидацией данных
 * - Управление жизненным циклом контрактов
 * - Координация между UI и репозиторием данных
 * - Обработка бизнес-правил, связанных с контрактами
 *
 */


public class ContractsController {
    private ContractsRepository contractsRepository;

    /**
     * Основной конструктор с внедрением зависимости.
     * Позволяет передавать конкретную реализацию репозитория,
     * что упрощает тестирование и повышает гибкость кода.
     *
     * @param contractsRepository репозиторий для работы с данными контрактов
     */
    public ContractsController(ContractsRepository contractsRepository) {
        this.contractsRepository = contractsRepository;
    }

    /**
     * Конструктор по умолчанию.
     * Создает новый экземпляр репозитория для использования контроллером.
     * Упрощает создание контроллера в простых случаях.
     */
    public ContractsController() {
        this.contractsRepository = new ContractsRepository();
    }

    /**
     * Создает новый контракт с указанными параметрами.
     * Инкапсулирует логику создания объекта Contract и его сохранения.
     * Обеспечивает целостность данных при создании контракта.
     *
     * @param contractNumber уникальный номер контракта
     * @param client клиент, к которому привязан контракт
     * @param serviceType тип услуги/статус контракта
     * @param amount денежная сумма контракта
     * @param startDate дата начала действия контракта
     * @param endDate дата окончания действия контракта
     */
    public void createContract(String contractNumber,
                               Client client,
                               ContractStatus serviceType,
                               BigDecimal amount,
                               LocalDate startDate,
                               LocalDate endDate) {

        Contract contract = new Contract(contractNumber, client, serviceType, amount, startDate, endDate);
        contractsRepository.addContract(contract);
        System.out.println("Контракт успешно добавлен: " + contract.getContractNumber());
    }

    /**
     * Удаляет контракт с подтверждением пользователя.
     * Выполняет проверку существования контракта перед удалением.
     * Запрашивает подтверждение у пользователя для предотвращения случайного удаления.
     *
     * @param contractNumber номер контракта для удаления
     */
    public void deleteContractWithConfirmation(String contractNumber) {
        if (!contractsRepository.contractExists(contractNumber)) {
            System.out.println("Контракт с номером '\" + contractNumber + \"' не найден");
            return;
        }

        System.out.println("Вы пытаетесь удалить контракт: " + contractNumber);
        System.out.print("Подтвердите удаление (y/n): ");

        Scanner scanner = new Scanner(System.in);
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("y")) {
            contractsRepository.deleteContractByNumber(contractNumber);
        } else {
            System.out.println("Удаление отменено");
        }
    }

    /**
     * Возвращает информацию обо всех контрактах в системе.
     * Делегирует запрос репозиторию и форматирует результат для отображения.
     *
     * @return форматированная строка с информацией о всех контрактах
     */
    public String getAllContractsInfo() {
        return this.contractsRepository.getAllContractsInfo();
    }

    /**
     * Возвращает подробную информацию о контракте по его номеру.
     * Использует репозиторий для проверки существования контракта и получения его данных.
     * Если контракт не найден, возвращает пустую строку.
     *
     * @param contractNumber номер контракта для поиска информации
     * @return форматированная строка с информацией о контракте или пустая строка если контракт не найден
     */
    public String getAllClientInfoByContractNumber(String contractNumber) {
        StringBuilder result = new StringBuilder();
        if (contractsRepository.contractExists(contractNumber)) {
            Contract contract = contractsRepository.getContractByNumber(contractNumber);
            result.append(showContractInfo(contract));
        } else {
            result.append("Контракт с номером '").append(contractNumber).append("' не найден");
        }
        return result.toString();
    }

    /**
     * Форматирует информацию о контракте в читаемый вид для отображения пользователю.
     * Создает структурированный вывод с разделителями и всеми основными данными контракта.
     * Включает номер контракта, данные клиента, статус, сумму и даты действия.
     *
     * @param contract объект контракта для форматирования
     * @return форматированная строка с информацией о контракте
     */
    public String showContractInfo(Contract contract) {
        StringBuilder result = new StringBuilder();
        result.append("---------------").append("\n");
        result.append("Номер контракта: " + contract.getContractNumber()).append("\n");
        result.append("Приявязан к клиенту : " + contract.getClientFullName()).append("\n");
        result.append("Статус : " + contract.getContractStatus()).append("\n");
        result.append("Сумма : " + contract.getAmount()).append("\n");
        result.append("Дата начала действия : " + contract.getStartDate()).append("\n");
        result.append("Дата окончания действия : " + contract.getEndDate()).append("\n");
        result.append("---------------").append("\n");
        return result.toString();
    }

    /**
     * Находит контракт по номеру
     * @param contractNumber - номер контракта для поиска
     * @return объект Contract или null если не найден
     */
    public Contract getContractByNumber(String contractNumber) {
        return null; // временная заглушка
    }
}

