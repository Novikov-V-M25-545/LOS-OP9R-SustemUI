package com.android.systemui.media.controls.domain.pipeline;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.MediaLogger;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDataFilterImpl implements MediaDataManager.Listener {
    public final Set _listeners = new LinkedHashSet();
    public final NotificationLockscreenUserManager lockscreenUserManager;
    public final MediaLogger mediaLogger;
    public final MediaPipelineRepository mediaPipelineRepository;
    public final MediaDataFilterImpl$userTrackerCallback$1 userTrackerCallback;

    public MediaDataFilterImpl(UserTracker userTracker, NotificationLockscreenUserManager notificationLockscreenUserManager, Executor executor, MediaPipelineRepository mediaPipelineRepository, MediaLogger mediaLogger) {
        this.lockscreenUserManager = notificationLockscreenUserManager;
        this.mediaPipelineRepository = mediaPipelineRepository;
        this.mediaLogger = mediaLogger;
        MediaDataFilterImpl$userTrackerCallback$1 mediaDataFilterImpl$userTrackerCallback$1 = new MediaDataFilterImpl$userTrackerCallback$1();
        mediaDataFilterImpl$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = mediaDataFilterImpl$userTrackerCallback$1;
        ((UserTrackerImpl) userTracker).addCallback(mediaDataFilterImpl$userTrackerCallback$1, executor);
    }

    public final void handleProfileChanged$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        MediaPipelineRepository mediaPipelineRepository = this.mediaPipelineRepository;
        for (Map.Entry entry : ((Map) mediaPipelineRepository.allMediaEntries.$$delegate_0.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            MediaData mediaData = (MediaData) entry.getValue();
            if (!((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isProfileAvailable(mediaData.userId)) {
                mediaPipelineRepository.removeCurrentUserMediaEntry(mediaData.instanceId, mediaData);
                this.mediaLogger.logMediaRemoved(mediaData.instanceId, "Removing " + str + " after profile change");
                Iterator it = CollectionsKt.toSet(this._listeners).iterator();
                while (it.hasNext()) {
                    ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, false);
                }
            }
        }
    }

    public final void handleUserSwitched$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        MediaLogger mediaLogger;
        Set set = CollectionsKt.toSet(this._listeners);
        MediaPipelineRepository mediaPipelineRepository = this.mediaPipelineRepository;
        ReadonlyStateFlow readonlyStateFlow = mediaPipelineRepository.currentUserEntries;
        ReadonlyStateFlow readonlyStateFlow2 = mediaPipelineRepository.allMediaEntries;
        ArrayList arrayList = new ArrayList(((Map) readonlyStateFlow.$$delegate_0.getValue()).keySet());
        mediaPipelineRepository.clearCurrentUserMedia();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            mediaLogger = this.mediaLogger;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            InstanceId instanceId = (InstanceId) obj;
            mediaLogger.logMediaRemoved(instanceId, "Removing media after user change");
            Map map = (Map) readonlyStateFlow2.$$delegate_0.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.areEqual(((MediaData) entry.getValue()).instanceId, instanceId)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            String str = linkedHashMap.isEmpty() ? null : (String) CollectionsKt.first(linkedHashMap.keySet());
            if (str != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, false);
                }
            }
        }
        for (Map.Entry entry2 : ((Map) readonlyStateFlow2.$$delegate_0.getValue()).entrySet()) {
            String str2 = (String) entry2.getKey();
            MediaData mediaData = (MediaData) entry2.getValue();
            if (((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(mediaData.userId)) {
                mediaPipelineRepository.addCurrentUserMediaEntry(mediaData);
                mediaLogger.logMediaLoaded(mediaData.instanceId, mediaData.active, ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Re-adding ", str2, " after user change"));
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((MediaDataManager.Listener) it2.next()).onMediaDataLoaded(str2, null, mediaData);
                }
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        MediaPipelineRepository mediaPipelineRepository = this.mediaPipelineRepository;
        if (str2 != null && !str2.equals(str)) {
            mediaPipelineRepository.getClass();
            StateFlowImpl stateFlowImpl = mediaPipelineRepository.mutableAllEntries;
            LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
            stateFlowImpl.updateState(null, linkedHashMap);
        }
        mediaPipelineRepository.getClass();
        StateFlowImpl stateFlowImpl2 = mediaPipelineRepository.mutableAllEntries;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap((Map) stateFlowImpl2.getValue());
        linkedHashMap2.put(str, mediaData);
        stateFlowImpl2.updateState(null, linkedHashMap2);
        int i = mediaData.userId;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) this.lockscreenUserManager;
        if (notificationLockscreenUserManagerImpl.isCurrentProfile(i) && notificationLockscreenUserManagerImpl.isProfileAvailable(mediaData.userId)) {
            mediaPipelineRepository.addCurrentUserMediaEntry(mediaData);
            this.mediaLogger.logMediaLoaded(mediaData.instanceId, mediaData.active, "loading media");
            Iterator it = CollectionsKt.toSet(this._listeners).iterator();
            while (it.hasNext()) {
                ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        MediaPipelineRepository mediaPipelineRepository = this.mediaPipelineRepository;
        mediaPipelineRepository.getClass();
        StateFlowImpl stateFlowImpl = mediaPipelineRepository.mutableAllEntries;
        LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
        MediaData mediaData = (MediaData) linkedHashMap.remove(str);
        stateFlowImpl.updateState(null, linkedHashMap);
        if (mediaData != null) {
            InstanceId instanceId = mediaData.instanceId;
            if (mediaPipelineRepository.removeCurrentUserMediaEntry(instanceId) != null) {
                this.mediaLogger.logMediaRemoved(instanceId, "removing media card");
                Iterator it = CollectionsKt.toSet(this._listeners).iterator();
                while (it.hasNext()) {
                    ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
                }
            }
        }
    }
}
