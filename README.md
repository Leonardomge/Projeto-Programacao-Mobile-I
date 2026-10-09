# Sistema Solar

## Objetivo do aplicativo

Aplicativo Android educativo sobre o Sistema Solar. A tela principal mostra uma imagem e uma descrição básica do Sistema Solar e, logo abaixo, botões vermelhos com os corpos celestes, nesta ordem: Sol, Mercúrio, Vênus, Terra, Marte, Asteroides, Júpiter, Saturno, Urano, Netuno e Planetas Anões.

Ao tocar em um botão, abre a tela daquele corpo celeste com o nome, uma foto real da NASA, uma descrição, os dados principais (temperatura, tamanho e distância da Terra) e curiosidades. A tela de Planetas Anões usa a foto de Plutão e lista os cinco planetas anões reconhecidos, cada um com uma descrição curta.

São 12 telas no total: a principal e uma para cada um dos 11 corpos celestes. As 11 telas de corpo celeste usam a mesma Activity e o mesmo layout, preenchidos com os dados do corpo escolhido, que chegam pela `Intent`.

## Como rodar localmente

O projeto não precisa de nenhum plugin extra no Android Studio. Na primeira abertura, o próprio Gradle baixa a versão certa do Gradle e todas as bibliotecas, então é preciso estar conectado à internet.

Pré-requisitos:

- Android Studio atualizado, com suporte ao Android Gradle Plugin 9.3 (o mesmo usado no projeto `AC322C_MediaTracker` da disciplina). O JDK que já vem com o Android Studio é suficiente.
- Android SDK Platform 37 (`compileSdk` e `targetSdk` 37). Se faltar, o Android Studio oferece a instalação durante o Gradle Sync.
- Emulador ou celular com Android 8.0 (API 26) ou superior (`minSdk` 26).

Pelo Android Studio:

1. Abra a pasta do projeto em **File > Open** (ou clone o repositório em **File > New > Project from Version Control**).
2. Espere o **Gradle Sync** terminar (ele baixa as dependências).
3. Escolha um emulador ou celular com Android 8.0+ e clique em **Run 'app'**.

Pela linha de comando, com um emulador aberto ou um celular conectado com depuração USB (é preciso ter a variável `ANDROID_HOME` apontando para o Android SDK, ou o arquivo `local.properties`, que o Android Studio cria sozinho):

```bash
./gradlew installDebug
```

No Windows, use `gradlew.bat installDebug`. Depois, abra o app **Sistema Solar** no aparelho.

### Problemas comuns

| Mensagem ou sintoma | Solução |
|---|---|
| "This version of Android Studio cannot open this project" ou "incompatible version of the Android Gradle plugin" | Atualize o Android Studio em **Help > Check for Updates** (no macOS, **Android Studio > Check for Updates**). |
| "Failed to find target with hash string 'android-37'" ou SDK 37 ausente | Instale o **Android 37** em **Tools > SDK Manager > SDK Platforms**, ou clique no link de instalação que aparece no erro do Sync. |
| "SDK location not found" | Abra o projeto pelo Android Studio, que cria o `local.properties` sozinho. Pela linha de comando, defina a variável `ANDROID_HOME`. |
| `INSTALL_FAILED_OLDER_SDK` ao instalar | O aparelho tem Android abaixo do 8.0. Use outro aparelho ou um emulador mais novo. |
| Erro de JDK ou "Unsupported class file major version" | Em **Settings > Build, Execution, Deployment > Build Tools > Gradle**, escolha em **Gradle JDK** o JDK do Android Studio (JetBrains Runtime, versão 17 ou mais nova). |
| Sync falha ao baixar dependências | Confira a conexão com a internet e use **File > Sync Project with Gradle Files**. |

## Bibliotecas externas utilizadas

