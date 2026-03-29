package br.ufpb.projetoLP;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Tela implements CriadorPersonagem{
    private PegaLa pega;
    private Listas listas;
    private Dado dado;
    int contadorHablidade = 0;

    private JFrame janelaMain;
    private JButton botaod20;
    private JButton botaoArmadura;
    private JButton botaoConfirmar;

   //uma fonte ae temporaria (test)
    Font minhaFonte = new Font("Monospaced", Font.BOLD, 24);
    Font minhaFonte2 = new Font("Monospaced", Font.BOLD, 18);
    Font minhaFonte3 = new Font("Monospaced", Font.BOLD, 12);



    // ComboBoxes dos atributos
    private JComboBox<Integer> comboForca;
    private JComboBox<Integer> comboAgilidade;
    private JComboBox<Integer> comboPresenca;
    private JComboBox<Integer> comboResistencia;

    // Labels dos atributos
    private JLabel labelForca;
    private JLabel labelAgilidade;
    private JLabel labelPresenca;
    private JLabel labelResistencia;

    // Labels de resultado
    private JLabel labelResultadoVida;
    private JLabel labelResultadoPoderes;

    // Label e jtextfield de nome do personagem
    private JTextField campoNome;



    // Construtor
    public Tela() {
        this.dado = new Dado();
        this.listas = new Listas();
        this.pega = new PegaLa(listas, dado);

        inicializarComponentes();
    }


    // Valida se o jogador escolheu valores diferentes para cada atributo
    public void validarDistribuicao() throws AtributoRepitidoException {
        Integer f = (Integer) comboForca.getSelectedItem();
        Integer a = (Integer) comboAgilidade.getSelectedItem();
        Integer p = (Integer) comboPresenca.getSelectedItem();
        Integer r = (Integer) comboResistencia.getSelectedItem();

        // INVEZ DE PEGAR O NUMERO AGORA COM ISSO PEGAMOS O INDICE DA LISTA DE CIMA
        int idxF = pega.atributos.atributos.indexOf(f); // indexOf retorna a posição do elemento na lista
        int idxA = pega.atributos.atributos.indexOf(a);
        int idxP = pega.atributos.atributos.indexOf(p);
        int idxR = pega.atributos.atributos.indexOf(r);

        // O JEITO QUE EU CONSEGUI DE REMOVER O INDICE ENCONTRADO PARA A PROXIMA BUSCA NAO PEGAR O MESMO
        ArrayList<Integer> temp = new ArrayList<>(pega.atributos.atributos);

        if (!temp.remove(f)) {
            throw new AtributoRepitidoException("Atributo repitido!! Cada dado só pode ser usado uma vez.\nVerifique sua distribuição e tente novamente.");
        }
        if (!temp.remove(a)) {
            throw new AtributoRepitidoException("Atributo repitido!! Cada dado só pode ser usado uma vez.\nVerifique sua distribuição e tente novamente.");
        }
        if (!temp.remove(p)) {
            throw new AtributoRepitidoException("Atributo repitido!! Cada dado só pode ser usado uma vez.\nVerifique sua distribuição e tente novamente.");
        }
        if (!temp.remove(r)) {
            throw new AtributoRepitidoException("Atributo repitido!! Cada dado só pode ser usado uma vez.\nVerifique sua distribuição e tente novamente.");


        }
    }


    private void inicializarComponentes() {
        // Configuração da Janela
        janelaMain = new JFrame("Mork Borg criador");
        janelaMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaMain.setBounds(500, 75, 800, 650);
        janelaMain.setLayout(null);
        janelaMain.setResizable(false);
        janelaMain.setLocationRelativeTo(null);

//areas do texto de descrição do personagem
        JTextArea tracoTxt = new JTextArea();
        tracoTxt.setLineWrap(true);
        tracoTxt.setWrapStyleWord(true);
        tracoTxt.setEditable(false);
        tracoTxt.setOpaque(false);
        tracoTxt.setBorder(null);
        tracoTxt.setBounds(5, 305, 250, 100);
        tracoTxt.setForeground(new Color(255, 0, 127));
        tracoTxt.setFont(minhaFonte2);

        JTextArea habitoTxt = new JTextArea();
        habitoTxt.setLineWrap(true);
        habitoTxt.setWrapStyleWord(true);
        habitoTxt.setEditable(false);
        habitoTxt.setOpaque(false);
        habitoTxt.setBorder(null);
        habitoTxt.setBounds(5, 65, 320, 100);
        habitoTxt.setForeground(new Color(255, 0, 127));
        habitoTxt.setFont(minhaFonte2);

        JTextArea xRay = new JTextArea();
        xRay.setLineWrap(true);
        xRay.setWrapStyleWord(true);
        xRay.setEditable(false);
        xRay.setOpaque(false);
        xRay.setBorder(null);
        xRay.setBounds(5, 190, 300, 100);
        xRay.setForeground(new Color(255, 0, 127));
        xRay.setFont(minhaFonte2);



        //Texto dos botões ja rolados
        JLabel armaTxt = new JLabel(); //ok
        armaTxt.setForeground(new Color(255, 0, 127));
        armaTxt.setBounds(180, 465, 200, 25);
        armaTxt.setFont(minhaFonte3);

        JLabel item1Txt = new JLabel();
        item1Txt.setForeground(new Color(255, 0, 127));
        item1Txt.setBounds(5, 465, 200, 25);
        item1Txt.setFont(minhaFonte3);

        JLabel armaduraTxt = new JLabel(); //ok
        armaduraTxt.setForeground(new Color(255, 0, 127));
        armaduraTxt.setBounds(180, 515, 200, 25);
        armaduraTxt.setFont(minhaFonte3);

        JLabel item2Txt = new JLabel(); //ok
        item2Txt.setForeground(new Color(255, 0, 127));
        item2Txt.setBounds(5, 515, 200, 25);
        item2Txt.setFont(minhaFonte3);

        JLabel item3Txt = new JLabel(); //ok
        item3Txt.setForeground(new Color(255, 0, 127));
        item3Txt.setBounds(5, 570, 200, 25);
        item3Txt.setFont(minhaFonte3);



        // Background
        ImageIcon imagem = new ImageIcon("fundoV3.png");
        JLabel fundo = new JLabel(imagem);
        fundo.setBounds(0, 0, 800, 650);


        // Campo escrever nome do personagem
        campoNome = new JTextField();
        campoNome.setBounds(520, 10, 250, 20);
        campoNome.setFont(minhaFonte2);
        campoNome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nomeEscolhido = campoNome.getText();
                // não ta impedindo de ficar vazio, depois vejo isso
                if (nomeEscolhido.isEmpty()) {
                    System.out.println("Você não digitou seu nome");
                    return;
                }
            }
        });

        // Botao armadura
        botaoArmadura = new JButton("ARMADURA");
        botaoArmadura.setBounds(180, 515, 110, 25);
        botaoArmadura.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarArmadura();
                pega.ArmaduraRolada();
                botaoArmadura.setVisible(false);
                armaduraTxt.setText(pega.ArmaduraRolada());

            }
        });

        // Botao arma
        JButton botaoArma = new JButton("ARMA");
        botaoArma.setBounds(180, 465, 100, 25);
        botaoArma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarArma();
                pega.ArmaRolada();
                botaoArma.setVisible(false);
                armaTxt.setText(pega.ArmaRolada());


            }
        });

        // Botao Item 1d6
        JButton botaoItemD6 = new JButton("ITEM");
        botaoItemD6.setBounds(5, 465, 100, 25);
        botaoItemD6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarItemd6();
                pega.ItemD6();
                botaoItemD6.setVisible(false);
                item1Txt.setText(pega.ItemD6());
            }
        });

        // Botao Item d12 - 1
        JButton botaoItemD12_1 = new JButton("ITEM 2");
        botaoItemD12_1.setBounds(5, 515, 100, 25);
        botaoItemD12_1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarItemd12();
                pega.ItemD12_1();
                botaoItemD12_1.setVisible(false);
                item2Txt.setText(pega.ItemD12_1());

            }
        });

        // Botao Item d12 - 2
        JButton botaoItemD12_2 = new JButton("ITEM 3");
        botaoItemD12_2.setBounds(5, 570, 100, 25);
        botaoItemD12_2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarItemd12();
                pega.ItemD12_2();
                botaoItemD12_2.setVisible(false);
                item3Txt.setText(pega.ItemD12_2());
            }
        });

        // Botao Maus Habitos
        JButton botaoMausHabitos = new JButton("Maus Habitos");
        botaoMausHabitos.setBounds(30, 100, 140, 25);
        botaoMausHabitos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarMausHabitos();
                pega.MausHabitos();
                botaoMausHabitos.setVisible(false);
                habitoTxt.setText(pega.MausHabitos());

            }
        });

        // Botao Corpo Quebrado
        JButton botaoCorpoQuebrado = new JButton("Corpo quebrado");
        botaoCorpoQuebrado.setBounds(30, 215, 140, 25);
        botaoCorpoQuebrado.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarCorpoQuebrado();
                pega.CorpoQuebrado();
                botaoCorpoQuebrado.setVisible(false);
                xRay.setText(pega.CorpoQuebrado());
            }
        });

        // Botao Tracos Terriveis
        JButton botaoTraçoTerriveis = new JButton("Traços Terriveis");
        botaoTraçoTerriveis.setBounds(30, 315, 140, 25);
        botaoTraçoTerriveis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarTraçosTerriveis();
                pega.TraçosTerriveis();
                botaoTraçoTerriveis.setVisible(false);
                tracoTxt.setText(pega.TraçosTerriveis());
            }
        });

        botaoConfirmar = new JButton("SALVAR");
        botaoConfirmar.setBounds(570, 540, 100, 30);

