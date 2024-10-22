@echo off
echo.
echo [��Ϣ] ���Web���̣�����war/jar���ļ���
echo.

%~d0
cd %~dp0

cd ..
cd ..
call mvn clean package -Dmaven.test.skip=true -P prod -e

pause