package br.ufpb.projetoLP;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;

public class MenuPrincipal {
    private GerenciadorPersonagem gerenciador;
    private JFrame janelaMenu;
    private JLabel labelTotal;

    public MenuPrincipal() {
        gerenciador = new GerenciadorPersonagem();
        // Carrega os personagens do arquivo personagem.txt logo ao abrir
        GerenciadorArquivo.carregar(gerenciador);
        criarInterface();
    }

    private void criarInterface() {
        janelaMenu = new JFrame("Mork Borg - Criador de Ficha");
        janelaMenu.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        janelaMenu.setSize(350, 450);
        janelaMenu.setLocationRelativeTo(null);
        janelaMenu.setLayout(new BorderLayout());



        labelTotal = new JLabel("Total: " + gerenciador.totalPersonagens() + " personagens");
        labelTotal.setHorizontalAlignment(SwingConstants.CENTER);
        labelTotal.setFont(new Font("Monospaced", Font.BOLD, 16));

        JPanel botoesPanel = new JPanel();
        botoesPanel.setLayout(new GridLayout(6, 1, 10, 10));
        botoesPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 1. CRIAR PERSONAGEM
        adicionarBotao(botoesPanel, "1. Criar Personagem", e -> {
            Tela telaCriacao = new Tela(gerenciador);
            telaCriacao.exibir();
        });

        // 2. PESQUISAR
        adicionarBotao(botoesPanel, "2. Pesquisar", e -> pesquisar());

        // 3. LISTAR TODOS
        adicionarBotao(botoesPanel, "3. Listar Todos", e -> listar());

        // 4. REMOVER
        adicionarBotao(botoesPanel, "4. Remover", e -> remover());

        // 5. LIMPAR TUDO
        adicionarBotao(botoesPanel, "5. Limpar Tudo", e -> limpar());

        // 6. SAIR
        adicionarBotao(botoesPanel, "6. Salvar e Sair", e -> sair());

        janelaMenu.add(labelTotal, BorderLayout.NORTH);
        janelaMenu.add(botoesPanel, BorderLayout.CENTER);

        // Listener para salvar ao fechar no "X" da janela
        janelaMenu.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                sair();
            }
        });

        janelaMenu.addWindowFocusListener(new WindowFocusListener() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                atualizarTotal();
            }
            @Override
            public void windowLostFocus(WindowEvent e) {}
        });

        janelaMenu.setVisible(true);
    }

    private void adicionarBotao(JPanel panel, String texto, ActionListener action) {
        JButton btn = new JButton(texto);
        btn.addActionListener(action);
        panel.add(btn);
    }

    private void pesquisar() {
        try {
            String nome = JOptionPane.showInputDialog(janelaMenu, "Nome do personagem:");
            if (nome != null && !nome.trim().isEmpty()) {
                Personagem p = gerenciador.pesquisar(nome);
                JOptionPane.showMessageDialog(janelaMenu, formatarPersonagem(p));
            }
        } catch (PersonagemNaoEncontradoException ex) {
            JOptionPane.showMessageDialog(janelaMenu, ex.getMessage());
        }
    }

    private void listar() {
        if (gerenciador.totalPersonagens() == 0) {
            JOptionPane.showMessageDialog(janelaMenu, "Nenhum personagem cadastrado!");
            return;
        }
        StringBuilder sb = new StringBuilder("Personagens Cadastrados:\n\n");
        for (Personagem p : gerenciador.listarTodos()) {
            sb.append("• ").append(p.getNome()).append("\n");
        }
        JOptionPane.showMessageDialog(janelaMenu, sb.toString());
    }

    private void remover() {
        try {
            String nome = JOptionPane.showInputDialog(janelaMenu, "Nome para remover:");
            if (nome != null && !nome.trim().isEmpty()) {
                if (gerenciador.remover(nome)) {
                    GerenciadorArquivo.salvar(gerenciador); // Salva a alteração no arquivo
                    JOptionPane.showMessageDialog(janelaMenu, "Personagem removido!");
                    atualizarTotal();
                }
            }
        } catch (PersonagemNaoEncontradoException ex) {
            JOptionPane.showMessageDialog(janelaMenu, ex.getMessage());
        }
    }

    private void limpar() {
        int op = JOptionPane.showConfirmDialog(janelaMenu, "Apagar TODOS os personagens?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            gerenciador.limparTodos();
            GerenciadorArquivo.salvar(gerenciador); // Limpa o arquivo também
            atualizarTotal();
            JOptionPane.showMessageDialog(janelaMenu, "Lista limpa!");
        }
    }

    private void sair() {
        GerenciadorArquivo.salvar(gerenciador);
        JOptionPane.showMessageDialog(janelaMenu, "Dados salvos com sucesso! Até logo.");
        janelaMenu.dispose();
        System.exit(0);
    }

    private void atualizarTotal() {
        labelTotal.setText("Total: " + gerenciador.totalPersonagens() + " personagens");
    }

    private String formatarPersonagem(Personagem p) {
        return String.format(
                "Nome: %s\nArma: %s\nArmadura: %s\nAtributos: %s\nTraços: %s",
                p.getNome(), p.getArma(), p.getArmadura(), p.getAtributos(), p.getTracosTerriveis()
        );
    }

    public static void main(String[] args) {
        // pro sistema ficar mais bonito
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}

        SwingUtilities.invokeLater(() -> new MenuPrincipal());
    }


}