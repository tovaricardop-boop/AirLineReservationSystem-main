import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Iterator;
import java.util.List;

/**
 * Ventana principal de la interfaz Swing.
 * Esta clase agrega una capa visual encima de la logica ya existente
 * en consola para gestionar pasajeros (crear, buscar, eliminar y listar).
 */
public class AirlineAppFrame extends JFrame {

    // Modelo y tabla para visualizar los pasajeros registrados.
    private final DefaultTableModel customerTableModel;
    private final JTable customerTable;

    // Campos del formulario de registro.
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField ageField;

    public AirlineAppFrame() {
        super("BAV Airlines - Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel header = new JLabel("BAV Airlines Reservation System", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setBorder(new EmptyBorder(16, 10, 16, 10));
        add(header, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(new EmptyBorder(12, 16, 16, 16));
        add(mainPanel, BorderLayout.CENTER);

        JPanel actionsPanel = buildActionsPanel();
        mainPanel.add(actionsPanel, BorderLayout.WEST);

        String[] columns = {"ID", "Nombre", "Email", "Telefono", "Direccion", "Edad"};
        customerTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customerTable = new JTable(customerTableModel);
        customerTable.setRowHeight(24);
        JScrollPane tableScrollPane = new JScrollPane(customerTable);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);

        refreshCustomersTable();
    }

    private JPanel buildActionsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(320, 0));
        panel.setBorder(new EmptyBorder(0, 0, 0, 8));

        panel.add(sectionLabel("Registrar pasajero"));
        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        phoneField = new JTextField();
        addressField = new JTextField();
        ageField = new JTextField();

        panel.add(labeledField("Nombre", nameField));
        panel.add(labeledField("Email", emailField));
        panel.add(labeledField("Contrasena", passwordField));
        panel.add(labeledField("Telefono", phoneField));
        panel.add(labeledField("Direccion", addressField));
        panel.add(labeledField("Edad", ageField));

        JButton addButton = new JButton("Guardar pasajero");
        addButton.addActionListener(e -> addPassengerFromForm());
        panel.add(addButton);
        panel.add(Box.createVerticalStrut(18));

        panel.add(sectionLabel("Operaciones"));
        JButton searchButton = new JButton("Buscar por ID");
        searchButton.addActionListener(e -> searchPassengerById());
        panel.add(searchButton);
        panel.add(Box.createVerticalStrut(8));

        JButton deleteButton = new JButton("Eliminar por ID");
        deleteButton.addActionListener(e -> deletePassengerById());
        panel.add(deleteButton);
        panel.add(Box.createVerticalStrut(8));

        JButton refreshButton = new JButton("Actualizar tabla");
        refreshButton.addActionListener(e -> refreshCustomersTable());
        panel.add(refreshButton);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    /**
     * Crea una etiqueta de seccion con estilo consistente.
     */
    private JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setBorder(new EmptyBorder(0, 0, 8, 0));
        return label;
    }

    /**
     * Construye una fila con etiqueta + campo para el formulario.
     */
    private JPanel labeledField(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout(0, 4));
        row.setBorder(new EmptyBorder(0, 0, 8, 0));
        row.add(new JLabel(label), BorderLayout.NORTH);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    /**
     * Lee y valida los datos del formulario para registrar un pasajero.
     */
    private void addPassengerFromForm() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String ageText = ageField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty() || address.isEmpty() || ageText.isEmpty()) {
            showWarning("Completa todos los campos para registrar al pasajero.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException ex) {
            showWarning("Edad invalida. Ingresa un numero entero.");
            return;
        }

        Customer helper = new Customer();
        if (helper.isUniqueData(email)) {
            showWarning("Ya existe un pasajero con ese email.");
            return;
        }

        User.getCustomersCollection().add(new Customer(name, email, password, phone, address, age));
        clearForm();
        refreshCustomersTable();
        JOptionPane.showMessageDialog(this, "Pasajero registrado correctamente.");
    }

    /**
     * Busca un pasajero por ID y muestra sus datos en un dialogo.
     */
    private void searchPassengerById() {
        String id = JOptionPane.showInputDialog(this, "Ingresa el ID del pasajero:");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        Customer found = findCustomerById(id.trim());
        if (found == null) {
            showWarning("No se encontro un pasajero con ese ID.");
            return;
        }

        String message = """
                ID: %s
                Nombre: %s
                Email: %s
                Telefono: %s
                Direccion: %s
                Edad: %d
                """.formatted(
                found.getUserID(),
                found.getName(),
                found.getEmail(),
                found.getPhone(),
                found.getAddress(),
                found.getAge()
        );
        JOptionPane.showMessageDialog(this, message, "Pasajero encontrado", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Elimina un pasajero por ID de la coleccion principal.
     */
    private void deletePassengerById() {
        String id = JOptionPane.showInputDialog(this, "Ingresa el ID del pasajero a eliminar:");
        if (id == null || id.trim().isEmpty()) {
            return;
        }
        id = id.trim();
        boolean removed = false;
        Iterator<Customer> iterator = User.getCustomersCollection().iterator();
        while (iterator.hasNext()) {
            Customer customer = iterator.next();
            if (id.equals(customer.getUserID())) {
                iterator.remove();
                removed = true;
                break;
            }
        }

        if (removed) {
            refreshCustomersTable();
            JOptionPane.showMessageDialog(this, "Pasajero eliminado correctamente.");
        } else {
            showWarning("No se encontro un pasajero con ese ID.");
        }
    }

    /**
     * Retorna el objeto Customer asociado al ID indicado.
     */
    private Customer findCustomerById(String id) {
        for (Customer customer : User.getCustomersCollection()) {
            if (id.equals(customer.getUserID())) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Refresca por completo la tabla segun el estado actual de la coleccion.
     */
    private void refreshCustomersTable() {
        customerTableModel.setRowCount(0);
        List<Customer> customers = User.getCustomersCollection();
        for (Customer customer : customers) {
            customerTableModel.addRow(new Object[]{
                    customer.getUserID(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhone(),
                    customer.getAddress(),
                    customer.getAge()
            });
        }
    }

    /**
     * Limpia todos los campos del formulario despues de registrar.
     */
    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        phoneField.setText("");
        addressField.setText("");
        ageField.setText("");
    }

    /**
     * Muestra un mensaje de advertencia estandar.
     */
    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Atencion", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Punto de entrada para ejecutar la interfaz grafica.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // If look and feel is unavailable, Swing uses default.
            }
            new AirlineAppFrame().setVisible(true);
        });
    }
}
