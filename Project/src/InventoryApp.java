import java.sql.*;
import java.util.Scanner;

public class InventoryApp {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        ProductManager pm = new ProductManager();
        CategoryManager cm=new CategoryManager();

        int choice;
        do {
            System.out.println("\n=== Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Sort Products");
            System.out.println("7. Low Stock Report");
            System.out.println("8. Total Inventory Value");
            System.out.println("9. Add new Category");
            System.out.println("10. View Category");
            System.out.println("11 Export to prodcut txt file");
            System.out.println("12 Export to category txt file");
            System.out.println("13 Report Dashboard");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    pm.addProduct();
                    break;
                case 2:
                    pm.viewProducts();
                    break;
                case 3:
                	pm.updateProduct();
                	break;
                case 4:
                	pm.deleteProduct();
                case 5:
                	pm.searchProduct();
                	break;
                case 6:
                	pm.sortProducts();
                	break;
                case 7:
                	pm.lowStockProducts();
                	break;
                case 8:
                	pm.totalInventoryValue();
                	break;
                case 9:    
                    cm.addNewCategory();
                    break;
                case 10:
                	cm.viewCategory();
                	break;
                case 11:
                	pm.exportDataFromproduct();
                	break;
                case 12:
                	cm.exportDataFormcategory();
                	break;
                case 13:
                	pm.showReportsDashboard();
                	break;
                case 0:
                    System.out.println("Exiting... 👋");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        sc.close();;
    }
}
