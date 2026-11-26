package br.vianna.hemominas.model;


public class Conquista {
    private int id;
    private String nome;
    private String descricao;
    private int requisitoDoacoes;
    private String tipoIcone;

    
    public Conquista(String nome, String descricao, int requisitoDoacoes, String tipoIcone) {
        this.id = 0;
        this.nome = nome;
        this.descricao = descricao;
        setRequisitoDoacoes(requisitoDoacoes);
        this.tipoIcone = tipoIcone;
    }

    
    public Conquista(int id, String nome, String descricao, int requisitoDoacoes, String tipoIcone) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        setRequisitoDoacoes(requisitoDoacoes);
        this.tipoIcone = tipoIcone;
    }

    
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getRequisitoDoacoes() {
        return requisitoDoacoes;
    }

    public String getTipoIcone() {
        return tipoIcone;
    }

    /**
     * Mapeia o ícone para o caminho da imagem no classpath.
     * 
     * @return caminho da imagem (ex: "/icons/conquista1.jpg")
     */
    public String obterCaminhoIcone() {
        switch (tipoIcone) {
            case "BRONZE":
                return "/icons/conquista1.jpg";
            case "PRATA":
                return "/icons/conquista2.jpg";
            case "OURO":
                return "/icons/conquista3.jpg";
            default:
                return "/icons/conquista1.jpg";
        }
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setRequisitoDoacoes(int requisitoDoacoes) {
        if (requisitoDoacoes <= 0) {
            throw new IllegalArgumentException("Requisito de doações deve ser maior que zero");
        }
        this.requisitoDoacoes = requisitoDoacoes;
    }

    public void setTipoIcone(String tipoIcone) {
        this.tipoIcone = tipoIcone;
    }

    @Override
    public String toString() {
        return "Conquista{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", requisitoDoacoes=" + requisitoDoacoes +
                ", tipoIcone='" + tipoIcone + '\'' +
                '}';
    }
}
