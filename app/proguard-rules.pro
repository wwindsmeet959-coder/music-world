# Keep kotlinx.serialization serializers
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.ar.music.app.**$$serializer { *; }
-keepclassmembers class com.ar.music.app.** {
    *** Companion;
}
-keepclasseswithmembers class com.ar.music.app.** {
    kotlinx.serialization.KSerializer serializer(...);
}
# Room / Hilt generated code
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
