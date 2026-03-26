package br.ufpb.projetoLP;

import java.util.ArrayList;

public class AtributosEMod {
    Dado dado=new Dado();
    int rolagemHabilidade=dado.rolarHabilidade();

    public int calcularModificador(int rolagemHabilidade) {//logica certa, parametros errados
        if (rolagemHabilidade >= 1 && rolagemHabilidade <= 4) return -3;
        if (rolagemHabilidade >= 5 && rolagemHabilidade <= 6) return -2;
        if (rolagemHabilidade >= 7 && rolagemHabilidade <= 8) return -1;
        if (rolagemHabilidade >= 9 && rolagemHabilidade <= 12) return 0;
        if (rolagemHabilidade >= 13 && rolagemHabilidade <= 14) return 1;
        if (rolagemHabilidade >= 15 && rolagemHabilidade <= 16) return 2;
        if (rolagemHabilidade >= 17 && rolagemHabilidade <= 18) return 3;
        return 0;
    }
    ArrayList<Integer> atributos = new ArrayList<>();



}






