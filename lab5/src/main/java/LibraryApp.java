import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

// ==========================================
// 1. ІЄРАРХІЯ КЛАСІВ (Моделі даних)
// ==========================================
abstract class MediaItem implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String title;
    protected int year;
    protected boolean isBorrowed;

    public MediaItem(String title, int year) {
        this.title = title;
        this.year = year;
        this.isBorrowed = false;
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public boolean isBorrowed() { return isBorrowed; }

    public void borrowItem() { this.isBorrowed = true; }
    public void returnItem() { this.isBorrowed = false; }

    public abstract String getType();
    public abstract String getExtraInfo();
}

class Book extends MediaItem {
    private String author;
    public Book(String title, int year, String author) { super(title, year); this.author = author; }
    @Override public String getType() { return "Книга"; }
    @Override public String getExtraInfo() { return "Автор: " + author; }
}

class DVD extends MediaItem {
    private String director;
    public DVD(String title, int year, String director) { super(title, year); this.director = director; }
    @Override public String getType() { return "DVD"; }
    @Override public String getExtraInfo() { return "Режисер: " + director; }
}

class Magazine extends MediaItem {
    private String issue;
    public Magazine(String title, int year, String issue) { super(title, year); this.issue = issue; }
    @Override public String getType() { return "Журнал"; }
    @Override public String getExtraInfo() { return "Випуск: " + issue; }
}

// ==========================================
// 2. ГОЛОВНИЙ КЛАС ТА ГРАФІЧНИЙ ІНТЕРФЕЙС
// ==========================================
public class LibraryApp extends JFrame {
    private static final String FILE_NAME = "library.dat";
    private List<MediaItem> libraryList;
    private JTable table;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public LibraryApp() {
        libraryList = loadData(); // Завантаження даних з файлу
        setupUI();
        refreshTable();
    }

    private void setupUI() {
        setTitle("Бібліотека - Керування носіями інформації");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Налаштування таблиці
        String[] columns = {"Тип", "Назва", "Рік", "Деталі", "Статус"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; } // Заборона ручного вводу
        };
        table = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Налаштування панелі кнопок
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Додати");
        JButton btnDelete = new JButton("Видалити");
        JButton btnBorrow = new JButton("Позичити");
        JButton btnReturn = new JButton("Повернути");
        JButton btnSearch = new JButton("Пошук");

        btnPanel.add(btnAdd);
        btnPanel.add(btnDelete);
        btnPanel.add(btnBorrow);
        btnPanel.add(btnReturn);
        btnPanel.add(btnSearch);
        add(btnPanel, BorderLayout.SOUTH);

        // ==========================================
        // 3. ОБРОБНИКИ ПОДІЙ (Event Handlers)
        // ==========================================

        // Додавання нового запису
        btnAdd.addActionListener(e -> {
            String[] types = {"Книга", "DVD", "Журнал"};
            JComboBox<String> typeCombo = new JComboBox<>(types);
            JTextField txtTitle = new JTextField();
            JTextField txtYear = new JTextField();
            JTextField txtExtra = new JTextField();

            Object[] message = {
                    "Тип носія:", typeCombo,
                    "Назва:", txtTitle,
                    "Рік:", txtYear,
                    "Автор / Режисер / Номер випуску:", txtExtra
            };

            int option = JOptionPane.showConfirmDialog(this, message, "Новий носій", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    String title = txtTitle.getText().trim();
                    int year = Integer.parseInt(txtYear.getText().trim());
                    String extra = txtExtra.getText().trim();
                    String type = (String) typeCombo.getSelectedItem();

                    MediaItem newItem = null;
                    if (type.equals("Книга")) newItem = new Book(title, year, extra);
                    else if (type.equals("DVD")) newItem = new DVD(title, year, extra);
                    else if (type.equals("Журнал")) newItem = new Magazine(title, year, extra);

                    libraryList.add(newItem);
                    saveData();
                    refreshTable();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Помилка! Рік має бути числом.", "Помилка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Видалення
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                libraryList.remove(modelRow);
                saveData();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Оберіть запис для видалення.");
            }
        });

        // Позичання
        btnBorrow.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                MediaItem item = libraryList.get(modelRow);
                if (item.isBorrowed()) {
                    JOptionPane.showMessageDialog(this, "Цей носій вже позичено!");
                } else {
                    item.borrowItem();
                    saveData();
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Оберіть запис у таблиці.");
            }
        });

        // Повернення
        btnReturn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                MediaItem item = libraryList.get(modelRow);
                item.returnItem();
                saveData();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Оберіть запис у таблиці.");
            }
        });

        // Пошук (Фільтрація таблиці)
        btnSearch.addActionListener(e -> {
            String query = JOptionPane.showInputDialog(this, "Введіть назву для пошуку:");
            if (query != null && !query.trim().isEmpty()) {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + query.trim()));
            } else {
                sorter.setRowFilter(null); // Скинути пошук
            }
        });
    }

    // Оновлення даних у таблиці
    private void refreshTable() {
        tableModel.setRowCount(0); // Очищення
        for (MediaItem item : libraryList) {
            tableModel.addRow(new Object[]{
                    item.getType(),
                    item.getTitle(),
                    item.getYear(),
                    item.getExtraInfo(),
                    item.isBorrowed() ? "Взято на руки" : "В наявності"
            });
        }
    }

    // ==========================================
    // 4. РЕПОЗИТОРІЙ (Збереження у файл)
    // ==========================================
    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(libraryList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private List<MediaItem> loadData() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                return (List<MediaItem>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return new ArrayList<>(); // Якщо файлу немає, повертаємо порожній список
    }

    // Точка входу в програму
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LibraryApp().setVisible(true);
        });
    }
}