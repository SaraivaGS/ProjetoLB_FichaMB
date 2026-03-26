package br.ufpb.projetoLP;

public class CalculadoraVitalidade {

    public int calcularPVInicial(int modificadorResistencia, int rolagemDadoClasse){
        int pvTotal = modificadorResistencia + rolagemDadoClasse;
        return Math.max(pvTotal, 1);
    }
    public int calcularPoderesDiarios(int modificadorPresenca, int rolagemD4){
        int poderes = modificadorPresenca + rolagemD4;
        return Math.max(poderes,0);

    }
}
