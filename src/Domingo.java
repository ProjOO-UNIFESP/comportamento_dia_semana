public class Domingo implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: domingo");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Planeje a próxima semana! Use \""
                + informacao + "\" como ponto de partida para seu planejamento.");
    }

    @Override
    public String prioridade() {
        return "BAIXA";
    }
}
