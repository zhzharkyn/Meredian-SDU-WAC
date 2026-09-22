adb connect 192.168.43.1
call gradlew deploySLoth
adb disconnect
exit /b %errorlevel%