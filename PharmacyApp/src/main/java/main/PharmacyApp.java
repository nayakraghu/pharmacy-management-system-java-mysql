package main; import java.util.Scanner; import dao.*; import model.Medicine;
public class PharmacyApp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);MedicineDAO dao=new MedicineDAO();UserDAO u=new UserDAO();
        System.out.println("===== Admin Login =====");System.out.print("Username: ");String user=sc.nextLine();System.out.print("Password: ");String pass=sc.nextLine();
        if(!u.login(user,pass)){System.out.println("Invalid credentials");return;}System.out.println("Login Successful");
        while(true){
            System.out.println("\n===== Pharmacy Management System =====");
            System.out.println("1.Add Medicine\n2.View All\n3.Search by ID\n4.Search by Category\n5.Update Quantity\n6.Delete\n7.Count\n8.Most Expensive\n9.Sort by Price\n10.Stock Report\n11.Exit");
            System.out.print("Choice: ");int ch=sc.nextInt();sc.nextLine();
            switch(ch){
                case 1:System.out.print("Name: ");String n=sc.nextLine();System.out.print("Manufacturer: ");String mf=sc.nextLine();System.out.print("Category: ");String cat=sc.nextLine();System.out.print("Price: ");double p=sc.nextDouble();System.out.print("Quantity: ");int q=sc.nextInt();sc.nextLine();System.out.print("Expiry Date: ");String exp=sc.nextLine();System.out.println(dao.add(new Medicine(n,mf,cat,p,q,exp))?"Medicine Added":"Failed");break;
                case 2:dao.viewAll();break;case 3:System.out.print("ID: ");dao.searchById(sc.nextInt());break;
                case 4:System.out.print("Category: ");dao.searchByCategory(sc.nextLine());break;
                case 5:System.out.print("ID: ");int uid=sc.nextInt();System.out.print("New Qty: ");System.out.println(dao.updateQuantity(uid,sc.nextInt())?"Updated":"Failed");break;
                case 6:System.out.print("ID: ");System.out.println(dao.delete(sc.nextInt())?"Deleted":"Failed");break;
                case 7:dao.count();break;case 8:dao.mostExpensive();break;case 9:dao.sortByPrice();break;case 10:dao.stockReport();break;
                case 11:System.out.println("Thank you!");return;default:System.out.println("Invalid");
            }
        }
    }
}
