import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProductManager {
   private List<Product> products = new ArrayList();
   private int nextId = 1;

   public ProductManager() {
      this.products.add(new Product(this.nextId++, "iPhone 14 Pro", "Dien thoai cao cap", 2.5E7, 50, "Dien thoai"));
      this.products.add(new Product(this.nextId++, "Macbook Air M2", "Laptop mong nhe", 3.0E7, 30, "Laptop"));
      this.products.add(new Product(this.nextId++, "Samsung Galaxy S23", "Dien thoai Android", 2.2E7, 40, "Dien thoai"));
      this.products.add(new Product(this.nextId++, "Dell XPS 15", "Laptop hieu nang cao", 4.0E7, 20, "Laptop"));
   }

   public void updateProduct(Scanner var1) {
      System.out.print("Nhap ID san pham can cap nhat: ");
      int var2 = var1.nextInt();
      var1.nextLine();
      Product var3 = null;
      Iterator var4 = this.products.iterator();

      while(var4.hasNext()) {
         Product var5 = (Product)var4.next();
         if (var5.getId() == var2) {
            var3 = var5;
            break;
         }
      }

      if (var3 != null) {
         System.out.println("Dang cap nhat san pham: " + var3.getName());
         System.out.print("Nhap gia moi (bo trong neu khong doi): ");
         String var7 = var1.nextLine();
         if (!var7.isEmpty()) {
            var3.setPrice(Double.parseDouble(var7));
         }

         System.out.print("Nhap mo ta moi (bo trong neu khong doi): ");
         String var6 = var1.nextLine();
         if (!var6.isEmpty()) {
            var3.setDescription(var6);
         }

         System.out.println("Cap nhat thanh cong!");
      } else {
         System.out.println("Khong tim thay san pham voi ID: " + var2);
      }

   }

   public void displayProducts(String var1) {
      if (this.products.isEmpty()) {
         System.out.println("Chua co san pham nao trong cua hang.");
      } else {
         ArrayList var2 = new ArrayList(this.products);
         if (var1.equalsIgnoreCase("price")) {
            var2.sort(Comparator.comparingDouble(Product::getPrice));
            System.out.println("--- DANH SACH SAN PHAM (SAP XEP THEO GIA) ---");
         } else if (var1.equalsIgnoreCase("category")) {
            var2.sort(Comparator.comparing(Product::getCategory));
            System.out.println("--- DANH SACH SAN PHAM (SAP XEP THEO DANH MUC) ---");
         } else {
            System.out.println("--- TAT CA SAN PHAM ---");
         }

         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            Product var4 = (Product)var3.next();
            System.out.println(var4);
         }

      }
   }

   public void calculateInventoryValue() {
      if (this.products.isEmpty()) {
         System.out.println("Chua co san pham nao.");
      } else {
         System.out.println("--- TONG GIA TRI TON KHO THEO DANH MUC ---");
         HashMap var1 = new HashMap();
         Iterator var2 = this.products.iterator();

         while(var2.hasNext()) {
            Product var3 = (Product)var2.next();
            String var4 = var3.getCategory();
            double var5 = var3.getPrice() * (double)var3.getStock();
            var1.put(var4, (Double)var1.getOrDefault(var4, 0.0) + var5);
         }

         var2 = var1.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var7 = (Map.Entry)var2.next();
            PrintStream var10000 = System.out;
            String var10001 = (String)var7.getKey();
            var10000.println("Danh muc: " + var10001 + " - Tong gia tri: " + String.format("%,.0f", var7.getValue()) + " VND");
         }

      }
   }

   public void applyDiscount(Scanner var1) {
      System.out.print("Nhap ID san pham can giam gia: ");
      int var2 = var1.nextInt();
      var1.nextLine();
      Product var3 = null;
      Iterator var4 = this.products.iterator();

      while(var4.hasNext()) {
         Product var5 = (Product)var4.next();
         if (var5.getId() == var2) {
            var3 = var5;
            break;
         }
      }

      if (var3 != null) {
         System.out.print("Nhap phan tram giam gia (vi du: 10 cho 10%): ");
         double var6 = var1.nextDouble();
         var1.nextLine();
         var3.setDiscountPercent(var6);
         System.out.println("Da ap dung giam gia " + var6 + "% cho san pham " + var3.getName());
      } else {
         System.out.println("Khong tim thay san pham.");
      }

   }

   public void createOrder(Scanner var1) {
      double var2 = 0.0;

      while(true) {
         this.displayProducts("");
         System.out.print("\nNhap ID san pham muon mua (nhap 0 de ket thuc): ");
         int var4 = var1.nextInt();
         var1.nextLine();
         PrintStream var10000;
         Object[] var10002;
         if (var4 == 0) {
            System.out.println("=========================================");
            var10000 = System.out;
            var10002 = new Object[]{var2};
            var10000.println("TONG SO TIEN THANH TOAN: " + String.format("%,.0f", var10002) + " VND");
            System.out.println("=========================================");
            return;
         }

         Product var5 = null;
         Iterator var6 = this.products.iterator();

         while(var6.hasNext()) {
            Product var7 = (Product)var6.next();
            if (var7.getId() == var4) {
               var5 = var7;
               break;
            }
         }

         if (var5 != null) {
            System.out.print("Nhap so luong muon mua: ");
            int var8 = var1.nextInt();
            var1.nextLine();
            if (var8 > 0 && var8 <= var5.getStock()) {
               var2 += var5.getFinalPrice() * (double)var8;
               System.out.println("Da them " + var8 + " " + var5.getName() + " vao gio hang.");
            } else {
               System.out.println("So luong khong hop le hoac vuot qua ton kho.");
            }
         } else {
            System.out.println("ID san pham khong hop le.");
         }

         var10000 = System.out;
         var10002 = new Object[]{var2};
         var10000.println("Tong tien hien tai: " + String.format("%,.0f", var10002) + " VND");
      }
   }
}