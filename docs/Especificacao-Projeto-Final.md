# Especificação do Projeto Final: Catálogo do Universo (Jetpack Compose)

> Este documento descreve tudo o que deve ser feito no projeto final da disciplina de Programação Mobile I. Ele parte do app **Sistema Solar** entregue na parcial (Android Views/XML) e o transforma em um **catálogo do Universo** feito **100% em Jetpack Compose**. Leia o documento inteiro antes de começar. Siga a ordem da seção 13. Os textos e dados dos catálogos (seções 9 e 10) devem ser usados como estão. Os números foram reunidos a partir de valores publicados por NASA, ESA e IAU; valores astronômicos têm incerteza e mudam com novas medições, por isso aparecem como "cerca de". Se algum número for citado na apresentação, vale conferi-lo na fonte.

---

## Sumário

1. Contexto e objetivo
2. Fluxo de telas
3. Descrição detalhada de cada tela
6. Arquitetura
7. Modelo de dados e formato dos JSONs
8. Imagens e créditos

---

## 1. Contexto e objetivo

### 1.1 O que foi feito na parcial

- App Android **Sistema Solar**, em Kotlin, com **Android Views + XML**.
- `HomeActivity`: foto do Sistema Solar, descrição e 11 botões vermelhos (Sol, Mercúrio, Vênus, Terra, Marte, Asteroides, Júpiter, Saturno, Urano, Netuno, Planetas Anões) numa `RecyclerView`.
- `CelestialBodyDetailActivity`: nome, foto real da NASA, descrição, dados (temperatura, tamanho, distância da Terra) e um `CuriositiesFragment` que mostra uma curiosidade por vez com os botões **Anterior** e **Próxima**.
- Dados simulados em `data/CelestialBodyMocks.kt`; modelos em `data/CelestialBody.kt`.
- Fotos em `app/src/main/res/drawable-nodpi/` (sistema_solar, sol, mercurio, venus, terra, marte, asteroides, jupiter, saturno, urano, netuno, plutao).
- Tema: fundo azul bem escuro (`#0A1033`), cards `#161F4F`, rótulos azul-claro `#B7C3F3`, botões vermelhos `#D32F2F`, texto branco.
- Configuração: AGP 9.3.1 (Kotlin embutido no AGP), Gradle 9.5.0, `compileSdk`/`targetSdk` 37, `minSdk` 26, pacote `com.example.projetoprogramacaomobilei`.

### 1.2 O que o projeto final foi feito

Um **catálogo do Universo**. A tela inicial mostra uma foto do Universo e quatro botões roxos: **Sistema Solar**, **Estrelas**, **Constelações** e **Céu Profundo**. Cada um abre um catálogo, e cada item do catálogo abre uma tela de detalhe com foto, descrição, dados e curiosidades.

- **Sistema Solar** abre o catálogo que já existe (mesmos 11 itens e mesmo conteúdo).
- **Estrelas** abre uma lista com 25 estrelas conhecidas.
- **Constelações** abre a lista das 88 constelações oficiais, com as 12 do Zodíaco em destaque.
- **Céu Profundo** abre uma tela intermediária com cinco tipos: **Nebulosas**, **Nebulosas Planetárias**, **Aglomerados**, **Galáxias** e **Buracos Negros**. Cada tipo abre sua lista.

Toda a interface foi reescrita em **Jetpack Compose**, sem layouts XML, numa **única Activity** com **Navigation 3**.


## 2. Fluxo de telas

```
Início
├── Sistema Solar ──► Lista (11 itens, botões vermelhos) ──► Detalhe
├── Estrelas ───────► Lista (25 estrelas) ────────────────► Detalhe
├── Constelações ───► Lista (88, seções: Zodíaco, Destaques, Demais) ──► Detalhe
└── Céu Profundo ───► Céu Profundo (5 botões)
                        ├── Nebulosas ─────────────► Lista ──► Detalhe
                        ├── Nebulosas Planetárias ─► Lista ──► Detalhe
                        ├── Aglomerados ───────────► Lista ──► Detalhe
                        ├── Galáxias ──────────────► Lista ──► Detalhe
                        └── Buracos Negros ────────► Lista ──► Detalhe
```

- O botão **voltar** do sistema e a seta de voltar da barra superior removem a última rota da pilha.
- Rotas (Navigation 3), todas `@Serializable` e implementando `NavKey`:

