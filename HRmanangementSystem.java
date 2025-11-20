import java.util.*;
import java.sql.*;
import java.io.*;

class DB {
    static String dburl = "jdbc:mysql://localhost:3306/hr";
    static String dbuser = "root";
    static String dbpass = "";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(dburl, dbuser, dbpass);
    }
}

class Employee {
    int EId;
    String Name;
    double Experience;
    String Position;
    double Salary;
    int Points;

    public Employee(int EId, String Name, double Experience, String Position, double Salary, int Points) {
        this.EId = EId;
        this.Name = Name;
        this.Experience = Experience;
        this.Position = Position;
        this.Salary = Salary;
        this.Points = Points;
    }
}

class Review {
    int RId;
    int Employee_Id;
    String Review;

    public Review(int RId, int Employee_Id, String Review) {
        this.RId = RId;
        this.Employee_Id = Employee_Id;
        this.Review = Review;
    }
}

class EmployeeService {

    static Scanner sc = new Scanner(System.in);
    static Connection con;
    static Statement s;

    public static void addEmployee() throws Exception {

        while (true) {
            System.out.println("-----------------------------");
            System.out.println("1.add Employee");
            System.out.println("2.exit");
            System.out.println("-------------------------------");
            System.out.print("Enter your choice : ");
            int Choice = sc.nextInt();
            sc.nextLine();

            con = DB.getConnection();
            s = con.createStatement();

            switch (Choice) {

                case 1:
                    System.out.print("Enter Employee Id : ");
                    int Eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee Name : ");
                    String Ename = sc.nextLine();
                    System.out.print("Enter Employee work Experience : ");
                    double Eexperience = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Employee Position : ");
                    String Eposition = sc.nextLine();
                    System.out.print("Enter Employee Salary : ");
                    double Esalary = sc.nextDouble();
                    System.out.print("Enter Employee work Points : ");
                    int Epoints = sc.nextInt();
                    sc.nextLine();

                    String query2 = "insert into Employees values (?,?,?,?,?,?)";
                    PreparedStatement ps1 = con.prepareStatement(query2);

                    ps1.setInt(1, Eid);
                    ps1.setString(2, Ename);
                    ps1.setDouble(3, Eexperience);
                    ps1.setString(4, Eposition);
                    ps1.setDouble(5, Esalary);
                    ps1.setInt(6, Epoints);

                    int r = ps1.executeUpdate();
                    if (r > 0) {
                        System.out.println("Employee added sucussefully");
                    } else {
                        System.out.println("failed");
                    }
                    break;

                case 2:
                    return;

                default:
                    System.out.println("Enter valid choice...");
                    break;
            }
        }
    }

    public static void DeleteEmployee() throws Exception {

        boolean b = true;
        con = DB.getConnection();
        s = con.createStatement();

        while (b) {

            System.out.println("-------------------");
            System.out.println("1. Delete Employee data");
            System.out.println("2. see delete Employee data");
            System.out.println("3. exit");
            System.out.println("-----------------------");

            System.out.print("Enter your choice : ");
            int resignChoice = sc.nextInt();

            switch (resignChoice) {
                case 1:
                    System.out.print("Enter EId of resigned Employee : ");
                    int resignId = sc.nextInt();

                    String query3 = "select * from Employees where EId =" + resignId;

                    ResultSet result1 = s.executeQuery(query3);

                    if (result1.next()) {
                        String query4 = "Delete from Employees where EId =" + resignId;

                        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\DeleteEmployees.txt", true));

                        bw.write(result1.getInt(1) + " , " + result1.getString(2) + " , " + result1.getDouble(3) + " , "
                                + result1.getString(4) + " , " + result1.getDouble(5) + " , " + result1.getInt(6));
                        bw.newLine();
                        bw.close();
                        System.out.println((s.executeUpdate(query4) > 0) ? "Employee Resigned successfully"
                                : "Sorry Employee data not deleted");

                    } else {
                        System.out.println("Sorry id not found in database");
                    }
                    break;

                case 2:
                    BufferedReader br1 = new BufferedReader(new FileReader("D:\\DeleteEmployees.txt"));

                    String read = br1.readLine();

                    while (read != null) {
                        System.out.print(read);
                        System.out.println();
                        read = br1.readLine();
                    }
                    br1.close();
                    break;

                case 3:
                    b = false;
                    break;

                default:
                    System.out.println("Invalid input...");
                    break;
            }
        }
    }

    class Node {
        Employee E;
        Node left;
        Node right;

        public Node(Employee E) {
            this.E = E;
        }
    }

    Node root = null;

