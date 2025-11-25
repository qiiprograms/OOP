import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert C. Martin"),
            new Magazine("National Geographic", 2023, "Edisi Januari"),
            new DigitalMedia("Data Science Series", 2021, 1500, "MP4")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("\nDaftar Item:\n");
        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
        }

        System.out.print("\nPilih item (1/2/3): ");
        int itemIndex = input.nextInt() - 1;

        System.out.println("\nAksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int action = input.nextInt();

        Borrowable selectedItem = (Borrowable) items[itemIndex];

        if (action == 1) {
            selectedItem.borrow();
        } else if (action == 2) {
            selectedItem.returnItem();
        } else {
            System.out.println("Aksi tidak valid.");
        }
    }
}
