/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class Mahasiswa {

    private int id;
    private String nama;
    private String jurusan;

    // Constructor 1
    public Mahasiswa() {
        System.out.println("Constructor Kosong");
    }

    // Constructor 2
    public Mahasiswa(int id) {
        this.id = id;
    }

    // Constructor 3
    public Mahasiswa(int id, String nama, String jurusan) {
        this.id = id;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    // CREATE (tanpa nilai balik)
    public void create() {
        String sql = "INSERT INTO mahasiswa(id,nama,jurusan) VALUES("
                + id + ",'" + nama + "','" + jurusan + "')";
        System.out.println(sql);
    }

    // READ (nilai balik)
    public String read() {
        String sql = "SELECT * FROM mahasiswa";
        return sql;
    }

    // UPDATE (tanpa nilai balik)
    public void update() {
        String sql = "UPDATE mahasiswa SET nama='" + nama
                + "', jurusan='" + jurusan
                + "' WHERE id=" + id;
        System.out.println(sql);
    }

    // DELETE (nilai balik)
    public String delete() {
        return "DELETE FROM mahasiswa WHERE id=" + id;
    }
}
