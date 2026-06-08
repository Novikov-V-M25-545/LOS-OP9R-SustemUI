package com.android.systemui.volume.dagger;

import android.content.Context;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiverImpl;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AudioModule_Companion_ProvideAudioManagerIntentsReceiverFactory implements Provider {
    public static AudioManagerEventsReceiverImpl provideAudioManagerIntentsReceiver(Context context, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        return new AudioManagerEventsReceiverImpl(context, coroutineScope, coroutineContext);
    }
}
