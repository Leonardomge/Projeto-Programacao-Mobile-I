#!/bin/sh
# Usa somente ferramentas que já acompanham macOS/Linux, JDK e Android SDK.
set -eu

project_root=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
test_device=false
case "${1:-}" in
    '') ;;
    --dispositivo) test_device=true ;;
    *) printf '%s\n' 'Uso: sh tools/Validar-CopiaLimpa.sh [--dispositivo]' >&2; exit 2 ;;
esac

# Reutiliza o JDK e o SDK do Android Studio quando instalados no local padrão.
if [ "$(uname -s)" = Darwin ]; then
    if [ -z "${JAVA_HOME:-}" ] && [ -x '/Applications/Android Studio.app/Contents/jbr/Contents/Home/bin/java' ]; then
        JAVA_HOME='/Applications/Android Studio.app/Contents/jbr/Contents/Home'
        export JAVA_HOME
    fi
    if [ -z "${ANDROID_HOME:-}" ] && [ -d "$HOME/Library/Android/sdk" ]; then
        ANDROID_HOME="$HOME/Library/Android/sdk"
        export ANDROID_HOME
    fi
elif [ "$(uname -s)" = Linux ]; then
    if [ -z "${ANDROID_HOME:-}" ] && [ -d "$HOME/Android/Sdk" ]; then
        ANDROID_HOME="$HOME/Android/Sdk"
        export ANDROID_HOME
    fi
fi

mkdir -p "$project_root/build"
destination=$(mktemp -d "$project_root/build/validacao-limpa.XXXXXX")
for name in gradle docs tools gradlew gradlew.bat build.gradle.kts settings.gradle.kts gradle.properties README.md .gitignore .gitattributes; do
    cp -R "$project_root/$name" "$destination/"
done
mkdir "$destination/app"
for name in src build.gradle.kts .gitignore; do
    cp -R "$project_root/app/$name" "$destination/app/"
done

printf 'Cópia limpa: %s\n' "$destination"
cd "$destination"
set -- :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
if [ "$test_device" = true ]; then
    set -- "$@" :app:connectedDebugAndroidTest :app:installDebug
fi
# Invocação por sh funciona mesmo em ZIPs/checkouts sem o bit de execução.
sh ./gradlew "$@" --no-build-cache --no-configuration-cache --console=plain
printf 'Validação concluída: %s\n' "$destination"