| Biblioteca | Para que é usada |
|---|---|
| `androidx.core:core-ktx` | Extensões Kotlin do Android, como `isVisible` para mostrar ou esconder Views. Também traz o `NestedScrollView`. |
| `androidx.appcompat:appcompat` | `AppCompatActivity` e o uso da Toolbar como barra de ação (`setSupportActionBar`). |
| `androidx.activity:activity-ktx` | `enableEdgeToEdge` e o `onBackPressedDispatcher`, usado pelo botão de voltar da Toolbar. |
| `androidx.fragment:fragment-ktx` | `Fragment`, `FragmentContainerView` e a extensão `commit {}` do `FragmentManager`. |
| `androidx.recyclerview:recyclerview` | `RecyclerView`, que monta a lista de botões dos corpos celestes. |
| `com.google.android.material:material` | Tema Material 3, `MaterialButton` e `MaterialToolbar`. |
| `junit`, `androidx.test.ext:junit`, `androidx.test.espresso:espresso-core` | Testes de exemplo criados pelo template do Android Studio (unitário e instrumentado). |

## Arquitetura e decisões técnicas

```
app/src/main/
├── java/com/example/projetoprogramacaomobilei/
│   ├── HomeActivity.kt                 # Tela principal e Adapter da RecyclerView
│   ├── CelestialBodyDetailActivity.kt  # Tela de um corpo celeste
│   ├── CuriositiesFragment.kt          # Fragment das curiosidades (Anterior/Próxima)
│   └── data/
│       ├── CelestialBody.kt            # Modelos imutáveis (data class)
│       └── CelestialBodyMocks.kt       # Dados simulados dos 11 corpos celestes
└── res/
    ├── layout/
    │   ├── activity_home.xml
    │   ├── activity_celestial_body_detail.xml
    │   ├── fragment_curiosities.xml
    │   ├── celestial_body_button_layout.xml  # Componente reutilizável: botão vermelho
    │   └── title_and_value_layout.xml        # Componente reutilizável: título + valor
    ├── drawable-nodpi/                 # Fotos da NASA
    └── values/                         # Cores, textos, tema e estilos
```

### Fluxo

1. `HomeActivity` infla `activity_home.xml` com ViewBinding e entrega `CelestialBodyMocks.celestialBodies` ao `CelestialBodyListAdapter`.
2. O Adapter infla o componente `celestial_body_button_layout.xml` para cada corpo celeste. O clique chama uma lambda da Activity, que cria uma `Intent` explícita para `CelestialBodyDetailActivity` com o id do corpo celeste (`putExtra`).
3. `CelestialBodyDetailActivity` lê o id (`getStringExtra`), busca o corpo nos mocks (`findById`) e preenche nome, foto e descrição. Se o id vier nulo ou não existir, a tela é fechada (`finish()`).
4. Os dados (temperatura, tamanho e distância) e a lista de planetas anões são montados inflando o componente `title_and_value_layout.xml` e adicionando cada um ao card correspondente.
5. As curiosidades ficam no `CuriositiesFragment`, adicionado na `FragmentContainerView` da tela de detalhe.

### Decisões

- **Uma Activity de detalhe para 11 telas:** todas as telas de corpo celeste têm a mesma estrutura, então um único layout e uma única Activity são reaproveitados, e o conteúdo muda conforme o id recebido pela `Intent`. Isso evita 11 arquivos quase iguais.
- **Só o id vai na Intent:** a tela de detalhe busca os dados completos nos mocks. A `Intent` fica leve e os dados ficam em um lugar só.
- **Modelos imutáveis:** `CelestialBody` e `DwarfPlanet` são `data class` com apenas `val` e `List` (somente leitura). O bloco `init` usa `require` para garantir que todo corpo celeste tenha pelo menos uma curiosidade.
- **Valores opcionais:** `distanceFromEarth` é `String?` e vale `null` na Terra; a tela mostra "Você está aqui!" com o operador `?:`. `dwarfPlanets` tem lista vazia como padrão, e o card de planetas anões só aparece quando há itens. O extra da `Intent` e o `findById` podem ser nulos e são tratados com `?.let` e verificação de nulo. No Fragment, os argumentos usam `orEmpty()` e a curiosidade atual usa `getOrNull`.
- **Somente ViewBinding:** `viewBinding = true` no `app/build.gradle.kts`; o projeto não usa `findViewById`.
- **Fragment e ciclo de vida:** `newInstance` passa as curiosidades por `arguments`. `onCreate` lê os argumentos e o índice salvo; `onCreateView` infla o binding; `onViewCreated` configura os cliques; `onSaveInstanceState` guarda o índice atual para ele sobreviver à rotação da tela; `onDestroyView` zera o binding para não segurar Views que já foram destruídas. A Activity só adiciona o Fragment quando `savedInstanceState == null`, porque na recriação o `FragmentManager` já o restaura.
- **Evento que atualiza a interface:** os botões Anterior e Próxima mudam o índice e chamam `updateCuriosityViews()`, que atualiza o contador ("Curiosidade 1 de 5"), o texto e habilita ou desabilita os botões nas pontas da lista.
- **RecyclerView dentro de NestedScrollView:** a tela principal rola inteira (foto, descrição e botões). Como a lista é pequena e fixa (11 itens), a `RecyclerView` fica com a rolagem própria desativada (`nestedScrollingEnabled="false"`).
- **Imagens em `drawable-nodpi`:** as fotos foram recortadas e reduzidas (até 1200 px) e ficam em `drawable-nodpi` para o Android não ampliá-las conforme a densidade da tela, economizando memória.
- **Tema sempre escuro:** `Theme.Material3.Dark` com azul bem escuro no fundo e vermelho como cor primária. O estilo `WhiteTextView` deixa os textos brancos, e `enableEdgeToEdge` usa `SystemBarStyle.dark` para os ícones da barra de status ficarem claros mesmo com o celular no tema claro.

