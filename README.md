# Catálogo do Universo

Aplicativo Android educativo, totalmente em Jetpack Compose, para explorar o Sistema Solar, estrelas, as 88 constelações e objetos de céu profundo. Os 166 itens e suas imagens estão incluídos no APK: o aplicativo funciona sem internet, conta, chave de API ou servidor.

Os textos e fotos dos 11 itens do Sistema Solar foram preservados integralmente da parcial. Os demais catálogos seguem [Especificacao-Projeto-Final.md](docs/Especificacao-Projeto-Final.md). O bloco inicial de Views/XML do documento Word descreve a parcial; a entrega final substitui essas telas por Compose.

## Telas e fluxo

```text
Início
├── Sistema Solar → Lista (11 itens) → Detalhe
├── Estrelas → Lista (25 estrelas) → Detalhe
├── Constelações → Lista (88) → Detalhe
│                   ├── Zodíaco: 12
│                   ├── Destaques: 18
│                   └── Demais constelações: 58
└── Céu Profundo
    ├── Nebulosas → Lista (11) → Detalhe
    ├── Nebulosas Planetárias → Lista (7) → Detalhe
    ├── Aglomerados → Lista (8) → Detalhe
    ├── Galáxias → Lista (10) → Detalhe
    └── Buracos Negros → Lista (6) → Detalhe
```

A busca ignora acentos e maiúsculas. O detalhe mostra foto ou ilustração, crédito, descrição, dados opcionais, objetos notáveis e curiosidades com Anterior/Próxima. Navegação, busca, rolagem e curiosidade atual são preservadas na recriação da Activity.

## Executar em Windows, Mac ou Linux

### Somente testar o aplicativo no emulador

