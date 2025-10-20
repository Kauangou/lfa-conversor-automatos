import java.util.*;

public class AFD {
    Set<Set<String>> estados = new HashSet<>();
    Set<String> alfabeto = new HashSet<>();
    Map<Set<String>, Map<String, Set<String>>> transicoes = new HashMap<>();
    Set<String> estadoInicial;
    Set<Set<String>> estadosFinais = new HashSet<>();
}
