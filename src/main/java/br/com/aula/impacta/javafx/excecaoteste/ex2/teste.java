package br.com.aula.impacta.javafx.excecaoteste.ex2;

public class teste {

    public static void main(String[] args) {
        try {
            metodo1();
        } catch (Exception e) {
            System.out.println("Erro capturado no main:");
            e.printStackTrace();
        }
    }

    public static void metodo1() throws Exception {
        try {
            metodo2();
        } catch (Exception e) {
            // Encadeando a exceção original
            throw new Exception("Exceção tratada e reenviada no metodo1", e);
        }
    }

    public static void metodo2() throws Exception {
        // Simulando um erro
        throw new Exception("Exceção lançada no metodo2");
    }
}
