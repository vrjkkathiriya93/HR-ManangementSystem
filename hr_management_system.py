import mysql.connector
from mysql.connector import Error

class DB:
    dburl = "localhost"
    dbuser = "root"
    dbpass = ""
    dbname = "hr"

    @staticmethod
    def get_connection():
        try:
            connection = mysql.connector.connect(
                host=DB.dburl,
                user=DB.dbuser,
                password=DB.dbpass,
                database=DB.dbname
            )
            if connection.is_connected():
                return connection
        except Error as e:
            print(f"Error: {e}")
            return None

class Employee:
    def __init__(self, EId, Name, Experience, Position, Salary, Points):
        self.EId = EId
        self.Name = Name
        self.Experience = Experience
        self.Position = Position
        self.Salary = Salary
        self.Points = Points

class Review:
    def __init__(self, RId, Employee_Id, Review):
        self.RId = RId
        self.Employee_Id = Employee_Id
        self.Review = Review

class EmployeeService:
    @staticmethod
    def add_employee():
        connection = DB.get_connection()
        if connection:
            cursor = connection.cursor()
            while True:
                print("-----------------------------")
                print("1. Add Employee")
                print("2. Exit")
                print("-------------------------------")
                choice = input("Enter your choice: ")

                if choice == '1':
                    Eid = int(input("Enter Employee Id: "))
                    Ename = input("Enter Employee Name: ")
                    Eexperience = float(input("Enter Employee Work Experience: "))
                    Eposition = input("Enter Employee Position: ")
                    Esalary = float(input("Enter Employee Salary: "))
                    Epoints = int(input("Enter Employee Work Points: "))

                    query = "INSERT INTO Employees VALUES (%s, %s, %s, %s, %s, %s)"
                    cursor.execute(query, (Eid, Ename, Eexperience, Eposition, Esalary, Epoints))
                    connection.commit()
                    print("Employee added successfully")
                elif choice == '2':
                    break
                else:
                    print("Enter valid choice...")
            cursor.close()
            connection.close()

    @staticmethod
    def delete_employee():
        connection = DB.get_connection()
        if connection:
            cursor = connection.cursor()
            while True:
                print("-------------------")
                print("1. Delete Employee Data")
                print("2. See Deleted Employee Data")
                print("3. Exit")
                print("-----------------------")
                resign_choice = input("Enter your choice: ")

                if resign_choice == '1':
                    resignId = int(input("Enter EId of Resigned Employee: "))
                    query = "SELECT * FROM Employees WHERE EId = %s"
                    cursor.execute(query, (resignId,))
                    result = cursor.fetchone()

                    if result:
                        delete_query = "DELETE FROM Employees WHERE EId = %s"
                        cursor.execute(delete_query, (resignId,))
                        connection.commit()
                        print("Employee Resigned successfully")
                    else:
                        print("Sorry, ID not found in database")
                elif resign_choice == '3':
                    break
                else:
                    print("Invalid input...")
            cursor.close()
            connection.close()

    # Additional methods for increment_salary, reviews, update_data, attendance, and fetch_employee_data would be implemented similarly.

def main():
    while True:
        print("\n1. Add Employees")
        print("2. Delete Employee")
        print("3. Increment Salary")
        print("4. Reviews for Employee")
        print("5. Update Employee Data")
        print("6. Fetch Employee Data")
        print("7. Attendance of Employee")
        print("8. Exit")
        choice = input("Enter your choice: ")

        if choice == '1':
            EmployeeService.add_employee()
        elif choice == '2':
            EmployeeService.delete_employee()
        elif choice == '8':
            break
        else:
            print("Enter valid choice!")

if __name__ == "__main__":
    main()
