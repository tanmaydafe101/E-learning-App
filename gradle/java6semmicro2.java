import java.util.*;
class Customer {
int id;
String name;
double units;
double energyCharge;
double fixedCharge;
double duty;
double totalBill;

void input(Scanner sc) {
System.out.print("Enter Customer ID: ");
id = sc.nextInt();
sc.nextLine();

System.out.print("Enter Customer Name: ");
name = sc.nextLine();

System.out.print("Enter Units Consumed: ");
units = sc.nextDouble();
}

void calculateBill() {

if (units <= 100) {
energyCharge = units * 4;
}
else if (units <= 200) {
energyCharge = (100 * 4) + (units - 100) * 6;
}
else if (units <= 400) {
energyCharge = (100 * 4) + (100 * 6) + (units - 200) * 7.5;
}
else {
energyCharge = (100 * 4) + (100 * 6) + (200 * 7.5) + (units - 400) * 9;
}
fixedCharge = 100;
duty = (energyCharge + fixedCharge) * 0.10;
totalBill = energyCharge + fixedCharge + duty;
}
void display() {
System.out.println("\n===== ELECTRICITY BILL =====");
System.out.println("Customer ID: " + id);
System.out.println("Name: " + name);
System.out.println("Units Consumed: " + units);
System.out.println("Energy Charge: ₹ " + energyCharge);
System.out.println("Fixed Charge: ₹ " + fixedCharge);
System.out.println("Electricity Duty (10%): ₹ " + duty);
System.out.println("TOTAL BILL: ₹ " + totalBill);
System.out.println("============================");
}
}
public class ElectricityBillSystem {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
ArrayList<Customer> customers = new ArrayList<>();
int choice;

do {
System.out.println("\n===== MENU =====");
System.out.println("1. Add Customer");
System.out.println("2. Generate Bill");
System.out.println("3. Display All Bills");
System.out.println("4. Search Customer");
System.out.println("5. Exit");
System.out.print("Enter choice: ");

choice = sc.nextInt();

switch (choice) {

case 1:
Customer c = new Customer();
c.input(sc);
customers.add(c);
System.out.println("Customer Added Successfully!");
break;

case 2:
for (Customer cust : customers) {
cust.calculateBill();
}
System.out.println("Bills Generated Successfully!");
break;
case 3:
if (customers.isEmpty()) {
System.out.println("No records found!");
} else {
for (Customer cust : customers) {
cust.display();
}
}
break;
case 4:
System.out.print("Enter Customer ID to search: ");
int searchId = sc.nextInt();
boolean found = false;
for (Customer cust : customers) {
if (cust.id == searchId) {
cust.display();
found = true;
break;
}
}
if (!found) {
System.out.println("Customer not found!");
}
break;
case 5:
System.out.println("Thank you!");
break;
default:
System.out.println("Invalid choice!");
}
} while (choice != 5);
sc.close();
}
}
