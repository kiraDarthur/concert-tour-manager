package view;

import model.Concerto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DigressaoFrame extends JFrame {
    private List<Concerto> listaConcertos = new ArrayList<>();
    private final String ARQUIVO_CONCERTOS = "concertos.txt";
    private final String ARQUIVO_CIDADES = "cidades.txt";

    private JComboBox<String> cbCidades;
    private JTextField txtData, txtPreco, txtBilhetes, txtPesquisaCidade;
    private JTable tabelaConcertos;
    private DefaultTableModel tableModel;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public DigressaoFrame() {
        setTitle("The CINELWeek - Before Midnight Tour 2026");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        // NOVO: ALTERAR O ÍCONE DA JANELA (Canto superior esquerdo)
        java.net.URL iconURL = getClass().getResource("/UhZ0qiOg.png");
        if (iconURL != null) {
            Image iconeJanela = new ImageIcon(iconURL).getImage();
            setIconImage(iconeJanela);
        } else {
            System.out.println("Erro: Ícone UhZ0qiOg.png não encontrado na pasta resources.");
        }

        // 1. CARREGA A IMAGEM DE FUNDO DO PROJETO
        java.net.URL imgURL = getClass().getResource("/dsasd.jpg");
        final Image imagemFundo = (imgURL != null) ? new ImageIcon(imgURL).getImage() : null;

        // 2. CRIA O PAINEL PRINCIPAL QUE DESENHA A IMAGEM EM CAMPO TODO
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (imagemFundo != null) {
                    g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        setContentPane(painelPrincipal);

        inicializarComponentes();
        carregarCidades();
        carregarConcertosDoArquivo();
        atualizarTabela(listaConcertos);
    }

    private void inicializarComponentes() {
        // TOPO - BANNER TRANSPARENTE
        JPanel painelBanner = new JPanel(new GridBagLayout());
        painelBanner.setOpaque(false); 
        painelBanner.setPreferredSize(new Dimension(950, 80));

        JLabel lblTitulo = new JLabel("BEFORE MIDNIGHT TOUR - GESTÃO DE CONCERTOS");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBackground(new Color(0, 0, 0, 160)); 
        lblTitulo.setOpaque(true); 
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        painelBanner.add(lblTitulo);
        add(painelBanner, BorderLayout.NORTH);

        // ESQUERDA - FORMULÁRIO TRANSPARENTE
        JPanel painelForm = new JPanel(new GridLayout(12, 1, 5, 5));
        painelForm.setOpaque(false); 
        painelForm.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY), 
                "Adicionar Novo Concerto", 
                0, 0, null, Color.WHITE)); 
        painelForm.setPreferredSize(new Dimension(280, 0));

        JLabel lblCidade = new JLabel("Cidade:");
        lblCidade.setForeground(Color.WHITE);
        painelForm.add(lblCidade);

        cbCidades = new JComboBox<>();
        painelForm.add(cbCidades);

        JLabel lblData = new JLabel("Data (DD/MM/AAAA):");
        lblData.setForeground(Color.WHITE);
        painelForm.add(lblData);

        txtData = new JTextField("15/05/2026"); 
        painelForm.add(txtData);

        JLabel lblPreco = new JLabel("Preço do Bilhete (€):");
        lblPreco.setForeground(Color.WHITE);
        painelForm.add(lblPreco);

        txtPreco = new JTextField();
        painelForm.add(txtPreco);

        JLabel lblBilhetes = new JLabel("Bilhetes Vendidos:");
        lblBilhetes.setForeground(Color.WHITE);
        painelForm.add(lblBilhetes);

        txtBilhetes = new JTextField();
        painelForm.add(txtBilhetes);

        painelForm.add(new JLabel("")); 

        JButton btnAgendar = new JButton("Agendar Concerto");
        btnAgendar.setBackground(new Color(40, 167, 69)); 
        btnAgendar.setForeground(Color.WHITE);
        btnAgendar.setContentAreaFilled(false);
        btnAgendar.setOpaque(true);
        btnAgendar.setBorder(BorderFactory.createLineBorder(new Color(30, 130, 50), 1));
        painelForm.add(btnAgendar);
        add(painelForm, BorderLayout.WEST);

        // DIREITA/CENTRO - ÁREA DA TABELA E PESQUISA
        JPanel painelCentro = new JPanel(new BorderLayout(5, 5));
        painelCentro.setOpaque(false);

        // Barra superior de ações/pesquisa
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        painelAcoes.setOpaque(false);

        txtPesquisaCidade = new JTextField(10);
        
        Color corBotoesAcao = new Color(52, 58, 64); 
        Color corBotaoRemover = new Color(220, 53, 69);
        
        JButton btnFiltrar = new JButton("Filtrar Cidade");
        btnFiltrar.setBackground(corBotoesAcao);
        btnFiltrar.setForeground(Color.WHITE);
        btnFiltrar.setContentAreaFilled(false);
        btnFiltrar.setOpaque(true);
        btnFiltrar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        
        JButton btnOrdenar = new JButton("Ordenar Data");
        btnOrdenar.setBackground(corBotoesAcao);
        btnOrdenar.setForeground(Color.WHITE);
        btnOrdenar.setContentAreaFilled(false);
        btnOrdenar.setOpaque(true);
        btnOrdenar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        
        JButton btnMostrarTodos = new JButton("Mostrar Todos");
        btnMostrarTodos.setBackground(corBotoesAcao);
        btnMostrarTodos.setForeground(Color.WHITE);
        btnMostrarTodos.setContentAreaFilled(false);
        btnMostrarTodos.setOpaque(true);
        btnMostrarTodos.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        
        JButton btnRemover = new JButton("Remover Selecionado");
        btnRemover.setBackground(corBotaoRemover); 
        btnRemover.setForeground(Color.WHITE);
        btnRemover.setContentAreaFilled(false);
        btnRemover.setOpaque(true);
        btnRemover.setBorder(BorderFactory.createLineBorder(new Color(180, 40, 50), 1));

        JLabel lblPesquisar = new JLabel("Pesquisar:");
        lblPesquisar.setForeground(Color.BLACK);
        lblPesquisar.setFont(new Font("Arial", Font.BOLD, 12));

        painelAcoes.add(lblPesquisar);
        painelAcoes.add(txtPesquisaCidade);
        painelAcoes.add(btnFiltrar);
        painelAcoes.add(btnOrdenar);
        painelAcoes.add(btnMostrarTodos);
        painelAcoes.add(btnRemover);
        painelCentro.add(painelAcoes, BorderLayout.NORTH);

        // Configuração da Tabela
        String[] colunas = {"Cidade", "Data", "Preço Unitário", "Bilhetes Vendidos", "Total Angariado"};
        tableModel = new DefaultTableModel(colunas, 0);
        tabelaConcertos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaConcertos);
        
        scrollPane.getViewport().setBackground(new Color(255, 255, 255, 220)); 
        painelCentro.add(scrollPane, BorderLayout.CENTER);

        add(painelCentro, BorderLayout.CENTER);
        
        btnAgendar.addActionListener(e -> criarConcerto());
        btnFiltrar.addActionListener(e -> filtrarPorCidade());
        btnOrdenar.addActionListener(e -> ordenarPorData());
        btnMostrarTodos.addActionListener(e -> atualizarTabela(listaConcertos));
        btnRemover.addActionListener(e -> removerConcertoSelecionado());
    }

    private void criarConcerto() {
        try {
            String cidade = (String) cbCidades.getSelectedItem();
            LocalDate data = LocalDate.parse(txtData.getText().trim(), formatter);
            double preco = Double.parseDouble(txtPreco.getText().trim());
            int bilhetes = Integer.parseInt(txtBilhetes.getText().trim());

            Concerto novo = new Concerto(cidade, data, preco, bilhetes);
            listaConcertos.add(novo);
            salvarConcertosNoArquivo();
            atualizarTabela(listaConcertos);
            limparFormulario();
            JOptionPane.showMessageDialog(this, "Concerto agendado com sucesso!");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Data inválida! Use o formato DD/MM/AAAA.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço ou Bilhetes com formato numérico incorreto.");
        }
    }

    private void removerConcertoSelecionado() {
        int linhaSelecionada = tabelaConcertos.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um concerto na tabela para remover.");
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this, "Deseja mesmo remover o concerto selecionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            listaConcertos.remove(linhaSelecionada);
            salvarConcertosNoArquivo();
            atualizarTabela(listaConcertos);
        }
    }

    private void filtrarPorCidade() {
        String busca = txtPesquisaCidade.getText().trim().toLowerCase();
        if (busca.isEmpty()) {
            atualizarTabela(listaConcertos);
            return;
        }
        List<Concerto> filtrados = new ArrayList<>();
        for (Concerto c : listaConcertos) {
            if (c.getCidade().toLowerCase().contains(busca)) {
                filtrados.add(c);
            }
        }
        atualizarTabela(filtrados);
    }

    private void ordenarPorData() {
        listaConcertos.sort(Comparator.comparing(Concerto::getData));
        atualizarTabela(listaConcertos);
    }

    private void limparFormulario() {
        txtPreco.setText("");
        txtBilhetes.setText("");
    }

    private void atualizarTabela(List<Concerto> lista) {
        tableModel.setRowCount(0);
        for (Concerto c : lista) {
            tableModel.addRow(new Object[]{
                c.getCidade(),
                c.getData().format(formatter),
                String.format("%.2f €", c.getPrecoBilhete()),
                c.getBilhetesVendidos(),
                String.format("%.2f €", c.getValorTotalAngariado())
            });
        }
    }

    private void carregarCidades() {
        cbCidades.removeAllItems();
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO_CIDADES))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    cbCidades.addItem(linha.trim());
                }
            }
        } catch (Exception e) {
            String[] padrao = {"Lisboa", "Porto", "Madrid", "Paris", "Londres"};
            for (String s : padrao) cbCidades.addItem(s);
        }
    }

    private void carregarConcertosDoArquivo() {
        listaConcertos.clear();
        File file = new File(ARQUIVO_CONCERTOS);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    Concerto c = Concerto.fromFileString(linha);
                    if (c != null) listaConcertos.add(c);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler arquivo.");
        }
    }

    private void salvarConcertosNoArquivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO_CONCERTOS))) {
            for (Concerto c : listaConcertos) {
                pw.println(c.toFileString());
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao gravar dados no ficheiro.");
        }
    }
}
