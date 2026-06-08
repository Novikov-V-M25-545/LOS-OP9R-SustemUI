package com.android.systemui.volume.panel.component.volume.domain.interactor;

import android.media.AudioSystem;
import com.android.settingslib.volume.data.repository.AudioSystemRepositoryImpl;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import com.android.systemui.volume.panel.component.volume.domain.model.SliderType;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioSlidersInteractor {
    public final AudioSystemRepositoryImpl audioSystemRepository;
    public final ReadonlyStateFlow volumePanelSliders;

    public AudioSlidersInteractor(CoroutineScope coroutineScope, MediaOutputInteractor mediaOutputInteractor, AudioModeInteractor audioModeInteractor, AudioSystemRepositoryImpl audioSystemRepositoryImpl, AudioSharingInteractorImpl audioSharingInteractorImpl) {
        this.audioSystemRepository = audioSystemRepositoryImpl;
        this.volumePanelSliders = FlowKt.stateIn(FlowKt.combineTransform(mediaOutputInteractor.activeMediaDeviceSessions, ResultKt.filterData(mediaOutputInteractor.defaultActiveMediaSession), audioModeInteractor.isOngoingCall, audioSharingInteractorImpl.volume, new AudioSlidersInteractor$volumePanelSliders$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, EmptyList.INSTANCE);
    }

    public static final void access$addStream(AudioSlidersInteractor audioSlidersInteractor, ListBuilder listBuilder, int i) {
        if (!AudioSystem.isSingleVolume(audioSlidersInteractor.audioSystemRepository.context) || i == 3) {
            AudioStream.m920constructorimpl(i);
            SliderType.Stream stream = new SliderType.Stream();
            stream.stream = i;
            VarHandle.storeStoreFence();
            listBuilder.add(stream);
        }
    }
}
