/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.templatemethod;

/**
 *
 * @author gleisy
 */
public class ProcessadorProdutos extends ProcessadorArquivo {
    @Override
    protected void validarEstrutura() {
        System.out.println("Validando: Verificando colunas de Código, Preço e Estoque.");
    }

    @Override
    protected void lerDados() {
        System.out.println("Lendo: Carregando catálogo de produtos.");
    }

    @Override
    protected void processarDados() {
        System.out.println("Processando: Aplicando margem de lucro e atualizando estoque.");
    }
}