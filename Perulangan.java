public class Perulangan {

    public static void main(String[] args) {

        // ==========================
        // 1. Perulangan FOR
        // ==========================
        System.out.println("=== PERULANGAN FOR ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Perulangan ke-" + i);
        }

        // ==========================
        // 2. Perulangan WHILE
        // ==========================
        System.out.println("\n=== PERULANGAN WHILE ===");
        int j = 1;
        while (j <= 5) {
            System.out.println("Perulangan ke-" + j);
            j++;
        }

        // ==========================
        // 3. Perulangan DO-WHILE
        // ==========================
        System.out.println("\n=== PERULANGAN DO-WHILE ===");
        int k = 1;
        do {
            System.out.println("Perulangan ke-" + k);
            k++;
        } while (k <= 5);

        // ==========================
        // 4. Nested Loop
        // ==========================
        System.out.println("\n=== NESTED LOOP ===");
        for (int baris = 1; baris <= 5; baris++) {
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}