```kotlin
@Serializable data object HomeRoute : NavKey
@Serializable data object DeepSkyRoute : NavKey
@Serializable data class CatalogRoute(val categoria: Categoria) : NavKey
@Serializable data class DetailRoute(val categoria: Categoria, val itemId: String) : NavKey
```

- `Categoria` é um `enum` `@Serializable` (seção 7.1). A mesma tela de Lista atende todas as categorias e a mesma tela de Detalhe atende todos os itens, mudando só os dados, como na parcial.

---

## 3. Descrição detalhada de cada tela

### 3.1 Visual geral (todas as telas)

- Tema sempre escuro, igual ao da parcial:
  - Fundo: azul bem escuro `#0A1033`.
  - Superfície dos cards: `#161F4F`, cantos arredondados de 16 dp.
  - Rótulos (títulos de dados): azul-claro `#B7C3F3`, 14 sp, negrito.
  - Texto: branco.
  - Botões do Sistema Solar: vermelho `#D32F2F` (como na parcial).
  - Botões da tela inicial, das listas de Estrelas, Constelações e Céu Profundo: **roxo `#6A1B9A`** com texto branco (contraste 9:1).
- Botões de catálogo são **retângulos** (cantos de 4 dp), largura total menos 16 dp de margem em cada lado, altura 64 dp, texto centralizado, 20 sp, negrito, espaço de 12 dp entre eles.
- `enableEdgeToEdge` com `SystemBarStyle.dark(Color.TRANSPARENT)` para status bar e navigation bar (ícones claros). Conteúdo respeita as margens do sistema com `Scaffold` + `innerPadding` (ou `WindowInsets.safeDrawing`).
- Barra superior (`TopAppBar` do Material 3) em todas as telas, exceto a Início: título da tela e seta de voltar (`contentDescription = "Voltar"`).
- Imagens com `contentDescription` descritivo ("Foto de Sirius").
- Áreas de toque com no mínimo 48 dp.

### 3.2 Tela Início (`HomeScreen`)

Ordem vertical, tudo rolando junto:

1. **Foto do Universo** ocupando a largura toda, altura proporcional à imagem (`ContentScale.Fit`, fundo preto). Sugestão: "Primeiro Campo Profundo do Webb" (SMACS 0723) ou o "Hubble Ultra Deep Field" (seção 8).
2. Título **"Catálogo do Universo"** (32 sp, negrito).
3. Descrição (texto da seção 9.1).
4. Quatro botões roxos, nesta ordem: **Sistema Solar**, **Estrelas**, **Constelações**, **Céu Profundo**.

Ações:
- Sistema Solar → `CatalogRoute(Categoria.SISTEMA_SOLAR)`
- Estrelas → `CatalogRoute(Categoria.ESTRELA)`
- Constelações → `CatalogRoute(Categoria.CONSTELACAO)`
- Céu Profundo → `DeepSkyRoute`

A tela Início não carrega dados assíncronos (é estática). Pode ser uma `Column` com `verticalScroll` ou uma `LazyColumn`.

### 3.3 Tela Céu Profundo (`DeepSkyScreen`)

1. Barra superior "Céu Profundo".
2. Texto de introdução (seção 9.4).
3. Cinco botões roxos: **Nebulosas**, **Nebulosas Planetárias**, **Aglomerados**, **Galáxias**, **Buracos Negros**.

Cada botão navega para `CatalogRoute` com a categoria correspondente. Tela estática.

### 3.4 Tela Lista de Catálogo (`CatalogListScreen`)

Uma única tela para todas as categorias.

1. Barra superior com o nome da categoria (ex.: "Estrelas").
2. Texto de introdução da categoria (seção 9) num card.
3. Campo de **busca** (`OutlinedTextField`, ícone de lupa, dica "Buscar por nome"). Filtra a lista em tempo real, ignorando maiúsculas e acentos (normalizar com `java.text.Normalizer`). A busca não é registrada em log.
4. Conteúdo conforme o estado (seção 5.6):
   - **Success:** `LazyColumn` de botões (`CatalogButton`), um por item, na ordem do JSON. Cor vermelha para `SISTEMA_SOLAR` e roxa para as demais.
   - **Constelações** têm cabeçalhos de seção (`stickyHeader` ou item de título): **"Zodíaco"** (12, de Áries a Peixes), **"Destaques"** (as famosas que não são do Zodíaco, na ordem da seção 10.3.2) e **"Demais constelações"** (as outras, em ordem alfabética). O campo `secao` do JSON define a seção.
   - **Empty:** quando a busca não encontra nada (ou o arquivo vier com lista vazia).
   - **Error:** quando o arquivo não puder ser lido ou estiver inválido.
   - **Loading:** enquanto o arquivo é lido.
