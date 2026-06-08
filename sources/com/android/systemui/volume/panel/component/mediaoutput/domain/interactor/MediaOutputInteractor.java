package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.content.pm.PackageManager;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.util.Log;
import com.android.settingslib.volume.data.repository.MediaControllerRepositoryImpl;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.volume.panel.component.mediaoutput.data.repository.LocalMediaRepositoryFactoryImpl;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import com.android.systemui.volume.panel.shared.model.ResultKt$filterData$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputInteractor {
    public final ReadonlyStateFlow activeMediaControllers;
    public final ReadonlyStateFlow activeMediaDeviceSessions;
    public final CoroutineContext backgroundCoroutineContext;
    public final Flow currentConnectedDevice;
    public final ReadonlyStateFlow defaultActiveMediaSession;
    public final ExecutionImpl execution;
    public final ChannelFlowTransformLatest localMediaRepository;
    public final LocalMediaRepositoryFactoryImpl localMediaRepositoryFactory;
    public final MediaControllerInteractorImpl mediaControllerInteractor;
    public final PackageManager packageManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaControllers {
        public final MediaController local;
        public final MediaController remote;

        public MediaControllers(MediaController mediaController, MediaController mediaController2) {
            this.local = mediaController;
            this.remote = mediaController2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaControllers)) {
                return false;
            }
            MediaControllers mediaControllers = (MediaControllers) obj;
            return Intrinsics.areEqual(this.local, mediaControllers.local) && Intrinsics.areEqual(this.remote, mediaControllers.remote);
        }

        public final int hashCode() {
            MediaController mediaController = this.local;
            int iHashCode = (mediaController == null ? 0 : mediaController.hashCode()) * 31;
            MediaController mediaController2 = this.remote;
            return iHashCode + (mediaController2 != null ? mediaController2.hashCode() : 0);
        }

        public final String toString() {
            return "MediaControllers(local=" + this.local + ", remote=" + this.remote + ")";
        }
    }

    public MediaOutputInteractor(LocalMediaRepositoryFactoryImpl localMediaRepositoryFactoryImpl, PackageManager packageManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext, MediaControllerRepositoryImpl mediaControllerRepositoryImpl, MediaControllerInteractorImpl mediaControllerInteractorImpl, ExecutionImpl executionImpl) {
        this.localMediaRepositoryFactory = localMediaRepositoryFactoryImpl;
        this.packageManager = packageManager;
        this.backgroundCoroutineContext = coroutineContext;
        this.mediaControllerInteractor = mediaControllerInteractorImpl;
        this.execution = executionImpl;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(mediaControllerRepositoryImpl.activeSessions, new MediaOutputInteractor$special$$inlined$flatMapLatest$1(this, null));
        int i = 0;
        MediaOutputInteractor$special$$inlined$map$1 mediaOutputInteractor$special$$inlined$map$1 = new MediaOutputInteractor$special$$inlined$map$1(i);
        mediaOutputInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        mediaOutputInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(mediaOutputInteractor$special$$inlined$map$1, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new MediaControllers(null, null));
        this.activeMediaControllers = readonlyStateFlowStateIn;
        MediaOutputInteractor$special$$inlined$map$2 mediaOutputInteractor$special$$inlined$map$2 = new MediaOutputInteractor$special$$inlined$map$2(i);
        mediaOutputInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        mediaOutputInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMediaDeviceSessions = FlowKt.stateIn(FlowKt.flowOn(mediaOutputInteractor$special$$inlined$map$2, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new MediaDeviceSessions(null, null));
        MediaOutputInteractor$special$$inlined$map$2 mediaOutputInteractor$special$$inlined$map$22 = new MediaOutputInteractor$special$$inlined$map$2(1);
        mediaOutputInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        mediaOutputInteractor$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1 = new ResultKt$filterData$$inlined$map$1(2);
        resultKt$filterData$$inlined$map$1.$this_unsafeTransform$inlined = mediaOutputInteractor$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.flowOn(resultKt$filterData$$inlined$map$1, coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new Result.Loading());
        this.defaultActiveMediaSession = readonlyStateFlowStateIn2;
        ResultKt$filterData$$inlined$map$1 resultKt$filterData$$inlined$map$1FilterData = ResultKt.filterData(readonlyStateFlowStateIn2);
        MediaOutputInteractor$special$$inlined$map$4 mediaOutputInteractor$special$$inlined$map$4 = new MediaOutputInteractor$special$$inlined$map$4();
        mediaOutputInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = resultKt$filterData$$inlined$map$1FilterData;
        VarHandle.storeStoreFence();
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(FlowKt.distinctUntilChanged(mediaOutputInteractor$special$$inlined$map$4), new MediaOutputInteractor$localMediaRepository$2(this, null));
        this.localMediaRepository = channelFlowTransformLatestTransformLatest2;
        this.currentConnectedDevice = FlowKt.distinctUntilChanged(FlowKt.transformLatest(channelFlowTransformLatestTransformLatest2, new MediaOutputInteractor$special$$inlined$flatMapLatest$2(3, null)));
    }

    public static final MediaController access$chooseController(MediaOutputInteractor mediaOutputInteractor, MediaController mediaController, MediaController mediaController2) {
        if (mediaOutputInteractor.execution.mainLooper.isCurrentThread()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (mediaController != null) {
            PlaybackState playbackState = mediaController2.getPlaybackState();
            boolean z = false;
            boolean z2 = playbackState != null && playbackState.isActive();
            PlaybackState playbackState2 = mediaController.getPlaybackState();
            if (playbackState2 != null && playbackState2.isActive()) {
                z = true;
            }
            if (!z2 || z) {
                return mediaController;
            }
        }
        return mediaController2;
    }

    public static final MediaDeviceSession access$mediaDeviceSession(MediaOutputInteractor mediaOutputInteractor, MediaController mediaController) {
        CharSequence charSequenceLoadLabel;
        if (mediaOutputInteractor.execution.mainLooper.isCurrentThread()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        try {
            charSequenceLoadLabel = mediaOutputInteractor.packageManager.getApplicationInfo(mediaController.getPackageName(), 4194816).loadLabel(mediaOutputInteractor.packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("MediaOutputInteractor", "Unable to find info for package: " + mediaController.getPackageName());
            charSequenceLoadLabel = null;
        }
        if (charSequenceLoadLabel == null) {
            return null;
        }
        String packageName = mediaController.getPackageName();
        MediaSession.Token sessionToken = mediaController.getSessionToken();
        boolean z = mediaController.getPlaybackInfo().getVolumeControl() != 0;
        MediaDeviceSession mediaDeviceSession = new MediaDeviceSession();
        mediaDeviceSession.appLabel = charSequenceLoadLabel;
        mediaDeviceSession.packageName = packageName;
        mediaDeviceSession.sessionToken = sessionToken;
        mediaDeviceSession.canAdjustVolume = z;
        VarHandle.storeStoreFence();
        return mediaDeviceSession;
    }
}
