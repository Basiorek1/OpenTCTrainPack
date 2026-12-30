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

set C=0
if exist wyslane.txt for /f %%c in ('findstr /b /c:"%DATA%" wyslane.txt ^| find /c /v ""') do set C=%%c
set /a N=C+1
set NN=0%N%
set NN=%NN:~-2%

set OUT=%TEMP%\OpenTCTrainPack-%DATA%-%NN%.jar
copy /y "%SRC%" "%OUT%" >nul

for %%A in ("%OUT%") do set SIZE=%%~zA
if %SIZE% GTR 9500000 (del "%OUT%" & echo Plik ma %SIZE% B - za duzy na Discorda & pause & exit /b 1)

echo === Wysylam: %DZIEN% %GODZ% - Build testowy #%NN% ===
curl -sS --fail -F "payload_json={\"content\":\"%DZIEN% %GODZ%\n**Build testowy #%NN%**\"}" -F "file=@%OUT%" "%WEBHOOK%" >nul
set WYNIK=%errorlevel%
del "%OUT%"
if not "%WYNIK%"=="0" (echo WYSYLANIE NIE WYSZLO & pause & exit /b 1)

echo %DATA% %NN% %GODZ%>>wyslane.txt
echo.
echo Gotowe: %DZIEN% %GODZ% - Build testowy #%NN%
pause