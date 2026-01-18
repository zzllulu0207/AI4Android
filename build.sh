#!/bin/bash
# Android Word Notebook 编译脚本 (Linux/Mac)
# 使用方法: ./build.sh [clean] [assembleDebug|assembleRelease]

set -e  # 遇到错误立即退出

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo "========================================"
echo "Android 单词笔记本 - 编译脚本"
echo "========================================"
echo ""

# 检查是否安装了Java
if ! command -v java &> /dev/null; then
    echo -e "${RED}[错误] 未检测到Java环境，请先安装JDK 8或更高版本${NC}"
    echo "Ubuntu/Debian: sudo apt-get install openjdk-11-jdk"
    echo "MacOS: brew install openjdk@11"
    exit 1
fi

# 检查是否存在gradlew
if [ ! -f "gradlew" ]; then
    echo -e "${RED}[错误] 未找到gradlew文件${NC}"
    echo "请确保在项目根目录运行此脚本"
    exit 1
fi

# 给gradlew添加执行权限
chmod +x gradlew

# 获取构建任务
BUILD_TASK="assembleDebug"
if [ -n "$1" ]; then
    if [ "$1" == "clean" ]; then
        echo -e "${YELLOW}[1/3] 清理之前的构建文件...${NC}"
        ./gradlew clean
        if [ $? -ne 0 ]; then
            echo -e "${RED}[错误] 清理失败${NC}"
            exit 1
        fi
        echo -e "${GREEN}[完成] 清理完成${NC}"
        echo ""
        shift
    fi
    
    if [ -n "$1" ]; then
        BUILD_TASK="$1"
    fi
fi

# 显示构建任务
echo -e "${YELLOW}[2/3] 开始构建...${NC}"
echo "构建任务: $BUILD_TASK"
echo ""

# 执行构建
./gradlew $BUILD_TASK

if [ $? -ne 0 ]; then
    echo ""
    echo -e "${RED}[错误] 构建失败，请检查错误信息${NC}"
    exit 1
fi

echo ""
echo "========================================"
echo -e "${GREEN}[完成] 构建成功！${NC}"
echo "========================================"
echo ""

# 显示APK输出位置
if [ "$BUILD_TASK" == "assembleDebug" ]; then
    echo "Debug APK位置: app/build/outputs/apk/debug/app-debug.apk"
elif [ "$BUILD_TASK" == "assembleRelease" ]; then
    echo "Release APK位置: app/build/outputs/apk/release/app-release.apk"
    echo "注意: Release版本需要签名配置"
fi

echo ""
echo "构建时间: $(date)"
echo ""
