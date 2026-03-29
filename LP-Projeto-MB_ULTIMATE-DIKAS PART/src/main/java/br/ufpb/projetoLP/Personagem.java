package br.ufpb.projetoLP;
import java.util.ArrayList;
import java.util.Objects;

public class Personagem {
    private String nome;
    private ArrayList<Integer> atributos;
    private String arma;
    private String armadura;
    private ArrayList<String> itens;
    private String mausHabitos;
    private String corpoQuebrado;
    private String tracosTerriveis;

    public Personagem(){
        atributos = new ArrayList<>();
        itens = new ArrayList<>();
    }

    public void setNome(String nome) { this.nome = nome; }

    public void addAtributo(int valor){
        atributos.add(valor);
    }

    public void setArma(String arma){
        this.arma = arma;
    }

    public void setArmadura(String armadura){
        this.armadura = armadura;
    }
    public void setMausHabitos(String mausHabitos){
        this.mausHabitos = mausHabitos;
    }

    public void setCorpoQuebrado(String corpoQuebrado){
        this.corpoQuebrado = corpoQuebrado;
    }

    public void setTracosTerriveis(String tracosTerriveis){
        this.tracosTerriveis = tracosTerriveis;
    }

    public void addItem(String item){itens.add(item);}
    public String getMausHabitos(){return mausHabitos;
    }

    public String getNome() { return nome; }

    public String getCorpoQuebrado(){return corpoQuebrado;}

    public String getTracosTerriveis(){return tracosTerriveis;}

    public ArrayList<Integer> getAtributos(){
        return atributos;
    }

    public String getArma(){
        return arma;
    }

    public String getArmadura(){
        return armadura;
    }

    public ArrayList<String> getItens(){
        return itens;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Personagem that = (Personagem) o;
        return Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }
}