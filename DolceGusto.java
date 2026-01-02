package tech.buildrun.cafeteria;

public class DolceGusto implements MaquinaCafe {
    private boolean ligada;
    private boolean resistenciaLigada;
    private boolean possuiCachimbo;
    private ModoCafe modoCafeSelecionado;
    private int qtdAguaCaldeira;


    @Override
    public void ligar() {
        System.out.println("Ligando a Dolce gusto...");
        this.ligada = true;

    }

    @Override
    public void desligar() {
        System.out.println("Desligando a Dolce gusto...");
        this.ligada = false;
    }

    @Override
    public void colocarCachimbo() {
        System.out.println("Cachimbo inserido...");
        this.possuiCachimbo = true;

    }

    @Override
    public void retirarCachimbo() {
        System.out.println("Cachimbo removido...");
        this.possuiCachimbo = false;

    }

    @Override
    public void selecionarModo(ModoCafe modoCafe) {

        System.out.println("Modo de Café selecionado: " + modoCafe.getDescricao());

        this.modoCafeSelecionado = modoCafe;

    }

    @Override
    public void fazerCafe() {

       if (this.isLigada()) {
           if (this.possuiCachimbo) {
               if (this.modoCafeSelecionado != null) {
                   // fazer café
                   this.injetarAguaCaldeira(250);
                   this.ligarResistencia();

                   System.out.println("Fazendo " + this.modoCafeSelecionado.getDescricao() + "..");
                   System.out.println("Café Pronto!!");

                   this.esvaziarCaldeira();
                   this.desligarResistencia();
               } else {
                   System.out.println("Modo de café não foi selecionado. Selecione antes de prosseguir.");
               }

           }else {
               System.out.println("Dolce gusto está sem o cachimbo. Coloque o cachimbo e o pó de Café");
           }

       }else {
           System.out.println("Dolce Gusto desligada.");
       }

    }

    private boolean isLigada() {
        return this.ligada;
    }

    private void injetarAguaCaldeira(int qtdAguaCaldeira) {
        System.out.println("Injetando " + qtdAguaCaldeira + "ml de agua na caldeira...");
        this.qtdAguaCaldeira = 250;
    }

    private void esvaziarCaldeira() {
        System.out.println("Esvaziando " + qtdAguaCaldeira + "ml da caldeira...");
        this.qtdAguaCaldeira = 0;
        System.out.println("Caldeira esvaziada..");
    }

    private void ligarResistencia(){
        System.out.println("Ligando a resistência");
        this.resistenciaLigada = true;
    }

    private void desligarResistencia(){
        System.out.println("Desligando a resistência");
        this.resistenciaLigada = false;
    }
}