5. Clique num item → `DetailRoute(categoria, item.id)`.

O texto digitado na busca deve sobreviver à rotação (fica no `ViewModel` ou em `rememberSaveable`).

### 3.5 Tela Detalhe (`DetailScreen`)

Uma única tela para qualquer corpo celeste. Conteúdo, de cima para baixo, numa `LazyColumn`:

1. Barra superior com seta de voltar (título vazio ou o nome).
2. **Nome** em destaque (36 sp, negrito, centralizado).
3. **Foto** com altura fixa de 300 dp, fundo preto, `ContentScale.Fit`.
   - Se `imagem` for nulo, mostrar a **ilustração de reserva** (seção 8.4) em vez de deixar vazio.
   - Abaixo da foto, em texto pequeno (12 sp, azul-claro), o crédito (`creditoImagem`). Se for nulo, não mostrar nada.
4. Card **Descrição**: título "Descrição" + texto.
5. Card **Dados**: uma linha `InfoRow` (rótulo em cima, valor embaixo) para cada campo preenchido. Os campos e rótulos dependem da categoria (tabela abaixo). Campo nulo = linha não aparece, **exceto** a distância da Terra no próprio item Terra, que mostra "Você está aqui! A Terra é o nosso ponto de referência." (comportamento da parcial).
6. Card **Planetas anões do Sistema Solar** (só para o item Planetas Anões): lista de `InfoRow` com nome e descrição curta.
7. Card **Objetos notáveis** (quando `objetosNotaveis` não estiver vazio): lista com marcadores.
8. Card **Curiosidades**: título, contador "Curiosidade 1 de N", texto da curiosidade e botões **Anterior** e **Próxima** (desabilitados nas pontas). O índice fica no `DetailViewModel` (sobrevive à rotação). Se a lista estiver vazia, o card não aparece.

Rótulos da seção Dados por categoria (mostrar na ordem abaixo, apenas os não nulos):

| Categoria | Linhas |
|---|---|
| Sistema Solar | Temperatura, Tamanho, Distância da Terra |
| Estrela | Designação, Constelação, Tipo, Distância, Magnitude aparente, Temperatura, Tamanho, Visível a olho nu |
| Constelação | Nome em latim, Abreviação, Hemisfério, Melhor época para ver no Brasil, Estrela mais brilhante, Faz parte do Zodíaco, Origem |
| Nebulosa, Nebulosa Planetária, Aglomerado, Galáxia | Catálogo Messier (ex.: "M42"), Catálogo NGC (ex.: "NGC 1976"), Tipo, Constelação, Distância, Tamanho, Magnitude aparente, Visível a olho nu |
| Buraco Negro | Tipo, Constelação, Distância, Massa, Descoberta |

Formatação:
- `numeroMessier: Int?` → "M" + número (`42` vira "M42").
- `numeroNgc: Int?` → "NGC " + número.
- `magnitudeAparente: Double?` → uma ou duas casas com vírgula (`-1.46` vira "-1,46"). Abaixo do valor, texto fixo pequeno: "Quanto menor o número, mais brilhante."
- `visivelAOlhoNu: Boolean?` → "Sim", "Sim, em céu escuro", "Não" conforme o campo `observacaoVisibilidade: String?` (se existir, mostrar esse texto no lugar).
- `zodiaco: Boolean` → "Sim" / "Não".

### 3.6 Estados e componentes de _feedback_

| Estado | Quando acontece | O que aparece |
|---|---|---|
| `Loading` | Enquanto o `Repository` lê o JSON | `CircularProgressIndicator` centralizado + texto "Carregando catálogo..." |
| `Success` | Lista carregada e com itens após o filtro | A `LazyColumn` com os botões |
| `Empty` | Lista vazia após aplicar a busca (ou JSON sem itens) | Ícone de lupa, texto "Nenhum resultado para \"<busca>\"" e botão "Limpar busca". Sem busca: "Este catálogo ainda não tem itens." |
| `Error` | `IOException` ou `SerializationException` ao ler o JSON | Ícone de alerta, texto "Não foi possível carregar o catálogo." e botão **"Tentar novamente"**, que chama `viewModel.carregar()` de novo |

