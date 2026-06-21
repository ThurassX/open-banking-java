package trabalhopoo;

import java.util.Scanner;

public class Menu {

    Scanner sc=new Scanner (System.in);
    private Usuario usuarioAtivo = null;
    Contas gestorContas=new Contas();
    private GestorClientes gestorClientes = new GestorClientes();

    
    public void iniciar(){
        int op;
        System.out.println("======* POOI *======");
        do{
        System.out.println("1- aceder ao open banking\n2- criar conta open bankig\n3- criar conta bancaria\n4- sair\nselecione: ");
        op=Validacao.validarInt(sc);
        }while(op<1||op>4);
        
        switch(op){
            case 1: System.out.print("digita o email: ");
                String email=Validacao.validarEmail(sc);
                System.out.print("digite a senha: ");
                String senha=Validacao.validarSenha(sc);
                OpenBanking sistema = new OpenBanking();
                Usuario usuario =sistema.validarLogin(email, senha);
                if (usuario != null) {
                    login(usuario);
                } else {
                    System.out.println("Email ou senha incorrectos!");
                    iniciar();
                };break;
                
            case 2:
                usuarioAtivo = recolherDadosUsuario(sc);
                System.out.println("adicione uma conta bancaria");
                System.out.println("digite o numero da conta bancaria: ");
                String numconta =Validacao.validarNumeroConta(sc);
                System.out.println("o pin da conta: ");
                int pin =Validacao.validarPin(sc);

                Contas gestorContas = new Contas();
                Conta conta = gestorContas.validarTransacao(numconta, pin);

                if (conta == null) {
                    System.out.println("Conta bancária não encontrada ou PIN incorrecto!");
                    break;
                }

                usuarioAtivo.guardarConta(conta);
                System.out.println("depois de guardar conta");
                System.out.println("defina a sua senha da app: ");
                String senha_app =Validacao.validarSenha(sc);
                System.out.println("depois de validar senha");
                usuarioAtivo.setSenha_app(senha_app);
                System.out.println("depois de setSenha");
                OpenBanking sistema1 = new OpenBanking();
                System.out.println("depois de new openbanking");
                usuarioAtivo.setEmail_app(sistema1.gerarEmail(usuarioAtivo.getNome()));
                System.out.println("depois do setEmail");
                sistema1.actualizarUsuario(usuarioAtivo);
                System.out.println("depois de actualizarUsuario");
                System.out.println("sucesso, o teu email é: " + usuarioAtivo.getEmail_app());
                login(usuarioAtivo);
                break;
                
            case 3:
                System.out.println("já tem conta bancária? (s/n)");
                String resposta =Validacao.validarChar(sc);
                if("s".equals(resposta)){
                    System.out.println("digite o nome: ");
                    String nome=Validacao.validarNome(sc);
                    System.out.println("digite o contacto: ");
                    String contacto=Validacao.validarContacto(sc);
                    usuarioAtivo=gestorClientes.procurarCliente(nome, contacto);
                    if (usuarioAtivo == null) {
                       System.out.println("Cliente não encontrado!");
                       break;
                    }else
                        do{
                    System.out.println("selecione a conta que deseja criar\n1-ContaA\n2-ContaB\n3-ContaC\n");
                    op=Validacao.validarInt(sc);        
                        }while(op<1||op>3);
                    System.out.println("crie o pin:");
                    pin=Validacao.validarPin(sc);     
                    Conta novaConta = criarConta(op, pin, usuarioAtivo);
                    
                if (novaConta != null) {
                usuarioAtivo.guardarConta(novaConta);
                
                new Contas().gravarConta(novaConta);
                gestorClientes.actualizarCliente(usuarioAtivo);
                System.out.println("Conta criada com sucesso! Número: " + novaConta.getNumCont());
                iniciar();
                }
                }else
                    if("n".equals(resposta)){
                        usuarioAtivo=recolherDadosUsuario(sc);
                do{
                System.out.println("selecione a conta que deseja criar\n1-ContaA\n2-ContaB\n3-ContaC\n");
                op=Validacao.validarInt(sc);
                }while(op<1||op>3);
                System.out.println("crie o pin:");
                pin=Validacao.validarPin(sc);     
                Conta novaConta = criarConta(op, pin, usuarioAtivo);
                if (novaConta != null) {
                usuarioAtivo.guardarConta(novaConta);
                new Contas().gravarConta(novaConta);
                gestorClientes.actualizarCliente(usuarioAtivo);
                System.out.println("Conta criada com sucesso! Número: " + novaConta.getNumCont());
                iniciar();
                } else {
                    System.out.println("Opção inválida!");
                }
                    };break;
                
            case 4: System.out.println("encerrado!");break;   
            default: System.out.println("Erro");break;    
                
        
        }
  
    }
    
