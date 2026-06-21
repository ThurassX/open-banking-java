package trabalhopoo;

public class ContaA extends Conta{

    public ContaA(int pin, Usuario titular) {
        super(pin, titular);
    }

    

    @Override
    protected int getTamanhoConta() {
return 13;
    }

    @Override
    protected double getTaxa() {
return 20;
    }

 @Override
    public String toString() {
        return getNumCont() + " - Saldo: " + getSaldo() + " [Conta A]";
    }

     

  
}
