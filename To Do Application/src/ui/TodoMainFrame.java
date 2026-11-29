/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

/**
 *
 * @author ASUS
 */

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import model.Task;
import service.TodoService;

public class TodoMainFrame extends JFrame {
    // Dark Theme Palette
    private static final Color BG_MAIN = new Color(15, 23, 42);        // Deep slate background
    private static final Color BG_CARD = new Color(30, 41, 59);        // Elevated dark card
    private static final Color BG_INPUT = new Color(15, 23, 42);       // Input field dark surface
    private static final Color BG_ROW_ALT = new Color(24, 34, 52);     // Alternating table row
    private static final Color BG_HEADER = Color.BLACK;                // Black table header
    private static final Color BG_SELECT = new Color(30, 64, 175);     // Selected row highlight

    private static final Color PRIMARY = new Color(59, 130, 246);      // Blue accent
    private static final Color PRIMARY_FOCUS = new Color(96, 165, 250);
    private static final Color SUCCESS = new Color(34, 197, 94);       // Green (Completed / Low)
    private static final Color DANGER = new Color(248, 113, 113);      // Soft red (Delete / High)
    private static final Color WARNING = new Color(251, 191, 36);     // Amber (Pending / Medium)
    private static final Color NEUTRAL_BTN = new Color(71, 85, 105);   // Slate button

    private static final Color TEXT_BRIGHT = new Color(248, 250, 252); // Main readable text
    private static final Color TEXT_MUTED = new Color(148, 163, 184);  // Subtitle / muted text
    private static final Color BORDER_DARK = new Color(51, 65, 85);    // Subtle card/input border

    private final TodoService todoService;
    private final TaskTableModel tableModel;
    private final JTable taskTable;

    private final JTextField titleField;
    private final JComboBox<String> priorityCombo;
    private final JTextField dueDateField;
    private final JTextField searchField;

    public TodoMainFrame() {
        this.todoService = new TodoService();
        this.tableModel = new TaskTableModel();
        this.taskTable = new JTable(tableModel);

        setTitle("To-Do List Application");
        setSize(960, 580);
        setMinimumSize(new Dimension(820, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout(12, 12));
        rootPanel.setBackground(BG_MAIN);
        rootPanel.setBorder(new EmptyBorder(16, 16, 16, 16));
        setContentPane(rootPanel);

        // Top Container: Header + Insert Card
        JPanel topContainer = new JPanel(new BorderLayout(0, 10));
        topContainer.setOpaque(false);

        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 0, 2));
        headerPanel.setOpaque(false);
        JLabel appTitle = new JLabel("To-Do List Application");
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        appTitle.setForeground(TEXT_BRIGHT);

        JLabel appSubtitle = new JLabel("by Dulshan Dissanayaka - SEU / IS / 23 / ICT / 005 ");
        appSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        appSubtitle.setForeground(TEXT_MUTED);

        headerPanel.add(appTitle);
        headerPanel.add(appSubtitle);

