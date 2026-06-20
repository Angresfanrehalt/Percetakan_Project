/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Percetakan.model;

/**
 *
 * @author user
 */
public class Order {
    
    // Atribut private (Encapsulation)
    private String noOrder;
    private String pelanggan;
    private String jenisCetak;
    private int jumlah;
    private double biaya;

    // Constructor
    public Order(String noOrder, String pelanggan, String jenisCetak, int jumlah, double biaya) {
        this.noOrder = noOrder;
        this.pelanggan = pelanggan;
        this.jenisCetak = jenisCetak;
        this.jumlah = jumlah;
        this.biaya = biaya;
    }

    // Getter & Setter
    public String getNoOrder() { return noOrder; }
    public void setNoOrder(String noOrder) { this.noOrder = noOrder; }

    public String getPelanggan() { return pelanggan; }
    public void setPelanggan(String pelanggan) { this.pelanggan = pelanggan; }

    public String getJenisCetak() { return jenisCetak; }
    public void setJenisCetak(String jenisCetak) { this.jenisCetak = jenisCetak; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public double getBiaya() { return biaya; }
    public void setBiaya(double biaya) { this.biaya = biaya; }
}