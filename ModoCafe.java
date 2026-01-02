package tech.buildrun.cafeteria;

public enum ModoCafe {
    // os tipos de cafe
    EXPRESSO("café expresso"),
    AMERICADO("café americano"),
    PINGADO("café pingado");

    private String descricao;

    ModoCafe(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {

        // metodo de consulta
        return descricao;
    }
}


