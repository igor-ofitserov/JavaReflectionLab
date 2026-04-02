package task1;

import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Modifier;

public class TypeInspectorGUI extends JFrame {
    private JTextField inputField;
    private JTextArea resultArea;

    public TypeInspectorGUI() {
        // Налаштування вікна
        setTitle("Аналізатор класів Java");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Верхня панель для введення
        JPanel topPanel = new JPanel(new FlowLayout());
        inputField = new JTextField(30);
        JButton analyzeBtn = new JButton("Аналізувати");
        topPanel.add(new JLabel("Повне ім'я класу:"));
        topPanel.add(inputField);
        topPanel.add(analyzeBtn);

        // Центральна область для результату
        resultArea = new JTextArea();
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Логіка кнопки
        analyzeBtn.addActionListener(e -> {
            String className = inputField.getText().trim();
            if (className.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Будь ласка, введіть назву класу!");
                return;
            }
            performAnalysis(className);
        });
    }

    private void performAnalysis(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            StringBuilder sb = new StringBuilder();

            sb.append("АНАЛІЗ ТИПУ: ").append(clazz.getName()).append("\n");
            sb.append("Пакет: ").append(clazz.getPackage() != null ? clazz.getPackage().getName() : "Без пакета").append("\n");
            sb.append("Модифікатори: ").append(Modifier.toString(clazz.getModifiers())).append("\n");

            if (clazz.getSuperclass() != null) {
                sb.append("Базовий клас: ").append(clazz.getSuperclass().getSimpleName()).append("\n");
            }

            sb.append("\n--- ПОЛЯ ---\n");
            for (java.lang.reflect.Field f : clazz.getDeclaredFields()) {
                sb.append(Modifier.toString(f.getModifiers())).append(" ")
                        .append(f.getType().getSimpleName()).append(" ")
                        .append(f.getName()).append("\n");
            }

            sb.append("\n--- МЕТОДИ ---\n");
            for (java.lang.reflect.Method m : clazz.getDeclaredMethods()) {
                sb.append(Modifier.toString(m.getModifiers())).append(" ")
                        .append(m.getReturnType().getSimpleName()).append(" ")
                        .append(m.getName()).append("()\n");
            }

            resultArea.setText(sb.toString());
            resultArea.setCaretPosition(0); // Прокрутка вгору

        } catch (ClassNotFoundException ex) {
            resultArea.setText("ПОМИЛКА: Клас '" + className + "' не знайдено.\nПеревірте правильність написання.");
        } catch (Exception ex) {
            resultArea.setText("Відбулася непередбачена помилка: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        // Запуск GUI в окремому потоці
        SwingUtilities.invokeLater(() -> {
            TypeInspectorGUI gui = new TypeInspectorGUI();
            gui.setLocationRelativeTo(null); // Центрування на екрані
            gui.setVisible(true);
        });
    }
}