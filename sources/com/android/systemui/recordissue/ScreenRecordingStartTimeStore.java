package com.android.systemui.recordissue;

import android.util.SparseArray;
import com.android.systemui.settings.UserTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingStartTimeStore {
    public final SparseArray userIdToScreenRecordingStartTime = new SparseArray();
    public final UserTracker userTracker;

    public ScreenRecordingStartTimeStore(UserTracker userTracker) {
        this.userTracker = userTracker;
    }

    public static /* synthetic */ void getUserIdToScreenRecordingStartTime$annotations() {
    }
}
