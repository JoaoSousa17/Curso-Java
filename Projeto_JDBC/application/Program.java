package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import db.DB;
import db.DbException;

public class Program {
    public static void main(String[] args) {
        /*Connection conn = null;
        Statement st = null;
        ResultSet rs = null;

        try{
            conn = DB.getConnection();
            st = conn.createStatement();
            rs = st.executeQuery("SELECT * FROM department");

            while(rs.next()){
                System.out.println(rs.getInt("Id") + ", " + rs.getString("Name"));
            }
        } catch(SQLException e){
            throw new DbException(e.getMessage());
        } finally {
            try {
                if(rs != null) rs.close();
                if(st != null) st.close();
                DB.closeConnection();
            } catch(SQLException e){
                throw new DbException(e.getMessage());
            }
        }*/

            Connection conn = null;
            PreparedStatement st = null;
            try{
                conn = DB.getConnection();
                st = conn.prepareStatement("INSERT INTO seller (Name, Email, BirthDate, BaseSalary, DepartmentId) VALUES(?, ?, ?, ?, ?)");

                st.setString(1, "Carl Purple");
                st.setString(2, "carl@gmail.com");
                st.setDate(3, java.sql.Date.valueOf("1985-04-22"));
                st.setDouble(4, 3000.0);
                st.setInt(5, 4);
                int rowsAffected = st.executeUpdate();
                System.out.println("Rows affected: " + rowsAffected);
            } catch(SQLException e){
                throw new DbException(e.getMessage());
            } finally {
                DB.closeConnection();

            }
    }
}
