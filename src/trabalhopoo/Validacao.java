package trabalhopoo;

import java.util.Scanner;

public class Validacao {
    
    
    public static String validarChar(Scanner sc){
    String resposta;
    do {
        resposta = sc.nextLine().trim();
        if (!resposta.matches("[sSnN]")) {
            System.out.print("Opção inválida! Digite apenas s ou n: ");
        }
    } while (!resposta.matches("[sSnN]"));
    return resposta.toLowerCase();
}

    //nomes só deverm letras,nao pode estar vazio
    public static String validarNome(Scanner sc) {
        String nome;
        do {
            nome = sc.nextLine().trim();
            if (nome.isEmpty()) {
               System.out.print("[Nome não pode estar vazio! ]: ");
            } else if (!nome.matches("[a-zA-ZÀ-ÿ]+")) {
                System.out.print("Nome só pode conter letras! Tente novamente: ");
            }
        } while (nome.isEmpty() || !nome.matches("[a-zA-ZÀ-ÿ]+"));
        return nome;
    }

    //sexo:só m, f, M ou F
    public static String validarSexo(Scanner sc) {
        String sexo;
        do {
            sexo = sc.nextLine().trim();
            if (!sexo.matches("[mMfF]")) {
                System.out.print("Sexo inválido! Digite apenas m ou f: ");
            }
        } while (!sexo.matches("[mMfF]"));
        return sexo.toLowerCase();
    }

    //idade deve sermaior d 17 ano
    public static int validarIdade(Scanner sc) {
        int idade = 0;
        boolean valido = false;
        do {
            try {
                idade = Integer.parseInt(sc.nextLine().trim());
                if (idade <= 17) {
                    System.out.print("Deve ter mais de 17 anos! Tente novamente: ");
                } else {
                    valido = true;
                }
            } catch (NumberFormatException e) {
                System.out.print(e.getMessage()+"-Idade inválida! Digite um número: ");
            }
        } while (!valido);
        return idade;
    }

    // contatactos devem comecarcom 84, 86 ou 82 e os memos tem 9 somente dígitos
    public static String validarContacto(Scanner sc) {
        String contacto;
        do {
            contacto = sc.nextLine().trim();
            if (!contacto.matches("[0-9]+")) {
                System.out.print("Contacto só pode conter números! Tente novamente: ");
            } else if (contacto.length() != 9) {
                System.out.print("Contacto deve ter 9 dígitos! Tente novamente: ");
            } else if (!contacto.startsWith("84") && !contacto.startsWith("86") && !contacto.startsWith("82")) {
                System.out.print("Contacto deve começar com 84, 86 ou 82! Tente novamente: ");
            }
        } while (!contacto.matches("[0-9]+") || contacto.length() != 9 ||
                (!contacto.startsWith("84") && !contacto.startsWith("86") && !contacto.startsWith("82")));
        return contacto;
    }

    //pin d contas bancarias devem ser numeros maiores que 0 e somente com 4digitos
    public static int validarPin(Scanner sc) {
        String pin;
        do {
            pin = sc.nextLine().trim();
            if (!pin.matches("[0-9]{4}")) {
                System.out.print("PIN deve ter exactamente 4 dígitos! Tente novamente: ");
            }
        } while (!pin.matches("[0-9]{4}"));
        return Integer.parseInt(pin);
    }

    //valor,ou o dinheiro movimentado deve ser maior que 0
    public static double validarValor(Scanner sc) {
        double valor = 0;
        boolean valido = false;
        do {
            try {
                valor = Double.parseDouble(sc.nextLine().trim());
                if (valor <= 0) {
                    System.out.print("Valor deve ser maior que 0! Tente novamente: ");
                } else {
                    valido = true;
                }
            } catch (NumberFormatException e) {
                System.out.print(e.getMessage()+"-Valor inválido! Digite um número: ");
            }
        } while (!valido);
        return valor;
    }

    // email de acessoa a app tem que ter nome do usuario...@openbanking.com
    public static String validarEmail(Scanner sc) {
        String email;
        do {
            email = sc.nextLine().trim();
            if (!email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                System.out.print("Email inválido! Tente novamente: ");
            }
        } while (!email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"));
        return email;
    }

    //ssenha de acesso a app deve ter 5 a 7 caracteres, só letras e números
    public static String validarSenha(Scanner sc) {
        String senha;
        do {
            senha = sc.nextLine().trim();
            if (!senha.matches("[a-zA-Z0-9]{5,7}")) {
                System.out.print("Senha deve ter entre 5 e 7 caracteres, só letras e números! Tente novamente: ");
            }
        } while (!senha.matches("[a-zA-Z0-9]{5,7}"));
        return senha;
    }
    
    public static int validarInt(Scanner sc) {
    int valor = 0;
    boolean valido = false;
    do {
        try {
            valor = Integer.parseInt(sc.nextLine().trim());
            valido = true;
        } catch (NumberFormatException e) {
            System.out.print(e.getMessage()+"-Digite um número válido: ");
        }
    } while (!valido);
    return valor;
}
    //numeor de contas bancarias devem ter 13, 10 ou 8 digitos que correspondem as ContasA, B e C respectivamente
    public static String validarNumeroConta(Scanner sc) {
    String numero;
    do {
        numero = sc.nextLine().trim();
        if (!numero.matches("[0-9]+")) {
            System.out.print("Número de conta só pode conter dígitos! Tente novamente: ");
        } else if (numero.length() != 13 && numero.length() != 10 && numero.length() != 8) {
            System.out.print("Número de conta inválido! Deve ter 13, 10 ou 8 dígitos! Tente novamente: ");
        }
    } while (!numero.matches("[0-9]+") || (numero.length() != 13 && numero.length() != 10 && numero.length() != 8));
    return numero;
}
    
    
    
}
