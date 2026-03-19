package rc.business;

import rc.entity.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class CustomerBusiness {
    List<Customer> customerList = new ArrayList<>();

    public void displayInfo(){
        System.out.printf("| %-5s | %-10s | %-15s | %-10s | %-7s | %-10s |\n", "ID", "Name", "Email", "Phone", "Type", "Time");
        for (Customer customer : customerList){
            customer.displayData();
        }
    }

    public void addCustomer(Customer customer){
        customer.inputData(new Scanner(System.in));
        boolean check = true;
        for (Customer c : customerList){
            if (Objects.equals(customer.getCustomerId(), c.getCustomerId()) || Objects.equals(customer.getEmail(), c.getEmail())) {
                check = false;
                break;
            }
        }
        if (check){
            customerList.add(customer);
        } else {
            System.out.println("Mã khách hàng hoặc email đã tồn tại");
        }
    }

    public void removeCustomer(Customer customer){
        customerList.remove(customer);
    }

    public void searchCustomer(Customer customer){
        for (Customer c : customerList){
            if (Objects.equals(customer.getCustomerName(), c.getCustomerName())) {
                c.displayData();
                break;
            }
        }
    }

    public void filterCustomer(Customer customer){
        for (Customer c : customerList){
            if (Objects.equals(customer.getCustomerType(), c.getCustomerType())) {
                c.displayData();
            }
        }
    }
}
