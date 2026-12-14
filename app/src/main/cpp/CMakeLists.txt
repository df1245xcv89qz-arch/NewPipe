cmake_minimum_required(VERSION 3.18.1)
project(ciadpi)

add_library(ciadpi SHARED
    main.c
    conev.c
    desync.c
    extend.c
    jni_bridge.c
)

target_link_libraries(ciadpi log)
