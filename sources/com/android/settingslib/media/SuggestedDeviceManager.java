package com.android.settingslib.media;

import android.media.MediaRoute2Info;
import android.media.RoutingChangeInfo;
import android.media.SuggestedDeviceInfo;
import android.os.Handler;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$Entry$stop$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuggestedDeviceManager {
    public Handler handler;
    public boolean hideSuggestedDeviceState;
    public CopyOnWriteArraySet listeners;
    public LocalMediaManager localMediaManager;
    public SuggestedDeviceManager$localMediaManagerDeviceCallback$1 localMediaManagerDeviceCallback;
    public Object lock;
    public List mediaDevices;
    public SuggestedDeviceManager$onSuggestedStateOverrideExpiredRunnable$1 onSuggestedStateOverrideExpiredRunnable;
    public SuggestedDeviceConnectionManager suggestedDeviceConnectionManager;
    public SuggestedDeviceState suggestedDeviceState;
    public SuggestedDeviceState suggestedStateOverride;
    public SuggestedDeviceInfo topSuggestion;

    public static int getConnectionStateFromMatchedDeviceLocked(SuggestedDeviceInfo suggestedDeviceInfo, List list) {
        Object obj;
        String routeId = suggestedDeviceInfo.getRouteId();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MediaRoute2Info mediaRoute2Info = ((MediaDevice) next).mRouteInfo;
            if (Intrinsics.areEqual(mediaRoute2Info != null ? mediaRoute2Info.getId() : null, routeId)) {
                obj = next;
                break;
            }
        }
        MediaDevice mediaDevice = (MediaDevice) obj;
        if (mediaDevice != null && mediaDevice.isSelected()) {
            return 4;
        }
        if (mediaDevice != null) {
            return mediaDevice.mState;
        }
        return 2;
    }

    public final void connectSuggestedDevice(SuggestedDeviceState suggestedDeviceState, RoutingChangeInfo routingChangeInfo) {
        if (!isCurrentSuggestion(suggestedDeviceState.suggestedDeviceInfo)) {
            Log.w("SuggestedDeviceManager", "Suggestion got changed, aborting connection.");
            return;
        }
        try {
            SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.suggestedDeviceConnectionManager;
            SuggestedDeviceManager$$ExternalSyntheticLambda0 suggestedDeviceManager$$ExternalSyntheticLambda0 = new SuggestedDeviceManager$$ExternalSyntheticLambda0();
            suggestedDeviceManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            if (!suggestedDeviceConnectionManager.isConnectInProgress.compareAndSet(false, true)) {
                throw new IllegalStateException("Connection already in progress");
            }
            suggestedDeviceConnectionManager.activeJob = BuildersKt.launch$default(suggestedDeviceConnectionManager.coroutineScope, null, null, new SuggestedDeviceConnectionManager$connect$1(suggestedDeviceConnectionManager, suggestedDeviceState, routingChangeInfo, suggestedDeviceManager$$ExternalSyntheticLambda0, null), 3);
            overrideSuggestedStateWithExpiration(1, 30000L);
        } catch (IllegalStateException e) {
            Log.e("SuggestedDeviceManager", "Connection already in progress", e);
        }
    }

    public final void dispatchOnSuggestedDeviceUpdated() {
        SuggestedDeviceState suggestedDeviceState;
        synchronized (this.lock) {
            suggestedDeviceState = this.suggestedDeviceState;
        }
        Log.i("SuggestedDeviceManager", "dispatchOnSuggestedDeviceUpdated(), state: " + suggestedDeviceState);
        for (MediaDeviceManager.Entry entry : this.listeners) {
            if (!entry.isResumption) {
                Executor executor = MediaDeviceManager.this.bgExecutor;
                MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1 = new MediaDeviceManager$Entry$stop$1(4);
                mediaDeviceManager$Entry$stop$1.this$0 = entry;
                mediaDeviceManager$Entry$stop$1.this$1 = suggestedDeviceState;
                VarHandle.storeStoreFence();
                executor.execute(mediaDeviceManager$Entry$stop$1);
            }
        }
    }

    public final void eagerlyUpdateState() {
        ArrayList arrayList;
        synchronized (this.lock) {
            LocalMediaManager localMediaManager = this.localMediaManager;
            synchronized (localMediaManager.mMediaDevicesLock) {
                arrayList = new ArrayList(localMediaManager.mMediaDevices);
            }
            this.mediaDevices = arrayList;
            SuggestedDeviceInfo suggestedDeviceInfo = (SuggestedDeviceInfo) CollectionsKt.firstOrNull((List) this.localMediaManager.mInfoMediaManager.getSuggestionsWithPackage().getValue());
            this.topSuggestion = suggestedDeviceInfo;
            updateSuggestedDeviceStateLocked(suggestedDeviceInfo, this.mediaDevices);
        }
    }

    public final boolean isCurrentSuggestion(SuggestedDeviceInfo suggestedDeviceInfo) {
        boolean zAreEqual;
        SuggestedDeviceInfo suggestedDeviceInfo2;
        synchronized (this.lock) {
            try {
                SuggestedDeviceState suggestedDeviceState = this.suggestedDeviceState;
                zAreEqual = Intrinsics.areEqual((suggestedDeviceState == null || (suggestedDeviceInfo2 = suggestedDeviceState.suggestedDeviceInfo) == null) ? null : suggestedDeviceInfo2.getRouteId(), suggestedDeviceInfo.getRouteId());
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAreEqual;
    }

    public final void overrideSuggestedStateWithExpiration(int i, long j) {
        synchronized (this.lock) {
            SuggestedDeviceState suggestedDeviceState = this.suggestedDeviceState;
            SuggestedDeviceState suggestedDeviceState2 = suggestedDeviceState != null ? new SuggestedDeviceState(suggestedDeviceState.suggestedDeviceInfo, i) : null;
            this.suggestedStateOverride = suggestedDeviceState2;
            this.suggestedDeviceState = suggestedDeviceState2;
            this.handler.removeCallbacks(this.onSuggestedStateOverrideExpiredRunnable);
            this.handler.postDelayed(this.onSuggestedStateOverrideExpiredRunnable, j);
        }
        dispatchOnSuggestedDeviceUpdated();
    }

    public final boolean updateSuggestedDeviceStateLocked(SuggestedDeviceInfo suggestedDeviceInfo, List list) {
        int connectionStateFromMatchedDeviceLocked;
        SuggestedDeviceState suggestedDeviceState = this.suggestedStateOverride;
        SuggestedDeviceState suggestedDeviceState2 = null;
        if (suggestedDeviceState != null) {
            if (!ArraysKt.toSet(new Integer[]{2, Integer.valueOf(suggestedDeviceState.connectionState)}).contains(Integer.valueOf(getConnectionStateFromMatchedDeviceLocked(suggestedDeviceState.suggestedDeviceInfo, list)))) {
                this.suggestedStateOverride = null;
                this.handler.removeCallbacks(this.onSuggestedStateOverrideExpiredRunnable);
            }
        }
        SuggestedDeviceState suggestedDeviceState3 = this.suggestedStateOverride;
        if (suggestedDeviceState3 == null) {
            if (!this.hideSuggestedDeviceState && suggestedDeviceInfo != null && (connectionStateFromMatchedDeviceLocked = getConnectionStateFromMatchedDeviceLocked(suggestedDeviceInfo, list)) != 0 && connectionStateFromMatchedDeviceLocked != 4) {
                suggestedDeviceState2 = new SuggestedDeviceState(suggestedDeviceInfo, connectionStateFromMatchedDeviceLocked);
            }
            suggestedDeviceState3 = suggestedDeviceState2;
        }
        if (Intrinsics.areEqual(suggestedDeviceState3, this.suggestedDeviceState)) {
            return false;
        }
        this.suggestedDeviceState = suggestedDeviceState3;
        return true;
    }
}
