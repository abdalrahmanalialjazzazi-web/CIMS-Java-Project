import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/*
 * =========================================
 * CIMS - Customer Profile Management System
 * Single File - 3 Classes - GUI + OOP + Linear Search
 * =========================================
 */

/* =================================================
 * 1️⃣ Customer Class (Entity / Object Class)
 * ================================================= */
class Customer {

    // ===== Fields =====
    private int id;
    private String name;
    private String email;
    private String phone;

    // ===== Constructor =====
    public Customer(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // ===== Getters =====
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // ===== Object Representation =====
    @Override
    public String toString() {
        return "Customer Object\n" +
               "ID    : " + id + "\n" +
               "Name  : " + name + "\n" +
               "Email : " + email + "\n" +
               "Phone : " + phone;
    }
}

/* =================================================
 * 2️⃣ CustomerService Class (Business Logic)
 * ================================================= */
class CustomerService {

    // ===== Field =====
    private ArrayList<Customer> customers;

    // ===== Constructor =====
    public CustomerService() {
        customers = new ArrayList<>();
    }

    // ===== Methods =====
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }

    // ===== Linear Search Method =====
    public Customer searchCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) {
                return c; // Found
            }
        }
        return null; // Not found
    }
}

/* =================================================
 * 3️⃣ CustomerProfileCIMS Class (GUI + Main)
 * ================================================= */
public class CustomerProfileCIMS extends JFrame {

    // ===== GUI Fields =====
    private JTextField txtId, txtName, txtEmail, txtPhone, txtSearchId;
    private JTextArea txtOutput;
    private JButton btnAdd, btnClear, btnSearch;

    // ===== Service Object =====
    private CustomerService service;

    public CustomerProfileCIMS() {
        service = new CustomerService();

        setTitle("CIMS - Customer Profile Management System");
        setSize(600, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        formPanel.add(new JLabel("Customer ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Customer Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        formPanel.add(txtPhone);

        btnAdd = new JButton("Add Customer");
        btnClear = new JButton("Clear");

        formPanel.add(btnAdd);
        formPanel.add(btnClear);

        // ===== Linear Search Fields =====
        formPanel.add(new JLabel("Search by ID:"));
        txtSearchId = new JTextField();
        formPanel.add(txtSearchId);

        btnSearch = new JButton("Search");
        formPanel.add(btnSearch);
        formPanel.add(new JLabel("")); // Empty placeholder

        mainPanel.add(formPanel, BorderLayout.NORTH);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Consolas", Font.PLAIN, 14));
        mainPanel.add(new JScrollPane(txtOutput), BorderLayout.CENTER);

        add(mainPanel);

        // ===== Events =====
        btnAdd.addActionListener(e -> addCustomer());
        btnClear.addActionListener(e -> clearFields());
        btnSearch.addActionListener(e -> searchCustomer());
    }

    private void addCustomer() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String email = txtEmail.getText();
            String phone = txtPhone.getText();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                throw new Exception();
            }

            Customer customer = new Customer(id, name, email, phone);
            service.addCustomer(customer);

            displayCustomers();

            JOptionPane.showMessageDialog(this, "Customer Added Successfully");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    private void displayCustomers() {
        txtOutput.setText("=== Customers List ===\n\n");
        for (Customer c : service.getAllCustomers()) {
            txtOutput.append(c.toString());
            txtOutput.append("\n----------------------------\n");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
    }

    // ===== Linear Search Event =====
    private void searchCustomer() {
        try {
            int id = Integer.parseInt(txtSearchId.getText());
            Customer result = service.searchCustomerById(id);

            if (result != null) {
                txtOutput.setText("=== Search Result ===\n\n");
                txtOutput.append(result.toString());
            } else {
                txtOutput.setText("Customer with ID " + id + " not found.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid ID!");
        }
    }

    // ===== Main Method =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new CustomerProfileCIMS().setVisible(true)
              
        );
    }
}