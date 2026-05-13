/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.templatemethod;

/**
 *
 * @author gleisy
 */
public class ProcessadorVendas extends ProcessadorArquivo {
    @Override
    protected void validarEstrutura() {
        System.out.println("Validando: Verificando colunas de Data, Produto e Valor.");
    }

    @Override
    protected void lerDados() {
        System.out.println("Lendo: Importando registros do PDV.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando: Calculando comissões e totais diários.");
    }
}