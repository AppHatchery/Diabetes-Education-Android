# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# ----- Crashlytics: keep file + line numbers so stack traces are readable -----
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# ----- Pendo (uses reflection internally; from Pendo's official ProGuard guide) -----
-keep class sdk.pendo.io.** { *; }
-keep class external.sdk.pendo.io.** { *; }
-dontwarn sdk.pendo.io.**
-dontwarn external.sdk.pendo.io.**
