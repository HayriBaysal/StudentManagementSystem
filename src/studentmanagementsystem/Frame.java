package studentmanagementsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.regex.Pattern;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Frame extends JFrame {

    private JTextField txtId;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JRadioButton rbMale;
    private JRadioButton rbFemale;
    private JTextField txtPhone;
    private JTextArea txtAddress;

    private JButton btnRemove;
    private JButton btnEdit;
    private JButton btnAdd;

    private JTextField txtSearch;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> rowSorter;

    private final StudentService studentService = new StudentService(new MySQLStudentDAO());
    
    private static final Logger LOGGER = Logger.getLogger(Frame.class.getName());

    public Frame() {
        super("Student Management System");
        initUI();
        initListeners();
        refreshTable();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel rootPanel = new JPanel(new BorderLayout(20, 16));
        rootPanel.setBorder(new EmptyBorder(18, 22, 22, 22));

        // 1. Üst Başlık
        JLabel lblTitle = new JLabel("Manage Students", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblTitle.setBorder(new EmptyBorder(0, 0, 8, 0));
        rootPanel.add(lblTitle, BorderLayout.NORTH);

        // 2. Orta Alan (Sol: Form, Sağ: Arama + Tablo)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.fill = GridBagConstraints.BOTH;
        mainGbc.gridy = 0;

        JPanel leftPanel = createFormPanel();
        mainGbc.gridx = 0;
        mainGbc.weightx = 0.42;
        mainGbc.weighty = 1.0;
        mainGbc.insets = new Insets(0, 0, 0, 18);
        centerPanel.add(leftPanel, mainGbc);

        JPanel rightPanel = createTablePanel();
        mainGbc.gridx = 1;
        mainGbc.weightx = 0.58;
        mainGbc.insets = new Insets(0, 0, 0, 0);
        centerPanel.add(rightPanel, mainGbc);

        rootPanel.add(centerPanel, BorderLayout.CENTER);
        setContentPane(rootPanel);

        pack();
        setMinimumSize(new Dimension(920, 540));
        setLocationRelativeTo(null);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 6, 7, 6);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("SansSerif", Font.BOLD, 13);

        // Id
        JLabel lblId = new JLabel("Id:");
        lblId.setFont(labelFont);
        txtId = new JTextField(8);
        txtId.setEditable(false);
        txtId.setBackground(new Color(245, 245, 245));

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblId, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        panel.add(txtId, gbc);

        // First Name
        JLabel lblFirstName = new JLabel("First Name:");
        lblFirstName.setFont(labelFont);
        txtFirstName = new JTextField(18);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblFirstName, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtFirstName, gbc);

        // Last Name
        JLabel lblLastName = new JLabel("Last Name:");
        lblLastName.setFont(labelFont);
        txtLastName = new JTextField(18);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblLastName, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtLastName, gbc);

        // Sex
        JLabel lblSex = new JLabel("Sex:");
        lblSex.setFont(labelFont);
        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup sexGroup = new ButtonGroup();
        sexGroup.add(rbMale);
        sexGroup.add(rbFemale);
        rbMale.setSelected(true);

        JPanel sexPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        sexPanel.add(rbMale);
        sexPanel.add(rbFemale);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblSex, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(sexPanel, gbc);

        // Phone
        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setFont(labelFont);
        txtPhone = new JTextField(18);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblPhone, gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtPhone, gbc);

        // Address
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setFont(labelFont);
        txtAddress = new JTextArea(4, 18);
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(txtAddress);

        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0; gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(lblAddress, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(addressScroll, gbc);

        // Action Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 4));
        btnRemove = new JButton("Remove");
        btnEdit = new JButton("Edit");
        btnAdd = new JButton("Add");

        Dimension btnSize = new Dimension(105, 36);
        btnRemove.setPreferredSize(btnSize);
        btnEdit.setPreferredSize(btnSize);
        btnAdd.setPreferredSize(btnSize);

        buttonPanel.add(btnRemove);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnAdd);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(14, 6, 0, 6);
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));

        JPanel searchPanel = new JPanel(new BorderLayout(12, 0));
        JLabel lblSearch = new JLabel("Enter Value To Search");
        lblSearch.setFont(new Font("SansSerif", Font.BOLD, 13));
        txtSearch = new JTextField();

        searchPanel.add(lblSearch, BorderLayout.WEST);
        searchPanel.add(txtSearch, BorderLayout.CENTER);

        String[] columns = {"Id", "First Name", "Last Name", "Sex", "Phone", "Address"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(24);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.getTableHeader().setReorderingAllowed(false);

        rowSorter = new TableRowSorter<>(tableModel);
        studentTable.setRowSorter(rowSorter);

        JScrollPane tableScroll = new JScrollPane(studentTable);
        tableScroll.setPreferredSize(new Dimension(520, 360));

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);

        return panel;
    }

    private void initListeners() {
        btnAdd.addActionListener(e -> addStudent());
        btnEdit.addActionListener(e -> editStudent());
        btnRemove.addActionListener(e -> removeStudent());

        // Tabloda satır seçilince verileri forma taşı
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                populateFormFromSelectedRow();
            }
        });

        // Arama kutusuna yazıldıkça tabloyu filtrele
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
        });
    }

    private void addStudent() {
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String sex = rbFemale.isSelected() ? "Female" : "Male";
        String phone = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();
        
        
            try {
            studentService.addStudent(
            firstName, lastName, sex, phone, address
            );

            refreshTable();
            clearForm();

        }
            catch (SQLException e) {
                showDatabaseError("Öğrenci eklenemedi.", e);

                } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                "Geçersiz Bilgi",
                JOptionPane.WARNING_MESSAGE
            );
        }

    }
        private void refreshTable() {

            tableModel.setRowCount(0);

            try {
            for (Student student : studentService.getAllStudents()) {
                
                tableModel.addRow(student.toTableRow());
                
            }

            } catch (SQLException e) {

        showDatabaseError("Öğrenci listesi yüklenemedi.", e);

    }
}

    private void editStudent() {

    int viewRow = studentTable.getSelectedRow();

    if (viewRow == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a student to edit.",
                "No Selection",
                JOptionPane.INFORMATION_MESSAGE
        );
        return;
    }

    String firstName = txtFirstName.getText().trim();
    String lastName = txtLastName.getText().trim();
    String sex = rbFemale.isSelected() ? "Female" : "Male";
    String phone = txtPhone.getText().trim();
    String address = txtAddress.getText().trim();

    int modelRow = studentTable.convertRowIndexToModel(viewRow);
    int id = (int) tableModel.getValueAt(modelRow, 0);

    try {
        boolean updated = studentService.updateStudent(
                id, firstName, lastName, sex, phone, address
        );

        if (!updated) {
            JOptionPane.showMessageDialog(
                    this, "Öğrenci bulunamadı."
            );
            return;
        }

        refreshTable();
        clearForm();

    } catch (SQLException e) {

        showDatabaseError("Öğrenci güncellenemedi.", e);

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Geçersiz Bilgi",
                JOptionPane.WARNING_MESSAGE
        );
    }
}

    private void removeStudent() {
        int viewRow = studentTable.getSelectedRow();
        if (viewRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student from the table to delete.",
                    "No Selection",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete the selected student record?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(viewRow);
        int id = (int) tableModel.getValueAt(modelRow, 0);

        try {
            boolean removed = studentService.removeStudent(id);

            if (!removed) {
                JOptionPane.showMessageDialog(this, "Öğrenci bulunamadı.");
                return;
            }

            refreshTable();
            clearForm();

        } catch (SQLException e) {
            showDatabaseError("Öğrenci silinemedi.", e);
        }

    }

    private void populateFormFromSelectedRow() {
        int viewRow = studentTable.getSelectedRow();
        if (viewRow == -1) {
            return;
        }

        int modelRow = studentTable.convertRowIndexToModel(viewRow);
        txtId.setText(String.valueOf(tableModel.getValueAt(modelRow, 0)));
        txtFirstName.setText(String.valueOf(tableModel.getValueAt(modelRow, 1)));
        txtLastName.setText(String.valueOf(tableModel.getValueAt(modelRow, 2)));

        String sex = String.valueOf(tableModel.getValueAt(modelRow, 3));
        if ("Female".equalsIgnoreCase(sex)) {
            rbFemale.setSelected(true);
        } else {
            rbMale.setSelected(true);
        }

        txtPhone.setText(String.valueOf(tableModel.getValueAt(modelRow, 4)));
        txtAddress.setText(String.valueOf(tableModel.getValueAt(modelRow, 5)));
    }

    private void filterTable() {
        String text = txtSearch.getText().trim();
        if (text.isEmpty()) {
            rowSorter.setRowFilter(null);
        } else {
            rowSorter.setRowFilter(
                RowFilter.regexFilter(
                "(?i)" + Pattern.quote(text)
            )
        );
        }
    }


    private void clearForm() {
        studentTable.clearSelection();
        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        rbMale.setSelected(true);
        txtPhone.setText("");
        txtAddress.setText("");
    }
    private void showDatabaseError(String message, SQLException e) {

        LOGGER.log(Level.SEVERE, message, e);

        JOptionPane.showMessageDialog(
                this,
                message + "\nPlease check your database connection.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }


}