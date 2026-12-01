package Cadastro_Produto;

public class Produto {
    private int id;
    private String nome;
    private String marca;
    private String modelo;
    private String categoria;
    private String tags;
    private double preco;
    private double precoPromocional;
    private int estoque;
    private String codigoBarras;
    private String descricao;
    private double peso;
    private String tipoEmbalagem;
    private String dimensoes;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public double getPrecoPromocional() { return precoPromocional; }
    public void setPrecoPromocional(double precoPromocional) { this.precoPromocional = precoPromocional; }

    public int getEstoque() { return estoque; }
    public void setEstoque(int estoque) { this.estoque = estoque; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public String getTipoEmbalagem() { return tipoEmbalagem; }
    public void setTipoEmbalagem(String tipoEmbalagem) { this.tipoEmbalagem = tipoEmbalagem; }

    public String getDimensoes() { return dimensoes; }
    public void setDimensoes(String dimensoes) { this.dimensoes = dimensoes; }

}
