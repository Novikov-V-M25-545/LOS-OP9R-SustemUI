package com.android.systemui.media.controls.domain.pipeline;

import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyMediaDataFilterImpl implements MediaDataManager.Listener {
    public Set _listeners;
    public LinkedHashMap allEntries;
    public NotificationLockscreenUserManager lockscreenUserManager;
    public LegacyMediaDataManagerImpl mediaDataManager;
    public LinkedHashMap userEntries;
    public LegacyMediaDataFilterImpl$userTrackerCallback$1 userTrackerCallback;

    public final void handleProfileChanged$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        for (Map.Entry entry : this.allEntries.entrySet()) {
            String str = (String) entry.getKey();
            MediaData mediaData = (MediaData) entry.getValue();
            if (!((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isProfileAvailable(mediaData.userId)) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Removing ", str, " after profile change", "MediaDataFilter");
                this.userEntries.remove(str, mediaData);
                Iterator it = CollectionsKt.toSet(this._listeners).iterator();
                while (it.hasNext()) {
                    ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, false);
                }
            }
        }
    }

    public final void handleUserSwitched$frameworks__base__packages__SystemUI__android_common__SystemUI_core() {
        Set<MediaDataManager.Listener> set = CollectionsKt.toSet(this._listeners);
        ArrayList arrayList = new ArrayList(this.userEntries.keySet());
        this.userEntries.clear();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            BluetoothUtils$$ExternalSyntheticOutline0.m("Removing ", str, " after user change", "MediaDataFilter");
            for (MediaDataManager.Listener listener : set) {
                str.getClass();
                listener.onMediaDataRemoved(str, false);
            }
        }
        for (Map.Entry entry : this.allEntries.entrySet()) {
            String str2 = (String) entry.getKey();
            MediaData mediaData = (MediaData) entry.getValue();
            if (((NotificationLockscreenUserManagerImpl) this.lockscreenUserManager).isCurrentProfile(mediaData.userId)) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("Re-adding ", str2, " after user change", "MediaDataFilter");
                this.userEntries.put(str2, mediaData);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str2, null, mediaData);
                }
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.lockscreenUserManager;
        if (str2 != null && !str2.equals(str)) {
            this.allEntries.remove(str2);
        }
        this.allEntries.put(str, mediaData);
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = (NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager;
        if (notificationLockscreenUserManagerImpl.isCurrentProfile(mediaData.userId) && notificationLockscreenUserManagerImpl.isProfileAvailable(mediaData.userId)) {
            if (str2 != null && !str2.equals(str)) {
                this.userEntries.remove(str2);
            }
            this.userEntries.put(str, mediaData);
            Iterator it = CollectionsKt.toSet(this._listeners).iterator();
            while (it.hasNext()) {
                ((MediaDataManager.Listener) it.next()).onMediaDataLoaded(str, str2, mediaData);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        this.allEntries.remove(str);
        if (((MediaData) this.userEntries.remove(str)) != null) {
            Iterator it = CollectionsKt.toSet(this._listeners).iterator();
            while (it.hasNext()) {
                ((MediaDataManager.Listener) it.next()).onMediaDataRemoved(str, z);
            }
        }
    }
}
