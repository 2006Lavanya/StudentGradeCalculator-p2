#!/usr/bin/env bash
# Compile and run the Student Grade Calculator
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/StudentGradeCalculator.java
java -cp out StudentGradeCalculator
