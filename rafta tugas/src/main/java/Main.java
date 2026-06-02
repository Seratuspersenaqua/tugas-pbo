public class Main {

    public static void main(String[] args) {

        // Object constructor 1
        Mahasiswa m1 = new Mahasiswa();

        // Object constructor 2
        Mahasiswa m2 = new Mahasiswa(1);

        // Object constructor 3
        Mahasiswa m3 = new Mahasiswa(2, "Raffy", "Informatika");

        // Menjalankan CRUD
        m3.create();

        System.out.println(m3.read());

        m3.update();

        System.out.println(m3.delete());
    }
}