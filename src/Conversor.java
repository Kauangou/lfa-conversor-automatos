import java.util.*;

public class Conversor {

    public static AFD converter(AFND afnd) {
        AFD afd = new AFD();
        afd.alfabeto = afnd.alfabeto;

        Set<String> conjuntoInicial = new HashSet<>();
        conjuntoInicial.add(afnd.estadoInicial);
        afd.estadoInicial = conjuntoInicial;

        Queue<Set<String>> fila = new LinkedList<>();
        fila.add(conjuntoInicial);
        afd.estados.add(conjuntoInicial);

        while (!fila.isEmpty()) {
            Set<String> atual = fila.poll();
            for (String simbolo : afnd.alfabeto) {
                Set<String> novoConjunto = new HashSet<>();
                for (String estado : atual) {
                    if (afnd.transicoes.containsKey(estado) && afnd.transicoes.get(estado).containsKey(simbolo)) {
                        novoConjunto.addAll(afnd.transicoes.get(estado).get(simbolo));
                    }
                }
                if (!novoConjunto.isEmpty()) {
                    afd.transicoes.putIfAbsent(atual, new HashMap<>());
                    afd.transicoes.get(atual).put(simbolo, novoConjunto);
                    if (!afd.estados.contains(novoConjunto)) {
                        afd.estados.add(novoConjunto);
                        fila.add(novoConjunto);
                    }
                }
            }
        }

        for (Set<String> conjunto : afd.estados) {
            for (String f : afnd.estadosFinais) {
                if (conjunto.contains(f)) {
                    afd.estadosFinais.add(conjunto);
                    break;
                }
            }
        }

        return afd;
    }
}
