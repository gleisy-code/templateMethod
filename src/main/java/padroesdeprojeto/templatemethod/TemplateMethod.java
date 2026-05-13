/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package padroesdeprojeto.templatemethod;

/**
 *
 * @author gleisy
 */
public class TemplateMethod {

   public static void main(String[] args) {

        // Clientes
        ProcessadorArquivo procClientes = new ProcessadorClientes();//criar um processador de clientes;
        System.out.println("[ARQUIVO CLIENTES]");
        procClientes.processarArquivo();//executar o processamento;
        // Produtos
        ProcessadorArquivo procProdutos = new ProcessadorProdutos();//criar um processador de produtos;
        System.out.println("[ARQUIVO PRODUTOS]");
        procProdutos.processarArquivo();//executar o processamento;
        //Vendas
       ProcessadorArquivo procVendas = new ProcessadorVendas();//criar um processador de vendas;
        System.out.println("[ARQUIVO VENDAS]");
        procVendas.processarArquivo();//executar o processamento.
    }
}