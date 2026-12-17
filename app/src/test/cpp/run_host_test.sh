#!/usr/bin/env sh
# Compila e roda o teste de host da proteção nativa (não substitui teste em aparelho Android).
set -e
cd "$(dirname "$0")"
g++ -std=c++17 -O1 -Wall -Wextra -I. -o /tmp/ig_host_test integrity_guard_host_test.cpp -lpthread -ldl
/tmp/ig_host_test
