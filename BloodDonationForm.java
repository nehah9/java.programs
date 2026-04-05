import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class BloodDonationForm {

    public static Connection con;

    public static void main(String[] args) {

        try {
            // ===== Database Connection =====
            String dbURL = "jdbc:mysql://localhost:3306/swingdb";
            String dbUser = "root";
            String dbPassword = "root";   // change if needed

            con = DriverManager.getConnection(dbURL, dbUser, dbPassword);
            System.out.println("Database Connected Successfully");

            // ===== Frame =====
            JFrame frame = new JFrame("Blood Donation Form");
            frame.setSize(520, 470);
            frame.setLayout(null);
            frame.setResizable(false);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Font labelFont = new Font("Comic Sans MS", Font.BOLD, 16);
            Font buttonFont = new Font("Comic Sans MS", Font.BOLD, 22);

            // ===== Labels =====
            JLabel name = new JLabel("Donor Name:");
            name.setBounds(40, 40, 200, 30);
            name.setFont(labelFont);
            frame.add(name);

            JLabel age = new JLabel("Age:");
            age.setBounds(40, 90, 200, 30);
            age.setFont(labelFont);
            frame.add(age);

            JLabel blood = new JLabel("Blood Group:");
            blood.setBounds(40, 140, 200, 30);
            blood.setFont(labelFont);
            frame.add(blood);

            JLabel hb = new JLabel("Hemoglobin Level:");
            hb.setBounds(40, 190, 200, 30);
            hb.setFont(labelFont);
            frame.add(hb);

            JLabel contact = new JLabel("Contact Number:");
            contact.setBounds(40, 240, 200, 30);
            contact.setFont(labelFont);
            frame.add(contact);

            // ===== Text Fields =====
            JTextField tfName = new JTextField();
            tfName.setBounds(250, 40, 200, 30);
            frame.add(tfName);

            JTextField tfAge = new JTextField();
            tfAge.setBounds(250, 90, 200, 30);
            frame.add(tfAge);

            JTextField tfHb = new JTextField();
            tfHb.setBounds(250, 190, 200, 30);
            frame.add(tfHb);

            JTextField tfContact = new JTextField();
            tfContact.setBounds(250, 240, 200, 30);
            frame.add(tfContact);

            // ===== Combo Box =====
            String bloodGroups[] = {"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
            JComboBox<String> cbBlood = new JComboBox<>(bloodGroups);
            cbBlood.setBounds(250, 140, 200, 30);
            frame.add(cbBlood);

            // ===== Button =====
            JButton submit = new JButton("Submit");
            submit.setBounds(180, 320, 160, 45);
            submit.setFont(buttonFont);
            submit.setFocusable(false);
            frame.add(submit);

            submit.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    String n = tfName.getText().trim();
                    String a = tfAge.getText().trim();
                    String b = cbBlood.getSelectedItem().toString();
                    String h = tfHb.getText().trim();
                    String c = tfContact.getText().trim();

                    if (n.isEmpty() || a.isEmpty() || h.isEmpty() || c.isEmpty()) {
                        JOptionPane.showMessageDialog(frame,
                                "All fields are required",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (Integer.parseInt(a) < 18) {
                        JOptionPane.showMessageDialog(frame,
                                "Age must be 18 or above",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    insertDataToDB(n, a, b, h, c);

                    // Clear form
                    tfName.setText("");
                    tfAge.setText("");
                    tfHb.setText("");
                    tfContact.setText("");
                    cbBlood.setSelectedIndex(0);
                }
            });

            frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Insert Data Method =====
    public static void insertDataToDB(String n, String a, String b, String h, String c) {
        try {
            String sql = "INSERT INTO BLOOD_DONOR VALUES (?,?,?,?,?)";
            PreparedStatement pt = con.prepareStatement(sql);

            pt.setString(1, n);
            pt.setInt(2, Integer.parseInt(a));
            pt.setString(3, b);
            pt.setDouble(4, Double.parseDouble(h));
            pt.setString(5, c);

            pt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Donor Registered Successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

