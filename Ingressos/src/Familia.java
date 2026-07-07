public class Familia extends Ingresso{
    private int membrosFamilia;

    //construtor necessario
    public Familia(int membrosFamilia, String nomeFilme, boolean dublado, boolean legendado) {
        super(nomeFilme, dublado, legendado);
        this.membrosFamilia = membrosFamilia;
    }

    public int getMembrosFamilia(){
        return this.membrosFamilia;
    }

    //método com desconto ou não
    public double valorReal(int membrosFamilia){
        double valorParcial = this.valor * membrosFamilia;
        if(membrosFamilia > 3){
            return valorParcial - ((valorParcial * 5) / 100);
        }
        else{
            return valorParcial;
        }
    }
}
