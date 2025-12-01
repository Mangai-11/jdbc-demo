import java.sql.*;

public class Jdbcdemo {
    public static void main(String[] args) throws SQLException {
        batch();
    }
    public static void readrecord()  throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("select * from student");
        while (rs.next()) {
            System.out.println("Id is "+rs.getString(1));
            System.out.println("Name is "+rs.getString(2));
            System.out.println("Gpa is "+rs.getString(3));
        }
        conn.close();
    }

    public static void update()  throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";

        int id=5;


        String query="update student set st_name = 'hi' where st_id= 6";

        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        int rs = stmt.executeUpdate(query);
       System.out.println("Number of rows inserted is "+rs);
        conn.close();
    }

    public static void insertusingps()  throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";

        int id=6;
        String name="ji";
        double gpa=8.8;

        String query="insert into student values(?,?,?);";

        Connection conn = DriverManager.getConnection(url, user, password);
        PreparedStatement pst=conn.prepareStatement(query);
        pst.setInt(1,id);
        pst.setString(2,name);
        pst.setDouble(3,gpa);
        int rows=pst.executeUpdate();

        System.out.println("Number of rows inserted is "+rows);

        conn.close();
    }

    public static void sp() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";

        Connection conn = DriverManager.getConnection(url, user, password);
       CallableStatement cst= conn.prepareCall("{call getemp()}");
       ResultSet rs=cst.executeQuery();

        while (rs.next()) {
            System.out.println("Id is "+rs.getInt(1));
            System.out.println("Name is "+rs.getString(2));
            System.out.println("Gpa is "+rs.getBigDecimal(3));
        }

        conn.close();
    }

    public static void sp2() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";
        int id=3;

        Connection conn = DriverManager.getConnection(url, user, password);
        CallableStatement cst= conn.prepareCall("{call getnamesbyid(?,?)}");
        cst.setInt(1, id);
        cst.registerOutParameter(2, Types.VARCHAR);

        cst.executeUpdate();
      System.out.println("Name is "+cst.getString(2));
        conn.close();
    }

    public static void commit() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";

        String query1 = "update student set gpa=9.7 where s_id= 2";
        String query2 = "update student set gpa=8.7 where s_id= 3";
        Connection conn = DriverManager.getConnection(url, user, password);
        conn.setAutoCommit(false);
        Statement stmt = conn.createStatement();
        int rs = stmt.executeUpdate(query1);
        System.out.println("Number of rows inserted is " + rs);
        int rs1 = stmt.executeUpdate(query2);
        System.out.println("Number of rows inserted is " + rs1);

        if (rs > 0 && rs1 > 0)
            conn.commit();
        conn.close();
    }
    public static void batch() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "Mangai11.";

        String query1 = "update student set gpa=9.7 where s_id= 1";
        String query2 = "update student set gpa=8.7 where s_id= 2";
        String query3 = "update student set gpa=8.7 where s_id= 3";
        Connection conn = DriverManager.getConnection(url, user, password);
        conn.setAutoCommit(false);
        Statement stmt = conn.createStatement();
        stmt.addBatch(query1);
        stmt.addBatch(query2);
        stmt.addBatch(query3);

        int[] rs=stmt.executeBatch();

        for (int r : rs) {
          if(r>0)
              continue;
          else
              conn.rollback();

        }
        conn.commit();
        conn.close();
    }

}
