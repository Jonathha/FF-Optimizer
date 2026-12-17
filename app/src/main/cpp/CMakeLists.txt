cmake_minimum_required(VERSION 3.22.1)
project(integrity_guard LANGUAGES CXX)

add_library(integrity_guard SHARED integrity_guard.cpp)

target_compile_features(integrity_guard PRIVATE cxx_std_17)
target_compile_options(integrity_guard PRIVATE
    -fvisibility=hidden
    -ffunction-sections
    -fdata-sections
    -fstack-protector-strong
    -D_FORTIFY_SOURCE=2
)
target_link_options(integrity_guard PRIVATE
    -Wl,--gc-sections
    -Wl,--exclude-libs,ALL
)
