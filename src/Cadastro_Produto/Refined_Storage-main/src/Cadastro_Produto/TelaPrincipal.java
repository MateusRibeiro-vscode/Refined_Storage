package Cadastro_Produto;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class TelaPrincipal extends JFrame {

    private static final Color FUNDO = new Color(0x0F1113);
    private static final Color PAINEL = new Color(0x1A1D21);
    private static final Color SELECIONADO = new Color(0x2A2E35);
    private static final Color BORDA = new Color(0x6B7078);
    private static final Color VERMELHO = new Color(0xDC1B24);
    private static final Color AZUL = new Color(0x1B2340);
    private static final Color TEXTO = Color.WHITE;

    private JTextField campoNome, campoMarca, campoModelo, campoCategoria, campoTags;
    private JTextField campoPreco, campoPrecoPromo, campoEstoque, campoEan;
    private JTextField campoPeso, campoEmbalagem, campoDimensoes;
    private JTextArea campoDescricao;
    private JButton btnSalvar, btnCancelar;
    private JButton btnMenuProdutos, btnMenuNovo;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private CardLayout cartoes;
    private JPanel areaConteudo;

    public TelaPrincipal() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Refined Storage");
        setSize(1000, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(FUNDO);
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        setLayout(new BorderLayout(10, 0));

        add(criarMenuLateral(), BorderLayout.WEST);

        cartoes = new CardLayout();
        areaConteudo = new JPanel(cartoes);
        areaConteudo.setOpaque(false);
        areaConteudo.add(criarPainelCadastro(), "novo");
        areaConteudo.add(criarPainelLista(), "produtos");
        add(areaConteudo, BorderLayout.CENTER);

        mostrar("novo", btnMenuNovo);
        carregarTabela();

        setVisible(true);
    }

    private JPanel criarMenuLateral() {
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(PAINEL);
        menu.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true), new EmptyBorder(20, 12, 12, 12)));
        menu.setPreferredSize(new Dimension(210, 0));
        ImageIcon i= new ImageIcon(new ImageIcon("src/im/Prototipo  de Alta definição (1).png").getImage().getScaledInstance(150,90,1));

        JLabel marca = new JLabel(i  ) ;
        marca.setForeground(TEXTO);
        marca.setFont(new Font("SansSerif", Font.BOLD, 15));
        marca.setAlignmentX(Component.CENTER_ALIGNMENT);
        menu.add(marca);
        menu.add(Box.createVerticalStrut(25));

        btnMenuProdutos = criarItemMenu("Produtos");
        btnMenuNovo = criarItemMenu("Novo Produto");
        JButton btnConfig = criarItemMenu("Configurações");
        JButton btnConta = criarItemMenu("Conta");
        JButton btnAjuda = criarItemMenu("Ajuda e Suporte");

        btnMenuProdutos.addActionListener(e -> mostrar("produtos", btnMenuProdutos));
        btnMenuNovo.addActionListener(e -> mostrar("novo", btnMenuNovo));
        btnConfig.addActionListener(e -> JOptionPane.showMessageDialog(this, "Tela em desenvolvimento."));
        btnConta.addActionListener(e -> JOptionPane.showMessageDialog(this, "Tela em desenvolvimento."));
        btnAjuda.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Refined Storage\nControle de estoque\nVersão 1.0"));

        menu.add(btnMenuProdutos);
        menu.add(Box.createVerticalStrut(8));
        menu.add(btnMenuNovo);
        menu.add(Box.createVerticalStrut(8));
        menu.add(btnConfig);
        menu.add(Box.createVerticalStrut(8));
        menu.add(btnConta);
        menu.add(Box.createVerticalStrut(8));
        menu.add(btnAjuda);
        menu.add(Box.createVerticalGlue());

        return menu;
    }

    private JButton criarItemMenu(String texto) {
        JButton b = new JButton(texto);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(TEXTO);
        b.setBackground(PAINEL);
        b.setFont(new Font("SansSerif", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBorder(new EmptyBorder(10, 14, 10, 14));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void mostrar(String nome, JButton ativo) {
        cartoes.show(areaConteudo, nome);
        btnMenuProdutos.setBackground(PAINEL);
        btnMenuNovo.setBackground(PAINEL);
        ativo.setBackground(SELECIONADO);
    }

    private JPanel criarPainelCadastro() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(PAINEL);
        p.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true), new EmptyBorder(18, 22, 18, 22)));

        JLabel titulo = new JLabel("Cadastrar Produto");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(TEXTO);
        p.add(esquerda(titulo));

        JLabel subtitulo = new JLabel("Preencha as informações abaixo para cadastrar um novo produto");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitulo.setForeground(VERMELHO);
        p.add(esquerda(subtitulo));
        p.add(Box.createVerticalStrut(18));

        p.add(esquerda(criarSecao("Informações do Produto")));
        p.add(Box.createVerticalStrut(10));

        campoNome = campoTexto();
        campoMarca = campoTexto();
        campoModelo = campoTexto();
        campoCategoria = campoTexto();
        campoTags = campoTexto();
        p.add(linha(bloco("Nome do produto *", campoNome), bloco("Marca *", campoMarca),
                bloco("Modelo", campoModelo), bloco("Categoria *", campoCategoria),
                bloco("Tags (opcional)", campoTags)));
        p.add(Box.createVerticalStrut(12));

        campoPreco = campoTexto();
        campoPrecoPromo = campoTexto();
        campoEstoque = campoTexto();
        campoEan = campoTexto();
        p.add(linha(bloco("Preço (R$) *", campoPreco), bloco("Preço promocional (R$)", campoPrecoPromo),
                bloco("Estoque *", campoEstoque), bloco("Código de barras (EAN)", campoEan)));
        p.add(Box.createVerticalStrut(12));

        campoDescricao = new JTextArea(4, 20);
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        campoDescricao.setBackground(PAINEL);
        campoDescricao.setForeground(TEXTO);
        campoDescricao.setCaretColor(TEXTO);
        campoDescricao.setBorder(new EmptyBorder(6, 8, 6, 8));
        JScrollPane rolagem = new JScrollPane(campoDescricao);
        rolagem.setBorder(new LineBorder(BORDA, 1, true));
        JPanel blocoDescricao = bloco("Descrição do produto *", rolagem);
        blocoDescricao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        p.add(esquerda(blocoDescricao));
        p.add(Box.createVerticalStrut(20));

        p.add(esquerda(criarSecao("Informações Físicas")));
        p.add(Box.createVerticalStrut(10));

        campoPeso = campoTexto();
        campoEmbalagem = campoTexto();
        campoDimensoes = campoTexto();
        p.add(linha(bloco("Peso (Kg)", campoPeso), bloco("Tipo de embalagem", campoEmbalagem),
                bloco("Dimensões da embalagem *", campoDimensoes)));
        p.add(Box.createVerticalStrut(20));

        btnCancelar = criarBotao("Cancelar", VERMELHO);
        btnSalvar = criarBotao("Salvar Produto", AZUL);
        btnCancelar.addActionListener(e -> limparCampos());
        btnSalvar.addActionListener(e -> cadastrarProduto());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        botoes.setOpaque(false);
        botoes.add(btnCancelar);
        botoes.add(btnSalvar);
        p.add(esquerda(botoes));
        p.add(Box.createVerticalGlue());

        return p;
    }

    private JPanel criarPainelLista() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(PAINEL);
        p.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true), new EmptyBorder(18, 22, 18, 22)));

        JLabel titulo = new JLabel("Produtos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setForeground(TEXTO);
        p.add(titulo, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new Object[]{"ID", "Nome", "Marca", "Categoria", "Preço", "Estoque"}, 0);
        tabela = new JTable(modeloTabela);
        tabela.setBackground(PAINEL);
        tabela.setForeground(TEXTO);
        tabela.setGridColor(BORDA);
        tabela.setRowHeight(26);
        tabela.setSelectionBackground(AZUL);
        tabela.setSelectionForeground(TEXTO);

        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setBackground(FUNDO);
        cabecalho.setForeground(TEXTO);
        cabecalho.setFont(new Font("SansSerif", Font.BOLD, 12));

        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(new LineBorder(BORDA, 1, true));
        rolagem.getViewport().setBackground(PAINEL);
        p.add(rolagem, BorderLayout.CENTER);

        JButton btnAtualizar = criarBotao("Atualizar", AZUL);
        JButton btnExcluir = criarBotao("Excluir", VERMELHO);
        btnAtualizar.addActionListener(e -> atualizarProduto());
        btnExcluir.addActionListener(e -> excluirProduto());

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        botoes.setOpaque(false);
        botoes.add(btnAtualizar);
        botoes.add(btnExcluir);
        p.add(botoes, BorderLayout.SOUTH);

        return p;
    }

    private JLabel criarSecao(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("SansSerif", Font.BOLD, 18));
        l.setForeground(TEXTO);
        return l;
    }

    private JTextField campoTexto() {
        JTextField f = new JTextField();
        f.setBackground(PAINEL);
        f.setForeground(TEXTO);
        f.setCaretColor(TEXTO);
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDA, 1, true), new EmptyBorder(4, 8, 4, 8)));
        f.setPreferredSize(new Dimension(100, 32));
        return f;
    }

    private JPanel bloco(String rotulo, JComponent campo) {
        JPanel b = new JPanel(new BorderLayout(0, 4));
        b.setOpaque(false);
        JLabel l = new JLabel(rotulo);
        l.setForeground(TEXTO);
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));
        b.add(l, BorderLayout.NORTH);
        b.add(campo, BorderLayout.CENTER);
        return b;
    }

    private JPanel linha(JComponent... blocos) {
        JPanel l = new JPanel(new GridLayout(1, 5, 12, 0));
        l.setOpaque(false);
        for (JComponent b : blocos) {
            l.add(b);
        }
        for (int i = blocos.length; i < 5; i++) {
            JPanel vazio = new JPanel();
            vazio.setOpaque(false);
            l.add(vazio);
        }
        l.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        return esquerda(l);
    }

    private <T extends JComponent> T esquerda(T c) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        return c;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton b = new JButton(texto);
        b.setBackground(cor);
        b.setForeground(TEXTO);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setPreferredSize(new Dimension(130, 30));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void cadastrarProduto() {
        if (campoNome.getText().isEmpty() || campoMarca.getText().isEmpty()
                || campoCategoria.getText().isEmpty() || campoPreco.getText().isEmpty()
                || campoEstoque.getText().isEmpty() || campoDescricao.getText().isEmpty()
                || campoDimensoes.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha os campos obrigatórios (*).");
            return;
        }

        try {
            Produto p = new Produto();
            p.setNome(campoNome.getText());
            p.setMarca(campoMarca.getText());
            p.setModelo(campoModelo.getText());
            p.setCategoria(campoCategoria.getText());
            p.setTags(campoTags.getText());
            p.setPreco(Double.parseDouble(campoPreco.getText().replace(",", ".")));
            if (!campoPrecoPromo.getText().isEmpty()) {
                p.setPrecoPromocional(Double.parseDouble(campoPrecoPromo.getText().replace(",", ".")));
            }
            p.setEstoque(Integer.parseInt(campoEstoque.getText()));
            p.setCodigoBarras(campoEan.getText());
            p.setDescricao(campoDescricao.getText());
            if (!campoPeso.getText().isEmpty()) {
                p.setPeso(Double.parseDouble(campoPeso.getText().replace(",", ".")));
            }
            p.setTipoEmbalagem(campoEmbalagem.getText());
            p.setDimensoes(campoDimensoes.getText());

            new ProdutoDAO().salvar(p);
            carregarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Produto cadastrado com sucesso!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Preço, estoque e peso precisam ser números.");
        }
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        List<Produto> lista = new ProdutoDAO().listar();
        for (Produto p : lista) {
            modeloTabela.addRow(new Object[]{p.getId(), p.getNome(), p.getMarca(),
                    p.getCategoria(), p.getPreco(), p.getEstoque()});
        }
    }

    private void atualizarProduto() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para atualizar.");
            return;
        }

        try {
            int id = (int) tabela.getValueAt(linha, 0);
            String novoNome = JOptionPane.showInputDialog("Novo nome:", tabela.getValueAt(linha, 1));
            String novoPreco = JOptionPane.showInputDialog("Novo preço:", tabela.getValueAt(linha, 4));
            String novoEstoque = JOptionPane.showInputDialog("Novo estoque:", tabela.getValueAt(linha, 5));

            Produto p = new Produto();
            p.setId(id);
            p.setNome(novoNome);
            p.setPreco(Double.parseDouble(novoPreco.replace(",", ".")));
            p.setEstoque(Integer.parseInt(novoEstoque));

            new ProdutoDAO().atualizar(p);
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Valor inválido. Atualização cancelada.");
        }
    }

    private void excluirProduto() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para excluir.");
            return;
        }
        int id = (int) tabela.getValueAt(linha, 0);
        new ProdutoDAO().excluir(id);
        carregarTabela();
        JOptionPane.showMessageDialog(this, "Produto excluído com sucesso!");
    }

    private void limparCampos() {
        campoNome.setText("");
        campoMarca.setText("");
        campoModelo.setText("");
        campoCategoria.setText("");
        campoTags.setText("");
        campoPreco.setText("");
        campoPrecoPromo.setText("");
        campoEstoque.setText("");
        campoEan.setText("");
        campoDescricao.setText("");
        campoPeso.setText("");
        campoEmbalagem.setText("");
        campoDimensoes.setText("");
    }

    public static void main(String[] args) {
        new TelaPrincipal();
    }
}