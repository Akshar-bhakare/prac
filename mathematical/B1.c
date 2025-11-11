#include <jni.h>
#include <stdio.h>
#include "B1.h"

// Implementation of native methods declared in B1.java
JNIEXPORT jint JNICALL Java_B1_add(JNIEnv *env, jobject obj, jint a, jint b) {
    int r = a + b;
    printf("Addition = %d\n", r);
    return r;
}

JNIEXPORT jint JNICALL Java_B1_sub(JNIEnv *env, jobject obj, jint a, jint b) {
    int r = a - b;
    printf("Subtraction = %d\n", r);
    return r;
}

JNIEXPORT jint JNICALL Java_B1_mult(JNIEnv *env, jobject obj, jint a, jint b) {
    int r = a * b;
    printf("Multiplication = %d\n", r);
    return r;
}

JNIEXPORT jint JNICALL Java_B1_div(JNIEnv *env, jobject obj, jint a, jint b) {
    if (b == 0) {
        printf("Division by zero error!\n");
        return 0;
    }
    int r = a / b;
    printf("Division = %d\n", r);
    return r;
}
