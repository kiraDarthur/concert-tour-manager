package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Concerto {
    private String cidade;
    private LocalDate data;
    private double precoBilhete;
    private int bilhetesVendidos;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Concerto(String cidade, LocalDate data, double precoBilhete, int bilhetesVendidos) {
        this.cidade = cidade;
        this.data = data;
        this.precoBilhete = precoBilhete;
        this.bilhetesVendidos = bilhetesVendidos;
    }

    public String getCidade() { return cidade; }
    public LocalDate getData() { return data; }
    public double getPrecoBilhete() { return precoBilhete; }
    public int getBilhetesVendidos() { return bilhetesVendidos; }
    public double getValorTotalAngariado() { return precoBilhete * bilhetesVendidos; }

    public String toFileString() {
        return cidade + ";" + data.format(formatter) + ";" + precoBilhete + ";" + bilhetesVendidos;
    }

    public static Concerto fromFileString(String linha) {
        String[] partes = linha.split(";");
        if (partes.length < 4) return null;
        String cidade = partes[0];
        LocalDate data = LocalDate.parse(partes[1], formatter);
        double preco = Double.parseDouble(partes[2]);
        int vendidos = Integer.parseInt(partes[3]);
        return new Concerto(cidade, data, preco, vendidos);
    }
}
