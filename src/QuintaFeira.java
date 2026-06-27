public class QuintaFeira implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: quinta-feira");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Colabore com alguém! Compartilhe o progresso de \""
                + informacao + "\" com sua equipe.");
    }

    @Override
    public String prioridade() {
        return "MÉDIA";
    }
}
