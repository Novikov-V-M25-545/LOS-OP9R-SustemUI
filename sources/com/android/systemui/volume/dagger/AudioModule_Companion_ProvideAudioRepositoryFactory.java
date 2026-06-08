package com.android.systemui.volume.dagger;

import android.content.ContentResolver;
import android.media.AudioManager;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import com.android.systemui.volume.shared.VolumeLogger;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AudioModule_Companion_ProvideAudioRepositoryFactory implements Provider {
    public static AudioRepositoryImpl provideAudioRepository(AudioManagerEventsReceiverImpl audioManagerEventsReceiverImpl, AudioManager audioManager, ContentResolver contentResolver, CoroutineContext coroutineContext, CoroutineScope coroutineScope, VolumeLogger volumeLogger) {
        return new AudioRepositoryImpl(audioManagerEventsReceiverImpl, audioManager, contentResolver, coroutineContext, coroutineScope, volumeLogger);
    }
}
