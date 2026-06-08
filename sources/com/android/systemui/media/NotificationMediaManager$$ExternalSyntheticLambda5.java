package com.android.systemui.media;

import android.media.session.MediaController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ NotificationMediaManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationMediaManager notificationMediaManager = this.f$0;
        notificationMediaManager.mMediaNotificationKey = null;
        notificationMediaManager.mMediaMetadata = null;
        MediaController mediaController = notificationMediaManager.mMediaController;
        if (mediaController != null) {
            mediaController.unregisterCallback(notificationMediaManager.mMediaListener);
        }
        notificationMediaManager.mMediaController = null;
    }
}