        // Insert Panel (Card)
        JPanel topPanel = createCardPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 8));

        titleField = createStyledTextField(18);
        priorityCombo = createStyledComboBox(new String[]{"1 - High", "2 - Medium", "3 - Low"});

        dueDateField = createStyledTextField(10);
        dueDateField.setText(LocalDate.now().toString());
        JButton addButton = createStyledButton("Insert Task", PRIMARY, Color.WHITE);

        topPanel.add(createFieldLabel("Task:"));
        topPanel.add(titleField);
        topPanel.add(createFieldLabel("Priority:"));
        topPanel.add(priorityCombo);
        topPanel.add(createFieldLabel("Due Date:"));
        topPanel.add(dueDateField);
        topPanel.add(addButton);

        topContainer.add(headerPanel, BorderLayout.NORTH);
        topContainer.add(topPanel, BorderLayout.SOUTH);
        rootPanel.add(topContainer, BorderLayout.NORTH);

        // Center Card: Search Bar + All Tasks Table with Status
        JPanel centerCard = createCardPanel();
        centerCard.setLayout(new BorderLayout(0, 10));

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        searchBar.setOpaque(false);
        searchField = createStyledTextField(22);
        JButton searchButton = createStyledButton("Search", NEUTRAL_BTN, TEXT_BRIGHT);
        JButton showAllButton = createStyledButton("Show All", PRIMARY, Color.WHITE);

        searchBar.add(createFieldLabel("Search (ID / Title):"));
        searchBar.add(searchField);
        searchBar.add(searchButton);
        searchBar.add(showAllButton);

        styleTable();
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_DARK));
        scrollPane.getViewport().setBackground(BG_CARD);

        centerCard.add(searchBar, BorderLayout.NORTH);
        centerCard.add(scrollPane, BorderLayout.CENTER);
        rootPanel.add(centerCard, BorderLayout.CENTER);

        // Bottom Action Panel (Card)
        JPanel bottomPanel = createCardPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 6));

        JButton completeButton = createStyledButton("Mark Completed", SUCCESS, new Color(10, 25, 15));
        JButton deleteButton = createStyledButton("Delete Task", DANGER, new Color(25, 10, 10));

        bottomPanel.add(completeButton);
        bottomPanel.add(deleteButton);

        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Button & Field Actions
        addButton.addActionListener(e -> handleInsertTask());
        titleField.addActionListener(e -> handleInsertTask());
        searchButton.addActionListener(e -> handleSearchTasks());
        searchField.addActionListener(e -> handleSearchTasks());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable(todoService.getAllTasks());
        });
        completeButton.addActionListener(e -> handleMarkCompleted());
        deleteButton.addActionListener(e -> handleDeleteTask());

        refreshTable(todoService.getAllTasks());
    }

    private JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_DARK, 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        return panel;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(TEXT_BRIGHT);
        return label;
    }

    private JTextField createStyledTextField(int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setForeground(TEXT_BRIGHT);
        field.setBackground(BG_INPUT);
        field.setCaretColor(PRIMARY_FOCUS);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_DARK, 1),
                new EmptyBorder(6, 8, 6, 8)
        ));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(PRIMARY_FOCUS, 1),
                        new EmptyBorder(6, 8, 6, 8)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_DARK, 1),
                        new EmptyBorder(6, 8, 6, 8)
                ));
            }
        });
        return field;
    }

    private JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(new Font("SansSerif", Font.BOLD, 13));
        combo.setBackground(Color.BLACK);
        combo.setForeground(Color.WHITE);
        combo.setOpaque(true);
        combo.setPreferredSize(new Dimension(130, 30));
        combo.setBorder(BorderFactory.createLineBorder(BORDER_DARK, 1));

        combo.setUI(new BasicComboBoxUI() {
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(Color.BLACK);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                Object item = combo.getSelectedItem();
                String text = item != null ? item.toString() : "";
                g.setColor(Color.BLACK);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
                g.setColor(Color.WHITE);
                g.setFont(combo.getFont());
                int textY = bounds.y + ((bounds.height - g.getFontMetrics().getHeight()) / 2)
                        + g.getFontMetrics().getAscent();
                g.drawString(text, bounds.x + 8, textY);
            }

            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        g.setColor(Color.BLACK);
                        g.fillRect(0, 0, getWidth(), getHeight());

                        int w = 8;
                        int h = 5;
                        int x = (getWidth() - w) / 2;
                        int y = (getHeight() - h) / 2;

                        g.setColor(Color.WHITE);
                        int[] xPoints = {x, x + w, x + w / 2};
                        int[] yPoints = {y, y, y + h};
                        g.fillPolygon(xPoints, yPoints, 3);
                    }
                };
                arrow.setPreferredSize(new Dimension(24, 30));
                arrow.setBackground(Color.BLACK);
                arrow.setForeground(Color.WHITE);
                arrow.setFocusPainted(false);
                arrow.setBorderPainted(false);
                arrow.setContentAreaFilled(false);
                return arrow;
            }
        });

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setOpaque(true);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
                lbl.setBorder(new EmptyBorder(5, 8, 5, 8));
                if (isSelected) {
                    lbl.setBackground(BG_SELECT);
                    lbl.setForeground(Color.WHITE);
                } else {
                    lbl.setBackground(Color.BLACK);
                    lbl.setForeground(Color.WHITE);
                }
                return lbl;
            }
        });
        return combo;
    }

    private JButton createStyledButton(String text, Color bgColor, Color fgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(8, 14, 8, 14));
        return button;
    }

    private void styleTable() {
        taskTable.setRowHeight(32);
        taskTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        taskTable.setForeground(TEXT_BRIGHT);
        taskTable.setBackground(BG_CARD);
        taskTable.setGridColor(BORDER_DARK);
        taskTable.setShowVerticalLines(false);
        taskTable.setSelectionBackground(BG_SELECT);
        taskTable.setSelectionForeground(TEXT_BRIGHT);

        // Force Black Table Header across Look & Feels
        taskTable.getTableHeader().setOpaque(true);
        taskTable.getTableHeader().setBackground(BG_HEADER);
        taskTable.getTableHeader().setForeground(TEXT_BRIGHT);
        taskTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        taskTable.getTableHeader().setPreferredSize(new Dimension(0, 36));
        taskTable.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel headerLbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                headerLbl.setOpaque(true);
                headerLbl.setBackground(BG_HEADER);
                headerLbl.setForeground(TEXT_BRIGHT);
                headerLbl.setFont(new Font("SansSerif", Font.BOLD, 12));
                headerLbl.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 1, BORDER_DARK),
                        new EmptyBorder(0, 8, 0, 8)
                ));
                return headerLbl;
            }
        });

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Task task = tableModel.getTaskAt(row);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? BG_CARD : BG_ROW_ALT);
                    c.setForeground(TEXT_BRIGHT);
                } else {
                    c.setBackground(BG_SELECT);
                    c.setForeground(TEXT_BRIGHT);
                }

                // Priority column (index 2)
                if (column == 2 && value != null && !isSelected) {
                    String priority = value.toString();
                    if ("High".equals(priority)) {
                        c.setForeground(DANGER);
                        c.setFont(getFont().deriveFont(Font.BOLD));
                    } else if ("Medium".equals(priority)) {
                        c.setForeground(WARNING);
                        c.setFont(getFont().deriveFont(Font.BOLD));
                    } else {
                        c.setForeground(SUCCESS);
                        c.setFont(getFont().deriveFont(Font.PLAIN));
                    }
                } else if (column == 4 && task != null && !isSelected) {
                    // Status column (index 4): Completed / Pending
                    if (task.isCompleted()) {
                        c.setForeground(SUCCESS);
                        c.setFont(getFont().deriveFont(Font.BOLD));
                    } else {
                        c.setForeground(WARNING);
                        c.setFont(getFont().deriveFont(Font.BOLD));
                    }
                } else {
                    setFont(new Font("SansSerif", Font.PLAIN, 13));
                }

                setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        };

        for (int i = 0; i < taskTable.getColumnCount(); i++) {
            taskTable.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    private void handleInsertTask() {
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Enter The Task.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDate dueDate;
        try {
            dueDate = LocalDate.parse(dueDateField.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date format is YYYY-MM-DD.", "Invalid Date", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int priority = priorityCombo.getSelectedIndex() + 1;
        todoService.addTask(title, priority, dueDate);
        titleField.setText("");
        searchField.setText("");
        refreshTable(todoService.getAllTasks());
    }

    private void handleSearchTasks() {
        String keyword = searchField.getText().trim();
        List<Task> results = todoService.searchTasks(keyword);
        refreshTable(results);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No matching tasks found for: \"" + keyword + "\"", "Search Result", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void handleMarkCompleted() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select the task from Table.");
            return;
        }
        Task task = tableModel.getTaskAt(selectedRow);
        if (task != null) {
            todoService.markCompleted(task.getId(), true);
            refreshTable(todoService.getAllTasks());
        }
    }

    private void handleDeleteTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select the task for Delete.");
            return;
        }
        Task task = tableModel.getTaskAt(selectedRow);
        if (task != null) {
            todoService.deleteTask(task.getId());
            refreshTable(todoService.getAllTasks());
        }
    }

    private void refreshTable(List<Task> tasks) {
        tableModel.setTasks(tasks);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new TodoMainFrame().setVisible(true));
    }
}