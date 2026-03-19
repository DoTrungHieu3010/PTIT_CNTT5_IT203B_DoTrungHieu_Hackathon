package rc.entity;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Scanner;

public class Customer {
    String customerId;
    String customerName;
    String email;
    String phone;
    String customerType;
    LocalDate registrationDate;

    public Customer() {
    }

    public Customer(String customerId, String customerName, String email, String phone, String customerType, LocalDate registrationDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
        this.customerType = customerType;
        this.registrationDate = registrationDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Enter customer ID: ");
        this.customerId = scanner.nextLine();
        do {
            System.out.print("Enter customer name: ");
            this.customerName = scanner.nextLine();
        } while (this.customerName.trim().isEmpty());
        System.out.print("Enter email: ");
        this.email = scanner.nextLine();
        do {
            System.out.print("Enter phone: ");
            this.phone = scanner.nextLine();
        } while (this.phone.trim().isEmpty());
        do {
            System.out.print("Enter customer type: ");
            this.customerType = scanner.nextLine();
        } while (Objects.equals(this.customerType, "Cá nhân") || Objects.equals(this.customerType, "Doanh nghiệp") || Objects.equals(this.customerType, "Ưu đãi"));
        do {
            System.out.print("Enter registration date: ");
            this.registrationDate= LocalDate.parse(scanner.nextLine());
        } while (this.registrationDate.isBefore(LocalDate.now()));
    }

    public void displayData(){
        System.out.printf("| %-5s | %-10s | %-15s | %-10s | %-7s | %-10s |\n", customerId, customerName, email, phone, customerType, registrationDate);
    }
}
