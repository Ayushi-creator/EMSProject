package com.ems.main;

import com.ems.exception.DuplicateEmployeeException;
import com.ems.exception.EmployeeNotFoundException;
import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.util.LoginManager;

import java.util.List;
import java.util.Scanner;

public class EMSApplication {
    private static EmployeeService service = new EmployeeService();
    private static Scanner scn = new Scanner(System.in);

    private static void performLogin() {
        System.out.print("Username: ");
        String username = scn.nextLine();
        System.out.println("Password");
        String password = scn.nextLine();
        if (LoginManager.isLogin(username, password)) {
            System.out.println("Login sucessfully Welcome " + LoginManager.getCurrentUser().getUsername() +
                    "( Role " + LoginManager.getCurrentUser().getRole() + " )");
        } else {
            System.out.println("Invalid credential");
        }
    }

    private static void showLoginMenu() {

        System.out.println("------------ EMS Login ------------");
        System.out.println("1. Login");
        System.out.println("2. Register Admin");
        System.out.println("3. Exit");

        System.out.print("Enter choice: ");
        int choice = scn.nextInt();
        scn.nextLine();

        switch (choice) {

            case 1:
                performLogin();
                break;

            case 2:
                registerAdmin();
                break;

            case 3:
                System.out.println("Exiting...");
                System.exit(0);

            default:
                System.out.println("Invalid choice");
        }
    }

    private static void registerAdmin() {

        System.out.print("Enter Admin Username: ");
        String username = scn.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = scn.nextLine();

        LoginManager.registerAdmin(username, password);
    }

    private static void showMainMenu() {
        System.out.println("==========Employee Management System===========");
        if (LoginManager.isAdmin()) {
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Logout");
            System.out.println("7. Exit");
        } else {
            System.out.println("1. View All Employees");
            System.out.println("2. Logout");
            System.out.println("3. Exit");
        }
        int choice = scn.nextInt();
        scn.nextLine();


        if (LoginManager.isAdmin()) {
            handleAdminMenu(choice);
        } else {
            handleUserMenu(choice);
        }

    }

    private static void handleAdminMenu(int choice) {
        switch (choice) {
            case 1:
                addEmployee();
                break;
            case 2:
                viewAllEmployees();
                break;
            case 3:
                searchEmployee();
                break;
            case 4:
                updateEmployee();
                break;
            case 5:
                deleteEmployee();
                break;
            case 6:
                LoginManager.logout();
                System.out.println("Logged out successfully!");
                break;
            case 7:
                System.out.println("System Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

    private static void handleUserMenu(int choice) {
        switch (choice) {
            case 1:
                viewAllEmployees();
                break;
            case 2:
                LoginManager.logout();
                System.out.println("Logged out successfully!");
                break;
            case 3:
                System.out.println("System Exiting...");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

    private static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = scn.nextInt();
            scn.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = scn.nextLine();

            System.out.print("Enter Department: ");
            String department = scn.nextLine();

            System.out.print("Enter Email: ");
            String email = scn.nextLine();

            System.out.print("Enter Salary: ");
            double salary = scn.nextDouble();
            scn.nextLine();

            System.out.print("Create Password: ");
            String password = scn.nextLine();

            Employee emp = new Employee(id, name, department, salary, email,password);
            service.addEmployee(emp);
            LoginManager.registerUser(name,password);
            System.out.println("Employee added with login account!");
        } catch (DuplicateEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewAllEmployees() {
        List<Employee> employees = service.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No Employee Found");
        }
        System.out.println("List of All Employees");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public static void searchEmployee() {
        System.out.println("Enter search Keyword");
        String Keyword = scn.nextLine();
        List<Employee> result = service.searchEmployee(Keyword);
        if (result.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            System.out.println("----------- Search Results -----------");
            for (Employee emp : result) {
                System.out.println(emp);
            }
        }

    }
    private static void updateEmployee() {
        try {
            System.out.print("Enter Employee ID to update: ");
            int id = scn.nextInt();
            scn.nextLine();
            System.out.print("Enter New Name: ");
            String name = scn.nextLine();
            System.out.print("Enter New Department: ");
            String department = scn.nextLine();
            System.out.print("Enter Email: ");
            String email = scn.nextLine();
            System.out.print("Enter New Salary: ");

            double salary = scn.nextDouble();
            scn.nextLine();
            String password=scn.nextLine();
            scn.nextLine();
            Employee emp = new Employee(id, name, department, salary, email,password);
            service.updateEmployee(emp);
            System.out.println("Employee updated successfully!");
        }catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage()); }
    }
    private static void deleteEmployee() {
        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = scn.nextInt();
            scn.nextLine();

            service.deleteEmployee(id);
            System.out.println("Employee deleted successfully!");

        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static  void main(String[]args){
        while(true){
            if(!LoginManager.isLoggedIn()){
                showLoginMenu();
            }
            else{
                showMainMenu();
            }
        }
    }

}
