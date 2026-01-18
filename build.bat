@echo off
REM Android Word Notebook 编译脚本 (Windows)
REM 使用方法: build.bat [clean] [assembleDebug|assembleRelease]

setlocal

REM 设置编码为UTF-8
chcp 65001 >nul

echo ========================================
echo Android 单词笔记本 - 编译脚本
echo ========================================
echo.

REM 检查是否安装了Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未检测到Java环境，请先安装JDK 8或更高版本
    echo 下载地址: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

REM 检查是否存在gradlew.bat
if not exist "gradlew.bat" (
    echo [错误] 未找到gradlew.bat文件
    echo 请确保在项目根目录运行此脚本
    pause
    exit /b 1
)

REM 获取第一个参数作为构建任务
set BUILD_TASK=assembleDebug
if not "%1"=="" set BUILD_TASK=%1

REM 如果有clean参数，先清理
if "%1"=="clean" (
    echo [1/3] 清理之前的构建文件...
    call gradlew.bat clean
    if %errorlevel% neq 0 (
        echo [错误] 清理失败
        pause
        exit /b 1
    )
    echo [完成] 清理完成
    echo.
    shift
    if not "%1"=="" set BUILD_TASK=%1
)

REM 显示构建任务
echo [2/3] 开始构建...
echo 构建任务: %BUILD_TASK%
echo.

REM 执行构建
call gradlew.bat %BUILD_TASK%

if %errorlevel% neq 0 (
    echo.
    echo [错误] 构建失败，请检查错误信息
    pause
    exit /b 1
)

echo.
echo ========================================
echo [完成] 构建成功！
echo ========================================
echo.

REM 显示APK输出位置
if "%BUILD_TASK%"=="assembleDebug" (
    echo Debug APK位置: app\build\outputs\apk\debug\app-debug.apk
) else if "%BUILD_TASK%"=="assembleRelease" (
    echo Release APK位置: app\build\outputs\apk\release\app-release.apk
    echo 注意: Release版本需要签名配置
)

echo.
echo 构建时间: %date% %time%
echo.

pause
