import java.util.*;

public class AFND {
    Set<String> estados = new HashSet<>();
    Set<String> alfabeto = new HashSet<>();
    Map<String, Map<String, Set<String>>> transicoes = new HashMap<>();
    String estadoInicial;
    Set<String> estadosFinais = new HashSet<>();
}
