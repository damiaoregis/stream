//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.stream.Stream;

void main() {
    List<Integer>list = Arrays.asList(3, 4, 5, 10, 7);
    //Gera um fluxo de dados a partir da coleção list, multiplica cada elemento por 10 e imprime o resultado
    Stream<Integer>st1 = list.stream().map(x->x*10);
    IO.println(Arrays.toString(st1.toArray()));
    //Gera um fluxo de dados a partir de uma série de strings, imprime o resultado
    Stream<String>st2 = Stream.of("Maria","Mario","Marta","Mara","Nara","Jó","Talia");
    IO.println(Arrays.toString(st2.toArray()));
    //gera um fluxo de dados a partir de uma sequência infinita de números pares, limita a 10 elementos e imprime o resultado
    Stream<Integer>st3 = Stream.iterate(0, x->x+2).limit(10);
    IO.println(Arrays.toString(st3.toArray()));
    // Gera um fluxo de dados a partir de uma sequência infinita de números de Fibonacci, limita a 20 elementos e imprime o resultado
    Stream<Long> st4 = Stream.iterate(new Long[]{0L,1L}, p -> new Long[]{p[1],p[0]+p[1]}).map(p->p[0]);
        IO.println(Arrays.toString(st4.limit(20).toArray()));
    
}
