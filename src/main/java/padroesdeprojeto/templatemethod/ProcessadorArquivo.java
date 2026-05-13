/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.templatemethod;

/**
 *
 * @author gleisy
 */
public abstract class ProcessadorArquivo {

    // define o algoritmo fixo
    public final void processarArquivo() {
        abrirArquivo();
        validarEstrutura();
        lerDados();
        processarDados();
        salvarResultado();
        fecharArquivo();
        System.out.println("=========================================");
    }

    // etapas gerais
    private void abrirArquivo() {
        System.out.println("Status: Abrindo arquivo no sistema...");
    }

    private void salvarResultado() {
        System.out.println("Status: Salvando resultados no Banco de Dados...");
    }

    private void fecharArquivo() {
        System.out.println("Status: Fechando arquivo e liberando memória.");
    }

    // etapas variaveis(pelas subclasses
    protected abstract void validarEstrutura();
    protected abstract void lerDados();
    protected abstract void processarDados();
}