    public static void incrementSalary() throws Exception {

        EmployeeService Es = new EmployeeService();
        con = DB.getConnection();
        s = con.createStatement();

        String query5 = "select * from Employees";
        PreparedStatement ps = con.prepareStatement(query5);

        ResultSet result = ps.executeQuery();

        int Employee_count = 0;
        boolean b = result.next();

        while (b) {
            Employee_count++;
            Es.addInBST(new Employee(result.getInt(1), result.getString(2), result.getDouble(3), result.getString(4),
                    result.getDouble(5), result.getInt(6)));
            b = result.next();
        }

        List<Employee> al = new ArrayList<>();
        Es.reversedList(Es.root, al);

        String query6 = "update Employees set eSalary = eSalary + ? where EId = ?";
        PreparedStatement ps1 = con.prepareStatement(query6);

        int temp_count = Employee_count;

        for (Employee temp : al) {
            int per = (temp_count * 100) / Employee_count;

            if (per >= 90) {
                ps1.setDouble(1, 35000);
                ps1.setInt(2, temp.EId);
            } else if (per >= 80 && per < 90) {
                ps1.setDouble(1, 25000);
                ps1.setInt(2, temp.EId);
            } else if (per >= 70 && per < 80) {
                ps1.setDouble(1, 20000);
                ps1.setInt(2, temp.EId);
            } else if (per >= 60 && per < 70) {
                ps1.setDouble(1, 17000);
                ps1.setInt(2, temp.EId);
            } else if (per >= 50 && per < 60) {
                ps1.setDouble(1, 11000);
                ps1.setInt(2, temp.EId);
            } else {
                ps1.setDouble(1, 10000);
                ps1.setInt(2, temp.EId);
            }
            int r = ps1.executeUpdate();
            if (r > 0) {
                System.out.println("Salary updated for Employee ID: " + temp.EId);
            } else {
                System.out.println("No update occurred for Employee ID: " + temp.EId);
            }
            temp_count--;

        }
    }

    void addInBST(Employee tempE) {

        Node n = new Node(tempE);

        if (root == null) {
            root = n;
        } else {
            Node temp = root;

            boolean b = true;

            while (b) {
                if (tempE.Points > temp.E.Points && temp.right != null) {
                    temp = temp.right;
                } else if (tempE.Points < temp.E.Points && temp.left != null) {
                    temp = temp.left;
                } else {
                    b = false;
                }
            }
            if (tempE.Points > temp.E.Points) {
                temp.right = n;
            } else {
                temp.left = n;
            }
        }
    }

    void reversedList(Node root, List<Employee> al) {
        if (root != null) {
            reversedList(root.right, al);
            al.add(root.E);
            reversedList(root.left, al);
        }
    }

