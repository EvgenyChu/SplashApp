// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    val kotlin_version by extra("1.9.10")
    val compose_version by extra("1.5.3")
}

plugins {
    id("com.android.application") version "8.1.2" apply false
    id("org.jetbrains.kotlin.android") version (rootProject.extra.get("kotlin_version") as String) apply false
}