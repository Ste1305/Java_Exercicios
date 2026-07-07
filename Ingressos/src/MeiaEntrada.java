public class MeiaEntrada extends Ingresso{

    //construtor necessario
    public MeiaEntrada(String nomeFilme, boolean dublado, boolean legendado) {
        super(nomeFilme, dublado, legendado);
    }

    //método com desconto
    public double valorReal(){
        return this.valor / 2;
    }
}
