/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programming2project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.DefaultListModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author USER
 */
public class manegeDB {

    private static final String connectionString = "jdbc:mysql://localhost:3306/project?user=root&password=1234";
    
    //add signUpCustomer 
    public static boolean addcustomer(String nameSurname, String gmail, String password, String gender, String number) {
        boolean rvalue = true;
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query = "INSERT INTO customerinfos(nameSurname, gmail, password, gender, number) "
                    + "VALUES('" + nameSurname + "','" + gmail + "','" + password + "','" + gender + "','" + number + "')";

            stmt.executeUpdate(query);
            conn.close();
        } catch (SQLException ex) {
            rvalue = false;
            System.out.println(" error:" + ex.getMessage());
        }
        return rvalue;
    }
  //search sign_customer->sgin in-2in1 search and get  
   public static String searchByGmail(String gmail,String password) {     
        Connection conn = null;
        ResultSet rs=null;
         String customerName = null; 
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query ="SELECT nameSurname FROM customerinfos WHERE gmail = '" + gmail +"' AND password = '" + password + "'";
            rs=stmt.executeQuery(query);
            if(rs.next()){//eger bir data varsa sunu yap
             customerName = rs.getString("nameSurname");
            }
            conn.close();
        } catch (SQLException ex) {
            System.out.println(" error:" + ex.getMessage());
        }
        return customerName;
    } 
   
   //add->adminpage
   public static boolean addProduct(String ProductName, int NumberOfInstallment, double TotalAmount, double InstallmentAmount) {
        boolean rvalue = true;
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query = "INSERT INTO adminpage (ProductName, NumberOfInstallments, TotalAmount, InstallmentAmount) "
                   +"VALUES('" + ProductName + "', " + NumberOfInstallment + ", " + TotalAmount + ", " + InstallmentAmount + ")";
            stmt.executeUpdate(query);
            conn.close();
        } catch (SQLException ex) {
            rvalue = false;
            System.out.println(" error:" + ex.getMessage());
        }
        return rvalue;
   }
    
   //refresh->adminpage
    public static ResultSet RefreshData(DefaultTableModel table) {
       
        Connection conn = null;
        ResultSet rs=null;
         table.setRowCount(0);//عندما تريد إزالة جميع البيانات الموجودة في الجدول قبل اعاده التحميل
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query ="SELECT * FROM adminpage" ;
            rs=stmt.executeQuery(query);
            while(rs.next()){//eger bir data varsa sunu yap
                 int id = rs.getInt("id");
                String name = rs.getString("ProductName");
                int number  = rs.getInt("NumberOfInstallments");
                Double total=rs.getDouble("TotalAmount");
                Double installmentAmount =rs.getDouble("InstallmentAmount");
                table.addRow(new Object[]{id,name,number,total,installmentAmount});//object because verious datatype
            }
            conn.close();
        } catch (SQLException ex) {
            System.out.println(" error:" + ex.getMessage());
        }
        return rs;
    }
    //update->admin page
     public static boolean updateProduct(int id,String productName, int number, Double total,Double installmentAmount) {
        boolean rvalue = true;
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
             String query = "UPDATE adminpage SET ProductName='" + productName+"', NumberOfInstallments=" + number + ", TotalAmount=" + total+ ", InstallmentAmount=" + installmentAmount + " WHERE id=" + id;
            stmt.executeUpdate(query);
            conn.close();
        } catch (SQLException ex) {
            rvalue = false;
            System.out.println(" error:" + ex.getMessage());
        }
        return rvalue;
    }
     
/*error:Cannot delete or update a parent row: a foreign key constraint 
fails (project.customerinfos, CONSTRAINT id FOREIGN KEY (productId) REFERENCES adminpage (id))*/
        //delete->admin page
     public static boolean deleteProduct(int id) {
        boolean rvalue = true;
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
 String customerquery = "DELETE FROM customerinfos WHERE productId=" + id;
        stmt.executeUpdate(customerquery);
            String adminquery = "DELETE FROM adminpage WHERE id="+id;
            stmt.executeUpdate(adminquery);
            conn.close();
        } catch (SQLException ex) {
            rvalue = false;
            System.out.println(" error:" + ex.getMessage());
        }
        return rvalue;
    }
     //search->customerpage
     public static ResultSet ProductList(DefaultListModel list) {
       
        Connection conn = null;
        ResultSet rs=null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query ="SELECT ProductName,TotalAmount FROM adminpage" ;
            rs=stmt.executeQuery(query);
            while(rs.next()){
                String name = rs.getString("ProductName");
                Double total=rs.getDouble("TotalAmount");
            list.addElement(name + " - " + total);
            }
            conn.close();
        } catch (SQLException ex) {
            System.out.println(" error:" + ex.getMessage());
        }
        return rs;
    }
     
      public static void comfort(String paymentmethod,int productid,String number){
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
            String query = "UPDATE customerinfos SET  paymentMethod='" + paymentmethod + "', productId=" + productid + " WHERE number='" + number+ "'";
            int rowsUpdated = stmt.executeUpdate(query);//عدد الأسطر التي تم تحديثها في قاعدة البيانات
            if (rowsUpdated > 0) {
                System.out.println("Product and payment method updated successfully!");
            }
            conn.close();
        } catch (SQLException ex) {
            System.out.println(" error:" + ex.getMessage());
        }
      }
      
     // هاخذ الاسم ابحث عن الايدي بتاعو علشان اخزنو في الداتابيس 
      public static int getProductIdByName(String productName) {//resualt set returns resultset type
    int productId = 0;
    Connection conn = null;
    ResultSet rs=null;
    try {
        conn = DriverManager.getConnection(connectionString);
        Statement stmt = conn.createStatement();
        String query = "SELECT id FROM adminpage WHERE ProductName ='"+productName+"'";
        rs=stmt.executeQuery(query);
        if (rs.next()) {
            productId = rs.getInt("id");
        }
        conn.close();
    } catch (SQLException ex) {
        System.out.println("Error: " + ex.getMessage());
    }
    return productId;
}

      public static String getCustomerNumberByName(String customerName) {     
          Connection conn = null;
    ResultSet rs = null;
    String customerNumber = null; 
    try {
        conn = DriverManager.getConnection(connectionString);
        Statement stmt = conn.createStatement();
        String query = "SELECT number FROM customerinfos WHERE nameSurname = '" + customerName + "'";
        rs = stmt.executeQuery(query);
        if (rs.next()) {
            customerNumber = rs.getString("number");
        }
        
        conn.close();
    } catch (SQLException ex) {
        System.out.println("Error: " + ex.getMessage());
    }
    return customerNumber;
}

      
//admin page
     public static ResultSet orderdeatails(DefaultTableModel table){
        Connection conn = null;
        ResultSet rs=null;
        try {
            conn = DriverManager.getConnection(connectionString);
            Statement stmt = conn.createStatement();
             String query = "SELECT nameSurname, number, paymentMethod, ProductName "
                     + "FROM customerinfos "
                     + "INNER JOIN adminpage ON customerinfos.productId = adminpage.id";//on تمثل شرط الربط
            rs=stmt.executeQuery(query);
            while(rs.next()){
               String c_name=rs.getString("nameSurname");
            String c_number=rs.getString("number");
            String c_paymentmethod= rs.getString("paymentMethod");
            String pro_name= rs.getString("productName");
             table.addRow(new Object[]{c_name,c_number,c_paymentmethod,pro_name});
            }
            conn.close();
        } catch (SQLException ex) {
            System.out.println(" error:" + ex.getMessage());
            
        }
        return rs; 
    }
}
