public class TercaFeira implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: terça-feira");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Hora de avançar! Dedique energia para concluir \""
                + informacao + "\" hoje.");
    }

    @Override
    public String prioridade() {
        return "ALTA";
    }
}
