package lenin.src;

public class Principal{
    public static void main(String[]args){
        carro meuCarro = new carro();
        meuCarro.marca = "Ford";
        meuCarro.modelo = "Ranger";
        meuCarro.cor = "laranja";
        meuCarro.ano = 2026;


        meuCarro.acelera();
        meuCarro.freiar();



        carro carroDoVizinho = new carro();
        carroDoVizinho.marca = "BYD";
        carroDoVizinho.modelo = "Dollfinn";
        carroDoVizinho.cor = "verde";
        carroDoVizinho.ano = 2026;

        carroDoVizinho.acelera();
        carroDoVizinho.acelera();
        carroDoVizinho.freiar();
    }
}