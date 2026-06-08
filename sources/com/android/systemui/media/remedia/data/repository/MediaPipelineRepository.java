package com.android.systemui.media.remedia.data.repository;

import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.UpdateArtInfoModel;
import com.android.systemui.util.settings.SecureSettings;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaPipelineRepository {
    public ReadonlyStateFlow allMediaEntries;
    public ReadonlyStateFlow allowMediaPlayerOnLockscreen;
    public Context applicationContext;
    public CoroutineDispatcher backgroundDispatcher;
    public MediaPipelineRepository$special$$inlined$thenByDescending$1 comparator;
    public ReadonlyStateFlow currentUserEntries;
    public StateFlowImpl mutableAllEntries;
    public StateFlowImpl mutableAllowMediaPlayerOnLockscreen;
    public StateFlowImpl mutableUserEntries;
    public SecureSettings secureSettings;

    public abstract UpdateArtInfoModel addCurrentUserMediaEntry(MediaData mediaData);

    public abstract void clearCurrentUserMedia();

    public abstract MediaData removeCurrentUserMediaEntry(InstanceId instanceId);

    public abstract boolean removeCurrentUserMediaEntry(InstanceId instanceId, MediaData mediaData);
}
