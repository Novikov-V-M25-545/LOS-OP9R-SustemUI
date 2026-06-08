package com.android.systemui.volume.dagger;

import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AudioSharingModule_Companion_ProvideAudioSharingInteractorFactory implements Provider {
    public static AudioSharingInteractorImpl provideAudioSharingInteractor(Lazy lazy) {
        AudioSharingInteractorImpl audioSharingInteractorImpl = (AudioSharingInteractorImpl) lazy.get();
        audioSharingInteractorImpl.getClass();
        return audioSharingInteractorImpl;
    }
}
