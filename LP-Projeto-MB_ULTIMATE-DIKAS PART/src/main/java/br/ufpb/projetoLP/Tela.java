package br.ufpb.projetoLP;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Tela implements CriadorPersonagem {
    private PegaLa pega;
    private Listas listas;
    private Dado dado;
    private GerenciadorPersonagem gerenciador; // Referência para salvar no sistema principal
    int contadorHablidade = 0;

    private JFrame janelaMain;
    private JButton botaod20;
    private JButton botaoArmadura;
    private JButton botaoConfirmar;

    // Fontes
    Font minhaFonte = new Font("Monospaced", Font.BOLD, 24);
    Font minhaFonte2 = new Font("Monospaced", Font.BOLD, 18);
    Font minhaFonte3 = new Font("Monospaced", Font.BOLD, 12);

    // ComboBoxes dos atributos
    private JComboBox<Integer> comboForca;
    private JComboBox<Integer> comboAgilidade;
    private JComboBox<Integer> comboPresenca;
    private JComboBox<Integer> comboResistencia;

    // Labels
    private JLabel labelForca;
    private JLabel labelAgilidade;
    private JLabel labelPresenca;
    private JLabel labelResistencia;
    private JLabel labelResultadoVida;
    private JLabel labelResultadoPoderes;
    private JTextField campoNome;

    // cnstrutor modificado pra receber o gerenciador do Menu
    public Tela(GerenciadorPersonagem gerenciador) {
        this.gerenciador = gerenciador;
        this.dado = new Dado();
        this.listas = new Listas();
        this.pega = new PegaLa(listas, dado);

        inicializarComponentes();
    }

    // valida se o jogador escolheu valores diferentes para cada atributo
    public void validarDistribuicao() throws AtributoRepitidoException {
        if (comboForca.getSelectedItem() == null) {
            throw new AtributoRepitidoException("Gire as habilidades antes de salvar!");
        }

        Integer f = (Integer) comboForca.getSelectedItem();
        Integer a = (Integer) comboAgilidade.getSelectedItem();
        Integer p = (Integer) comboPresenca.getSelectedItem();
        Integer r = (Integer) comboResistencia.getSelectedItem();

        ArrayList<Integer> temp = new ArrayList<>(pega.atributos.atributos);

        if (!temp.remove(f)) throw new AtributoRepitidoException("Atributo repetido: " + f);
        if (!temp.remove(a)) throw new AtributoRepitidoException("Atributo repetido: " + a);
        if (!temp.remove(p)) throw new AtributoRepitidoException("Atributo repetido: " + p);
        if (!temp.remove(r)) throw new AtributoRepitidoException("Atributo repetido: " + r);
    }

    private void inicializarComponentes() {
        // Configuração da Janela
        janelaMain = new JFrame("Mork Borg criador");
        janelaMain.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Fecha só a tela, não o app
        janelaMain.setBounds(500, 75, 800, 650);
        janelaMain.setLayout(null);
        janelaMain.setResizable(false);
        janelaMain.setLocationRelativeTo(null);

        // Áreas de texto (Descrição)
        JTextArea tracoTxt = new JTextArea();
        tracoTxt.setLineWrap(true); tracoTxt.setWrapStyleWord(true);
        tracoTxt.setEditable(false); tracoTxt.setOpaque(false);
        tracoTxt.setBounds(5, 305, 250, 100);
        tracoTxt.setForeground(new Color(255, 0, 127));
        tracoTxt.setFont(minhaFonte2);

        JTextArea habitoTxt = new JTextArea();
        habitoTxt.setLineWrap(true); habitoTxt.setWrapStyleWord(true);
        habitoTxt.setEditable(false); habitoTxt.setOpaque(false);
        habitoTxt.setBounds(5, 65, 320, 100);
        habitoTxt.setForeground(new Color(255, 0, 127));
        habitoTxt.setFont(minhaFonte2);

        JTextArea xRay = new JTextArea();
        xRay.setLineWrap(true); xRay.setWrapStyleWord(true);
        xRay.setEditable(false); xRay.setOpaque(false);
        xRay.setBounds(5, 190, 300, 100);
        xRay.setForeground(new Color(255, 0, 127));
        xRay.setFont(minhaFonte2);

        // Labels dos equipamentos rolados
        JLabel armaTxt = new JLabel(); armaTxt.setBounds(180, 465, 200, 25); armaTxt.setFont(minhaFonte3); armaTxt.setForeground(new Color(255, 0, 127));
        JLabel item1Txt = new JLabel(); item1Txt.setBounds(5, 465, 200, 25); item1Txt.setFont(minhaFonte3); item1Txt.setForeground(new Color(255, 0, 127));
        JLabel armaduraTxt = new JLabel(); armaduraTxt.setBounds(180, 515, 200, 25); armaduraTxt.setFont(minhaFonte3); armaduraTxt.setForeground(new Color(255, 0, 127));
        JLabel item2Txt = new JLabel(); item2Txt.setBounds(5, 515, 200, 25); item2Txt.setFont(minhaFonte3); item2Txt.setForeground(new Color(255, 0, 127));
        JLabel item3Txt = new JLabel(); item3Txt.setBounds(5, 570, 200, 25); item3Txt.setFont(minhaFonte3); item3Txt.setForeground(new Color(255, 0, 127));

        // Nome
        campoNome = new JTextField();
        campoNome.setBounds(520, 10, 250, 25);
        campoNome.setFont(minhaFonte2);

        // Botão Armadura
        botaoArmadura = new JButton("ARMADURA");
        botaoArmadura.setBounds(180, 515, 110, 25);
        botaoArmadura.addActionListener(e -> {
            dado.rolarArmadura();
            armaduraTxt.setText(pega.ArmaduraRolada());
            botaoArmadura.setVisible(false);
        });

        // Botão Arma
        JButton botaoArma = new JButton("ARMA");
        botaoArma.setBounds(180, 465, 100, 25);
        botaoArma.addActionListener(e -> {
            dado.rolarArma();
            armaTxt.setText(pega.ArmaRolada());
            botaoArma.setVisible(false);
        });

        // Botões Itens
        JButton botaoItemD6 = new JButton("ITEM");
        botaoItemD6.setBounds(5, 465, 100, 25);
        botaoItemD6.addActionListener(e -> {
            dado.rolarItemd6();
            item1Txt.setText(pega.ItemD6());
            botaoItemD6.setVisible(false);
        });

        JButton botaoItemD12_1 = new JButton("ITEM 2");
        botaoItemD12_1.setBounds(5, 515, 100, 25);
        botaoItemD12_1.addActionListener(e -> {
            dado.rolarItemd12();
            item2Txt.setText(pega.ItemD12_1());
            botaoItemD12_1.setVisible(false);
        });

        JButton botaoItemD12_2 = new JButton("ITEM 3");
        botaoItemD12_2.setBounds(5, 570, 100, 25);
        botaoItemD12_2.addActionListener(e -> {
            dado.rolarItemd12();
            item3Txt.setText(pega.ItemD12_2());
            botaoItemD12_2.setVisible(false);
        });

        // Botões Descrição
        JButton botaoMausHabitos = new JButton("Maus Habitos");
        botaoMausHabitos.setBounds(30, 100, 140, 25);
        botaoMausHabitos.addActionListener(e -> {
            habitoTxt.setText(pega.MausHabitos());
            botaoMausHabitos.setVisible(false);
        });

        JButton botaoCorpoQuebrado = new JButton("Corpo quebrado");
        botaoCorpoQuebrado.setBounds(30, 215, 140, 25);
        botaoCorpoQuebrado.addActionListener(e -> {
            xRay.setText(pega.CorpoQuebrado());
            botaoCorpoQuebrado.setVisible(false);
        });

        JButton botaoTraçoTerriveis = new JButton("Traços Terriveis");
        botaoTraçoTerriveis.setBounds(30, 315, 140, 25);
        botaoTraçoTerriveis.addActionListener(e -> {
            tracoTxt.setText(pega.TraçosTerriveis());
            botaoTraçoTerriveis.setVisible(false);
        });

        // COMBO BOXES E LABELS ATRIBUTOS
        comboForca = new JComboBox<>(); comboForca.setBounds(620, 390, 80, 25); comboForca.setEnabled(false);
        comboAgilidade = new JComboBox<>(); comboAgilidade.setBounds(620, 420, 80, 25); comboAgilidade.setEnabled(false);
        comboPresenca = new JComboBox<>(); comboPresenca.setBounds(620, 450, 80, 25); comboPresenca.setEnabled(false);
        comboResistencia = new JComboBox<>(); comboResistencia.setBounds(620, 480, 80, 25); comboResistencia.setEnabled(false);

        labelForca = new JLabel("FOR:"); labelForca.setBounds(560, 390, 80, 25); labelForca.setFont(minhaFonte); labelForca.setForeground(Color.YELLOW);
        labelAgilidade = new JLabel("AGI:"); labelAgilidade.setBounds(560, 420, 80, 25); labelAgilidade.setFont(minhaFonte); labelAgilidade.setForeground(Color.YELLOW);
        labelPresenca = new JLabel("PRE:"); labelPresenca.setBounds(560, 450, 80, 25); labelPresenca.setFont(minhaFonte); labelPresenca.setForeground(Color.YELLOW);
        labelResistencia = new JLabel("RES:"); labelResistencia.setBounds(560, 480, 90, 25); labelResistencia.setFont(minhaFonte); labelResistencia.setForeground(Color.YELLOW);

        labelResultadoVida = new JLabel("Vida:-"); labelResultadoVida.setBounds(435, 80, 200, 25); labelResultadoVida.setFont(minhaFonte2); labelResultadoVida.setForeground(Color.WHITE);
        labelResultadoPoderes = new JLabel("Poderes: -"); labelResultadoPoderes.setBounds(630, 115, 130, 25); labelResultadoPoderes.setFont(minhaFonte3); labelResultadoPoderes.setForeground(Color.WHITE);

        // Lógica de cálculo Vida/Poderes
        comboPresenca.addActionListener(e -> {
            if (comboPresenca.getSelectedItem() != null) {
                AtributosEMod calc = new AtributosEMod();
                int mod = calc.calcularModificador((int) comboPresenca.getSelectedItem());
                int poderes = Math.max(0, mod + dado.rolarPoderes());
                labelResultadoPoderes.setText("Poderes: " + poderes);
            }
        });

        comboResistencia.addActionListener(e -> {
            if (comboResistencia.getSelectedItem() != null) {
                AtributosEMod calc = new AtributosEMod();
                int mod = calc.calcularModificador((int) comboResistencia.getSelectedItem());
                int vida = Math.max(1, mod + dado.rolarVida());
                labelResultadoVida.setText("Vida: " + vida);
            }
        });

        // Botão Habilidade
        JButton botaoHabilidade = new JButton("Girar habilidade");
        botaoHabilidade.setBounds(575, 340, 150, 40);
        botaoHabilidade.addActionListener(e -> {
            dado.rolarHabilidade();
            pega.habilidades();
            contadorHablidade++;
            if (contadorHablidade >= 4) {
                botaoHabilidade.setVisible(false);
                for (int valor : pega.atributos.atributos) {
                    comboForca.addItem(valor); comboAgilidade.addItem(valor);
                    comboPresenca.addItem(valor); comboResistencia.addItem(valor);
                }
                comboForca.setEnabled(true); comboAgilidade.setEnabled(true);
                comboPresenca.setEnabled(true); comboResistencia.setEnabled(true);
            }
        });

        // BOTÃO CONFIRMAR (CORRIGIDO PARA O MENU)
        botaoConfirmar = new JButton("SALVAR");
        botaoConfirmar.setBounds(570, 540, 100, 30);
        botaoConfirmar.addActionListener(e -> {
            try {
                if(campoNome.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Digite um nome!");
                    return;
                }
                validarDistribuicao();

                Personagem p = new Personagem();
                p.setNome(campoNome.getText());
                p.addAtributo((int) comboForca.getSelectedItem());
                p.addAtributo((int) comboAgilidade.getSelectedItem());
                p.addAtributo((int) comboPresenca.getSelectedItem());
                p.addAtributo((int) comboResistencia.getSelectedItem());
                p.setMausHabitos(pega.getMausHabitos());
                p.setCorpoQuebrado(pega.getCorpoQuebrado());
                p.setTracosTerriveis(pega.getTracosTerriveis());
                p.setArma(armaTxt.getText());
                p.setArmadura(armaduraTxt.getText());
                p.addItem(item1Txt.getText());
                p.addItem(item2Txt.getText());
                p.addItem(item3Txt.getText());

                // ADICIONA NO GERENCIADOR DO MENU E SALVA NO ARQUIVO
                gerenciador.cadastrar(p);
                GerenciadorArquivo.salvar(gerenciador);

                JOptionPane.showMessageDialog(null, "Personagem salvo!");
                janelaMain.dispose(); // Fecha a tela de criação

            } catch (AtributoRepitidoException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao salvar!");
            }
        });

        // Adicionar Componentes na Janela
        janelaMain.add(campoNome);
        janelaMain.add(botaoArmadura); janelaMain.add(botaoArma);
        janelaMain.add(botaoItemD6); janelaMain.add(botaoItemD12_1); janelaMain.add(botaoItemD12_2);
        janelaMain.add(botaoMausHabitos); janelaMain.add(botaoCorpoQuebrado); janelaMain.add(botaoTraçoTerriveis);
        janelaMain.add(botaoHabilidade); janelaMain.add(botaoConfirmar);

        janelaMain.add(labelForca); janelaMain.add(labelAgilidade); janelaMain.add(labelPresenca); janelaMain.add(labelResistencia);
        janelaMain.add(labelResultadoVida); janelaMain.add(labelResultadoPoderes);
        janelaMain.add(comboForca); janelaMain.add(comboAgilidade); janelaMain.add(comboPresenca); janelaMain.add(comboResistencia);

        janelaMain.add(armaduraTxt); janelaMain.add(armaTxt);
        janelaMain.add(item1Txt); janelaMain.add(item2Txt); janelaMain.add(item3Txt);
        janelaMain.add(tracoTxt); janelaMain.add(habitoTxt); janelaMain.add(xRay);

        // Fundo
        ImageIcon imagem = new ImageIcon("fundoV3.png");
        JLabel fundo = new JLabel(imagem);
        fundo.setBounds(0, 0, 800, 650);
        janelaMain.add(fundo);
    }

    public void exibir() {
        janelaMain.setVisible(true);
    }
}