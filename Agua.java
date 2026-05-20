//Elabore um programa em Java 25 para gerir e analisar o consumo de água de uma residência durante um período de testes.
//O programa deve funcionar da seguinte forma:
//Estrutura de Repetição e Atribuição: O programa deve solicitar ao utilizador que introduza o consumo diário de água
//em litros, valor real) de vários dias seguidos. A leitura deve ser interrompida imediatamente quando o utilizador
//introduzir o valor 0.
//• Processamento: Durante a leitura, o programa deve acumular o consumo total introduzido e contar quantos dias
//válidos foram registados.
//• Estrutura Condicional: Ao encerrar a repetição (quando for digitado 0), o programa deve calcular a média diária de
//consumo (Consumo Total / Dias Registados) e exibir uma classificação com base nos seguintes critérios:
//◦ Se a média for menor que 100 litros: "Consumo Sustentável"
//◦ Se a média for entre 100 e 175 litros: "Consumo Moderado"
//◦ Se a média for maior que 175 litros: "Consumo Excessivo"

void main (){
    int consumoT = 0;
    int dia = 1;
    int consumo = 1;
    int aux= 0;
     
     while (consumo !=0){
      consumo = Integer.parseInt(IO.readln("informe aqui o consumo do dia "+ dia +" "));
      dia++;
      aux = aux + consumo;
      consumoT = (aux/dia);
      }

   if (consumoT<100)
    IO.println("Consumo Sustentável");
   if(consumoT>=100 && consumoT<=175)
    IO.println("Consumo Moderado");
   if(consumoT>175)
     IO.println("Consumo Excessivo");
   if(consumoT==0)
     IO.println("você colocou 0 no primeiro dia!! o programa não dividirá por 0");
         
}