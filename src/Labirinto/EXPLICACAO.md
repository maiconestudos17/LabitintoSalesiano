# Explicação da estratégia gulosa

## Como o programa acha o caminho

Para achar o menor caminho entre dois pontos eu usei recursão. O método `buscar` entra numa 
posição, marca ela como visitada e chama ele mesmo para as 4 direções (cima, baixo, esquerda e direita). 
Ele para quando sai da matriz, bate numa parede ou passa por uma posição que já está no caminho.

Quando chega no destino, ele compara com o melhor caminho que já tinha achado e guarda se for menor. 
Depois ele desmarca a posição e volta, para testar os outros caminhos. No final sobra o menor caminho.

Se não tiver nenhum caminho do S até o E, o programa mostra "Não há saída possível!".

## Estratégia gulosa

O herói sempre vai no tesouro mais perto de onde ele está.

1. Calcular o menor caminho até cada tesouro que ainda não foi pego.
2. Escolher o tesouro com o caminho mais curto e ir até ele.
3. Marcar o tesouro como pego e repetir a partir dali.
4. Quando não tiver mais tesouro, ir pelo menor caminho até a saída.

É guloso porque em cada passo ele pega a melhor opção daquele momento, sem pensar no caminho todo.

## Caso 1

Não tem nenhum tesouro no labirinto, então a parte gulosa não escolhe nada. O herói só vai pelo menor
caminho do S até o E. Tesouros coletados: 0.

## Caso 2

Saindo do S, o tesouro (2,4) está a 6 passos e o (4,2) está a 10. Então ele vai primeiro no (2,4). 
De lá, o (4,2) fica a 4 passos, então ele vai nele. Depois disso não sobra tesouro e ele vai para a saída.
No total pega os 2 tesouros.

O caminho mais curto até a saída não passa por nenhum tesouro, mas como a prioridade é coletar os tesouros, 
ele faz um caminho maior e pega os dois.

## Caso 3

A saída está cercada por paredes. Antes de procurar tesouros, o programa verifica se existe caminho do S 
até o E. Como não existe, ele mostra "Não há saída possível!" e para.

## Observação

Ir sempre no tesouro mais perto nem sempre dá o menor caminho total. Às vezes seria melhor pegar primeiro 
um tesouro mais longe para não precisar voltar depois. Para ter certeza do melhor resultado teria que 
testar todas as ordens possíveis, o que fica bem mais pesado.
