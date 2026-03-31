package br.ufpb.projetoLP;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorPersonagem implements CriadorPersonagem{
    private ArrayList<Personagem> personagens = new ArrayList<>();

    //cadastrar
    public void cadastrar(Personagem p){
        personagens.add(p);
    }

    //procurar
    public Personagem pesquisar(String nome) throws PersonagemNaoEncontradoException{
        for (Personagem p : personagens){
            if(p.getNome().equals(nome)){
                return p;
            }
        }
        throw new PersonagemNaoEncontradoException("Personagem " + nome + " não econtrado :(");
    }

    //remover
    public boolean remover (String nome) throws PersonagemNaoEncontradoException{
        Personagem p = pesquisar(nome);
        return personagens.remove(p);
    }
    public int totalPersonagens() {
        return personagens.size();
    }
    //mostrar tudo
    public List<Personagem> listarTodos(){
        return new ArrayList<>(personagens);
    }
 //apaga todos os personagens
    public void limparTodos(){
        personagens.clear();
    }

    @Override
    public void validarDistribuicao() throws AtributoRepitidoException{}
}
