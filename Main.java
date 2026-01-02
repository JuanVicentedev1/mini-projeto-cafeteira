package tech.buildrun.cafeteria;

public class Main {
    public static void main(String[] args) {

        DolceGusto dolceGusto = new DolceGusto();


        dolceGusto.ligar();
        dolceGusto.colocarCachimbo();
        dolceGusto.selecionarModo(ModoCafe.AMERICADO);
        dolceGusto.fazerCafe();

        System.out.println("==============");

        dolceGusto.selecionarModo(ModoCafe.PINGADO);
        dolceGusto.fazerCafe();

    }
}
