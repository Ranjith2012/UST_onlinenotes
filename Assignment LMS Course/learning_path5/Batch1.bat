set PROJECT_DIR=C:\Users\new\eclipse-workspace\Batchproject
cd %PROJECT_DIR%
set classpath=%PROJECT_DIR%\bin;C:/Users/new/.p2/pool/plugins/*
java org.testng.TestNG testng1.xml
pause
