import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Buku {
    private String isbn;
    private String judul;

    public Buku(String isbn, String judul) {
        this.isbn = isbn;
        this.judul = judul;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getJudul() {
        return judul;
    }
}

class Mahasiswa {
    private String nim;
    private String nama;
    private List<Buku> bukuDipinjam;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.bukuDipinjam = new ArrayList<>();
    }

    public void pinjam(Buku buku) {
        bukuDipinjam.add(buku);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public List<Buku> getBukuDipinjam() {
        return bukuDipinjam;
    }
}

public class PinjamanBuku {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa: ");
        String nim = in.nextLine();
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = in.nextLine();

        Mahasiswa mahasiswa = new Mahasiswa(nim, nama);

        boolean tambahLagi = true;
        while (tambahLagi) {
            System.out.print("Masukkan ISBN buku: ");
            String isbn = in.nextLine();
            System.out.print("Masukkan judul buku: ");
            String judul = in.nextLine();

            Buku buku = new Buku(isbn, judul);
            mahasiswa.pinjam(buku);

            System.out.print("Apakah ingin menambah buku lagi? (y/n): ");
            String jawaban = in.nextLine();
            if (!jawaban.equalsIgnoreCase("y")) {
                tambahLagi = false;
            }
        }

        System.out.println("======================================================");
        System.out.println("Nim     : " + mahasiswa.getNim());
        System.out.println("Nama : " + mahasiswa.getNama());
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.println("| No |           Isbn                            |                           Judul                                                                                   |");
        System.out.println("-----------------------------------------------------------------------------------------");

        List<Buku> bukuDipinjam = mahasiswa.getBukuDipinjam();
        for (int i = 0; i < bukuDipinjam.size(); i++) {
            Buku buku = bukuDipinjam.get(i);
            System.out.printf("| %d  | %-40s | %-80s |\n", (i + 1), buku.getIsbn(), buku.getJudul());
        }
        System.out.println("------------------------------------------------------------------------------------------");

        in.close();
    }
}
