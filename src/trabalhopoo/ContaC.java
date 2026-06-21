package trabalhopoo;

public class ContaC extends Conta{

    public ContaC(int pin, Usuario titular) {
        super(pin, titular);
    }



    @Override
    protected int getTamanhoConta() {

    return 8;
    }
    
        @Override
    protected double getTaxa() {
return 40;
    }
    
     @Override
    public String toString() {
        return getNumCont() + " - Saldo: " + getSaldo() + " [Conta C]";
    }

    
}
