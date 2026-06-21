package trabalhopoo;

public class ContaB extends Conta {

    public ContaB(int pin, Usuario titular) {
        super(pin, titular);
    }



    @Override
    protected int getTamanhoConta() {
        return 10;
    }
    
        @Override
    protected double getTaxa() {
return 30;
    }
    
     @Override
    public String toString() {
        return getNumCont() + " - Saldo: " + getSaldo() + " [Conta B]";
    
}

}
