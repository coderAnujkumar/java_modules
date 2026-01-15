import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Scanner;

public class ProductManager {
    Connection conn = DatabaseConnection.getConnection();
    Scanner sc = new Scanner(System.in);

    public void addProduct() throws SQLException {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        String query = "INSERT INTO products (name, quantity, price) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, name);
        ps.setInt(2, quantity);
        ps.setDouble(3, price);
        ps.executeUpdate();

        System.out.println("✅ Product added successfully!");
    }

    public void viewProducts() throws SQLException {
        String query = "SELECT * FROM products";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- Product List ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                               ", Name: " + rs.getString("name") +
                               ", Qty: " + rs.getInt("quantity") +
                               ", Price: " + rs.getDouble("price"));
        }
    }
    public void updateProduct() throws SQLException{
    	System.out.print("Enter product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        // Check if product exists
        String checkQuery = "SELECT * FROM products WHERE id = ?";
        PreparedStatement checkPs = conn.prepareStatement(checkQuery);
        checkPs.setInt(1, id);
        ResultSet rs = checkPs.executeQuery();

        if (!rs.next()) {
            System.out.println("❌ Product with ID " + id + " not found!");
            return;
        }

        System.out.print("Enter new name (leave blank to keep current): ");
        String newName = sc.nextLine();
        System.out.print("Enter new quantity (enter -1 to keep current): ");
        int newQty = sc.nextInt();
        System.out.print("Enter new price (enter -1 to keep current): ");
        double newPrice = sc.nextDouble();

        // Keep existing values if user skips
        String currentName = rs.getString("name");
        int currentQty = rs.getInt("quantity");
        double currentPrice = rs.getDouble("price");

        if (newName.isEmpty()) newName = currentName;
        if (newQty == -1) newQty = currentQty;
        if (newPrice == -1) newPrice = currentPrice;

        // Update query
        String updateQuery = "UPDATE products SET name = ?, quantity = ?, price = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(updateQuery);
        ps.setString(1, newName);
        ps.setInt(2, newQty);
        ps.setDouble(3, newPrice);
        ps.setInt(4, id);

        int rowsUpdated = ps.executeUpdate();
        if (rowsUpdated > 0) {
            System.out.println("✅ Product updated successfully!");
        } else {
            System.out.println("⚠️ Update failed. Try again.");
        }
    	
    }

	public void deleteProduct() throws SQLException {
		System.out.println("Enter Id that you want to Delete");
		int id=sc.nextInt();
		sc.nextLine();
		String checkQuery="Select * From products where id=?";
		PreparedStatement Checkps=conn.prepareStatement(checkQuery);
		Checkps.setInt(1,id);
		ResultSet rs=Checkps.executeQuery();
		if(!rs.next()) {
			System.out.println("❌ Product with ID " + id + " not found!");
			return;
		}
		String updateQuery = "DELETE FROM products WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(updateQuery);
        ps.setInt(1, id);
        int rowUpdate=ps.executeUpdate();
        if(rowUpdate>0) {
        	System.out.println("Deleted Successfully");
        	 
       
        }
        else{
        	System.out.println("Delete  fails");
        }
		// TODO Auto-generated method stub
		
	}

	public void searchProduct() throws SQLException {
	    System.out.print("Enter product name or ID to search: ");
	    String input = sc.nextLine();

	    String query = "SELECT * FROM products WHERE name LIKE ? OR id = ?";
	    PreparedStatement ps = conn.prepareStatement(query);

	    ps.setString(1, "%" + input + "%");

	    // try converting input to number
	    try {
	        ps.setInt(2, Integer.parseInt(input));
	    } catch (NumberFormatException e) {
	        ps.setInt(2, -1); // invalid id
	    }

	    ResultSet rs = ps.executeQuery();

	    boolean found = false;
	    while (rs.next()) {
	        found = true;
	        System.out.println("ID: " + rs.getInt("id") +
	                           ", Name: " + rs.getString("name") +
	                           ", Qty: " + rs.getInt("quantity") +
	                           ", Price: " + rs.getDouble("price"));
	    }

	    if (!found) System.out.println("❌ No product found!");
	}

	public void sortProducts() throws SQLException {
	    System.out.println("Sort by: 1.Price  2.Quantity");
	    int choice = sc.nextInt();
	    sc.nextLine();

	    String column = (choice == 1) ? "price" : "quantity";

	    System.out.println("Order: 1.Ascending  2.Descending");
	    int orderChoice = sc.nextInt();
	    sc.nextLine();

	    String order = (orderChoice == 1) ? "ASC" : "DESC";

	    String query = "SELECT * FROM products ORDER BY " + column + " " + order;
	    Statement st = conn.createStatement();
	    ResultSet rs = st.executeQuery(query);

	    System.out.println("\n--- Sorted Product List ---");
	    while (rs.next()) {
	        System.out.println("ID: " + rs.getInt("id") +
	                           ", Name: " + rs.getString("name") +
	                           ", Qty: " + rs.getInt("quantity") +
	                           ", Price: " + rs.getDouble("price"));
	    }
	}


	public void lowStockProducts() throws SQLException {
	    String query = "SELECT * FROM products WHERE quantity < 5";
	    Statement st = conn.createStatement();
	    ResultSet rs = st.executeQuery(query);

	    System.out.println("\n⚠️ Low Stock Products (Qty < 5) ⚠️");
	    boolean found = false;
	    while (rs.next()) {
	        found = true;
	        System.out.println("ID: " + rs.getInt("id") +
	                           ", Name: " + rs.getString("name") +
	                           ", Qty: " + rs.getInt("quantity"));
	    }
	    if (!found) System.out.println("All products are sufficiently stocked!");
	}


	public void totalInventoryValue() throws SQLException {
	    String query = "SELECT SUM(price * quantity) AS total_value FROM products";
	    Statement st = conn.createStatement();
	    ResultSet rs = st.executeQuery(query);
	    if (rs.next()) {
	        System.out.println("\n💰 Total Inventory Value: ₹" + rs.getDouble("total_value"));
	    }
	}

	public void exportDataFromproduct() throws SQLException {
	    String query = "SELECT * FROM products";
	    Statement st = conn.createStatement();
	    ResultSet rs = st.executeQuery(query);

	    FileOutputStream fos = null;
	    try {
	        fos = new FileOutputStream("products.txt");

	        while (rs.next()) {
	            int id = rs.getInt("id");
	            String name = rs.getString("name");
	            int quantity = rs.getInt("quantity");
	            double price = rs.getDouble("price");

	            String data = "ID: " + id + 
	                          ", Name: " + name + 
	                          ", Quantity: " + quantity + 
	                          ", Price: " + price + "\n";

	            fos.write(data.getBytes());  // Convert string to bytes
	        }

	        System.out.println("✅ Data exported successfully to products.txt");
	    } 
	    catch (IOException e) {
	        e.printStackTrace();
	    } 
	    finally {
	        try {
	            if (fos != null) fos.close(); // always close stream
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}
	public void showReportsDashboard() throws SQLException {
	    System.out.println("\n===== 📊 Inventory Reports Dashboard =====");

	    Statement st = conn.createStatement();

	    // 1️⃣ Total number of products
	    ResultSet rs1 = st.executeQuery("SELECT COUNT(*) AS total_products FROM products");
	    if (rs1.next()) {
	        System.out.println("🛒 Total Products: " + rs1.getInt("total_products"));
	    }

	    // 2️⃣ Total categories
	    ResultSet rs2 = st.executeQuery("SELECT COUNT(*) AS total_categories FROM categories");
	    if (rs2.next()) {
	        System.out.println("📦 Total Categories: " + rs2.getInt("total_categories"));
	    }

	    // 3️⃣ Total stock quantity
	    ResultSet rs3 = st.executeQuery("SELECT SUM(quantity) AS total_quantity FROM products");
	    if (rs3.next()) {
	        System.out.println("📊 Total Quantity in Stock: " + rs3.getInt("total_quantity"));
	    }

	    // 4️⃣ Total inventory value
	    ResultSet rs4 = st.executeQuery("SELECT SUM(price * quantity) AS total_value FROM products");
	    if (rs4.next()) {
	        System.out.println("💰 Total Inventory Value: ₹" + rs4.getDouble("total_value"));
	    }

	    // 5️⃣ Most expensive product
	    ResultSet rs5 = st.executeQuery("SELECT name, price FROM products ORDER BY price DESC LIMIT 1");
	    if (rs5.next()) {
	        System.out.println("💎 Most Expensive Product: " + rs5.getString("name") + " (₹" + rs5.getDouble("price") + ")");
	    }

	    // 6️⃣ Cheapest product
	    ResultSet rs6 = st.executeQuery("SELECT name, price FROM products ORDER BY price ASC LIMIT 1");
	    if (rs6.next()) {
	        System.out.println("🧾 Cheapest Product: " + rs6.getString("name") + " (₹" + rs6.getDouble("price") + ")");
	    }

	    // 7️⃣ Low stock count
	    ResultSet rs7 = st.executeQuery("SELECT COUNT(*) AS low_stock FROM products WHERE quantity < 5");
	    if (rs7.next()) {
	        System.out.println("⚠️ Low Stock Items (<5): " + rs7.getInt("low_stock"));
	    }
	    //Show all products with price between ₹1000 and ₹5000.
	    ResultSet rs8=st.executeQuery("select * From products where price between 1000 And 5000");
	    if(rs8.next()) {
	    	System.out.println("price Between 1000 and 5000: "+rs8.getInt("id")+rs8.getString("name"));
	    }

	    System.out.println("===========================================");
	}



	

}
