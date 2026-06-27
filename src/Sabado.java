public class Sabado implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: sábado");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Dia livre! Aproveite para estudar ou descansar. Sua meta \""
                + informacao + "\" pode esperar um pouco.");
    }

    @Override
    public String prioridade() {
        return "BAIXA";
    }
}