//botao confirma e salva em txt
        botaoConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {

                    validarDistribuicao(); // ele  verifica se não repetiu

                    Personagem p = new Personagem();

                    //nome
                    p.setNome(campoNome.getText());

                    //  atributos escolhidos
                    p.addAtributo((int) comboForca.getSelectedItem());
                    p.addAtributo((int) comboAgilidade.getSelectedItem());
                    p.addAtributo((int) comboPresenca.getSelectedItem());
                    p.addAtributo((int) comboResistencia.getSelectedItem());

                    // pega as parada la
                    p.setMausHabitos(pega.getMausHabitos());
                    p.setCorpoQuebrado(pega.getCorpoQuebrado());
                    p.setTracosTerriveis(pega.getTracosTerriveis());

                    // pegar coisas já roladas
                    // (hmmmmmmmmmmmmmmmmmmmmmmm)
                    p.setArma(pega.ArmaRolada());
                    p.setArmadura(pega.ArmaduraRolada());

                    //  itens
                    p.addItem(pega.ItemD6());
                    p.addItem(pega.ItemD12_1());
                    p.addItem(pega.ItemD12_2());

                    //  salvar quem mexer é gay
                     //vije
                    SalvadorPersonagem salvador = new SalvadorPersonagem();
                    salvador.salvar(p);

                    JOptionPane.showMessageDialog(null, "Personagem salvo!");

                } catch (AtributoRepitidoException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao salvar personagem!");
                }
            }
        });


        // Botao Habilidade
        JButton botaoHabilidade = new JButton("Girar habilidade");
        botaoHabilidade.setBounds(575, 340, 150, 40);
        botaoHabilidade.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dado.rolarHabilidade();
                pega.habilidades();
                contadorHablidade++;

                if (contadorHablidade >= 4) {
                    botaoHabilidade.setVisible(false);

                    // Pega os 4 números guardados e injeta nos 4 combos
                    ArrayList<Integer> rolagens = pega.atributos.atributos;
                    for (int valor : rolagens) {
                        comboForca.addItem(valor);
                        comboAgilidade.addItem(valor);
                        comboPresenca.addItem(valor);
                        comboResistencia.addItem(valor);
                    }

                    // Habilita os combos para o jogador escolher
                    comboForca.setEnabled(true);
                    comboAgilidade.setEnabled(true);
                    comboPresenca.setEnabled(true);
                    comboResistencia.setEnabled(true);
                }
            }
        });


        // Labels dos atributos
        labelForca = new JLabel("FOR:");
        labelForca.setBounds(560, 390, 80, 25);
        labelForca.setForeground(Color.white);
        labelForca.setFont(minhaFonte);
        labelForca.setForeground(new Color(255, 255, 0));

        labelAgilidade = new JLabel("AGI:");
        labelAgilidade.setBounds(560, 420, 80, 25);
        labelAgilidade.setForeground(Color.white);
        labelAgilidade.setFont(minhaFonte);
        labelAgilidade.setForeground(new Color(255, 255, 0));

        labelPresenca = new JLabel("PRE:");
        labelPresenca.setBounds(560, 450, 80, 25);
        labelPresenca.setForeground(Color.white);
        labelPresenca.setFont(minhaFonte);
        labelPresenca.setForeground(new Color(255, 255, 0));

        labelResistencia = new JLabel("RES:");
        labelResistencia.setBounds(560, 480, 90, 25);
        labelResistencia.setForeground(Color.white);
        labelResistencia.setFont(minhaFonte);
        labelResistencia.setForeground(new Color(255, 255, 0));

        // Labels de resultado
        labelResultadoVida = new JLabel("Vida:-");
        labelResultadoVida.setBounds(435, 80, 200, 25);
        labelResultadoVida.setForeground(Color.white);
        labelResultadoVida.setFont(minhaFonte2);

        labelResultadoPoderes = new JLabel("Poderes: -");
        labelResultadoPoderes.setBounds(630, 115, 130, 25);
        labelResultadoPoderes.setForeground(Color.white);
        labelResultadoPoderes.setFont(minhaFonte3);



        // ComboBoxes (começam vazios e desabilitados)
        comboForca = new JComboBox<>();
        comboForca.setBounds(620, 390, 80, 25);
        comboForca.setEnabled(false);

        comboAgilidade = new JComboBox<>();
        comboAgilidade.setBounds(620, 420, 80, 25);
        comboAgilidade.setEnabled(false);


        // ComboBox Presença — calcula Poderes ao selecionar
        int poderesRolar = dado.rolarPoderes();
        comboPresenca = new JComboBox<>();
        comboPresenca.setBounds(620, 450, 80, 25);
        comboPresenca.setEnabled(false);
        comboPresenca.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboPresenca.getSelectedItem() != null) {
                    AtributosEMod calc = new AtributosEMod();
                    CalculadoraVitalidade calcVida = new CalculadoraVitalidade();

                    int valorPresenca = (int) comboPresenca.getSelectedItem();
                    int mod = calc.calcularModificador(valorPresenca);
                    int rolagemD4 = dado.getRolarPoderes();
                    int poderes = calcVida.calcularPoderesDiarios(mod, rolagemD4);

                    labelResultadoPoderes.setText("Poderes: " + poderes + "  (d4: " + rolagemD4 + ", mod: " + mod + ")");
                }
            }
        });

        // ComboBox Resistência — calcula Vida ao selecionar
        int vidaRolar= dado.rolarVida();
        comboResistencia = new JComboBox<>();
        comboResistencia.setBounds(620, 480, 80, 25);
        comboResistencia.setEnabled(false);
        comboResistencia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (comboResistencia.getSelectedItem() != null) {
                    AtributosEMod calc = new AtributosEMod();
                    CalculadoraVitalidade calcVida = new CalculadoraVitalidade();

                    int valorResistencia = (int) comboResistencia.getSelectedItem();
                    int mod = calc.calcularModificador(valorResistencia);
                    int rolagemD8 = dado.getRolarVida();
                    int vida = calcVida.calcularPVInicial(mod, rolagemD8);

                    labelResultadoVida.setText("Vida:" +vida + "   (d8: " + rolagemD8 + ", mod: " + mod + ")");
                }
            }
        });

        // Botões ANTES do fundo
        janelaMain.add(campoNome);
        janelaMain.add(botaoArmadura);
        janelaMain.add(botaoArma);
        janelaMain.add(botaoItemD6);
        janelaMain.add(botaoItemD12_1);
        janelaMain.add(botaoItemD12_2);
        janelaMain.add(botaoMausHabitos);
        janelaMain.add(botaoCorpoQuebrado);
        janelaMain.add(botaoTraçoTerriveis);
        janelaMain.add(botaoHabilidade);
        janelaMain.add(botaoConfirmar);


        janelaMain.add(labelForca);
        janelaMain.add(labelAgilidade);
        janelaMain.add(labelPresenca);
        janelaMain.add(labelResistencia);
        janelaMain.add(labelResultadoVida);
        janelaMain.add(labelResultadoPoderes);
        janelaMain.add(comboForca);
        janelaMain.add(comboAgilidade);
        janelaMain.add(comboPresenca);
        janelaMain.add(comboResistencia);

//texto dos equipamentos
        janelaMain.add(armaduraTxt);
        janelaMain.add(armaTxt);
        janelaMain.add(item1Txt);
        janelaMain.add(item2Txt);
        janelaMain.add(item3Txt);

        //texto da descrição de personagem
        janelaMain.add(tracoTxt);
        janelaMain.add(habitoTxt);
        janelaMain.add(xRay);



        janelaMain.add(fundo); // fundo no FIM
    }

    public void exibir() {
        janelaMain.setVisible(true);
    }
}