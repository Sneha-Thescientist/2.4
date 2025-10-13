import java.sql.*;
import java.util.*;

// ======================================================
// Main class (contains all menus for Part a, b, and c)
// ======================================================
public class JDBC_Applications {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainChoice;

        do {
            System.out.println("\n==================== JDBC APPLICATIONS ====================");
            System.out.println("1. Part A - Fetch Employee Data");
            System.out.println("2. Part B - Product CRUD Operations");
            System.out.println("3. Part C - Student Management (MVC)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            mainChoice = sc.nextInt();

            switch (mainChoice) {
                case 1:
                    fetchEmployeeData();
                    break;
                case 2:
                    productCRUD();
                    break;
                case 3:
                    StudentApp.run();
                    break;
                case 4:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (mainChoice != 4);

        sc.close();
    }

    // ======================================================
    // PART (a): Fetch Employee Data
    // ======================================================
    public static void fetchEmployeeData() {
        String url = "jdbc:mysql://localhost:3306/CompanyDB";
        String user = "root";
        String password = "your_password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Employee");

            System.out.println("\nEmpID\tName\tSalary");
            System.out.println("-----------------------------");
            while (rs.next()) {
                System.out.println(rs.getInt("EmpID") + "\t" + rs.getString("Name") + "\t" + rs.getDouble("Salary"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ======================================================
    // PART (b): Product CRUD with Transactions
    // ======================================================
    public static void productCRUD() {
        String url = "jdbc:mysql://localhost:3306/ShopDB";
        String user = "root";
        String password = "your_password";
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            con.setAutoCommit(false); // enable transaction control

            int choice;
            do {
                System.out.println("\n==== Product Management ====");
                System.out.println("1. Insert Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product Price");
                System.out.println("4. Delete Product");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ProductID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter ProductName: ");
                        String name = sc.next();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        PreparedStatement ps = con.prepareStatement("INSERT INTO Product VALUES (?,?,?,?)");
                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setDouble(3, price);
                        ps.setInt(4, qty);
                        ps.executeUpdate();
                        con.commit();
                        System.out.println("✅ Product Added Successfully!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM Product");
                        System.out.println("\nProductID\tName\tPrice\tQuantity");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getDouble(3) + "\t" + rs.getInt(4));
                        }
                        break;

                    case 3:
                        System.out.print("Enter ProductID to update: ");
                        int pid = sc.nextInt();
                        System.out.print("Enter new Price: ");
                        double newPrice = sc.nextDouble();
                        PreparedStatement psu = con.prepareStatement("UPDATE Product SET Price=? WHERE ProductID=?");
                        psu.setDouble(1, newPrice);
                        psu.setInt(2, pid);
                        int updated = psu.executeUpdate();
                        if (updated > 0) {
                            con.commit();
                            System.out.println("✅ Product Updated Successfully!");
                        } else {
                            con.rollback();
                            System.out.println("❌ Product ID not found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter ProductID to delete: ");
                        int delID = sc.nextInt();
                        PreparedStatement psd = con.prepareStatement("DELETE FROM Product WHERE ProductID=?");
                        psd.setInt(1, delID);
                        int deleted = psd.executeUpdate();
                        if (deleted > 0) {
                            con.commit();
                            System.out.println("✅ Product Deleted Successfully!");
                        } else {
                            con.rollback();
                            System.out.println("❌ Product ID not found!");
                        }
                        break;
                }
            } while (choice != 5);

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// ======================================================
// PART (c): Student Management using MVC
// ======================================================

// ---------- Model ----------
class Student {
    private int studentID;
    private String name;
    private String department;
    private double marks;

    public Student(int studentID, String name, String department, double marks) {
        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentID() { return studentID; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }
}

// ---------- Controller ----------
class StudentDAO {
    private Connection con;

    public StudentDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/CollegeDB", "root", "your_password");
    }

    public void addStudent(Student s) throws Exception {
        PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?,?,?,?)");
        ps.setInt(1, s.getStudentID());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());
        ps.executeUpdate();
        System.out.println("✅ Student Added Successfully!");
    }

    public void viewStudents() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM Student");
        System.out.println("\nID\tName\tDepartment\tMarks");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3) + "\t" + rs.getDouble(4));
        }
    }

    public void updateMarks(int id, double marks) throws Exception {
        PreparedStatement ps = con.prepareStatement("UPDATE Student SET Marks=? WHERE StudentID=?");
        ps.setDouble(1, marks);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("✅ Student Marks Updated Successfully!");
    }

    public void deleteStudent(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement("DELETE FROM Student WHERE StudentID=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("✅ Student Deleted Successfully!");
    }
}

// ---------- View ----------
class StudentApp {
    public static void run() {
        try {
            Scanner sc = new Scanner(System.in);
            StudentDAO dao = new StudentDAO();
            int choice;

            do {
                System.out.println("\n===== Student Management =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Marks");
                System.out.println("4. Delete Student");
                System.out.println("5. Back to Main Menu");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Name: ");
                        String name = sc.next();
                        System.out.print("Enter Department: ");
                        String dept = sc.next();
                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();
                        dao.addStudent(new Student(id, name, dept, marks));
                        break;

                    case 2:
                        dao.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID to update: ");
                        int uid = sc.nextInt();
                        System.out.print("Enter new Marks: ");
                        double newMarks = sc.nextDouble();
                        dao.updateMarks(uid, newMarks);
                        break;

                    case 4:
                        System.out.print("Enter Student ID to delete: ");
                        int did = sc.nextInt();
                        dao.deleteStudent(did);
                        break;
                }
            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
