package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.content.Context;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractorImpl;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import com.android.systemui.volume.panel.shared.model.ResultKt$filterData$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputComponentInteractor {
    public final Context context;
    public final MediaOutputComponentInteractor$special$$inlined$filter$1 currentAudioDevice;
    public final MediaDeviceSessionInteractor mediaDeviceSessionInteractor;
    public final ReadonlyStateFlow mediaOutputModel;
    public final ReadonlyStateFlow sessionWithPlaybackState;

    public MediaOutputComponentInteractor(Context context, CoroutineScope coroutineScope, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, AudioOutputInteractor audioOutputInteractor, AudioModeInteractor audioModeInteractor, MediaOutputInteractor mediaOutputInteractor, AudioSharingInteractorImpl audioSharingInteractorImpl) {
        this.context = context;
        this.mediaDeviceSessionInteractor = mediaDeviceSessionInteractor;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(ResultKt.filterData(mediaOutputInteractor.defaultActiveMediaSession), new MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1(this, null));
        int i = 2;
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = new ResultKt$filterData$$inlined$map$1(i);
        resultKt$filterData$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        Result.Loading loading = new Result.Loading();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.sessionWithPlaybackState = FlowKt.stateIn(resultKt$filterData$$inlined$map$1, coroutineScope, startedEagerly, loading);
        ReadonlyStateFlow readonlyStateFlow = audioOutputInteractor.currentAudioDevice;
        MediaOutputComponentInteractor$special$$inlined$filter$1 mediaOutputComponentInteractor$special$$inlined$filter$1 = new MediaOutputComponentInteractor$special$$inlined$filter$1();
        mediaOutputComponentInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.currentAudioDevice = mediaOutputComponentInteractor$special$$inlined$filter$1;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(FlowKt.combine(audioSharingInteractorImpl.isInAudioSharing, audioModeInteractor.isOngoingCall, mediaOutputComponentInteractor$special$$inlined$filter$1, new MediaOutputComponentInteractor$mediaOutputModel$1(this, null)), new MediaOutputComponentInteractor$special$$inlined$flatMapLatest$2(3, null));
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$12 = new ResultKt$filterData$$inlined$map$1(i);
        resultKt$filterData$$inlined$map$12.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest2;
        VarHandle.storeStoreFence();
        this.mediaOutputModel = FlowKt.stateIn(resultKt$filterData$$inlined$map$12, coroutineScope, startedEagerly, new Result.Loading());
    }
}
