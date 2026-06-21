package trabalhopoo;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class OpenBanking {

    private ArrayList<Usuario> usuarios;

    public OpenBanking() {

        this.usuarios =carregarUsuarios();
    }


    public Usuario validarLogin(String email, String senha) {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("usuarios.dat"))) {
        while (true) {
            try {
                Usuario u = (Usuario) ois.readObject();
                if (u.getEmail_app().equals(email) && u.getSenha_app().equals(senha)) {
                    
                    //actualiza as contas com dados frescos do contas.dat
                    Contas gestorContas = new Contas();
                    for (int i = 0; i < u.getContas().size(); i++) {
                        Conta contaActualizada = gestorContas.buscarConta(u.getContas().get(i).getNumCont());
                        if (contaActualizada != null) {
                            u.getContas().set(i, contaActualizada);
                        }
                    }
                    
                    return u; // retorna o utilizador com contas actualizadas
                }
            } catch (EOFException eof) {
                break;
            }
        }
    } catch (IOException | ClassNotFoundException e) {
        System.out.println("Erro ao validar login: " + e.getMessage());
    }
    System.out.println("Email ou senha incorrectos!");
    return null;
}
    
    
    public void actualizarUsuario(Usuario usuarioActualizado) {
    for (int i = 0; i < usuarios.size(); i++) {
        Usuario u = usuarios.get(i);
        
        boolean mesmaPessoa;
        if (u.getEmail_app() != null && usuarioActualizado.getEmail_app() != null) {
            mesmaPessoa = u.getEmail_app().equals(usuarioActualizado.getEmail_app());
        } else {
            mesmaPessoa = u.getNome().equals(usuarioActualizado.getNome());
        }
        
        if (mesmaPessoa) {
            usuarios.set(i, usuarioActualizado);
            guardarUsuarios();
            return;
        }
    }
    usuarios.add(usuarioActualizado);
    guardarUsuarios();
}
    
    
    
    public String gerarEmail(String nome) {

        int numero = (int)(Math.random() * 1000);

        return nome.toLowerCase() + numero + "@openbank.com";
    }    
    private void guardarUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("usuarios.dat"))) {
        for (Usuario u : usuarios) {
            oos.writeObject(u);
        }
        System.out.println("Utilizador guardado com sucesso!");
    } catch (IOException e) {
        System.out.println("Erro ao guardar utilizadores: " + e.getMessage());
    }
}
    
    
    
    private ArrayList<Usuario> carregarUsuarios() {
    ArrayList<Usuario> lista = new ArrayList<>();
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("usuarios.dat"))) {
        while (true) {
            try {
                lista.add((Usuario) ois.readObject());
            } catch (EOFException eof) {
                break;
            }
        }
    } catch (IOException | ClassNotFoundException e) { 
    }
    return lista;
}
    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}