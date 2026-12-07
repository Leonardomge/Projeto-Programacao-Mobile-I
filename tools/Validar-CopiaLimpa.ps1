param([switch]$TestarNoDispositivo)
$ErrorActionPreference = 'Stop'
$projectRoot = [IO.Path]::GetFullPath((Join-Path $PSScriptRoot '..'))
$destination = Join-Path $projectRoot ('build/validacao-limpa-' + [guid]::NewGuid().ToString('N').Substring(0,8))
New-Item -ItemType Directory -Path $destination | Out-Null
foreach ($name in @('gradle','docs','tools','gradlew','gradlew.bat','build.gradle.kts','settings.gradle.kts','gradle.properties','README.md','.gitignore','.gitattributes')) {
    Copy-Item -LiteralPath (Join-Path $projectRoot $name) -Destination $destination -Recurse
}
New-Item -ItemType Directory -Path (Join-Path $destination 'app') | Out-Null
foreach ($name in @('src','build.gradle.kts','.gitignore')) {
    Copy-Item -LiteralPath (Join-Path $projectRoot ('app/' + $name)) -Destination (Join-Path $destination 'app') -Recurse
}
Write-Output ('Copia limpa: ' + $destination)
$tasks = @(':app:assembleDebug', ':app:testDebugUnitTest', ':app:lintDebug')
if ($TestarNoDispositivo) { $tasks += ':app:connectedDebugAndroidTest'; $tasks += ':app:installDebug' }
Push-Location $destination
try {
    & .\gradlew.bat @tasks --no-build-cache --no-configuration-cache --console=plain
    if ($LASTEXITCODE -ne 0) { throw 'Falha na validacao da copia limpa.' }
} finally { Pop-Location }
Write-Output ('Validacao concluida: ' + $destination)
