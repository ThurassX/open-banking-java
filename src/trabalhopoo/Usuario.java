package trabalhopoo;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Serializable;
import java.util.ArrayList;

public class Usuario implements Serializable{

    
    private String nome,senha_app,sexo, email_app,telefone;
    private int idade;
     private ArrayList<Conta> contas;

    public Usuario(String nome, String sexo, String telefone, int idade) {
        this.nome = nome;
        this.sexo = sexo;
        this.telefone = telefone;
        this.idade = idade;
        this.contas = new ArrayList<>();
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public String getSenha_app() {
        return senha_app;
    }

    public void setEmail_app(String email_app) {
        this.email_app = email_app;
    }

    public void setSenha_app(String senha_app) {
        this.senha_app = senha_app;
    }

    public String getEmail_app() {
        return email_app;
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    public String getTelefone() {
        return telefone;
    }

    public int getIdade() {
        return idade;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    
    public void guardarConta(Conta conta){
    contas.add(conta);
    
    try (BufferedWriter escritor =new BufferedWriter(new FileWriter("contas.txt",true))) {

        escritor.write(
                "Nome: "+this.nome+ ";" +
                "Sexo: "+this.sexo+";"+        
                "Contacto: "+this.getTelefone() + ";" +
                "Idade: "+this.idade+";"+        
                "Conta: "+conta.getNumCont()+ ";" +
                "Pin: "+conta.getPin()+";"
            );

            escritor.newLine();
        

    } catch (Exception e) {

        System.out.println("Erro ao guardar usuários-"+e.getMessage());
    }
    
    
    }
    
        
    /*
    public void verContas(Usuario usuario){
    
        System.out.println(usuario.getNome());
           for (int i = 0; i < usuario.getContas().size(); i++) {
        Conta c = usuario.getContas().get(i);
        System.out.println((i + 1) + " - " + c.getNumCont()
                + " | " + c.getClass().getSimpleName()
                + " | Saldo: " + c.getSaldo());
    }
        
    }
    */
    

        }


