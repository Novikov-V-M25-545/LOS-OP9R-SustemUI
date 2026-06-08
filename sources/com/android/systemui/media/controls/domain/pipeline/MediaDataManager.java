package com.android.systemui.media.controls.domain.pipeline;

import android.service.notification.StatusBarNotification;
import com.android.systemui.media.controls.shared.model.MediaData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaDataManager {
    void addListener(Listener listener);

    boolean dismissMediaData(String str, long j, boolean z);

    boolean hasActiveMedia();

    boolean hasAnyMedia();

    void onNotificationAdded(StatusBarNotification statusBarNotification, String str);

    void onNotificationRemoved(String str);

    void onSwipeToDismiss();

    void removeListener(Listener listener);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
        default void onMediaDataRemoved(String str, boolean z) {
        }

        default void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        }
    }
}
