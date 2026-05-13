/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.templatemethod;

/**
 *
 * @author gleisy
 */
public class ProcessadorClientes extends ProcessadorArquivo {
    @Override
    protected void validarEstrutura() {
        System.out.println("Validando: Verificando colunas de Nome, CPF e E-mail.");
    }

    @Override
    protected void lerDados() {
        System.out.println("Lendo: Extraindo registros de novos clientes.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando: Higienizando CPFs e verificando duplicatas.");
    }
}