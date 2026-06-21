package trabalhopoo;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Contas {
    private ArrayList<Conta> contas;

    public Contas() {
        this.contas = carregarContas(); // carrega ao iniciar
    }

    public void gravarConta(Conta conta) {
        contas.add(conta);
        guardarFicheiro();
    }
    
    
    public Conta buscarConta(String numeroConta) {
    for (Conta c : contas) {
        if (c.getNumCont().equals(numeroConta)) {
            return c;
        }
    }
    System.out.println("Conta inexistente!");
    return null;
}
       
    
    public boolean contaExiste(String numeroConta) {
    for (Conta c : contas) {
        if (c.getNumCont().equals(numeroConta)) {
            return true;
        }
    }
    return false;
}
     
    public Conta validarTransacao(String numeroConta, int pin) {
        for (Conta c : contas) {
            if (c.getNumCont().equals(numeroConta)&&c.getPin()==(pin)) {
                System.out.println("Conta validada! Titular: " + c.getTitular().getNome());
                return c;
         }
        }
        System.out.println("Número de conta ou PIN incorrectos!");
        return null;
    }

    private void guardarFicheiro() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("contas.dat"))) {
            for (Conta c : contas) {
                oos.writeObject(c);
            }
        } catch (IOException e) {
            System.out.println("Erro ao guardar: " + e.getMessage());
        }
    }

    private ArrayList<Conta> carregarContas() {
        ArrayList<Conta> lista = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("contas.dat"))) {
            while (true) {
                try {
                    lista.add((Conta) ois.readObject());
                } catch (EOFException eof) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) { }
        return lista;
    }
    
     public void actualizarConta(Conta contaActualizada) {
    System.out.println("Saldo novo: " + contaActualizada.getSaldo());
    for (int i = 0; i < contas.size(); i++) {
        if (contas.get(i).getNumCont().equals(contaActualizada.getNumCont())) {
            contas.set(i, contaActualizada);
            break;
        }
    }
    guardarFicheiro();
}
    

    public ArrayList<Conta> getContas() {
        return contas;
    }

}