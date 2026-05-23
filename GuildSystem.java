// GuildSystem.java

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // =====================================
        // Set Implementation (Pencegahan ID Dobel)
        // =====================================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // ID dobel tidak akan masuk ke HashSet

        // =====================================
        // Daftar Implementation (Log Riwayat)
        // =====================================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 login");
        loginHistory.add("A02 login");

        // =====================================
        // Peta Implementation (Database Cepat)
        // =====================================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Penembak Jitu");
        memberJob.put("A02", "Penyembuh");

        // =====================================
        // Output
        // =====================================

        // Cetak ukuran Set
        System.out.println("Jumlah ID unik: " + registeredID.size());

        // Cetak isi loginHistory menggunakan looping
        System.out.println("\nRiwayat Login:");

        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Mengambil data pekerjaan dari ID "A02"
        // Method get() digunakan untuk mengambil value berdasarkan key tertentu pada HashMap
        String pekerjaan = memberJob.get("A02");

        // Cetak pekerjaan member
        System.out.println("\nPekerjaan ID A02: " + pekerjaan);
    }
}
