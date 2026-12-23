package empfile;

import java.io.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public void display() {
        System.out.println(id + "  " + name + "  " + department + "  " + salary);
    }
}

public class EmployeeFile {

    static void writeData() {
        Employee[] list = {
            new Employee(101, "Ravi", "IT", 25000),
            new Employee(102, "Sita", "HR", 30000),
            new Employee(102, "pushpa", "developer", 50000)
        };

        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("employee.dat"))) 
        {
            out.writeObject(list);
            System.out.println("Data written to file");
        } 
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void displayData() 
    {
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream("employee.dat")))
        {
            Employee[] list = (Employee[]) in.readObject();
            for (Employee e : list) {
                e.display();
            }
        } 
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        writeData();
        displayData();
    }
}