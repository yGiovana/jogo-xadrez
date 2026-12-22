# ♟️ Jogo de Xadrez em Java

Xadrez para dois jogadores no terminal, feito em Java puro para praticar **orientação a objetos**.

```
8 t c b d r b c t
7 p p p p p p p p
6 - - - - - - - -
5 - - - - - - - -
4 - - - - - - - -
3 - - - - - - - -
2 P P P P P P P P
1 T C B D R B C T
  a b c d e f g h
```

Peças **brancas em maiúsculo** e **pretas em minúsculo**:
`R` rei, `D` rainha (dama), `T` torre, `B` bispo, `C` cavalo, `P` peão.

## Funcionalidades

- Movimentos e capturas de todas as peças
- Destaque com `*` das casas para onde a peça pode ir
- Controle de turnos e mensagens para jogadas inválidas
- Xeque, xeque-mate e empate por afogamento
- Bloqueio de jogadas que deixam o próprio rei em xeque
- Roque pequeno e grande
- En passant
- Promoção do peão com escolha da peça: rainha, torre, bispo ou cavalo

## Como rodar

É preciso ter o JDK 17 ou superior.

```bash
git clone https://github.com/yGiovana/jogo-xadrez.git
cd jogo-xadrez
javac -encoding UTF-8 -d out -sourcepath src src/Jogatina/Partida.java
java -cp out Jogatina.Partida
```

No IntelliJ IDEA, abra a pasta do projeto e execute a classe `Jogatina.Partida`.

## Como jogar

1. Digite a posição da peça, por exemplo `e2`.
2. Veja as casas marcadas com `*`.
3. Digite o destino, por exemplo `e4`.

Para fazer o roque, mova o rei duas casas para o lado: `e1` e depois `g1` ou `c1`.

## Testes

As regras são verificadas com JUnit 5. Com o Maven instalado:

```bash
mvn test
```

## Estrutura

| Pacote | Responsabilidade |
|---|---|
| `Tabuleiro` | Tabuleiro, posições e peça genérica, sem regras de xadrez |
| `Xadrez` | Regras da partida: turnos, xeque, xeque-mate, roque, en passant e promoção |
| `pecasXadrez` | Movimento de cada peça |
| `Jogatina` | Entrada e saída no terminal |

## Conceitos aplicados

- **Herança e classe abstrata:** todas as peças estendem `pecaXadrez`
- **Polimorfismo:** cada peça implementa seu próprio `movimentosPossiveis()`
- **Encapsulamento:** as regras ficam em `partidaXadrez`, separadas da interface
- **Exceções personalizadas:** `tabuleiroExcecao` e `xadrezExcecao`
