import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AFND afnd = new AFND();

        System.out.println("=== Conversor de AFND para AFD ===");

        System.out.print("Informe os estados (separados por espaço): ");
        afnd.estados.addAll(Arrays.asList(sc.nextLine().split(" ")));

        System.out.print("Informe o alfabeto (ex: a b): ");
        afnd.alfabeto.addAll(Arrays.asList(sc.nextLine().split(" ")));

        System.out.print("Informe o estado inicial: ");
        afnd.estadoInicial = sc.nextLine();

        System.out.print("Informe os estados finais (separados por espaço): ");
        afnd.estadosFinais.addAll(Arrays.asList(sc.nextLine().split(" ")));

        System.out.println("Informe as transições no formato: estado símbolo destino1,destino2");
        System.out.println("Exemplo: q0 a q1,q2");
        System.out.println("Digite 'fim' para encerrar.");

        while (true) {
            String linha = sc.nextLine();
            if (linha.equalsIgnoreCase("fim")) break;
            String[] partes = linha.split(" ");
            if (partes.length < 3) continue;

            String origem = partes[0];
            String simbolo = partes[1];
            String[] destinos = partes[2].split(",");

            afnd.transicoes.putIfAbsent(origem, new HashMap<>());
            afnd.transicoes.get(origem).putIfAbsent(simbolo, new HashSet<>());
            afnd.transicoes.get(origem).get(simbolo).addAll(Arrays.asList(destinos));
        }

        AFD afd = Conversor.converter(afnd);

        System.out.println("\n=== AFD Resultante ===");
        System.out.println("Q = " + afd.estados);
        System.out.println("Σ = " + afd.alfabeto);
        System.out.println("q0 = " + afd.estadoInicial);
        System.out.println("F = " + afd.estadosFinais);
        System.out.println("δ (transições):");

        for (Set<String> origem : afd.transicoes.keySet()) {
            Map<String, Set<String>> mapaSimbolos = afd.transicoes.get(origem);
            for (String simbolo : mapaSimbolos.keySet()) {
                Set<String> destino = mapaSimbolos.get(simbolo);
                System.out.println(origem + " --" + simbolo + "--> " + destino);
            }
        }

        sc.close();
    }
}