A tela de Detalhe usa os mesmos componentes: `Loading` ao buscar o item; `Error` se o id não existir ("Corpo celeste não encontrado.") com botão "Voltar".

Para que o estado `Loading` seja perceptível ao professor, o `Repository` pode aplicar um `delay(400)` documentado como "simula a latência de uma fonte remota". Essa decisão deve ser explicada no README, seção de decisões técnicas.

Como demonstrar o estado `Error` na apresentação: renomear temporariamente um arquivo em `assets/catalogo/` e abrir a categoria (o código entregue não muda).

---

## 4. Arquitetura

### 4.1 Camadas e pacotes

```
app/src/main/
├── assets/catalogo/
│   ├── sistema_solar.json
│   ├── estrelas.json
│   ├── constelacoes.json
│   ├── nebulosas.json
│   ├── nebulosas_planetarias.json
│   ├── aglomerados.json
│   ├── galaxias.json
│   └── buracos_negros.json
├── java/com/example/projetoprogramacaomobilei/
│   ├── MainActivity.kt                    # única Activity: setContent { App() }
│   ├── navigation/
│   │   ├── Routes.kt                      # rotas @Serializable : NavKey
│   │   └── AppNavigation.kt               # NavDisplay + entryProvider
│   ├── data/
│   │   ├── model/
│   │   │   ├── Categoria.kt               # enum + arquivo e título de cada categoria
│   │   │   ├── CorpoCeleste.kt            # @Serializable data class
│   │   │   ├── PlanetaAnao.kt
│   │   │   └── CorEspectral.kt
│   │   └── repository/
│   │       ├── CatalogRepository.kt       # interface
│   │       └── AssetCatalogRepository.kt  # lê assets com coroutines + kotlinx.serialization
│   └── ui/
│       ├── theme/                         # Color.kt, Theme.kt, Type.kt
│       ├── components/
│       │   ├── CatalogButton.kt           # retângulo vermelho/roxo
│       │   ├── InfoRow.kt                 # rótulo + valor
│       │   ├── SectionCard.kt             # card com título
│       │   ├── CuriositiesCard.kt         # Anterior/Próxima
│       │   ├── CelestialImage.kt          # foto ou ilustração de reserva
│       │   └── StateViews.kt              # LoadingView, ErrorView, EmptyView
│       ├── home/HomeScreen.kt
│       ├── deepsky/DeepSkyScreen.kt
│       ├── catalog/
│       │   ├── CatalogListScreen.kt
│       │   ├── CatalogListViewModel.kt
│       │   └── CatalogUiState.kt
│       └── detail/
│           ├── DetailScreen.kt
│           ├── DetailViewModel.kt
│           └── DetailUiState.kt
└── res/
    ├── drawable-nodpi/                    # fotos (nomes em minúsculas, sem acento)
    └── values/                            # strings, colors, themes (tema da janela)
```

### 4.2 Fluxo de dados (unidirecional)

```
Tela (Compose) ──ação──► ViewModel ──chama──► Repository ──lê──► assets/*.json
      ▲                       │
      └──── StateFlow<UiState> ◄──── resultado (Result / exceção)
```

- A tela só **lê** o estado (`collectAsStateWithLifecycle()`) e **envia ações** (`onBuscaAlterada`, `onTentarNovamente`, `onProximaCuriosidade`...).
- O `ViewModel` é a única fonte de estado da tela.

### 4.3 Repository

```kotlin
interface CatalogRepository {
    suspend fun listar(categoria: Categoria): List<CorpoCeleste>
    suspend fun buscarPorId(categoria: Categoria, id: String): CorpoCeleste?
}
```

`AssetCatalogRepository(context: Context)`:
- `listar`: `withContext(Dispatchers.IO) { ... }` abre `assets/catalogo/<categoria.arquivo>`, lê o texto e faz `json.decodeFromString<List<CorpoCeleste>>(texto)`.
- Usa `Json { ignoreUnknownKeys = true }`.
- Guarda em memória (cache simples num `Map<Categoria, List<CorpoCeleste>>`) o que já leu.
- Não captura exceções: deixa `IOException`/`SerializationException` subirem para o `ViewModel` decidir o estado.
- `buscarPorId` usa `listar` e `find { it.id == id }` (retorna `null` se não achar: valor opcional tratado na UI).

