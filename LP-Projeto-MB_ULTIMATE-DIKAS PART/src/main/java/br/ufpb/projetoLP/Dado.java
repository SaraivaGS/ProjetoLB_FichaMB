package br.ufpb.projetoLP;
import javax.swing.*;
import java.util.Random;

public class Dado {
    // crasse que cria e apresenta os dados e seus resultados

    private int dadoVinte;
    private int dadoArmadura;
    private int dadoHabilidade;
    private int dadoArma;
    private int dadoItemd12;
    private int dadoItemd6;
    private int rolarPoderes;
    private int rolarVida;

    private Random gerador = new Random();

    // rola 1d20
    public int rolar1d20() {
        this.dadoVinte = gerador.nextInt(1,21);
        return dadoVinte;
    }

    // rola 3d6
    public int rolarHabilidade() {
        int d1 = this.gerador.nextInt(1, 7);
        int d2 = this.gerador.nextInt(1, 7);
        int d3 = this.gerador.nextInt(1, 7);
        this.dadoHabilidade = d1 + d2 + d3;
        return this.dadoHabilidade;
        //Coloquei pra salvar na variavel
    }

    // rola 1d4
    public int rolarArmadura() {
        this.dadoArmadura = gerador.nextInt(0,4);
        return dadoArmadura;
    }
    //rola 1d10
    public int rolarArma(){
        this.dadoArma = gerador.nextInt(0,10);
        return dadoArma;
    }
    //rola 1d6
    public int rolarItemd6(){
        this.dadoItemd6 =gerador.nextInt(0,6);
        return dadoItemd6;
    }

    public int rolarItemd12(){
        this.dadoItemd12 = gerador.nextInt(0,12);
        return dadoItemd12;
    }
    public int rolarItemd12_2(){
        this.dadoItemd12 = gerador.nextInt(0, 12);
        return dadoItemd12;
    }
    public int rolarMausHabitos(){
        this.dadoVinte = gerador.nextInt(0,20);
        return dadoVinte;
    }
    public int rolarCorpoQuebrado(){
        this.dadoVinte = gerador.nextInt(0,20);
        return dadoVinte;
    }
    public int rolarTraçosTerriveis(){
        this.dadoVinte = gerador.nextInt(0,20);
        return dadoVinte;
    }


    //rola 1d4 para calcular os poderes
    public int rolarPoderes (){
        this.rolarPoderes= gerador.nextInt(1, 5);
        return rolarPoderes;
    }
    //esse aqui vai ser para vida
    public int rolarVida(){
        this.rolarVida= gerador.nextInt(1, 9);
        return rolarVida;
    }

    //gets
    public int getDadoVinte(){
        return this.dadoVinte;
    }
    public int getDadoArmadura(){
        return this.dadoArmadura;
    }
    public int getDadoArma(){return this.dadoArma;};
    public int getDadoItemd6(){return this.dadoItemd6;}
    public int getDadoItemd12(){return this.dadoItemd12;}
    public int getDadoHabilidade(){return this.dadoHabilidade;}
    public int getRolarPoderes(){return this.rolarPoderes;}
    public int getRolarVida(){return this.rolarVida;}


}