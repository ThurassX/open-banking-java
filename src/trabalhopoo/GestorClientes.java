package trabalhopoo;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

    public class GestorClientes {
    private ArrayList<Usuario> clientes;

    public GestorClientes() {
        this.clientes = carregarClientes();
    }

    public void actualizarCliente(Usuario u) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNome().equals(u.getNome()) &&clientes.get(i).getTelefone().equals(u.getTelefone())) {
                clientes.set(i, u); // actualiza
                guardarFicheiro();
                return;
            }
        }
        clientes.add(u); // adiciona novo
        guardarFicheiro();
    }

    public Usuario procurarCliente(String nome, String contacto) {
        for (Usuario u : clientes) {
            if (u.getNome().equals(nome) && u.getTelefone().equals(contacto)) {
                return u;
            }
        }
        return null;
    }

    private void guardarFicheiro() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("clientes.dat"))) {
            for (Usuario u : clientes) {
                oos.writeObject(u);
            }
        } catch (IOException e) {
            System.out.println("Erro ao guardar: " + e.getMessage());
        }
    }

    private ArrayList<Usuario> carregarClientes() {
        ArrayList<Usuario> lista = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("clientes.dat"))) {
            while (true) {
                try {
                    lista.add((Usuario) ois.readObject());
                } catch (EOFException eof) {
                    
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("erro: "+e.getMessage());}
        return lista;
    }
}
    
    