Injeção de dependência manual: criar o repositório uma vez (ex.: numa classe `App : Application` ou com `remember` na `MainActivity`) e passar para as fábricas dos ViewModels (`viewModel(factory = ...)` ou `viewModelFactory { initializer { ... } }`).

### 4.4 ViewModels e estados

```kotlin
sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Success(val itens: List<CorpoCeleste>) : CatalogUiState
    data class Empty(val busca: String) : CatalogUiState
    data object Error : CatalogUiState
}
```

`CatalogListViewModel(categoria, repository)`:
- `uiState: StateFlow<CatalogUiState>`; `busca: StateFlow<String>`.
- `init { carregar() }`.
- `carregar()`: `viewModelScope.launch { _uiState.value = Loading; try { todos = repository.listar(categoria); aplicarFiltro() } catch (e: IOException) { Error } catch (e: SerializationException) { Error } }`.
- `onBuscaAlterada(texto)`: atualiza a busca e reaplica o filtro.
- `aplicarFiltro()`: lista filtrada vazia → `Empty(busca)`; senão `Success`.

`DetailViewModel(categoria, itemId, repository)`:
- `DetailUiState`: `Loading`, `Success(item, indiceCuriosidade)`, `NotFound`, `Error`.
- `onProximaCuriosidade()` e `onCuriosidadeAnterior()` mudam o índice respeitando os limites.

ViewModels criados por rota: no Navigation 3, usar `rememberViewModelStoreNavEntryDecorator()` (biblioteca `lifecycle-viewmodel-navigation3`) para que cada entrada da pilha tenha seus próprios ViewModels, destruídos ao sair da tela.

### 4.5 Navigation 3

- `val backStack = rememberNavBackStack(HomeRoute)` (sobrevive à rotação porque as rotas são `@Serializable`).
- `NavDisplay(backStack = backStack, onBack = { backStack.removeLastOrNull() }, entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator(), rememberViewModelStoreNavEntryDecorator()), entryProvider = entryProvider { entry<HomeRoute> { ... } entry<DeepSkyRoute> { ... } entry<CatalogRoute> { rota -> ... } entry<DetailRoute> { rota -> ... } })`.
- Navegar = `backStack.add(rota)`; voltar = `backStack.removeLastOrNull()`.
- Conferir os nomes exatos das funções na versão estável do Navigation 3 usada (seção 11).

### 4.6 Decisões técnicas a explicar no README

- **JSON local em vez de API:** funciona offline, sem chave secreta e sem risco de falhar na máquina do professor, e ainda atende serialização e operação assíncrona.
- **Uma tela de Lista e uma de Detalhe para todas as categorias:** a estrutura é igual; só os dados mudam (mesma ideia da parcial).
- **Um único modelo com campos opcionais:** cada tipo de corpo celeste usa só os campos que fazem sentido; os demais são `null`, e a UI esconde essas linhas.
- **`StateFlow` + `collectAsStateWithLifecycle`:** a coleta para quando a tela não está visível, economizando recursos.
- **Fotos em `drawable-nodpi`:** evita que o Android amplie as imagens conforme a densidade da tela.

---

## 5. Modelo de dados e formato dos JSONs

### 5.1 Categoria

```kotlin
@Serializable
enum class Categoria(val titulo: String, val arquivo: String) {
    SISTEMA_SOLAR("Sistema Solar", "sistema_solar.json"),
    ESTRELA("Estrelas", "estrelas.json"),
    CONSTELACAO("Constelações", "constelacoes.json"),
    NEBULOSA("Nebulosas", "nebulosas.json"),
    NEBULOSA_PLANETARIA("Nebulosas Planetárias", "nebulosas_planetarias.json"),
    AGLOMERADO("Aglomerados", "aglomerados.json"),
    GALAXIA("Galáxias", "galaxias.json"),
    BURACO_NEGRO("Buracos Negros", "buracos_negros.json"),
}
```

Os títulos visíveis devem vir de `strings.xml` se possível; o `enum` guarda apenas o arquivo e uma chave.

### 5.2 CorpoCeleste

