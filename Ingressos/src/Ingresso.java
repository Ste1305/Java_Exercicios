public class Ingresso {
    //valores protected
    protected double valor = 30.50;
    protected String nomeFilme;
    protected boolean dublado;
    protected boolean legendado;

    //construtor com parâmetros
    public Ingresso(String nomeFilme, boolean dublado, boolean legendado){
        this.nomeFilme = nomeFilme;
        this.dublado = dublado;
        this.legendado = legendado;
    }

    //getters
    public double getValor(){
        return this.valor;
    }
    public String getNomefilme(){
        return this.nomeFilme;
    }
    public boolean getDublado(){
        return this.dublado;
    }
    public boolean getLegendado(){
        return this.legendado;
    }

    //método para calcular valor real do bilhete
    public double valorReal(){
        return this.valor;
    }


}
