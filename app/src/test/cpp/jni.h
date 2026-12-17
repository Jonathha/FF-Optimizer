// Stub mínimo do jni.h só para compilar/testar a lógica nativa no host. O build Android usa o jni.h do NDK.
#pragma once
#include <stdint.h>
typedef int32_t jint;
typedef int64_t jlong;
typedef uint8_t jboolean;
typedef void* jobject;
typedef void* jclass;
#define JNI_TRUE 1
#define JNI_FALSE 0
#define JNI_OK 0
#define JNI_ERR (-1)
#define JNI_VERSION_1_6 0x00010006
#define JNIEXPORT __attribute__((visibility("default")))
#define JNICALL
struct JNINativeMethod { char* name; char* signature; void* fnPtr; };
struct _JNIEnv {
    jclass FindClass(const char*) { return nullptr; }
    jint RegisterNatives(jclass, const JNINativeMethod*, jint) { return 0; }
    void DeleteLocalRef(jobject) {}
};
typedef _JNIEnv JNIEnv;
struct _JavaVM { jint GetEnv(void**, jint) { return 0; } };
typedef _JavaVM JavaVM;
