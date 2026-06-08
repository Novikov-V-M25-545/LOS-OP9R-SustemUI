package com.android.systemui.mediaprojection;

import android.media.projection.IMediaProjectionManager;
import android.os.RemoteException;
import android.util.Log;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionMetricsLogger {
    public final IMediaProjectionManager service;

    public MediaProjectionMetricsLogger(IMediaProjectionManager iMediaProjectionManager) {
        this.service = iMediaProjectionManager;
    }

    public final void notifyPermissionRequestDisplayed(int i) {
        try {
            this.service.notifyPermissionRequestDisplayed(i);
        } catch (RemoteException e) {
            Log.e("MediaProjectionMetricsLogger", "Error notifying server of projection displayed", e);
        }
    }

    public final void notifyProjectionInitiated(int i, SessionCreationSource sessionCreationSource) {
        try {
            IMediaProjectionManager iMediaProjectionManager = this.service;
            int iOrdinal = sessionCreationSource.ordinal();
            int i2 = 1;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    i2 = 2;
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i2 = 0;
                    }
                } else {
                    i2 = 3;
                }
            }
            iMediaProjectionManager.notifyPermissionRequestInitiated(i, i2);
        } catch (RemoteException e) {
            Log.e("MediaProjectionMetricsLogger", "Error notifying server of projection initiated", e);
        }
    }
}
