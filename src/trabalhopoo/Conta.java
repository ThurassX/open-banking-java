package trabalhopoo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDateTime;

public abstract class Conta implements Serializable{

    private final String  numCont;
    protected int pin;
    protected Usuario titular;
    protected final double limite;
    protected double taxa,saldo;

    public Conta(int pin, Usuario titular) {
        this.pin = pin;
        this.saldo=0;
        this.titular = titular;
        this.limite=1000000;
        this.numCont =gerarNumeroConta() ;
    }
    
    protected abstract int getTamanhoConta();
    protected abstract double getTaxa();
    
    
    protected String gerarNumeroConta() {

    int tamanho = getTamanhoConta(); 

    String numero ="";

    for (int i=0;i<tamanho;i++) {
        int digito = (int)(Math.random() * 10);
        numero+=digito; // vai formando o número
    }

    return numero;
}
    
    
    protected void transferir(double valor, Conta destino, int pinDigitado){
     
        if (this.numCont.equals(destino.getNumCont())) {
        System.out.println("Não pode transferir para a própria conta!");
        return;
    }
        if (this.pin != pinDigitado) {
        System.out.println("PIN incorreto!");
        return;
    }
        if (valor <= 0) {
        System.out.println("Valor inválido!");
        return;
    }
        
        if (valor + this.getTaxa() > this.saldo) {
    System.out.println("Saldo insuficiente!");
    return;
}
    
    
     //Verificar limite do banco
    if (valor > getLimite()) {
        System.out.println("Valor acima do limite permitido!");
        return;
    }

        if(destino.getTamanhoConta() == this.getTamanhoConta()){
        this.saldo = this.saldo - valor;
        destino.setSaldo(destino.getSaldo() + valor);
        System.out.println("Transferência realizada com sucesso!");
        gravarHistorico("transferência", valor, destino.getNumCont());
        destino.gravarHistorico("Recebeu", valor, this.numCont);
    } else {
        this.saldo = this.saldo - valor - this.getTaxa();
        destino.setSaldo(destino.getSaldo() + valor);
        System.out.println("Transferência realizada com sucesso!");
        gravarHistorico("transferência", valor, destino.getNumCont());
        destino.gravarHistorico("Recebeu", valor, this.numCont);
    }

    Contas gestor = new Contas();
    gestor.actualizarConta(this);
    gestor.actualizarConta(destino);
        
    }

    
    protected void depositar(double valor) {

    if (valor <= 0) {
        System.out.println("Valor inválido para depósito!");
        return;
    }

    this.saldo += valor;
    gravarHistorico("deposito",valor,this.numCont);

    System.out.println("Depósito realizado com sucesso!");
    
    new Contas().actualizarConta(this);
    }
    
   
    

    
    protected void levantar(double valor, int pinDigitado) {

    if (this.pin != pinDigitado) {
        System.out.println("PIN incorreto!");
        return;
    }

    if (valor <= 0) {
        System.out.println("Valor inválido!");
        return;
    }

    //verificar limite da conta
    if (valor > this.getLimite()) {
        System.out.println("Valor acima do limite permitido!");
        return;
    }

    if (valor>this.saldo) {
        System.out.println("Saldo insuficiente!");
        return;
    }

    this.saldo -= valor;

    gravarHistorico("levantamento",valor,null);
    System.out.println("Levantamento realizado com sucesso!");
     new Contas().actualizarConta(this);
    

}
    
    
    protected void consultarSaldo(int pinDigitado) {

    if (this.pin!=pinDigitado) {
        System.out.println("PIN incorreto!");
        return;
    }

    System.out.println("Saldo atual: " + this.saldo);
    gravarHistorico("consulta de saldo",this.saldo,null);
}

    
    private void gravarHistorico(String tipo,double valor,String destino) {

    try (BufferedWriter bw =new BufferedWriter(new FileWriter(numCont + ".txt", true))) {

        String texto ="data:"+LocalDateTime.now()+"; tipo:"+tipo +"; valor:"+valor;

        //se houver destino
        if (destino != null) {

            texto += "; destino:" + destino;
        }

        bw.write(texto);

        bw.newLine();

    } catch (IOException e) {

        System.out.println("Erro ao gravar histórico!");
    }
}
        
    
    protected void verHistorico(int pinDigitado) {

    //validar PIN
    if (this.pin!=pinDigitado) {
        System.out.println("PIN incorreto!");
        return;
    }

    System.out.println("===== HISTÓRICO DA CONTA =====");

    try (BufferedReader br =new BufferedReader(new FileReader(this.numCont + ".txt"))) {

        String linha;

        boolean vazio = true;

        while ((linha = br.readLine()) != null) {
            System.out.println(linha);
            vazio = false;
        }

        if (vazio) {
            System.out.println("Sem operações registadas.");
        }

    } catch (IOException e) {

        System.out.println("Erro ao ler o histórico! "+e.getMessage());
    }
}
        
        
    protected void mostrarDadosConta() {

    System.out.println("Número da conta: " + numCont);
    System.out.println("Titular: " + titular);
    System.out.println("Saldo: " + saldo);
}

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }
 
    public String getNumCont() {
        return numCont;
    }

    public int getPin() {
        return pin;
    }

    public Usuario getTitular() {
        return titular;
    }


    public double getLimite() {
        return limite;
    }

    public double getSaldo() {
        return saldo;
    }
    
    @Override
public String toString() {
    return numCont + " - Saldo: " + saldo;
}


    
    
    
    
    

}