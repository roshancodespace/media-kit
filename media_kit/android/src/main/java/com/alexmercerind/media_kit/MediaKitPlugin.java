package com.alexmercerind.media_kit;

import android.util.Log;
import androidx.annotation.NonNull;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import com.alexmercerind.mediakitandroidhelper.MediaKitAndroidHelper;

public final class MediaKitPlugin implements FlutterPlugin {
    @Override
    public void onAttachedToEngine(@NonNull FlutterPluginBinding binding) {
        try {
            System.loadLibrary("mpv");
            MediaKitAndroidHelper.setApplicationContextJava(binding.getApplicationContext());
        } catch (LinkageError error) {
            // Let other plugins register. Dart probes the native backend before playback.
            Log.e("MediaKitPlugin", "Could not initialize the Android mpv backend", error);
        }
    }

    @Override
    public void onDetachedFromEngine(@NonNull FlutterPluginBinding binding) {
        // The application context and JVM outlive individual engines.
    }
}
