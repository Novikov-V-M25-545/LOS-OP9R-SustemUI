package com.android.systemui.volume.dagger;

import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor$special$$inlined$map$1;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AudioModule_Companion_ProvideAudioModeInteractorFactory implements Provider {
    public static AudioModeInteractor provideAudioModeInteractor(AudioRepository audioRepository) {
        AudioModeInteractor audioModeInteractor = new AudioModeInteractor();
        audioModeInteractor.ongoingCallModes = ArraysKt.toSet(new Integer[]{1, 2, 3});
        ReadonlyStateFlow readonlyStateFlow = ((AudioRepositoryImpl) audioRepository).mode;
        AudioModeInteractor$special$$inlined$map$1 audioModeInteractor$special$$inlined$map$1 = new AudioModeInteractor$special$$inlined$map$1();
        audioModeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        audioModeInteractor$special$$inlined$map$1.this$0 = audioModeInteractor;
        VarHandle.storeStoreFence();
        audioModeInteractor.isOngoingCall = audioModeInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        return audioModeInteractor;
    }
}
