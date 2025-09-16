import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ECommerceSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<String, Product> products = new HashMap<>();

        while (true) {
            System.out.println("\n===== Məhsul İdarəetmə Sistemi =====");
            System.out.println("1. Məhsul Əlavə Et");
            System.out.println("2. Bütün Məhsulları Siyahıla");
            System.out.println("3. Məhsul Statusunu Yenilə");
            System.out.println("4. Məhsulu Sil");
            System.out.println("5. Çıxış");
            System.out.print("Seçiminizi daxil edin: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Məhsul ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Məhsul Adı: ");
                        String name = scanner.nextLine();
                        System.out.print("Məhsul Qiyməti: ");
                        double price = Double.parseDouble(scanner.nextLine());
                        System.out.print("Məhsul Statusu (available/out_of_stock/discontinued): ");
                        String status = scanner.nextLine();

                        Product product = new Product(id, name, price, status);
                        products.put(id, product);
                        System.out.println(" Məhsul əlavə olundu!");
                        break;

                    case 2:
                        if (products.isEmpty()) {
                            System.out.println(" Heç bir məhsul yoxdur!");
                        } else {
                            System.out.println("\n--- Məhsul Siyahısı ---");
                            for (Product p : products.values()) {
                                System.out.println(p);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Statusu dəyişiləcək məhsulun ID-si: ");
                        String updateId = scanner.nextLine();
                        if (products.containsKey(updateId)) {
                            System.out.print("Yeni status daxil edin (available/out_of_stock/discontinued): ");
                            String newStatus = scanner.nextLine();
                            products.get(updateId).setStatus(newStatus);
                            System.out.println("Status uğurla dəyişdirildi!");
                        } else {
                            System.out.println("Belə ID-li məhsul tapılmadı!");
                        }
                        break;

                    case 4:
                        System.out.print("Silinəcək məhsulun ID-si: ");
                        String removeId = scanner.nextLine();
                        if (products.containsKey(removeId)) {
                            products.remove(removeId);
                            System.out.println("Məhsul silindi!");
                        } else {
                            System.out.println("Belə ID-li məhsul tapılmadı!");
                        }
                        break;

                    case 5:
                        System.out.println("Proqramdan çıxılır...");
                        scanner.close();
                        return;

                    default:
                        System.out.println(" Yanlış seçim!");
                }

            } catch (NumberFormatException e) {
                System.out.println(" Rəqəm daxil edin!");
            } catch (Exception e) {
                System.out.println(" Xəta baş verdi: " + e.getMessage());
            }
        }
    }
}