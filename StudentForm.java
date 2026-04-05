/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package studentform;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
/**
/**
 *
 * @author LENOVO
 */
public class StudentForm {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        JFrame studentForm = new JFrame("Students");
        studentForm.setSize(new Dimension(800,500));
        studentForm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        String url = "jdbc:sqlserver://localhost:1433;databaseName=iul;encrypt=false;";
        String username = "sa";
        String password = "YOUR PASSWORD HERE";
        
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JPanel leftPanel = new JPanel();
        leftPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        mainPanel.add(leftPanel, gbc);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.8;
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new GridBagLayout());
        rightPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
        mainPanel.add(rightPanel, gbc);
        
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.anchor = GridBagConstraints.NORTHWEST;
        
        leftPanel.add(new JLabel("ID"));
        JTextField txtSearchId = new JTextField(10);
        txtSearchId.setMaximumSize(new Dimension(250, 20));
        leftPanel.add(txtSearchId);
        
        leftPanel.add(new JLabel(" "));
        leftPanel.add(new JLabel("Name"));
        JTextField txtSearchName = new JTextField(10);
        txtSearchName.setMaximumSize(new Dimension(250, 20));
        leftPanel.add(txtSearchName);
        
        leftPanel.add(new JLabel(" "));
        leftPanel.add(new JLabel("Mobile"));
        JTextField txtSearchMobile = new JTextField(10);
        txtSearchMobile.setMaximumSize(new Dimension(250, 20));
        leftPanel.add(txtSearchMobile);
        
        leftPanel.add(new JLabel(" "));
        leftPanel.add(new JLabel("Phone"));
        JTextField txtSearchPhone = new JTextField(10);
        txtSearchPhone.setMaximumSize(new Dimension(250, 20));
        leftPanel.add(txtSearchPhone);
        
        leftPanel.add(new JLabel(" "));
        leftPanel.add(new JLabel("Email"));
        JTextField txtSearchEmail = new JTextField(10);
        txtSearchEmail.setMaximumSize(new Dimension(250, 20));
        leftPanel.add(txtSearchEmail);
        
        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        
        gbc2.gridx = 0;
        gbc2.gridy = 0;
        gbc2.gridwidth = 3;
        gbc2.weightx = 1;
        gbc2.weighty = 1;
        gbc2.fill = GridBagConstraints.BOTH;
        rightPanel.add(scrollPane, gbc2);
        
        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(e -> {
        
        String name = txtSearchName.getText();
        String phone = txtSearchPhone.getText();
        String mobile = txtSearchMobile.getText();
        String email = txtSearchEmail.getText();

        if (name.isEmpty() || mobile.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(studentForm,
                    "Please fill ALL the fields");
            return;
        }
        
        try {
            Connection conn = DriverManager.getConnection(url, username, password);

            String insertSql =
                    "INSERT INTO student (name, phone, mobile, email) " +
                    "VALUES (?, ?, ?, ?)";

        java.sql.PreparedStatement ps = conn.prepareStatement(insertSql);
        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, mobile);
        ps.setString(4, email);

        ps.executeUpdate();
        model.addRow(new Object[]{name, phone, mobile, email});

        conn.close();
        txtSearchName.setText("");
        txtSearchPhone.setText("");
        txtSearchMobile.setText("");
        txtSearchEmail.setText("");

        JOptionPane.showMessageDialog(studentForm,
                "Student added successfully");

    }catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(studentForm,
                "Database error");
    }
});
         
        GridBagConstraints gbcBtn = new GridBagConstraints();
        gbcBtn.gridx = 0;
        gbcBtn.gridy = 1;
        gbcBtn.anchor = GridBagConstraints.WEST;
        gbcBtn.insets = new Insets(5,5,5,5);
        rightPanel.add(btnAdd, gbcBtn);
        
        JButton btnDelete = new JButton("Delete");
        btnDelete.addActionListener(e -> {

        String id = txtSearchId.getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(studentForm,
                    "Please enter ID");
        return;
    }

        try {
            Connection conn = DriverManager.getConnection(url, username, password);

            String deleteSql = "DELETE FROM student WHERE id = ?";

            java.sql.PreparedStatement ps = conn.prepareStatement(deleteSql);

            ps.setInt(1, Integer.parseInt(id));

            int rows = ps.executeUpdate();

            conn.close();

        if (rows > 0) {
            JOptionPane.showMessageDialog(studentForm,"Student deleted successfully");
            loadTable(model, url, username, password);
        } else {
            JOptionPane.showMessageDialog(studentForm,"ID not found");
        }

        txtSearchId.setText("");

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(studentForm,
                ex.getMessage());
    }
});
        

        GridBagConstraints gbcDel = new GridBagConstraints();
        gbcDel.gridx = 1;
        gbcDel.gridy = 1 ;
        gbcDel.anchor = GridBagConstraints.WEST;
        gbcDel.insets = new Insets(5,5,5,5);
        rightPanel.add(btnDelete, gbcDel);
        
        JButton btnUpdate = new JButton("Update");
        btnUpdate.addActionListener(e -> {
        String id = txtSearchId.getText();
        String name = txtSearchName.getText();
        String phone = txtSearchPhone.getText();
        String mobile = txtSearchMobile.getText();
        String email = txtSearchEmail.getText();
        if(id.isEmpty() || name.isEmpty() || phone.isEmpty() || mobile.isEmpty() || email.isEmpty()){
            JOptionPane.showMessageDialog(studentForm,"Please fill all fields");
        return;
    }

    try {
        Connection conn = DriverManager.getConnection(url, username, password);

        String sql = "UPDATE student SET name=?, phone=?, mobile=?, email=? WHERE id=?";
        java.sql.PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, mobile);
        ps.setString(4, email);
        ps.setInt(5, Integer.parseInt(id));

        int rows = ps.executeUpdate();
        conn.close();

        if(rows > 0){
            JOptionPane.showMessageDialog(studentForm,"Student updated successfully");
            loadTable(model, url, username, password);
        } else {
            JOptionPane.showMessageDialog(studentForm,"ID not found");
        }
        txtSearchId.setText("");
        txtSearchName.setText("");
        txtSearchPhone.setText("");
        txtSearchMobile.setText("");
        txtSearchEmail.setText("");

    } catch(SQLException ex){
        ex.printStackTrace();
        JOptionPane.showMessageDialog(studentForm, ex.getMessage());
    }
});

        GridBagConstraints gbcUp = new GridBagConstraints();
        gbcUp.gridx = 2;
        gbcUp.gridy = 1;
        gbcUp.anchor = GridBagConstraints.WEST;
        gbcUp.insets = new Insets(5,5,5,5);
        rightPanel.add(btnUpdate, gbcUp);
        
        try{
            Connection conn = DriverManager.getConnection(url, username, password);
            String sql = "select name, phone, mobile, email from student";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            ResultSetMetaData rsmd = rs.getMetaData();
            int colCount = rsmd.getColumnCount();
            
            for(int i = 1; i <= colCount; i++){
                model.addColumn(rsmd.getColumnName(i));
            }
            while (rs.next()){
                Object[] row = new Object[colCount];
                for(int i = 0; i<colCount; i++){
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
            conn.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        studentForm.add(mainPanel);
        studentForm.setVisible(true);
    }
     static void loadTable(DefaultTableModel model, String url, String username, String password){
        model.setRowCount(0);
        try{
            Connection conn = DriverManager.getConnection(url, username, password);
            String sql = "SELECT name, phone, mobile, email FROM student";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("mobile"),
                        rs.getString("email")
                });
            }
            conn.close();
        } catch(SQLException ex){
            ex.printStackTrace();
        }
    }
}
