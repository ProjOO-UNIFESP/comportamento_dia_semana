public class SegundaFeira implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: segunda-feira");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Começo de semana! Organize suas prioridades e coloque \""
                + informacao + "\" no topo da lista.");
    }

    @Override
    public String prioridade() {
        return "ALTA";
    }
}
