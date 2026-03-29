package br.ufpb.projetoLP;
import java.io.FileWriter;
import java.io.IOException;

public class SalvadorPersonagem {

    public void salvar(Personagem p) {

        try {
            FileWriter writer = new FileWriter("personagem.txt", true);

            writer.write("\n=== PERSONAGEM ===\n");
            writer.write("Nome: " + p.getNome() + "\n");
            writer.write("Atributos: " + p.getAtributos() + "\n");
            writer.write("Arma: " + p.getArma() + "\n");
            writer.write("Armadura: " + p.getArmadura() + "\n");
            writer.write("Itens: " + p.getItens() + "\n");
            writer.write("Traços Terriveis: " + p.getTracosTerriveis() + "\n");
            writer.write("Maus Habitos: " + p.getMausHabitos() + "\n");
            writer.write("Corpo Quebrado: " + p.getCorpoQuebrado() + "\n");



            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}