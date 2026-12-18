package com.alexmercerind.media_kit;

import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import com.alexmercerind.mediakitandroidhelper.MediaKitAndroidHelper;

public final class MediaKitPlugin implements FlutterPlugin {
    @Override
    public void onAttachedToEngine(@NonNull FlutterPluginBinding binding) {
        try {
            System.loadLibrary("mpv");
        } catch (UnsatisfiedLinkError ignored) {
            // libmpv.so may be downloaded at runtime rather than bundled in the APK.
        }
        try {
            MediaKitAndroidHelper.setApplicationContextJava(binding.getApplicationContext());
        } catch (UnsatisfiedLinkError ignored) {
            // Avoid aborting GeneratedPluginRegistrant if native helper is unavailable.
        }
    }

    @Override
    public void onDetachedFromEngine(@NonNull FlutterPluginBinding binding) {
        // The application context and JVM outlive individual engines.
    }
}
