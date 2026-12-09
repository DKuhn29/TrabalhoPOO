package interfaceGrafica;

import cliente.CadastroClientes;
import equipamento.CadastroEquipamentos;
import equipamento.Equipamento;
import locacao.Locacao;
import locacao.Locadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaPrincipal extends JFrame {
    JLabel titulo = new JLabel("Sistema de Locação");

    JPanel botoes = new JPanel();
    JButton botaoGE = new JButton("Gerenciar Equipamentos");
    JButton botaoGC = new JButton("Gerenciar Clientes");
    JButton botaoLD = new JButton("Locações e Devoluções");
    JButton botaoRC = new JButton("Relatórios e Consultas");

    private CadastroClientes cadastroClientes = new CadastroClientes();
    private CadastroEquipamentos cadastroEquipamentos = new CadastroEquipamentos();
    private Locadora locadora = new Locadora();

    private ArrayList<Equipamento> listaEquipamentos = new ArrayList<>();
    private ArrayList<Locacao> listaLocacoes = new ArrayList<>();

    public TelaPrincipal() {
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Font fonteTitulo = new Font("Arial", Font.BOLD, 30);
        titulo.setFont(fonteTitulo);
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        Font fonteBotao = new Font("Arial", Font.BOLD, 16);
        botaoGE.setFont(fonteBotao);
        botaoGC.setFont(fonteBotao);
        botaoLD.setFont(fonteBotao);
        botaoRC.setFont(fonteBotao);

        botoes.setLayout(new GridLayout(3, 2, 25, 25));
        botoes.setBorder(BorderFactory.createEmptyBorder(80, 180, 100, 180));
        botoes.add(botaoGE);
        botoes.add(botaoGC);
        botoes.add(botaoLD);
        botoes.add(botaoRC);

        add(titulo, BorderLayout.NORTH);
        add(botoes, BorderLayout.CENTER);

        botaoGE.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaEquipamentos(cadastroEquipamentos, listaEquipamentos);
            }
        });

        botaoGC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaClientes(cadastroClientes);
            }
        });

        botaoLD.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaLocacao(locadora, cadastroClientes, cadastroEquipamentos, listaLocacoes);
            }
        });

        botaoRC.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new TelaRelatorios(locadora, cadastroClientes, listaLocacoes);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new TelaPrincipal();
    }
}