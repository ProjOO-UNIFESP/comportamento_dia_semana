public class SextaFeira implements Estrategia {

    @Override
    public void executar(String usuario, String informacao) {
        System.out.println("Usuário: " + usuario);
        System.out.println("Dia consultado: sexta-feira");
        System.out.println("Prioridade: " + prioridade());
        System.out.println("Mensagem: Finalize a semana com chave de ouro! Registre o que foi concluído em \""
                + informacao + "\".");
    }

    @Override
    public String prioridade() {
        return "MÉDIA";
    }
}
