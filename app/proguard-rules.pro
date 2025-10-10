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

# 1. Preserve BuildConfig to keep TMDB_API_KEY accessible
-keep class com.rakib.mda.BuildConfig { *; }

# 2. Prevent inlining of static final String fields
# This protects TMDB_API_KEY from being embedded in bytecode
-keepclassmembers class com.rakib.mda.** {
    public static final java.lang.String *;
}

# 3. Disable optimizations to prevent inlining of sensitive values
-dontoptimize

# 4. Keep essential attributes for Android/Kotlin
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod,RuntimeVisibleAnnotations,RuntimeVisibleParameterAnnotations,RuntimeVisibleTypeAnnotations,AnnotationDefault

# 5. Android framework classes
-keep class android.** { *; }
-keep class androidx.** { *; }
-dontwarn android.**
-dontwarn androidx.**

# 6. Retrofit
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn retrofit2.**
-dontwarn retrofit2.platform.**

# 7. OkHttp
-keep class okhttp3.** { *; }
-keep class okio.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**

# Keep Moshi core classes
-keep class com.squareup.moshi.** { *; }
# Keep classes annotated with @JsonClass
-keep class * {
    @com.squareup.moshi.JsonClass *;
}
# Keep generated JsonAdapters (for moshi-codegen with KSP)
-keep class *JsonAdapter { *; }
# Suppress warnings for Moshi
-dontwarn com.squareup.moshi.**

# 9. Hilt (dependency injection)
-keep class dagger.** { *; }
-keep class androidx.hilt.** { *; }
-keep class com.google.dagger.** { *; }
-dontwarn dagger.**
-dontwarn androidx.hilt.**
-dontwarn com.google.dagger.**
-keep class **$$Module { *; } # For Hilt modules
-keep class **_HiltComponents* { *; }
-keep class **_HiltModules* { *; }
-keep class * {
    @dagger.hilt.** *;
}

# 10. Kotlin and Coroutines
-keep class kotlin.** { *; }
-keep class kotlinx.** { *; }
-dontwarn kotlin.**
-dontwarn kotlinx.**
# Prevent issues with Kotlin reflection
-keep class kotlin.reflect.** { *; }
-dontwarn kotlin.reflect.**
# Prevent issues with coroutines
-keep class kotlinx.coroutines.** { *; }

-dontwarn com.rakib.mda.**

-keep class java.security.** { *; }
-keep class javax.crypto.** { *; }
-keep class androidx.security.crypto.** { *; }
-dontwarn java.security.**
-dontwarn javax.crypto.**
-dontwarn androidx.security.crypto.**
