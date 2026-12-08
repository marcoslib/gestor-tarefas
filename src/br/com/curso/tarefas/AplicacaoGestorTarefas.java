package br.com.curso.tarefas;

import br.com.curso.tarefas.dominio.Responsavel;
// import br.com.curso.tarefas.dominio.Tarefa;
import br.com.curso.tarefas.dominio.Tarefa;
import br.com.curso.tarefas.dominio.TarefaComum;
import br.com.curso.tarefas.dominio.TarefaUrgente;
import java.math.BigDecimal;
import java.time.LocalDate;
import br.com.curso.tarefas.dominio.GestorTarefas;

public class AplicacaoGestorTarefas {

  public static void main(String[] args) {

    Responsavel responsavel = new Responsavel();
    responsavel.cadastrar("F12345", "Marina Souza");
        
    TarefaComum tarefaRevisarRequisitos = new TarefaComum();
tarefaRevisarRequisitos.cadastrarTarefaComum(
        "TAR-001",
        "Revisar requisitos",
        "Conferir os requisitos do projeto",
        3,
        LocalDate.of(2026, 10, 10),
        new BigDecimal("150.00"),
        responsavel
);

TarefaComum tarefaImplementarTela = new TarefaComum();
tarefaImplementarTela.cadastrarTarefaComum(
        "TAR-002",
        "Implementar a tela inicial",
        "Criar a estrutura visual inicial",
        2,
        LocalDate.of(2026, 10, 12),
        new BigDecimal("300.00"),
        responsavel
);
TarefaUrgente tarefaValidarAplicacao = new TarefaUrgente();
tarefaValidarAplicacao.cadastrarTarefaUrgente(
        "TAR-003",
        "Corrigir falha de validação",
        "Corrigir a falha antes da publicação",
        1,
        LocalDate.of(2026, 10, 8),
        new BigDecimal("500.00"),
        responsavel,
        "Publicação bloqueada"
);
    
    GestorTarefas gestor = new GestorTarefas();
  
    gestor.adicionarTarefa(tarefaRevisarRequisitos);
    gestor.adicionarTarefa(tarefaImplementarTela);
    gestor.adicionarTarefa(tarefaValidarAplicacao);

   // gestor.iniciarTarefasPendentes();

    System.out.println("=== GESTOR DE TAREFAS ===");
        System.out.println(
                "Quantidade de tarefas: "
                + gestor.obterQuantidadeTarefas()
        );
        System.out.println();
    gestor.exibirResumo();
    System.out.println();

    gestor.exibirTarefasDoResponsavel("F12345");
    Tarefa inexistente = gestor.buscarPorCodigo("TAR-999");
    if (inexistente == null) {
      System.out.println("Tarefa TAR-999 não encontrada.");
    }
    Tarefa encontrada = gestor.buscarPorCodigo("TAR-002");

    if (encontrada != null) {
      System.out.println("Encontrada: " + encontrada.obterTitulo());
    }
  Tarefa prioritaria = gestor.buscarMaiorPrioridade();

 if (prioritaria != null) {
    System.out.println(
            "Próxima tarefa: " + prioritaria.obterTitulo()
    );
}
 //   System.out.println("- " + tarefaRevisarRequisitos.obterTitulo());
 //   System.out.println("- " + tarefaImplementarTela.obterTitulo());
 //   System.out.println("- " + tarefaValidarAplicacao.obterTitulo());
 //   System.out.println(
 //       "Quantidade de tarefas: " + gestor.obterQuantidadeTarefas());
 
 System.out.println(
                "Tarefas pendentes: " + gestor.contarPendentes()
        );

    responsavel.ativar();

//    boolean iniciou = tarefaRevisarRequisitos.iniciar();

   

 //   if (iniciou) {
 //     System.out.println("Tarefa iniciada.");
 //   } else {
 //     System.out.println("Tarefa não iniciada: responsável inativo.");
 //   }

    for (int hora = 1; hora <= 3; hora++) {
      boolean registrou = tarefaRevisarRequisitos.registrarHoraTrabalhada();

  //    if (registrou) {
  //      System.out.println(
  //          "Hora registrada: "
  //              + tarefaRevisarRequisitos.obterHorasRealizadas());
  //    }
  //    System.out.println(tarefaRevisarRequisitos.obterSituacao());
    }

  //  tarefaImplementarTela.iniciar();

    while (!tarefaImplementarTela.estaConcluida()) {
      tarefaImplementarTela.registrarHoraTrabalhada();

  //    System.out.println(
  //        tarefaImplementarTela.obterTitulo()
  //            + ": "
  //            + tarefaImplementarTela.obterHorasRealizadas()
  //            + " hora(s)");
    }

    int tentativa = 1;
    boolean tarefaIniciada;

 //   do {
  //    tarefaIniciada = tarefaValidarAplicacao.iniciar();
  //    System.out.println("Tentativa de início: " + tentativa);
  //    tentativa++;
 //   } while (!tarefaIniciada && tentativa <= 3);

 //   boolean concluiu = tarefaValidarAplicacao.concluir();

  //  if (concluiu) {
  //    System.out.println("Validação concluída.");
  //  }

    String operacao = "CONSULTAR";

    switch (operacao) {
      case "INICIAR":
   //     System.out.println("Operação escolhida: iniciar tarefa.");
        break;
      case "CONCLUIR":
   //     System.out.println("Operação escolhida: concluir tarefa.");
        break;
      case "CONSULTAR":
   //     System.out.println("Operação escolhida: consultar tarefa.");
        break;
      default:
        System.out.println("Operação desconhecida.");

    }

    boolean codigoEncontrado = tarefaRevisarRequisitos.possuiCodigo("TAR-999");

    if (codigoEncontrado) {
      System.out.println("Tarefa TAR-001 encontrada.");
    }

    BigDecimal limite = new BigDecimal("100.00");

 //   if (tarefaRevisarRequisitos.possuiCustoAcimaDe(limite)) {
 //     System.out.println("A tarefa possui custo acima de R$ 100,00.");
 //   }

 //   if (tarefaValidarAplicacao.possuiCustoAcimaDe(limite)) {
 //     System.out.println("A tarefa validar possui custo acima de R$ 100,00.");
 //   }

    System.out.println();

    
    System.out.println(
                "Tarefas pendentes: " + gestor.contarPendentes()
        );
      
        gestor.iniciarTarefasPendentes();
        gestor.exibirResumo();

 //   System.out.println();
 //   System.out.println("=== RESUMO FINAL ===");
 //   System.out.println(
 //       tarefaRevisarRequisitos.obterCodigo()
 //           + " - "
 //           + tarefaRevisarRequisitos.obterTitulo()
 //           + " - "
 //           + tarefaRevisarRequisitos.obterSituacao());

 //   System.out.println(
 //       tarefaImplementarTela.obterCodigo()
 //           + " - "
 //           + tarefaImplementarTela.obterTitulo()
 //           + " - "
 //            + tarefaImplementarTela.obterSituacao());

 //   System.out.println(
 //       tarefaValidarAplicacao.obterCodigo()
 //           + " - "
 //           + tarefaValidarAplicacao.obterTitulo()
 //           + " - "
 //           + tarefaValidarAplicacao.obterSituacao());

  }

}
