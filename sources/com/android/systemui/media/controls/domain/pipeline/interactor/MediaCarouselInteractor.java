package com.android.systemui.media.controls.domain.pipeline.interactor;

import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.media.controls.domain.pipeline.MediaDataCombineLatest;
import com.android.systemui.media.controls.domain.pipeline.MediaDataFilterImpl;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.domain.pipeline.MediaSessionBasedFilter;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
import com.android.systemui.scene.shared.model.Scenes;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselInteractor implements MediaDataManager, CoreStartable {
    public final ReadonlyStateFlow allowMediaOnLockscreen;
    public final ReadonlyStateFlow hasActiveMedia;
    public final ReadonlyStateFlow hasAnyMedia;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isLockedAndHidden;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isOnLockscreen;
    public final MediaDataFilterImpl mediaDataFilter;
    public final MediaDataProcessor mediaDataProcessor;
    public final MediaDeviceManager mediaDeviceManager;
    public final MediaPipelineRepository mediaPipelineRepository;

    public MediaCarouselInteractor(CoroutineScope coroutineScope, MediaDataProcessor mediaDataProcessor, MediaTimeoutListener mediaTimeoutListener, MediaResumeListener mediaResumeListener, MediaSessionBasedFilter mediaSessionBasedFilter, MediaDeviceManager mediaDeviceManager, MediaDataCombineLatest mediaDataCombineLatest, MediaDataFilterImpl mediaDataFilterImpl, MediaPipelineRepository mediaPipelineRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        this.mediaDataProcessor = mediaDataProcessor;
        this.mediaDeviceManager = mediaDeviceManager;
        this.mediaDataFilter = mediaDataFilterImpl;
        this.mediaPipelineRepository = mediaPipelineRepository;
        ReadonlyStateFlow readonlyStateFlow = mediaPipelineRepository.currentUserEntries;
        MediaCarouselInteractor$special$$inlined$map$1 mediaCarouselInteractor$special$$inlined$map$1 = new MediaCarouselInteractor$special$$inlined$map$1(0);
        mediaCarouselInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.hasActiveMedia = FlowKt.stateIn(mediaCarouselInteractor$special$$inlined$map$1, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        ReadonlyStateFlow readonlyStateFlow2 = mediaPipelineRepository.currentUserEntries;
        MediaCarouselInteractor$special$$inlined$map$1 mediaCarouselInteractor$special$$inlined$map$12 = new MediaCarouselInteractor$special$$inlined$map$1(1);
        mediaCarouselInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.hasAnyMedia = FlowKt.stateIn(mediaCarouselInteractor$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        ReadonlyStateFlow readonlyStateFlow3 = mediaPipelineRepository.allowMediaPlayerOnLockscreen;
        this.allowMediaOnLockscreen = readonlyStateFlow3;
        SceneKey sceneKey = Scenes.Communal;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE));
        Edge.Companion companion = Edge.Companion;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(flowDistinctUntilChanged, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(null, KeyguardState.DOZING, 1), null), deviceEntryInteractor.isDeviceEntered(), new MediaCarouselInteractor$isOnLockscreen$1(4, null));
        this.isOnLockscreen = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        this.isLockedAndHidden = FlowKt.flowCombine(readonlyStateFlow3, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new MediaCarouselInteractor$isLockedAndHidden$1(3, null));
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void addListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter._listeners.add(listener);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean dismissMediaData(String str, long j, boolean z) {
        return this.mediaDataProcessor.dismissMediaData(str, j, z);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        this.mediaDeviceManager.dump(printWriter);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasActiveMedia() {
        Map map = (Map) this.mediaPipelineRepository.mutableUserEntries.getValue();
        if (map.isEmpty()) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (((MediaData) ((Map.Entry) it.next()).getValue()).active) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final boolean hasAnyMedia() {
        return !((Map) this.mediaPipelineRepository.mutableUserEntries.getValue()).entrySet().isEmpty();
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onNotificationAdded(StatusBarNotification statusBarNotification, String str) {
        this.mediaDataProcessor.onNotificationAdded(statusBarNotification, str);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onNotificationRemoved(String str) {
        this.mediaDataProcessor.onNotificationRemoved(str);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void onSwipeToDismiss() {
        MediaDataFilterImpl mediaDataFilterImpl = this.mediaDataFilter;
        mediaDataFilterImpl.getClass();
        Log.d("MediaDataFilter", "Media carousel swiped away");
        MediaPipelineRepository mediaPipelineRepository = mediaDataFilterImpl.mediaPipelineRepository;
        for (Map.Entry entry : ((Map) mediaPipelineRepository.allMediaEntries.$$delegate_0.getValue()).entrySet()) {
            if (((Map) mediaPipelineRepository.currentUserEntries.$$delegate_0.getValue()).containsKey(((MediaData) entry.getValue()).instanceId)) {
                throw null;
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager
    public final void removeListener(MediaDataManager.Listener listener) {
        this.mediaDataFilter._listeners.remove(listener);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
