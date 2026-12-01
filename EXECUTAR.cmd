@echo off
setlocal DisableDelayedExpansion
pushd "%~dp0" || exit /b 1
set "JAVA_HOME=%CD%\runtime\jdk"
set "PATH=%JAVA_HOME%\bin;%SystemRoot%\System32;%SystemRoot%"
set "JAVA_TOOL_OPTIONS="
set "JDK_JAVA_OPTIONS="
set "JDK_JAVAC_OPTIONS="
set "_JAVA_OPTIONS="
set "CLASSPATH="
if /I "%~1"=="--testes" (
    "runtime\python\python.exe" -B "ferramenta\testar.py" --pmd "runtime\pmd"
) else (
    "runtime\python\python.exe" -B "ferramenta\iniciar.py"
)
set "resultado=%errorlevel%"
if not "%resultado%"=="0" echo Falha ao executar. Confira a mensagem acima e se a pasta foi extraida por completo.
if /I not "%~1"=="--sem-pausa" if /I not "%~2"=="--sem-pausa" pause
popd
exit /b %resultado%
