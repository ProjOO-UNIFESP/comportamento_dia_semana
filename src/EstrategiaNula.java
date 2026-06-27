
public class EstrategiaNula implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: inválido ou não reconhecido");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Nenhuma estratégia encontrada para o dia informado. "
                + "Verifique o nome e tente novamente.");
    }

    @Override
    public String prioridade() {
        return "N/A";
    }
}
