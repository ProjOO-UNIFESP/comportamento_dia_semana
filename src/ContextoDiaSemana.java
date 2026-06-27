import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.HashMap;
import java.util.Map;

public class ContextoDiaSemana {

    private Estrategia estrategia;

    private static final Map<String, Estrategia> ESTRATEGIAS = new HashMap<>();

    static {
        SegundaFeira seg = new SegundaFeira();
        TercaFeira ter = new TercaFeira();
        QuartaFeira qua = new QuartaFeira();
        QuintaFeira qui = new QuintaFeira();
        SextaFeira sex = new SextaFeira();
        Sabado sab = new Sabado();
        Domingo dom = new Domingo();

        ESTRATEGIAS.put("segunda-feira", seg);
        ESTRATEGIAS.put("segunda", seg);
        ESTRATEGIAS.put("terca-feira", ter);
        ESTRATEGIAS.put("terça-feira", ter);
        ESTRATEGIAS.put("terca", ter);
        ESTRATEGIAS.put("terça", ter);
        ESTRATEGIAS.put("quarta-feira", qua);
        ESTRATEGIAS.put("quarta", qua);
        ESTRATEGIAS.put("quinta-feira", qui);
        ESTRATEGIAS.put("quinta", qui);
        ESTRATEGIAS.put("sexta-feira", sex);
        ESTRATEGIAS.put("sexta", sex);
        ESTRATEGIAS.put("sabado", sab);
        ESTRATEGIAS.put("sábado", sab);
        ESTRATEGIAS.put("domingo", dom);
    }

    public ContextoDiaSemana() {
        this.estrategia = new EstrategiaNula();
    }

    public void definirEstrategiaPorDiaAtual() {
        DayOfWeek dia = LocalDate.now().getDayOfWeek();
        String chave = switch (dia) {
            case MONDAY -> "segunda-feira";
            case TUESDAY -> "terca-feira";
            case WEDNESDAY -> "quarta-feira";
            case THURSDAY -> "quinta-feira";
            case FRIDAY -> "sexta-feira";
            case SATURDAY -> "sabado";
            case SUNDAY -> "domingo";
        };
        this.estrategia = ESTRATEGIAS.getOrDefault(chave, new EstrategiaNula());
    }

    public void definirEstrategiaPorNome(String nomeDia) {
        String chave = nomeDia.trim().toLowerCase();
        this.estrategia = ESTRATEGIAS.getOrDefault(chave, new EstrategiaNula());
    }

    public void executar(String usuario, String informacao) {
        estrategia.executar(usuario, informacao);
    }

    public String nomeDiaAtual() {
        DayOfWeek dia = LocalDate.now().getDayOfWeek();
        return switch (dia) {
            case MONDAY -> "segunda-feira";
            case TUESDAY -> "terça-feira";
            case WEDNESDAY -> "quarta-feira";
            case THURSDAY -> "quinta-feira";
            case FRIDAY -> "sexta-feira";
            case SATURDAY -> "sábado";
            case SUNDAY -> "domingo";
        };
    }
}