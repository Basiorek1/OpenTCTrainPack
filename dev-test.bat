@echo off
setlocal
cd /d "%~dp0"

if not exist webhook.txt (echo Brak webhook.txt & pause & exit /b 1)
set /p WEBHOOK=<webhook.txt

if /i "%~1"=="-s" goto wyslij
echo === Buduje moda ===
call gradlew.bat build
if errorlevel 1 (echo. & echo BUILD NIE WYSZEDL & pause & exit /b 1)

:wyslij
set SRC=
for %%f in (build\addon\OpenTCTrainPack-*.jar) do set SRC=%%f
if not defined SRC (echo Nie znalazlem jara w build\addon & pause & exit /b 1)

for /f "tokens=1,2,3" %%a in ('powershell -NoProfile -Command "(Get-Item '%SRC%').LastWriteTime.ToString('yyyy-MM-dd dd.MM.yyyy HH:mm')"') do (
  set "DATA=%%a"
  set "DZIEN=%%b"
  set "GODZ=%%c"
)

if not exist wydania mkdir wydania
set /a N=1
:szukaj
set NN=0%N%
set NN=%NN:~-2%
if exist "wydania\OpenTCTrainPack-%DATA%-%NN%.jar" (set /a N+=1 & goto szukaj)

set OUT=wydania\OpenTCTrainPack-%DATA%-%NN%.jar
copy /y "%SRC%" "%OUT%" >nul

for %%A in ("%OUT%") do set SIZE=%%~zA
if %SIZE% GTR 9500000 (echo Plik ma %SIZE% B - za duzy na Discorda & pause & exit /b 1)

echo === Wysylam: %DZIEN% %GODZ% - Build testowy #%NN% ===
curl -sS --fail -F "payload_json={\"content\":\"%DZIEN% %GODZ%\n**Build testowy #%NN%**\"}" -F "file=@%OUT%" "%WEBHOOK%" >nul
if errorlevel 1 (echo WYSYLANIE NIE WYSZLO & pause & exit /b 1)

echo.
echo Gotowe: %DZIEN% %GODZ% - Build testowy #%NN%
pause