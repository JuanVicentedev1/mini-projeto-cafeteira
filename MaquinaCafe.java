package tech.buildrun.cafeteria;

public interface MaquinaCafe {

    // o que vai ser feito
    // oq a maquina de cafe vai ser feito basicamente

    void ligar ();
    void desligar ();
    void colocarCachimbo();
    void retirarCachimbo();
   void selecionarModo(ModoCafe modoCafe);
    void fazerCafe();
}
