import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert C. Martin"),
            new Magazine("National Geographic", 2023, "Edisi Juni"),
            new DigitalMedia("Data Science Series", 2021, 500, "PDF")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("\nDaftar Item:");

        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
        }

        System.out.print("\nPilih item (1/2/3): ");
        int choice = input.nextInt();

        if (choice < 1 || choice > 3) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        LibraryItem selected = items[choice - 1];

        System.out.println("\nAksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");

        int action = input.nextInt();

        Borrowable borrowable = (Borrowable) selected;

        if (action == 1) {
            borrowable.borrow();
        } else if (action == 2) {
            borrowable.returnItem();
        } else {
            System.out.println("Aksi tidak valid.");
        }

        input.close();
    }
}
