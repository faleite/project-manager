#!/usr/bin/env bash

set -e # Interrompe o script se algum comando falhar

echo "Compiling project..."
mkdir -p bin/
find src/ -name "*.java" > bin/sources.txt
javac -d bin/ -cp "libs/*" @bin/sources.txt
echo "Compilation successful!"

echo "Starting application..."
java -cp "bin/:libs/*" xyz.faleite.projectmanager.Main

#find tests -name "*.java" > test-bin/test-sources.txt
#javac -d test-bin/ -cp "bin:libs/*" @test-bin/test-sources.txt

#java -cp "bin:test-bin:libs/*" \
#    org.junit.platform.console.ConsoleLauncher \
#    execute --scan-class-path