Use o mesmo `app-debug.apk` em todos os computadores. Com o Android Emulator aberto, arraste o APK para a tela do emulador e aguarde a instalação. O APK está em `app/build/outputs/apk/debug/app-debug.apk` após a compilação. Esse método é [documentado pelo Android](https://developer.android.com/studio/run/emulator-install-add-files).

- O emulador precisa executar **Android 8.0 / API 26 ou superior**; não precisa ser Android 17 / API 37.
- O APK inclui `arm64-v8a`, `armeabi-v7a`, `x86` e `x86_64`. Use no Device Manager uma imagem compatível com o processador do computador: ARM64 em Macs Apple Silicon e x86_64 em PCs/Macs Intel ou AMD.
- Não exige Python, Node.js, servidor, banco de dados, chave de API, Google Play Services ou download das fotos. Os dados e imagens já estão dentro do APK.
- A configuração do emulador e da virtualização pertence ao ambiente Android; o aplicativo não instala nem exige complemento próprio no computador.

Para avaliar o código e recompilá-lo, use as instruções abaixo. Ter somente um emulador não fornece as ferramentas necessárias para compilar um projeto Android.

## Pré-requisitos para compilar

- Android Studio com suporte ao Android Gradle Plugin 9.3.
- Android SDK Platform 37 e Build Tools, instalados em **Tools > SDK Manager**.
- JDK 17 ou superior compatível com Gradle 9.5; prefira o JetBrains Runtime do Android Studio. A validação local usou JBR 25.0.2.
- Emulador ou celular Android 8.0 / API 26 ou superior.
- Internet na primeira sincronização para baixar Gradle e bibliotecas. O aplicativo instalado funciona offline.

Não é necessário instalar Gradle, Kotlin, Compose ou plugins manualmente: o Gradle Wrapper e os arquivos de build resolvem as versões automaticamente na primeira sincronização. Use o JDK incluído no Android Studio; o projeto não baixa outro JDK nem depende de caminhos de um computador específico. O app não solicita permissão de internet.

## Compilar e executar

### Android Studio

1. Abra esta pasta em **File > Open**.
2. Aguarde o **Gradle Sync**. Instale o SDK 37 se solicitado.
3. Nas configurações do Android Studio, em **Build, Execution, Deployment > Build Tools > Gradle**, selecione o JDK incluído no Android Studio (JBR). No macOS, as configurações ficam no menu **Android Studio > Settings**.
4. Inicie um emulador pelo **Device Manager**, ou conecte um celular com depuração USB autorizada.
5. Selecione **app** e clique em **Run**.
6. Abra **Catálogo do Universo**. A instalação substitui a parcial Sistema Solar porque o applicationId foi mantido.

### Terminal

O SDK deve ser localizado pelo `local.properties` criado pelo Android Studio ou por `ANDROID_HOME`. Configure `JAVA_HOME` e use o wrapper incluído; não instale Gradle globalmente.

PowerShell, a partir da pasta do projeto, usando os caminhos usuais do Android Studio:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
$env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
.\gradlew.bat :app:installDebug
& "$env:ANDROID_HOME\platform-tools\adb.exe" shell am start -n com.example.projetoprogramacaomobilei/.MainActivity
```

macOS, usando o JDK e o SDK que acompanham a instalação padrão do Android Studio:

```bash
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
export ANDROID_HOME="$HOME/Library/Android/sdk"
sh ./gradlew :app:installDebug
"$ANDROID_HOME/platform-tools/adb" shell am start -n com.example.projetoprogramacaomobilei/.MainActivity
```

No Linux, configure `JAVA_HOME` com o JDK do Android Studio e `ANDROID_HOME` com o SDK local (normalmente `$HOME/Android/Sdk`) e use os mesmos comandos `sh ./gradlew` e `adb`. Se o Android Studio estiver em outro local, adapte somente os caminhos do ambiente, não os arquivos do projeto.

Use `sh ./gradlew` no macOS/Linux para funcionar também quando um ZIP ou checkout não preservar a permissão de execução. O `.gitattributes` mantém esse script com quebras de linha Unix. Não copie `local.properties`, `.idea`, `.gradle` ou pastas de build de um computador para outro; abra a pasta de fontes e deixe o Android Studio configurar o SDK local.

Para gerar somente o APK: `:app:assembleDebug`. Saída: `app/build/outputs/apk/debug/app-debug.apk`.

### Verificar uma cópia limpa dos fontes

No Windows, com JDK e SDK configurados: `powershell -ExecutionPolicy Bypass -File tools/Validar-CopiaLimpa.ps1`. No macOS/Linux: `sh tools/Validar-CopiaLimpa.sh`. Os scripts criam uma cópia em `build/` e compilam, executam testes unitários e lint sem reutilizar o build ou o cache de configuração do projeto. Dependências já baixadas no cache global podem ser reutilizadas. Para incluir testes e instalação no emulador aberto, acrescente `-TestarNoDispositivo` no Windows ou `--dispositivo` no macOS/Linux. Não é necessário instalar PowerShell no Mac nem usar esses scripts para abrir o projeto no Android Studio.

### Problemas comuns

| Mensagem ou sintoma | Solução |
|---|---|
| Android Studio não suporta a versão do AGP | Atualize em **Help > Check for Updates**. |
| SDK 37 ausente / `Failed to find target` | Instale Android 37 em **Tools > SDK Manager > SDK Platforms**. |
| `SDK location not found` | Abra pelo Android Studio para criar `local.properties`, ou defina `ANDROID_HOME`. |
| `INSTALL_FAILED_OLDER_SDK` | Use Android 8.0 ou superior. |
| Erro de JDK / `Unsupported class file major version` | Selecione o JDK do Android Studio nas configurações do Gradle e confira `JAVA_HOME`. |
| Sync falha ao baixar dependências | Confira a internet e use **File > Sync Project with Gradle Files**. |
| `No connected devices` | Inicie o emulador ou autorize a depuração USB; confira com `adb devices`. |
| Botões ainda não aparecem | A tela inteira rola; deslize para cima após a foto e a introdução. |

## Bibliotecas utilizadas

| Biblioteca / ferramenta | Versão definida | Uso |
|---|---|---|
| AGP / Gradle Wrapper | 9.3.1 / 9.5.0 | Base exigida pela especificação. |
| Kotlin embutido / plugins Compose e Serialization | 2.2.10 | Mesma versão do Kotlin declarado pelo AGP 9.3.1. Sem plugin kotlin-android adicional. |
| Compose BOM | 2026.02.01 | Alinha UI, Foundation, tooling e testes Compose. |
| Material 3 / Icons Core | BOM | Tema, botões, cards, campos, barra superior e ícones. |
| Activity Compose | 1.13.0 | ComponentActivity, setContent e edge-to-edge. |
| Lifecycle ViewModel Compose / Runtime Compose | 2.10.0 | ViewModels e StateFlow consciente do ciclo de vida. |
| Navigation 3 Runtime / UI | 1.0.0 | NavDisplay, rotas e pilha restaurável. |
| Lifecycle ViewModel Navigation 3 | 2.10.0 | ViewModelStore por entrada de navegação. |
| kotlinx.serialization-json | 1.9.0 | Desserialização dos catálogos e serialização das rotas. |
| Core KTX | 1.19.1 | Suporte Android/Kotlin. |
| JUnit / kotlinx-coroutines-test | 4.13.2 / 1.10.2 | Dados, erros, cache, estados e concorrência com tempo virtual. |
| AndroidX Test JUnit / Espresso / Compose UI Test | 1.3.0 / 3.7.0 / BOM | Navegação e interface no emulador. |

`minSdk = 26`, `compileSdk = 37`, `targetSdk = 37`, compatibilidade Java 11. Não há `gradle-daemon-jvm.properties`; `.idea` e configurações locais estão ignoradas pelo Git.

Foram consultadas as versões atuais de [Compose](https://developer.android.com/develop/ui/compose/bom/bom-mapping), [Navigation 3](https://developer.android.com/jetpack/androidx/releases/navigation3) e [Lifecycle](https://developer.android.com/jetpack/androidx/releases/lifecycle). A entrega fixa versões estáveis compatíveis e testadas com Kotlin 2.2.10, sem atualizar o AGP. O Lint recomenda versões mais recentes; esses avisos de dependências não foram escondidos por baseline.

## Arquitetura e decisões técnicas

```text
MainActivity → UniverseTheme → AppNavigation
                                  ↓
Home / DeepSky / CatalogListScreen / DetailScreen
                       ↓ ações               ↑ estado
                  CatalogListViewModel / DetailViewModel
                                  ↓
                          CatalogRepository
                                  ↓
             AssetCatalogRepository → assets/catalogo/*.json
```

- **Uma Activity, interface inteira em Compose:** os antigos layouts, Activities e Fragment foram substituídos. `res/layout` não existe. XML restante é de recursos, manifesto ou configuração.
- **JSON local:** leitura real de arquivo e desserialização em `Dispatchers.IO`, iniciadas por `viewModelScope.launch`. Tudo fica no APK, sem servidor ou segredo.
- **Cache em memória:** um repositório na `UniverseApplication` é compartilhado. `Mutex` coordena leituras concorrentes. Só resultados bem-sucedidos são cacheados; falhas permitem nova tentativa.
- **Latência didática:** `delay(400)` suspende a primeira leitura de cada categoria para tornar Loading visível. Simula latência remota sem bloquear a thread principal. Cache é imediato.
- **Estado unidirecional:** a tela envia ações e lê StateFlow com `collectAsStateWithLifecycle`. Digitar durante Loading/Error não mascara esses estados. Cancelamento de coroutine não vira Error.
- **Navegação:** rotas `@Serializable : NavKey` carregam categoria/id. `rememberNavBackStack` e decoradores preservam o estado e dão ViewModel próprio a cada entrada. Voltar nunca remove a raiz.
- **Restauração:** busca e índice da curiosidade usam `SavedStateHandle`. Os testes verificam rotação/recriação. LazyColumn utiliza estado salvável e chaves estáveis.
- **Opcionais:** `CorpoCeleste` usa `val`, listas somente leitura e campos anuláveis. Linhas nulas são omitidas, exceto a mensagem da Terra. Messier/NGC são `Int?`, magnitude é `Double?` e visibilidade é `Boolean?`. Não há `!!`.
- **Magnitude variável:** `magnitudeDescricao` preserva intervalos e ressalvas da fonte. Números comuns usam vírgula e uma ou duas casas decimais.
- **Imagens locais:** JPEG de até 1200 px no lado maior em `drawable-nodpi`. `CelestialDrawables.kt` usa referências explícitas; não usa getIdentifier.
- **Reserva visual:** imagem nula/desconhecida usa Canvas com gradiente na cor espectral, ou campo estelar determinístico pelo id. A descrição de acessibilidade identifica a ilustração.
- **Acessibilidade:** descrições de imagens, cabeçalhos semânticos, feedback anunciado, textos em português e áreas de toque de pelo menos 48 dp. Botões têm altura mínima de 64 dp e crescem com a fonte do sistema.

## Onde cada requisito foi atendido

Caminhos Kotlin relativos a `app/src/main/java/com/example/projetoprogramacaomobilei/`:

| Requisito | Implementação |
|---|---|
| Três ou mais telas conectadas em Compose | `ui/home/HomeScreen.kt`, `ui/deepsky/DeepSkyScreen.kt`, `ui/catalog/CatalogListScreen.kt`, `ui/detail/DetailScreen.kt` |
| Lista com LazyColumn | Listas, detalhes e telas estáticas roláveis |
| ViewModel gerencia estado e ações | `ui/catalog/CatalogListViewModel.kt`, `ui/detail/DetailViewModel.kt` |
| Operação assíncrona com coroutines | `data/repository/AssetCatalogRepository.kt` |
| Loading, Error, Success e Empty | `CatalogUiState.kt`, `DetailUiState.kt`, `ui/components/StateViews.kt`; teste `FeedbackTest` |
| Navigation 3 em uma única Activity | `MainActivity.kt`, `navigation/Routes.kt`, `navigation/AppNavigation.kt` |
| Valores opcionais | `data/model/CorpoCeleste.kt`, `ui/detail/DetailFacts.kt`, `CelestialImage.kt` |
| kotlinx.serialization | Modelos/rotas @Serializable e Json.decodeFromString no repositório |
| Nenhum segredo versionado ou nos logs | Sem API, credenciais ou logs de arquivos/busca/dados pessoais |
| Execução e explicação | Este README, [roteiro](docs/ROTEIRO-DEMONSTRACAO.md) e [validação](docs/VALIDACAO.md) |

## Testes

Com emulador iniciado:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:connectedDebugAndroidTest :app:lintDebug
```

Sem dispositivo, omita `:app:connectedDebugAndroidTest`. Os testes unitários verificam quantidades/ids, imagens, preservação da parcial, opcionais, formatação, busca, erros, retry, restauração e cache concorrente. Os instrumentados percorrem todas as categorias, volta, busca vazia, curiosidades, rotação e recuperação de IOException; também decodificam as imagens dos 166 itens diretamente do APK e verificam foto e crédito de Via Láctea e Caixa de Joias.

Relatórios: `app/build/reports/tests/testDebugUnitTest/index.html`, `app/build/reports/androidTests/connected/debug/index.html` e `app/build/reports/lint-results-debug.html`.

Como esta entrega não foi commitada, a verificação fora da pasta original usa uma **cópia limpa dos fontes atuais**, sem `.git`, `.idea`, caches de projeto, builds ou `local.properties`. Clonar o HEAD antigo não incluiria a migração. O cache global de dependências pode ser reutilizado. Procedimento e resultado: `docs/VALIDACAO.md`.

Não foram criados commits, tags ou branches nem executado push. A instrução da especificação para publicar `parcial`/`final-compose` foi substituída pelo pedido do solicitante de não alterar o Git.

## Créditos das imagens e fontes

As fotos da parcial foram mantidas. As novas imagens vieram de NASA, ESA/Hubble, ESA/Webb, ESO/EHT, DSS/MAST, fotógrafos e levantamentos disponíveis no Wikimedia Commons, além dos mapas IAU/Sky & Telescope distribuídos pelo NOIRLab. Os créditos aparecem no app; [creditos-imagens.json](docs/creditos-imagens.json) contém identificadores, fontes, licenças e URLs completos.

Licenças e condições: [ESA/Hubble](https://esahubble.org/copyright/), [ESA/Webb](https://esawebb.org/copyright/), [ESO](https://www.eso.org/public/outreach/copyright/), [mapas IAU](https://www.iau.org/IAU/Astronomy-FAQs/Constellations.aspx) e [política NASA](https://www.nasa.gov/nasa-brand-center/images-and-media/). Material de terceiros sem licença confirmada não foi incluído.

As fotos foram reduzidas/comprimidas em JPEG qualidade 85; Trífida e Fomalhaut receberam recortes indicados no inventário. Mapas preservam fundo claro e legenda. Não há imagens geradas por IA.

Os **166 itens têm imagem local**: 88 constelações com mapas oficiais e 78 itens das demais categorias com fotografias ou observações astronômicas. Foram completados os 37 itens que estavam sem arquivo. Serpente mostra os dois mapas oficiais, Caput e Cauda. O Canvas permanece como proteção para um recurso ausente ou uma futura entrada sem imagem.

As legendas distinguem fotos de campos estelares, reconstrução interferométrica (Antares), raios X (Cygnus X-1), estrelas companheiras (Gaia BH1/BH3) e quasar (TON 618). Não apresentam esses registros como fotos diretas do horizonte de eventos. Sigma Octantis usa um recorte fotográfico DSS2 em tons de cinza, autorizado para aplicações educacionais gratuitas pela [política DSS/MAST](https://outerspace.stsci.edu/pages/viewpage.action?pageId=450200309).

Os textos científicos seguem a especificação, incluindo aproximações e ressalvas. Para conferir números antes de apresentar: [NASA Science](https://science.nasa.gov/) e [IAU](https://www.iau.org/). As descrições das 58 constelações restantes foram montadas das colunas da tabela, como autorizado na seção 10.3.3.

### Imagens da parcial

| Objeto | Identificador | Crédito |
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

### Imagens e licenças acrescentadas

Imagens redimensionadas (lado máximo de 1.200 px) e comprimidas em JPEG. Os recortes e composições específicos estão documentados em `docs/creditos-imagens.json`. As licenças referem-se às imagens; as versões CC BY-SA preservam a mesma licença. Os links de fonte e licença também aparecem no detalhe do aplicativo.

| Objeto | Fonte | Crédito | Licença |
|---|---|---|---|
| 47 Tucanae | [heic1510a](https://esahubble.org/images/heic1510a/) | NASA, ESA, and the Hubble Heritage (STScI/AURA)-ESA/Hubble Collaboration; Acknowledgment: J. Mack (STScI) and G. Piotto (University of Padova, Italy) | Condições da fonte |
| Achernar | [File:Achernar DSS.png](https://commons.wikimedia.org/wiki/File:Achernar_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Acrux | [eso1539c](https://www.eso.org/public/images/eso1539c/) | ESO/Digitized Sky Survey 2. Acknowledgment: Davide De Martin | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Aglomerado M4 | [potw1236a](https://esahubble.org/images/potw1236a/) | ESA/Hubble & NASA | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Aldebaran | [File:Aldebaran DSS.png](https://commons.wikimedia.org/wiki/File:Aldebaran_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Alpha Centauri | [GSFC_20171208_Archive_e000214](https://images.nasa.gov/details/GSFC_20171208_Archive_e000214) | ESA/NASA | Condições da fonte |
| Altair | [File:Altair - 15 Oct. 2006.jpg](https://commons.wikimedia.org/wiki/File:Altair_-_15_Oct._2006.jpg) | Mike Durkin from Forest Hills, NY | [CC BY-SA 2.0](https://creativecommons.org/licenses/by-sa/2.0) |
| Antares | [eso1726a](https://www.eso.org/public/images/eso1726a/) | ESO/K. Ohnaka | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Arcturus | [File:Arcturus DSS.png](https://commons.wikimedia.org/wiki/File:Arcturus_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Betelgeuse | [PIA16680](https://images.nasa.gov/details/PIA16680) | ESA/Herschel/PACS/L. Decin et al. | Condições da fonte |
| Caixa de Joias | [eso0940a](https://www.eso.org/public/images/eso0940a/) | ESO/Y. Beletsky | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Canopus | [File:Canopus.jpg](https://commons.wikimedia.org/wiki/File:Canopus.jpg) | NASA | Public domain |
| Capella | [File:Capella DSS.png](https://commons.wikimedia.org/wiki/File:Capella_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Castor | [File:Castor DSS.png](https://commons.wikimedia.org/wiki/File:Castor_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Centaurus A | [PIA07912](https://images.nasa.gov/details/PIA07912) | NASA/JPL-Caltech/SSC | Condições da fonte |
| Cygnus X-1 | [File:Cygnus X-1- Still a 'Star' After All Those Years (2009-cygx1 - cygx1).tiff](https://commons.wikimedia.org/wiki/File:Cygnus_X-1-_Still_a_%27Star%27_After_All_Those_Years_(2009-cygx1_-_cygx1).tiff) | NASA/CXC/SAO | Public domain |
| Deneb | [File:Deneb DSS.png](https://commons.wikimedia.org/wiki/File:Deneb_DSS.png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Estrela Polar (Polaris) | [File:Polaris (star).jpg](https://commons.wikimedia.org/wiki/File:Polaris_(star).jpg) | Heyzeuss | [CC BY-SA 3.0](https://creativecommons.org/licenses/by-sa/3.0) |
| Eta Carinae | [PIA20294](https://images.nasa.gov/details/PIA20294) | NASA, ESA and the Hubble SM4 ERO Team | Condições da fonte |
| Fomalhaut | [heic0821a (recorte do disco)](https://esahubble.org/images/heic0821a/) | NASA, ESA and P. Kalas (University of California, Berkeley, USA) | Condições da fonte |
| Gaia BH1 | [File:Gaia BH1 PanSTARRS.jpg](https://commons.wikimedia.org/wiki/File:Gaia_BH1_PanSTARRS.jpg) | PanSTARRS & Melina Thévenot | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Gaia BH3 | [File:Gaia BH3 PanSTARRS.jpg](https://commons.wikimedia.org/wiki/File:Gaia_BH3_PanSTARRS.jpg) | PanSTARRS & Melina Thévenot | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| Galáxia de Andrômeda | [GSFC_20171208_Archive_e000833](https://images.nasa.gov/details/GSFC_20171208_Archive_e000833) | NASA, ESA, and G. Bacon (STScI) | Condições da fonte |
| Galáxia do Cata-Vento | [PIA14403](https://images.nasa.gov/details/PIA14403) | NASA/JPL-Caltech/UCLA | Condições da fonte |
| Galáxia do Redemoinho | [PIA04230](https://images.nasa.gov/details/PIA04230) | NASA and The Hubble Heritage Team STScI/AURA Acknowledgement: N. Scoville Caltech and T. Rector NOAO | Condições da fonte |
| Galáxia do Triângulo | [GSFC_20171208_Archive_e001913](https://images.nasa.gov/details/GSFC_20171208_Archive_e001913) | NASA/Swift Science Team/Stefan Immler | Condições da fonte |
| Galáxia Roda de Carro | [PIA03296](https://images.nasa.gov/details/PIA03296) | NASA/JPL-Caltech | Condições da fonte |
| Galáxia Sombrero | [PIA15426](https://images.nasa.gov/details/PIA15426) | NASA/JPL-Caltech | Condições da fonte |
| Grande Aglomerado de Hércules | [potw1011a](https://esahubble.org/images/potw1011a/) | ESA/Hubble and NASA | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Grande Nuvem de Magalhães | [eso1914a](https://www.eso.org/public/images/eso1914a/) | ESO/VMC Survey | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Híades | [File:The Hyades star cluster (noirlab2018e).jpg](https://commons.wikimedia.org/wiki/File:The_Hyades_star_cluster_(noirlab2018e).jpg) | NOIRLab/NSF/AURA/Digitized Sky Survey 2 | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0) |
| M87* | [eso1907a](https://www.eso.org/public/images/eso1907a/) | EHT Collaboration | Condições da fonte |
| Nebulosa Cabeça de Cavalo | [GSFC_20171208_Archive_e001518](https://images.nasa.gov/details/GSFC_20171208_Archive_e001518) | </b> NASA, ESA, and the Hubble Heritage Team (STScI/AURA) | Condições da fonte |
| Nebulosa da Águia (Pilares da Criação) | [GSFC_20171208_Archive_e000842](https://images.nasa.gov/details/GSFC_20171208_Archive_e000842) | NASA, ESA e Hubble Heritage Team (STScI/AURA) | Condições da fonte |
| Nebulosa da Borboleta | [GSFC_20171208_Archive_e002086](https://images.nasa.gov/details/GSFC_20171208_Archive_e002086) | NASA, ESA e A. Zijlstra (University of Manchester) | Condições da fonte |
| Nebulosa da Coruja | [File:Owl Nebula, M97, NGC 3587 (noao0310a).jpg](https://commons.wikimedia.org/wiki/File:Owl_Nebula,_M97,_NGC_3587_(noao0310a).jpg) | Karen Kwitter (Williams College), Ron Downes (STScI), You-Hua Chu (University of Illinois) and NOIRLab/NSF/AURA | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0) |
| Nebulosa da Hélice | [PIA15658](https://images.nasa.gov/details/PIA15658) | NASA/JPL-Caltech | Condições da fonte |
| Nebulosa da Lagoa | [GSFC_20171208_Archive_e001955](https://images.nasa.gov/details/GSFC_20171208_Archive_e001955) | NASA, ESA | Condições da fonte |
| Nebulosa da Roseta | [PIA09268](https://images.nasa.gov/details/PIA09268) | NASA/JPL-Caltech/Univ. of Ariz. | Condições da fonte |
| Nebulosa da Tarântula | [PIA05062](https://images.nasa.gov/details/PIA05062) | NASA/JPL-Caltech/Cornell University and University of Leiden | Condições da fonte |
| Nebulosa de Carina | [carina_nebula](https://images.nasa.gov/details/carina_nebula) | NASA ESA CSA STScI | Condições da fonte |
| Nebulosa de Órion | [PIA01322](https://images.nasa.gov/details/PIA01322) | NASA/JPL-Caltech/STScI | Condições da fonte |
| Nebulosa do Anel | [heic1310a](https://esahubble.org/images/heic1310a/) | NASA, ESA, and C. Robert O’Dell (Vanderbilt University) | Condições da fonte |
| Nebulosa do Anel do Sul | [weic2207b](https://esawebb.org/images/weic2207b/) | NASA, ESA, CSA, STScI, and the Webb ERO Production Team | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Nebulosa do Caranguejo | [PIA03606](https://images.nasa.gov/details/PIA03606) | NASA/ESA/JPL/Arizona State Univ. | Condições da fonte |
| Nebulosa do Haltere | [PIA04249](https://images.nasa.gov/details/PIA04249) | NASA/JPL/STScI | Condições da fonte |
| Nebulosa Olho de Gato | [GSFC_20171208_Archive_e002155](https://images.nasa.gov/details/GSFC_20171208_Archive_e002155) | NASA, ESA, HEIC, and The Hubble Heritage Team (STScI/AURA) Acknowledgment: R. Corradi (Isaac Newton Group of Telescopes, Spain) and Z. Tsvetanov (NASA) | Condições da fonte |
| Nebulosa Ômega | [eso1201a](https://www.eso.org/public/images/eso1201a/) | ESO | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Nebulosa Trífida | [PIA07225 (recorte do painel óptico)](https://images.nasa.gov/details/PIA07225) | NASA/JPL-Caltech/NOAO | Condições da fonte |
| Ômega Centauri | [PIA13125](https://images.nasa.gov/details/PIA13125) | NASA/JPL-Caltech/UCLA | Condições da fonte |
| Pequena Nuvem de Magalhães | [PIA13124](https://images.nasa.gov/details/PIA13124) | NASA/JPL-Caltech/UCLA | Condições da fonte |
| Plêiades | [PIA09262](https://images.nasa.gov/details/PIA09262) | NASA/JPL-Caltech | Condições da fonte |
| Pólux | [File:Pollux-Star.jpg](https://commons.wikimedia.org/wiki/File:Pollux-Star.jpg) | Murgor Multoface | [CC0](http://creativecommons.org/publicdomain/zero/1.0/deed.en) |
| Presépio | [File:M44- The Beehive Cluster (noao-m44bash).jpg](https://commons.wikimedia.org/wiki/File:M44-_The_Beehive_Cluster_(noao-m44bash).jpg) | KPNO/NOIRLab/NSF/AURA/Tom Bash and John Fox/Adam Block | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0) |
| Procyon | [File:Procyon A and Procyon B (29468251154).jpg](https://commons.wikimedia.org/wiki/File:Procyon_A_and_Procyon_B_(29468251154).jpg) | Giuseppe Donatiello | [CC0](http://creativecommons.org/publicdomain/zero/1.0/deed.en) |
| Próxima Centauri | [potw1343a](https://esahubble.org/images/potw1343a/) | ESA/Hubble & NASA | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Regulus | [File:Regulus and Leo I dwarf (Giuseppe Donatiello).jpg](https://commons.wikimedia.org/wiki/File:Regulus_and_Leo_I_dwarf_(Giuseppe_Donatiello).jpg) | Giuseppe Donatiello | [CC0](http://creativecommons.org/publicdomain/zero/1.0/deed.en) |
| Rigel | [File:Rigel 2007.jpg](https://commons.wikimedia.org/wiki/File:Rigel_2007.jpg) | Roberto Mura | Public domain |
| Saco de Carvão | [b06](https://www.eso.org/public/images/b06/) | ESO/S. Brunier | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| Sagitário A* | [eso2208-eht-mwa](https://www.eso.org/public/images/eso2208-eht-mwa/) | EHT Collaboration | Condições da fonte |
| Sigma Octantis (Estrela Polar do Sul) | [DSS2 UKST Red — J2000 21:08:46.86357 -88:57:23.3983; 20 × 20 arcmin](https://archive.stsci.edu/missions-and-data/dss--gsc) | Digitized Sky Survey / STScI / AURA; UK Schmidt Telescope / Anglo-Australian Observatory | [Uso científico e educacional gratuito — DSS](https://outerspace.stsci.edu/pages/viewpage.action?pageId=450200309) |
| Sirius | [heic0516a](https://esahubble.org/images/heic0516a/) | NASA, ESA, H. Bond (STScI) e M. Barstow (Universidade de Leicester) | Condições da fonte |
| Spica | [File:Spica DSS (cropped).png](https://commons.wikimedia.org/wiki/File:Spica_DSS_(cropped).png) | Roberto Mura | [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0) |
| TON 618 | [File:TON 618 PanSTARRS DR1 color.png](https://commons.wikimedia.org/wiki/File:TON_618_PanSTARRS_DR1_color.png) | Panoramic Survey Telescope and Rapid Response System, Haleakalā Observatory, University of Hawaiʻi | Public domain |
| universo | [webb_first_deep_field](https://images.nasa.gov/details/webb_first_deep_field) | NASA, ESA, CSA e STScI | Condições da fonte |
| Vega | [File:Star-Vega.png](https://commons.wikimedia.org/wiki/File:Star-Vega.png) | Chuck Ayoub | [CC0](http://creativecommons.org/publicdomain/zero/1.0/deed.en) |
| Via Láctea | [eso0932a](https://www.eso.org/public/images/eso0932a/) | ESO/S. Brunier | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |
| VY Canis Majoris | [eso1546a](https://www.eso.org/public/images/eso1546a/) | ESO | [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/) |

### Mapas das 88 constelações

Crédito: IAU and Sky & Telescope magazine (Roger Sinnott & Rick Fienberg). Licença [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). Os identificadores, endereços dos arquivos e fontes estão no manifesto de créditos. Gêmeos utiliza `gem new`; Serpente combina `sercp` e `sercd`.

### Agradecimento ao Digitized Sky Survey

O DSS foi produzido no Space Telescope Science Institute sob o contrato NASA NAG W-2166, a partir de material fotográfico dos observatórios Palomar e UK Schmidt. As placas foram digitalizadas com permissão dessas instituições. O UK Schmidt foi operado pelo Royal Observatory Edinburgh até junho de 1988 e pelo Anglo-Australian Observatory posteriormente. Os detentores dos direitos e condições de uso estão na [política MAST](https://archive.stsci.edu/publishing/data-use); o uso desta aplicação é educacional e gratuito.