### Onde cada requisito foi atendido

| Requisito | Onde |
|---|---|
| Duas telas em Android Views com layouts XML | `activity_home.xml` (`NestedScrollView`, `LinearLayout`, `ImageView`, `TextView`, `Space`, `RecyclerView`) e `activity_celestial_body_detail.xml` (`MaterialToolbar`, `NestedScrollView`, `LinearLayout`, `ImageView`, `TextView`, `FragmentContainerView`) |
| Navegação por `Intent` explícita com passagem de dados | `HomeActivity.openCelestialBodyDetail` abre `CelestialBodyDetailActivity` com `CELESTIAL_BODY_ID_KEY` |
| ViewBinding e interação que atualiza a interface ou avança o fluxo | Clique nos botões vermelhos (avança o fluxo) e botões Anterior/Próxima (atualizam a interface) |
| Modelos imutáveis (`data class`) e valores opcionais | `data/CelestialBody.kt` |
| Dados simulados (mocks) | `data/CelestialBodyMocks.kt` |
| Apenas ViewBinding | Todas as telas e componentes usam as classes `*Binding` geradas |
| Componentes XML reutilizáveis inflados quando necessário | `celestial_body_button_layout.xml` (inflado pelo Adapter) e `title_and_value_layout.xml` (inflado em `addTitleAndValueView`; os planetas anões só são inflados na tela de Planetas Anões) |
| Interface funcional em `Fragment` com ciclo de vida e ViewBinding | `CuriositiesFragment.kt` |

## Créditos das imagens

As fotos vêm da NASA Image and Video Library ([images.nasa.gov](https://images.nasa.gov)) e foram recortadas e redimensionadas para o app. Imagens da NASA geralmente não têm direitos autorais e podem ser usadas para fins educacionais, citando a NASA como fonte.

| Tela | Imagem | Crédito |
|---|---|---|
| Sistema Solar | PIA10969, montagem ilustrativa com os oito planetas | NASA/JPL |
| Sol | GSFC_20171208_Archive_e002069, observatório SDO | NASA/GSFC/SVS/SDO |
| Mercúrio | PIA10398, sonda MESSENGER | NASA/Johns Hopkins University Applied Physics Laboratory/Carnegie Institution of Washington |
| Vênus | PIA23791, sonda Mariner 10 | NASA/JPL-Caltech |
| Terra | AS17-148-22727, "Blue Marble", Apollo 17 | NASA |
| Marte | PIA00407, sondas Viking | NASA/JPL/USGS |
| Asteroides | PIA15675, asteroide Vesta, sonda Dawn | NASA/JPL-Caltech/UCLA/MPS/DLR/IDA |
| Júpiter | PIA02873, sonda Cassini | NASA/JPL/University of Arizona |
| Saturno | PIA21046, sonda Cassini | NASA/JPL-Caltech/Space Science Institute |
| Urano | PIA18182, sonda Voyager 2 | NASA/JPL-Caltech |
| Netuno | PIA01492, sonda Voyager 2 | NASA/JPL |
| Planetas Anões | PIA19952, Plutão, sonda New Horizons | NASA/Johns Hopkins University Applied Physics Laboratory/Southwest Research Institute |