    private void login(Usuario usuario) {
        
        System.out.println("bem vindo "+usuario.getNome());
        for (int i=0;i<usuario.getContas().size();i++) {
             System.out.println((i+1) + ". conta: " + usuario.getContas().get(i));
        }
    int op;
    do {
    System.out.print("Selecione a conta: ");
    op =Validacao.validarInt(sc);
    if (op<1||op>usuario.getContas().size()) {
        System.out.println("Opção inválida!");
    }
    }while (op<1||op>usuario.getContas().size());
  
    Conta contaAtiva = usuario.getContas().get(op - 1);
    
    System.out.println("===== MENU DA CONTA =====");
    System.out.println("titular: "+contaAtiva.getTitular().getNome()+" || numero da conta: "+contaAtiva.getNumCont());
    System.out.println("1 - Consultar saldo\n2 - Depositar\n3 - Levantar\n4 - Transferir\n5 - Ver histórico\n6 - Adicionar conta bancaria\n7 - Sair");
    op=Validacao.validarInt(sc);
    int pin;double valor;
    switch(op){
        case 1: System.out.println("digite o pin: "); 
            pin=Validacao.validarPin(sc);
            contaAtiva.consultarSaldo(pin);
              login(usuario);
              break;
            
        case 2: System.out.println("quanto quer depositar: ");
            valor=Validacao.validarValor(sc);
            contaAtiva.depositar(valor);
              login(usuario);
              break;
            
        case 3: System.out.println("digite o pin");
            pin=Validacao.validarPin(sc);
            System.out.println("digite o valor: ");
            valor=Validacao.validarValor(sc);
            contaAtiva.levantar(valor,pin);
              login(usuario);
              break;
            
        case 4: System.out.println("digite o pin");
            int pind=Validacao.validarPin(sc);
            System.out.println("digte o valor: ");
            valor=Validacao.validarValor(sc);
            System.out.println("digte o numero de conta para qual pretende transferir: ");
            String conta=Validacao.validarNumeroConta(sc);
            Contas gestorContas=new Contas();
            if(gestorContas.contaExiste(conta)){
                    Conta contaDestino=gestorContas.buscarConta(conta);
                    contaAtiva.transferir(valor,contaDestino,pind);
                }else
                System.out.println("conta inexistente");
              login(usuario);
              break;
            
        case 5: System.out.println("digite o pin: ");
            pin=Validacao.validarPin(sc);
            contaAtiva.verHistorico(pin);
            login(usuario);
            break;
            
        case 6:            
            System.out.println("digite o numero da conta bancaria: ");
            String numContaNova =Validacao.validarNumeroConta(sc);
            System.out.println("o pin da conta: ");
            int pinNovo =Validacao.validarPin(sc);

            Contas gestorContasNova = new Contas();
            Conta contaNova = gestorContasNova.validarTransacao(numContaNova, pinNovo);
            if (contaNova != null) {
                usuario.guardarConta(contaNova);
                new OpenBanking().actualizarUsuario(usuario);
                System.out.println("Conta adicionada com sucesso!");
                login(usuario);
            } else {
                System.out.println("Número de conta ou PIN incorrectos!");
            }
              login(usuario);
            break;
            
            
        case 7: System.out.println("obrigado"); 
            iniciar();break;    
        default: System.out.println("Erro");break;    
    }
    
        
        
    }
    
    private Usuario recolherDadosUsuario(Scanner sc){
    System.out.print("Nome ");
    String nome =Validacao.validarNome(sc);
    System.out.print("Sexo: ");
    String sexo =Validacao.validarSexo(sc);
    System.out.print("Idade: ");
    int idade =Validacao.validarIdade(sc);
    System.out.print("Contacto: ");
    String contacto =Validacao.validarContacto(sc);
        return new Usuario(nome,sexo,contacto,idade);
}
    
    
    private Conta criarConta(int tipo,int pin,Usuario u) {
    switch (tipo) {
        case 1: return new ContaA(pin,u); // se digitar 1 cria ContaA
        case 2: return new ContaB(pin,u); // se digitar 2 cria ContaB
        case 3: return new ContaC(pin,u); // se digitar 3  cria ContaC
        default: return null;
    }
}
    
    
}