```kotlin
@Serializable
data class CorpoCeleste(
    val id: String,                                  // "sirius", "m42-nebulosa-de-orion"
    val nome: String,                                // "Sirius"
    val descricao: String,
    val curiosidades: List<String> = emptyList(),
    val imagem: String? = null,                      // nome do drawable sem extensão; null = ilustração de reserva
    val creditoImagem: String? = null,
    val secao: String? = null,                       // Constelações: "ZODIACO", "DESTAQUE", "DEMAIS"

    // Sistema Solar (iguais à parcial)
    val temperatura: String? = null,
    val tamanho: String? = null,
    val distancia: String? = null,                   // Terra = null → "Você está aqui!"
    val planetasAnoes: List<PlanetaAnao> = emptyList(),

    // Estrelas e objetos do céu profundo
    val designacao: String? = null,                  // "α Canis Majoris"
    val tipo: String? = null,                        // "Supergigante vermelha"
    val constelacao: String? = null,
    val magnitudeAparente: Double? = null,
    val corEspectral: CorEspectral? = null,          // usada na ilustração de reserva
    val visivelAOlhoNu: Boolean? = null,
    val observacaoVisibilidade: String? = null,      // "Sim, em céu escuro"
    val numeroMessier: Int? = null,                  // 42 → "M42"
    val numeroNgc: Int? = null,                      // 1976 → "NGC 1976"
    val objetosNotaveis: List<String> = emptyList(),

    // Constelações
    val nomeLatino: String? = null,
    val abreviacao: String? = null,
    val hemisferio: String? = null,
    val melhorEpoca: String? = null,
    val estrelaMaisBrilhante: String? = null,
    val zodiaco: Boolean = false,
    val origem: String? = null,

    // Buracos negros
    val massa: String? = null,
    val descoberta: String? = null,
)

@Serializable
data class PlanetaAnao(val nome: String, val descricao: String)

@Serializable
enum class CorEspectral { AZUL, BRANCO_AZULADA, BRANCA, AMARELO_CLARA, AMARELA, LARANJA, VERMELHA }
```

### 5.3 Valores opcionais: onde aparecem na demonstração

| Campo | Tipo | Exemplo nulo | Tratamento na UI |
|---|---|---|---|
| `distancia` | `String?` | Terra | `item.distancia ?: stringResource(R.string.voce_esta_aqui)` (só na Terra); nas demais categorias a linha some |
| `numeroMessier` | `Int?` | Nebulosa de Carina, Ômega Centauri | `item.numeroMessier?.let { InfoRow("Catálogo Messier", "M$it") }` |
| `numeroNgc` | `Int?` | Plêiades, Cabeça de Cavalo | Igual ao anterior |
| `imagem` | `String?` | Maioria das estrelas | `CelestialImage` desenha a ilustração de reserva |
| `creditoImagem` | `String?` | Itens sem foto | Texto de crédito não aparece |
| `magnitudeAparente` | `Double?` | Buracos negros | Linha não aparece |
| `estrelaMaisBrilhante` | `String?` | Itens que não são constelação | Linha não aparece |

Converter o nome da imagem em recurso com um mapa explícito `Map<String, Int>` (`"sol" to R.drawable.sol`), e não com `getIdentifier` (que é lento e esconde erros). Nome inexistente no mapa = tratar como `null`.

### 5.4 Exemplos de JSON

`estrelas.json` (um item):

```json
[
  {
    "id": "sirius",
    "nome": "Sirius",
    "designacao": "α Canis Majoris",
    "tipo": "Estrela branca da sequência principal (A1V) com uma anã branca companheira",
    "constelacao": "Cão Maior",
    "distancia": "Cerca de 8,6 anos-luz",
    "magnitudeAparente": -1.46,
    "temperatura": "Cerca de 9.700 °C",
    "tamanho": "Cerca de 1,7 vez o raio do Sol",
    "corEspectral": "BRANCA",
    "visivelAOlhoNu": true,
    "imagem": "sirius",
    "creditoImagem": "NASA, ESA, H. Bond (STScI) e M. Barstow (Universidade de Leicester)",
    "descricao": "Sirius é a estrela mais brilhante do céu noturno...",
    "curiosidades": [
      "Sirius parece tão brilhante porque é muito luminosa e fica bem perto de nós.",
      "..."
    ]
  }
]
```

`sistema_solar.json`: converter o conteúdo de `data/CelestialBodyMocks.kt` **sem mudar os textos** (mesmos ids, nomes, descrições, temperaturas, tamanhos, distâncias, curiosidades e os cinco planetas anões). Exemplo:

