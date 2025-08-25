package app;
import model.Produto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Enantesto", 190.99, 5));
        produtos.add(new Produto("Masteron", 180.90, 2));
        produtos.add(new Produto("Trembolona", 200, 15));

        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}