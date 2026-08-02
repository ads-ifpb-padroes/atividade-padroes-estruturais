## Padrões utilizados

### 1. Proxy — controle de acesso

**`GeradorRelatorioAcessoProxy`** implementa `GeradorRelatorio` e envolve o
gerador real (possivelmente já decorado com cache/log). Antes de delegar a
chamada, verifica:

- se o usuário está autenticado;
- se o papel do usuário é `ADMIN` ou `OPERADOR`.

### 2. Decorator — cache e log combináveis

- **`GeradorRelatorioDecorator`** — classe abstrata base que implementa
  `GeradorRelatorio` e delega para um objeto decorado (`delegado`).
- **`CacheGeradorRelatorioDecorator`** — cuida exclusivamente de cache. Se
  o resultado já existir para a chave `tipo:dadosBrutos`, retorna o valor
  em cache sem acionar o restante da cadeia. Caso contrário, delega a
  geração e armazena o resultado.
- **`LogGeradorRelatorioDecorator`** — cuida exclusivamente de log. Imprime
  uma mensagem antes e depois de delegar a geração.
```
```

## Como testar

### Pré-requisitos

- **JDK 21** instalado. Verifique no terminal:
  ```bash
  javac -version
  ```
  Se não reconhecer o comando, baixe em https://adoptium.net (Temurin 21)
  e instale.
- **VS Code** com a extensão **Extension Pack for Java** (Microsoft),
  instalada em Extensions (`Ctrl+Shift+X`) → buscar
  `Extension Pack for Java` → Install.

### Passo a passo

1. **Abrir o projeto**
   ```bash
   unzip atividade-padroes-estruturais-refatorado.zip -d atividade
   cd atividade
   code .
   ```

2. **Aguardar a indexação do projeto**
   No canto inferior direito do VS Code, espere a barra de progresso
   ("Importing Java Projects...") terminar antes de rodar qualquer coisa.

3. **Abrir o `Main.java`**
   No Explorer (`Ctrl+Shift+E`), navegue até:
   ```
   src/main/java/br/edu/ifpb/padroes/estruturais/relatorios/Main.java
   ```

4. **Executar**
   Clique no link **Run** que aparece acima da linha
   `public static void main(...)`. A saída aparece no terminal integrado.

5. **Conferir a saída esperada**
   ```
   --- Cenario 1: admin, com cache e log ---
   [LOG] Usuario Ana solicitou relatorio tipo PDF
   [LOG] Relatorio gerado com sucesso para Ana
   [PDF] Relatorio gerado a partir de: vendas-julho
   --- Cenario 2: mesma consulta (deve vir do cache) ---
   [PDF] Relatorio gerado a partir de: vendas-julho
   --- Cenario 3: admin, sem cache, com log, outro tipo ---
   [LOG] Usuario Ana solicitou relatorio tipo EXCEL
   [LOG] Relatorio gerado com sucesso para Ana
   [XLSX] Relatorio gerado a partir de: vendas-agosto
   --- Cenario 4: visitante (sem permissao) ---
   [ERRO] Usuario sem permissao para gerar relatorios: Bruno
   null
   --- Cenario 5: usuario nao autenticado ---
   [ERRO] Usuario nao autenticado tentou gerar relatorio.
   null
   ```
   > Observação: no Cenário 2, o resultado vem do cache e por isso
   > **não** imprime as mensagens de log de geração — comportamento
   > esperado, conforme explicado na seção "Diferença de comportamento"
   > acima.


### Testando a cadeia Proxy + Decorator no debugger

1. Em `SistemaRelatorios.java`, clique na margem esquerda da linha:
   ```java
   GeradorRelatorio protegido = new GeradorRelatorioAcessoProxy(gerador, usuario);
   ```
   para criar um breakpoint (bolinha vermelha).
2. Volte no `Main.java` e clique em **Debug** (em vez de Run) acima do `main`.
3. Quando a execução parar, abra o painel **VARIABLES** na barra lateral.
4. Expanda `gerador` → `delegado` → `delegado` sucessivamente para
   visualizar o encadeamento real: `CacheGeradorRelatorioDecorator` →
   `LogGeradorRelatorioDecorator` → gerador real.
