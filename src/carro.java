package lenin.src;

public class carro {
        String carro;
        String modelo;
        String marca;
        String cor;
        int ano;
        int valocidadeAtual= 0;
        double combustivel;

    public void acelera(){
        valocidadeAtual += 10;
    }
    public void freiar (){
        valocidadeAtual -= 5;
    }
    
}
