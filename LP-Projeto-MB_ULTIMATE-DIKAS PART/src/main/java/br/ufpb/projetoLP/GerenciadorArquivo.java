package br.ufpb.projetoLP;

import java.io.*;
import java.util.ArrayList;

public class GerenciadorArquivo {
    private static final String ARQUIVO = "personagem.txt";

    public static void carregar(GerenciadorPersonagem gerenciador) {
        File file = new File(ARQUIVO);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            Personagem p = null;

            while ((linha = reader.readLine()) != null) {
                linha = linha.trim();
                if (linha.equals("=== PERSONAGEM ===")) {
                    p = new Personagem();
                    continue;
                }
                if (p != null) {
                    if (linha.startsWith("Nome:")) p.setNome(linha.substring(5).trim());
                    else if (linha.startsWith("Atributos:")) {
                        // Lógica simples para ler a lista de atributos salva como string
                        String nums = linha.substring(10).replaceAll("[\\[\\]]", "");
                        if (!nums.isEmpty()) {
                            for (String s : nums.split(",")) p.addAtributo(Integer.parseInt(s.trim()));
                        }
                    }
                    else if (linha.startsWith("Arma:")) p.setArma(linha.substring(5).trim());
                    else if (linha.startsWith("Armadura:")) p.setArmadura(linha.substring(9).trim());
                    else if (linha.startsWith("Traços Terriveis:")) p.setTracosTerriveis(linha.substring(16).trim());
                    else if (linha.startsWith("Maus Habitos:")) p.setMausHabitos(linha.substring(12).trim());
                    else if (linha.startsWith("Corpo Quebrado:")) p.setCorpoQuebrado(linha.substring(14).trim());
                    else if (linha.isEmpty()) {
                        if (p.getNome() != null) gerenciador.cadastrar(p);
                        p = null;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
        }
    }

    public static void salvar(GerenciadorPersonagem gerenciador) {
        // 'false' no FileWriter faz ele limpar o arquivo e escrever a lista nova do zero
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO, false))) {
            for (Personagem p : gerenciador.listarTodos()) {
                writer.write("=== PERSONAGEM ===\n");
                writer.write("Nome: " + p.getNome() + "\n");
                writer.write("Atributos: " + p.getAtributos().toString() + "\n");
                writer.write("Arma: " + p.getArma() + "\n");
                writer.write("Armadura: " + p.getArmadura() + "\n");
                writer.write("Traços Terriveis: " + p.getTracosTerriveis() + "\n");
                writer.write("Maus Habitos: " + p.getMausHabitos() + "\n");
                writer.write("Corpo Quebrado: " + p.getCorpoQuebrado() + "\n");
                writer.write("\n");
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }
}