    public static void Reviews() throws Exception {

        con = DB.getConnection();
        s = con.createStatement();

        boolean b = true;

        while (b) {

            System.out.println("------------------");
            System.out.println("1.add review");
            System.out.println("2.see review");
            System.out.println("3.exit");
            System.out.println("---------------------");

            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee Id : ");
                    int rEid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee review : ");
                    String review = sc.nextLine();

                    String query7 = "insert into EmployeeReview (Eid, Ereview) values (?,?)";
                    PreparedStatement ps = con.prepareStatement(query7);

                    ps.setInt(1, rEid);
                    ps.setString(2, review);

                    ps.executeUpdate();
                    System.out.println("Review added successfully");
                    break;

                case 2:
                    String query8 = "select * from EmployeeReview";
                    ResultSet result1 = s.executeQuery(query8);

                    while (result1.next()) {
                        System.out.println("Employee Id : " + result1.getInt(2));
                        System.out.println("Review : " + result1.getString(3));
                        System.out.println();
                    }
                    break;

                case 3:
                    b = false;
                    break;

                default:
                    System.out.println("Enter valid input");
                    break;
            }
        }
    }

    public static void updateData() throws Exception {

        boolean b = true;
        con = DB.getConnection();
        s = con.createStatement();
        String query9;

        while (b) {

            System.out.println("-----------------------------------");
            System.out.println("1. Update Employee Experience");
            System.out.println("2. Update Employee Position");
            System.out.println("3. Update Employee Work Points");
            System.out.println("4. exit");
            System.out.println("-------------------------------------");

            System.out.print("Enter your choice : ");
            int uchoice = sc.nextInt();

            System.out.print("Enter id of Employee : ");
            int Uid = sc.nextInt();
            sc.nextLine();

            switch (uchoice) {
                case 1:
                    System.out.print("Enter new Experience : ");
                    double Uexperience = sc.nextDouble();
                    sc.nextLine();

                    query9 = "{call updateExperience(?,?)}";
                    CallableStatement cst = con.prepareCall(query9);
                    cst.setInt(1, Uid);
                    cst.setDouble(2, Uexperience);

                    int r = cst.executeUpdate();
                    if (r > 0) {
                        System.out.println("Data Updated Successfully");
                    } else {
                        System.out.println("Updation Failed");
                    }
                    break;

                case 2:
                    System.out.print("Enter new Position : ");
                    String Uposition = sc.nextLine();

                    query9 = "{call updatePosition(?,?)}";
                    CallableStatement cst1 = con.prepareCall(query9);
                    cst1.setInt(1, Uid);
                    cst1.setString(2, Uposition);

                    int r1 = cst1.executeUpdate();
                    if (r1 > 0) {
                        System.out.println("Data Updated Successfully");
                    } else {
                        System.out.println("Updation Failed");
                    }
                    break;

                case 3:
                    System.out.print("Enter new Experience : ");
                    int Uworkpoints = sc.nextInt();
                    sc.nextLine();

                    query9 = "{call updateWorkPoints(?,?)}";
                    CallableStatement cst2 = con.prepareCall(query9);
                    cst2.setInt(1, Uid);
                    cst2.setDouble(2, Uworkpoints);

                    int r2 = cst2.executeUpdate();
                    if (r2 > 0) {
                        System.out.println("Data Updated Successfully");
                    } else {
                        System.out.println("Updation Failed");
                    }
                    break;

                case 4:
                    b = false;
                    break;

                default:
                    System.out.println("Enter valid choice");
                    break;
            }

        }
    }

    public static void attendance() throws Exception {

        con = DB.getConnection();
        s = con.createStatement();

        boolean b = true;
        while (b) {

            System.out.println("----------------------");
            System.out.println("1. mark the Attendance");
            System.out.println("2. See Attendance");
            System.out.println("3. Exit");
            System.out.println("-------------------------");

            System.out.print("Enter your choice : ");
            int attendanceChoice = sc.nextInt();

            switch (attendanceChoice) {
                case 1:
                    System.out.print("Enter Employee Id : ");
                    int Eid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee Name : ");
                    String Ename = sc.nextLine();
                    System.out.print("Enter Attendance Date (yyyy-mm-dd) : ");
                    String Edate = sc.nextLine();
                    System.out.print("Is Employee Present (yes/no): ");
                    String attendance = sc.nextLine();

                    String query9 = "insert into Attendance values (?,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(query9);

                    ps.setInt(1, Eid);
                    ps.setString(2, Ename);
                    ps.setString(3, Edate);
                    ps.setString(4, attendance);
                    int r = ps.executeUpdate();
                    if (r > 0) {
                        System.out.println("Attendance marked successfully");
                    } else {
                        System.out.println("not marked");
                    }
                    break;
                case 2:
                    String query8 = "select * from attendance";
                    ResultSet rs1 = s.executeQuery(query8);

                    while (rs1.next()) {

                        System.out.println("Employee Id : " + rs1.getInt(1));
                        System.out.println("Name : " + rs1.getString(2));
                        System.out.println("date of attendance: " + rs1.getString(3));
                        System.out.println("employee present: " + rs1.getString(4));
                        System.out.println();
                        System.out.println("**********");
                    }

                    break;

                case 3:
                    b = false;
                    break;

                default:
                    System.out.println("Invalid input...");
                    break;
            }
        }
    }

    public static void fetchEmployeeData() throws Exception {

        con = DB.getConnection();
        s = con.createStatement();

        System.out.print("Enter Employee Id : ");
        int Eid = sc.nextInt();

        String query = "select * from Employees where EId = " + Eid;
        ResultSet rs = s.executeQuery(query);

        if (rs.next()) {
            System.out.println("Employee ID: " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Experience: " + rs.getDouble(3));
            System.out.println("Position: " + rs.getString(4));
            System.out.println("Salary: " + rs.getDouble(5));
            System.out.println("Points: " + rs.getInt(6));
        } else {
            System.out.println("Employee not found.");
        }
    }
}

public class HRmanangementSystem {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        int choice;
        do {
            System.out.println();
            System.out.println(" 1.   Add Employees");
            System.out.println(" 2.   Delete Employee");
            System.out.println(" 3.   Increment Salary");
            System.out.println(" 4.   Reviews for Employee");
            System.out.println(" 5.   Update Employee Data");
            System.out.println(" 6.   Fetch Employee Data");
            System.out.println(" 7.   Attendace of Employee");
            System.out.println(" 8.   Exist");
            System.out.println();

            System.out.print("Enter your choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    EmployeeService.addEmployee();
                    break;

                case 2:
                    EmployeeService.DeleteEmployee();
                    break;

                case 3:
                    EmployeeService.incrementSalary();
                    break;

                case 4:
                    EmployeeService.Reviews();
                    break;

                case 5:
                    EmployeeService.updateData();
                    break;

                case 6:
                    EmployeeService.fetchEmployeeData();
                    break;

                case 7:
                    EmployeeService.attendance();
                    break;

                case 8:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Enter valid choice!..");
                    break;
            }

        } while (choice != 8);

    }
}
