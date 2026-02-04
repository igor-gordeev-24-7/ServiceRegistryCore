package repository;

import exception.DuplicateEntityException;
import model.ClientStatus;
import model.impl.Client;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ClientsRepository {
    private ArrayList<Client> clients = new ArrayList<>();
    private Map<String, Client> clientsAndCodeMap = new HashMap<>();

    private static ClientsRepository instance;

    private ClientsRepository() {}

    public static ClientsRepository getInstance() {
        if (instance != null) {
            return instance;
        } else {
            instance = new ClientsRepository();
            return instance;
        }
    }

    /**
     * Сохраняет нового клиента в хранилище
     * Проверяет уникальность кода клиента для предотвращения дублирования
     * @param client - объект клиента для сохранения
     * @throws DuplicateEntityException если клиент с таким кодом уже существует
     */
    public void save(Client client) {
        if (clientsAndCodeMap.containsKey(client.getClientCode())) {
            throw new DuplicateEntityException("Клиент с кодом " + client.getClientCode() + " уже существует");
        }
        clients.add(client);
        clientsAndCodeMap.put(client.getClientCode(), client);
    }

    /**
     * Удаляет клиента по его коду из хранилища
     * Удаляет клиента из обеих структур данных: List и Map
     * @param clientCode - код клиента для удаления
     */
    public void deleteClientByClientCode(String clientCode) {
        Iterator<Client> iterator = clients.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Client client = iterator.next();
            if (client.getClientCode().equals(clientCode)) {
                iterator.remove();
                clientsAndCodeMap.remove(clientCode);
                System.out.println("Клиент с кодом '" + clientCode + "' успешно удален");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Клиент с кодом " + clientCode + " не найден");
        }
    }

    /**
     * Формирует строку с информацией о клиенте
     * @param client - клиент
     */
    public String showClientInfo(Client client) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("-------------").append("\n");
        stringBuilder.append("Код клиента: " + client.getClientCode()).append("\n");
        stringBuilder.append(client.getClietnName()).append("\n");
        stringBuilder.append("-------------");
        return stringBuilder.toString();
    }

    /**
     * Возвращает форматированную строку с информацией о всех клиентах
     * Использует StringBuilder для эффективной конкатенации строк
     * @return строка с информацией о всех клиентах или пустая строка если клиентов нет
     */
    public String getAllClientsInfo() {
        if (clients.isEmpty()) {
            return "Клиентов нет";
        }
        StringBuilder result = new StringBuilder();
        for (Client client : clients) {
            result.append(showClientInfo(client)).append("\n");
        }
        return result.toString();
    }

    /**
     * Ищет клиентов по имени (без учета регистра)
     * @param firstName - имя для поиска
     * @return строка с информацией о найденных клиентах или сообщение об отсутствии
     */
    public String getClientsByFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            return "Не указано имя для поиска";
        }

        StringBuilder result = new StringBuilder();
        boolean found = false;
        for (Client client : clients) {
            if (client.getFirstName().equalsIgnoreCase(firstName)) {
                result.append(showClientInfo(client)).append("\n");
            }
        }

        if (!found) {
            return "Клиенты с именем '" + firstName + "' не найдены";
        }
        return result.toString();
    }

    /**
     * Находит клиента по коду (без учета регистра)
     * @param clientCode - код клиента для поиска
     * @return объект Client если найден, null если не найден
     * @throws IllegalArgumentException если clientCode равен null или пустой строке
     */
    public Client getClientByCode(String clientCode) {
        if (clientCode == null || clientCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Не указан код клиента для поиска");
        }

        for (Client client : clients) {
            if (client.getClientCode().equalsIgnoreCase(clientCode)) {
                return client;
            }
        }
        return null;
    }

    /**
     * Обновляет данные существующего клиента
     * Заменяет старый объект клиента на обновленный в обеих структурах данных
     * @param updatedClient - клиент с обновленными данными
     * @throws IllegalArgumentException если клиент для обновления не найден
     */
    public void update(Client updatedClient) {
        String clientCode = updatedClient.getClientCode();

        // Находим клиента в списке
        for (int i = 0; i < clients.size(); i++) {
            Client client = clients.get(i);
            if (client.getClientCode().equals(clientCode)) {
                // Заменяем старый объект на обновленный
                clients.set(i, updatedClient);

                // Обновляем в Map
                clientsAndCodeMap.put(clientCode, updatedClient);

                System.out.println("Клиент обновлен в репозитории: " + clientCode);
                return;
            }
        }

        throw new IllegalArgumentException("Клиент для обновления не найден: " + clientCode);
    }
}