```json
{
  "id": "terra",
  "nome": "Terra",
  "imagem": "terra",
  "creditoImagem": "NASA",
  "temperatura": "Média de cerca de 15 °C",
  "tamanho": "12.742 km de diâmetro",
  "distancia": null,
  "descricao": "A Terra é o terceiro planeta a partir do Sol e o nosso lar...",
  "curiosidades": ["..."]
}
```

---

## 6. Imagens e créditos

### 6.1 Regras gerais

- Preferir imagens da **NASA Image and Video Library** (`https://images.nasa.gov`, API pública `https://images-api.nasa.gov/search?q=<termo>&media_type=image`, **sem chave**). Imagens da NASA geralmente não têm direitos autorais e podem ser usadas para fins educacionais citando a fonte.
- Imagens da **ESA/Hubble, ESA/Webb e ESO** usam licença **CC BY 4.0**: podem ser usadas **desde que o crédito apareça** (campo `creditoImagem` + README).
- **Não** usar imagens de bancos comerciais, Wikipedia sem verificar a licença, ou geradas por IA.
- Baixar o original, **recortar e reduzir para no máximo 1200 px no lado maior**, JPEG qualidade 85, e salvar em `res/drawable-nodpi/` com nome em minúsculas, sem acentos, usando `_` (ex.: `nebulosa_orion.jpg`).
- Conferir cada imagem visualmente (bordas, marcas d'água, legendas embutidas).
- Registrar no README a tabela de créditos (objeto, identificador da imagem, crédito).

### 6.2 Termos de busca sugeridos

| Item | Busca sugerida (images.nasa.gov) | Observação |
|---|---|---|
| Foto da tela Início | `Webb First Deep Field SMACS 0723` ou `Hubble Ultra Deep Field` | Crédito: NASA, ESA, CSA, STScI |
| Sirius | `Sirius A and B Hubble` | |
| Alpha Centauri | `Alpha Centauri Hubble` | |
| Betelgeuse | `Betelgeuse Hubble` | Há imagem do Hubble de 1996 (primeira foto da superfície de outra estrela) |
| Estrela Polar | `Polaris Hubble` | |
| Próxima Centauri | `Proxima Centauri Hubble` | |
| Fomalhaut | `Fomalhaut Webb` ou `Fomalhaut Hubble` | Foto do disco de poeira |
| Eta Carinae | `Eta Carinae Homunculus` | |
| VY Canis Majoris | `VY Canis Majoris Hubble` | |
| Nebulosas, planetárias, aglomerados, galáxias | Nome em inglês + `Hubble` ou `Webb` (ex.: `Orion Nebula Hubble`, `Southern Ring Nebula Webb`, `Pillars of Creation`) | Quase todos têm imagens oficiais |
| Sagitário A* e M87* | `Event Horizon Telescope Sagittarius A*`, `M87 black hole image` | Imagens do EHT: CC BY 4.0, crédito "EHT Collaboration" |
| Demais buracos negros | `Cygnus X-1 illustration`, `Gaia BH1` | São ilustrações artísticas: indicar "Ilustração" no crédito |

### 6.3 Constelações

Constelações não têm "foto" oficial. Usar os **mapas oficiais da União Astronômica Internacional (IAU)**, disponíveis em `https://www.iau.org` (seção Public > Themes > Constellations), licença **CC BY 4.0**, crédito: **"IAU and Sky & Telescope magazine (Roger Sinnott & Rick Fienberg)"**. Converter para JPG/PNG com fundo escuro, se possível, ou mostrar sobre fundo branco dentro do card.

Se não for possível obter algum mapa, deixar `imagem` nulo (ilustração de reserva).

### 6.4 Ilustração de reserva (`imagem == null`)

Componente `CelestialImage` desenha com `Canvas` do Compose:
- **Estrela:** um círculo com gradiente radial na cor de `corEspectral` (AZUL `#9BB0FF`, BRANCO_AZULADA `#CAD7FF`, BRANCA `#F8F7FF`, AMARELO_CLARA `#FFF4EA`, AMARELA `#FFE29A`, LARANJA `#FFB56C`, VERMELHA `#FF7A5C`), com brilho difuso ao redor, sobre fundo preto.
- **Outras categorias:** fundo preto com pequenos pontos brancos (estrelas aleatórias com semente fixa pelo `id`) e o nome do item no centro.
- Esse componente é um bom exemplo de tratamento de valor opcional para explicar na apresentação.

-----
