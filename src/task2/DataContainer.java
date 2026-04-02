package task2;

public class DataContainer {
    // Приватні поля — їх ми дістанемо через setAccessible(true)
    private String secretInfo = "Конфіденційні дані";
    private double version = 1.0;

    // Відкрите поле
    public int status = 200;

    // Конструктор за замовчуванням
    public DataContainer() {}

    // Публічний метод без параметрів №1 для виклику через Reflection
    public void showWelcomeMessage() {
        System.out.println("Вітаємо! Метод showWelcomeMessage було успішно викликано.");
    }

    // Публічний метод без параметрів №2
    public void performDiagnostics() {
        System.out.println("Діагностика: Статус системи — " + status + ", Версія — " + version);
    }

    // Приватний метод (програма його знайде, але викликати за замовчуванням ми будемо лише публічні)
    private void internalLog() {
        System.out.println("Запис у внутрішній лог: " + secretInfo);
    }
}