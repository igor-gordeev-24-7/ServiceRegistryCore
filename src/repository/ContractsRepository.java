package repository;

import exception.DuplicateEntityException;
import model.impl.Contract;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Репозиторий для управления контрактами в системе.
 * Обеспечивает хранение, поиск, добавление, удаление и обновление контрактов.
 * Использует две синхронизированные структуры данных:
 * - ArrayList<Contract> для сохранения порядка и итераций
 * - HashMap<String, Contract> для быстрого поиска по номеру контракта (O(1))
 *
 * Реализует паттерн Repository для отделения бизнес-логики от механизма хранения данных.
 * Все операции с данными контрактов должны выполняться через этот репозиторий.
 *
 */

public class ContractsRepository {
    private ArrayList<Contract> contracts = new ArrayList<>();
    private Map<String, Contract> contractsAndContractNumberMap =  new HashMap<>();

    /**
     * Возвращает форматированную строку с информацией о всех контрактах в системе
     * Включает номер контракта, данные клиента, статус и стоимость
     * @return строка с информацией о всех контрактах или сообщение "Контрактов нет"
     */
    public String getAllContractsInfo() {
        if (contracts.isEmpty()) {
            return "Контрактов нет";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== ВСЕ КОНТРАКТЫ ===\n");

        for (Contract contract : contracts) {
            sb.append("Номер контракта - ").append(contract.getContractNumber()).append("\n");
            sb.append("Контракт пренадлежит клинету: " + contract.getClientFullName()).append("\n");
            sb.append("Статус - ").append(contract.getContractStatus()).append("\n");
            sb.append("Стоимость - ").append(contract.getAmount()).append("\n");
            sb.append("---\n");
        }

        sb.append("Всего контрактов: ").append(contracts.size());

        return sb.toString();
    }

    /**
     * Добавляет новый контракт в хранилище
     * Проверяет уникальность номера контракта для предотвращения дублирования
     * @param contract объект контракта для добавления
     * @throws DuplicateEntityException если контракт с таким номером уже существует
     */
    public void addContract(Contract contract) {
        String contractNumber = contract.getContractNumber();

        if (contractsAndContractNumberMap.containsKey(contractNumber)) {
            throw new DuplicateEntityException("Контракт с номером " + contractNumber + " уже существует");
        }

        contracts.add(contract);
        contractsAndContractNumberMap.put(contract.getContractNumber(), contract);
    }

    /**
     * Удаляет контракт по его номеру из хранилища
     * Удаляет контракт из обеих структур данных: List и Map
     * @param contractNumber номер контракта для удаления
     */
    public void deleteContractByNumber(String contractNumber) {
        Iterator<Contract> iterator = contracts.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Contract contract = iterator.next();
            if (contract.getContractNumber().equals(contractNumber)) {
                iterator.remove();
                contractsAndContractNumberMap.remove(contractNumber);
                System.out.println("Контракт с номером " + contractNumber + " успешно удален");
                found = true;
                break;
            }
            if (!found) {
                System.out.println("Контракт с номером " + contractNumber + " не найден");
            }
        }
    }

    /**
     * Проверяет существование контракта по его номеру
     * Использует Map для быстрого поиска (O(1) сложность)
     * @param contractNumber номер контракта для проверки
     * @return true если контракт существует, false если нет
     */
    public boolean contractExists(String contractNumber) {
        return contractsAndContractNumberMap.containsKey(contractNumber);
    }

    /**
     * Находит контракт по номеру
     * @param contractNumber - номер контракта
     * @return объект Contract или null если не найден
     */
    public Contract getContractByNumber(String contractNumber) {
        return contractsAndContractNumberMap.get(contractNumber);
    }
}
