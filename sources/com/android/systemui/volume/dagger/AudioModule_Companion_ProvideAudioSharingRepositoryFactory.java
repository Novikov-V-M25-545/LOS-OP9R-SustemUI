package com.android.systemui.volume.dagger;

import android.content.ContentResolver;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.volume.data.repository.AudioSharingRepository;
import com.android.settingslib.volume.data.repository.AudioSharingRepositoryEmptyImpl;
import com.android.settingslib.volume.data.repository.AudioSharingRepositoryImpl;
import com.android.systemui.volume.shared.VolumeLogger;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AudioModule_Companion_ProvideAudioSharingRepositoryFactory implements Provider {
    public static AudioSharingRepository provideAudioSharingRepository(ContentResolver contentResolver, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, VolumeLogger volumeLogger) {
        if (localBluetoothManager != null) {
            return new AudioSharingRepositoryImpl(contentResolver, localBluetoothManager, coroutineScope, coroutineContext, volumeLogger);
        }
        AudioSharingRepositoryEmptyImpl audioSharingRepositoryEmptyImpl = new AudioSharingRepositoryEmptyImpl();
        audioSharingRepositoryEmptyImpl.inAudioSharing = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        audioSharingRepositoryEmptyImpl.primaryGroupId = StateFlowKt.MutableStateFlow(-1);
        audioSharingRepositoryEmptyImpl.secondaryGroupId = StateFlowKt.MutableStateFlow(-1);
        audioSharingRepositoryEmptyImpl.volumeMap = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        VarHandle.storeStoreFence();
        return audioSharingRepositoryEmptyImpl;
    }
}
