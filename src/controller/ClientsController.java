package controller;

import model.ClientStatus;
import model.impl.Client;
import repository.ClientsRepository;

import java.time.LocalDate;

public class ClientsController {
    private ClientsRepository clientsRepository;

    public ClientsController() {
        this.clientsRepository = ClientsRepository.getInstance();
    }

    /**
     * Добавляет нового клиента
     * @param firstName - имя
     * @param lastName - фамилия
     * @param clientCode - код клиента
     * @param birthDate - дата рождения
     * @param registrationDate - дата регистрации
     * @param status - статус
     */
   public void addClient(String firstName,
                         String lastName,
                         String clientCode,
                         LocalDate birthDate,
                         LocalDate registrationDate,
                         ClientStatus status) {
       Client client = new Client(firstName,
                                    lastName,
                                    clientCode,
                                    birthDate,
                                    registrationDate,
                                    status
       );

       clientsRepository.save(client);
   }

    /**
     * Удаляет клиента по clientCode
     * @param clientCode - код клиента
     */
   public void deleteClientByClientCode (String clientCode) {
       clientsRepository.deleteClientByClientCode(clientCode);
   }

    /**
     * Возвращает информацию о пользователях
     */
   public String getAllClientsInfo() {
       return clientsRepository.getAllClientsInfo();
   }

    /**
     * Возвращает пользователей по имени
     * @param firstName - клиент с обновленными данными
     */
   public String getClientsByFirstName(String firstName) {
        return clientsRepository.getClientsByFirstName(firstName);
   }

    /**
     * Возвращает пользователей по номеру клиента
     * @param clientCode - клиент с обновленными данными
     */
   public Client getClientByCode(String clientCode) {
       return clientsRepository.getClientByCode(clientCode);
   }

    /**
     * Обновляет данные существующего клиента
     * @param updatedClient - клиент с обновленными данными
     */
    public void updateClient(Client updatedClient) {
        if (updatedClient == null) {
            throw new IllegalArgumentException("Клиент не может быть null");
        }

        String clientCode = updatedClient.getClientCode();

        if (clientCode == null || clientCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Код клиента обязателен");
        }

        // Проверяем, существует ли клиент
        Client existingClient = clientsRepository.getClientByCode(clientCode);
        if (existingClient == null) {
            throw new IllegalArgumentException("Клиент с кодом '" + clientCode + "' не найден");
        }

        // Обновляем данные через репозиторий
        clientsRepository.update(updatedClient);

        System.out.println(" Данные клиента '" + updatedClient.getFullName() +
                "' (код: " + clientCode + ") успешно обновлены");
    }
}
