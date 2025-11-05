Tabela de Resultados

| Quantidade de Threads de Usuário |Tempo Modelo N:M(em ms)|Tempo Modelo 1:1(em ms)|
| :------------------------------: | :-------------------: | :-------------------: |
|                10                |           24          |           33          |
|                100               |           11          |           19          |
|                500               |           42          |          108          |
|               1000               |           83          |          223          |

Análise Comparativa

Os resultados mostram que o modelo N:M apresentou desempenho mais eficiente conforme o número de threads aumentou.
No início, com poucas threads, o desempenho entre os dois modelos foi semelhante, mas a partir de 100 threads o N:M passou a executar mais rapidamente, pois reutiliza um número fixo de threads do sistema operacional (M = 12), reduzindo o custo de criação e de troca de contexto.

Já o modelo 1:1, onde cada thread de usuário corresponde diretamente a uma thread do sistema, mostrou maior tempo de execução quando o número de threads cresceu, devido ao overhead de gerenciamento e à limitação física dos núcleos de CPU.

Conclusão

O modelo N:M demonstrou melhor escalabilidade e eficiência geral em cargas elevadas, aproveitando de forma mais equilibrada os recursos do sistema.
O modelo 1:1 é adequado para cenários com poucas threads, oferecendo execução real em paralelo, mas torna-se menos vantajoso à medida que o número de threads ultrapassa o limite de processamento simultâneo do processador.

> Portanto, conclui-se que o modelo N:M é mais eficiente quando há muitas tarefas concorrentes, enquanto o modelo 1:1 se mostra competitivo apenas em situações de baixa concorrência.