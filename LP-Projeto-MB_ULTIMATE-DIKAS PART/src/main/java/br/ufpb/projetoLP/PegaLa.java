package br.ufpb.projetoLP;

public class PegaLa {

    private Listas listapegar;
    private Dado dado;
    private String mausHabitos;
    private String corpoQuebrado;
    private String tracosTerriveis;
    AtributosEMod atributos = new AtributosEMod();

    public PegaLa(Listas listapegada, Dado dadoPegado){
        this.listapegar = listapegada;
        this.dado = dadoPegado;

    }
    public String ArmaduraRolada(){
        int resultado = dado.getDadoArmadura();
        String armadura = listapegar.armaduras.get(resultado);
        return armadura;
    }
    public String ArmaRolada(){
        int resultado = dado.getDadoArma();
        String arma = listapegar.armas.get(resultado);
        return arma;
    }
    public String ItemD6(){
        int resultado = dado.getDadoItemd6();
        String itemD6 = listapegar.equipamentoD6.get(resultado);
        return itemD6;
    }
    public String ItemD12_1(){
        int resultado = dado.getDadoItemd12();
        String itemD12_1 = listapegar.equipamentoD12.get(resultado);
        return itemD12_1;
    }
    public String ItemD12_2(){
        int resultado = dado.getDadoItemd12();
        String itemD12_2 = listapegar.segEquipamentoD12.get(resultado);
        return itemD12_2;
    }
    public String MausHabitos(){
        int resultado = dado.rolarMausHabitos();
        mausHabitos = listapegar.mausHabitos.get(resultado);
        return mausHabitos;
    }
    public String CorpoQuebrado(){
        int resultado = dado.rolarCorpoQuebrado();
        corpoQuebrado = listapegar.corpoQuebrado.get(resultado);
        return corpoQuebrado;
    }
    public String TraçosTerriveis(){
        int resultado = dado.rolarTraçosTerriveis();
        tracosTerriveis = listapegar.tracosTerriveis.get(resultado);
        return tracosTerriveis;
    }

     public void habilidades(){
        int resultado = dado.getDadoHabilidade();
        atributos.atributos.add(resultado);


    }
    // favor não mexer so consegui salvar por causa disso
    public String getMausHabitos(){
        return mausHabitos;
    }

    public String getCorpoQuebrado(){
        return corpoQuebrado;
    }

    public String getTracosTerriveis(){
        return tracosTerriveis;
    }



    }

