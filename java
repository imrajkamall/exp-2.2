import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Student implements Serializable {
    int id;
    String name;
    double gpa;

    Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", GPA: " + gpa);
    }
}

class Employee implements Serializable {
    String name, designation;
    int id;
    double salary;

    Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary);
    }
}

public class Main {
    static final String EMP_FILE = "employees.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Combined Java Program ===");
            System.out.println("1. Sum of Integers (Autoboxing/Unboxing)");
            System.out.println("2. Serialize/Deserialize Student");
            System.out.println("3. Employee Menu Application");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    sumOfIntegers(sc);
                    break;
                case 2:
                    studentSerialization(sc);
                    break;
                case 3:
                    employeeMenu(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void sumOfIntegers(Scanner sc) {
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter numbers (type 'done' to finish):");
        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) break;
            try {
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Try again.");
            }
        }
        sc.nextLine();
        int sum = 0;
        for (Integer n : numbers) sum += n;
        System.out.println("Sum of numbers: " + sum);
    }

    static void studentSerialization(Scanner sc) {
        int id;
        while (true) {
            System.out.print("Enter Student ID: ");
            try {
                id = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        double gpa;
        while (true) {
            System.out.print("Enter GPA: ");
            try {
                gpa = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid GPA.");
            }
        }

        Student student = new Student(id, name, gpa);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            oos.writeObject(student);
            System.out.println("Student object serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student deserializedStudent = (Student) ois.readObject();
            System.out.println("Deserialized Student Details:");
            deserializedStudent.display();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    static void employeeMenu(Scanner sc) {
        while (true) {
            System.out.println("\nEmployee Menu:");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void addEmployee(Scanner sc) {
        int id;
        while (true) {
            System.out.print("Enter ID: ");
            try {
                id = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Designation: ");
        String des = sc.nextLine();

        double salary;
        while (true) {
            System.out.print("Enter Salary: ");
            try {
                salary = Double.parseDouble(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid salary.");
            }
        }

        Employee emp = new Employee(id, name, des, salary);
        ArrayList<Employee> employees = readEmployees();
        employees.add(emp);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EMP_FILE))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Employee added successfully.");
    }

    static void displayEmployees() {
        ArrayList<Employee> employees = readEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee e : employees) e.display();
        }
    }

    @SuppressWarnings("unchecked")
    static ArrayList<Employee> readEmployees() {
        ArrayList<Employee> employees = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EMP_FILE))) {
            employees = (ArrayList<Employee>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
        }
        return employees;
    }
}
