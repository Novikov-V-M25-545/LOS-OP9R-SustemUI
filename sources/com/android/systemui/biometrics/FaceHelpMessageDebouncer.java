package com.android.systemui.biometrics;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDebouncer {
    public final List helpFaceAuthStatuses = new ArrayList();
    public Integer lastMessageIdShown;
    public final int shownFaceMessageFrequencyBoost;
    public long startTime;
    public final long startWindow;
    public final float threshold;
    public final long window;

    public FaceHelpMessageDebouncer(float f, int i, long j, long j2) {
        this.window = j;
        this.startWindow = j2;
        this.shownFaceMessageFrequencyBoost = i;
        this.threshold = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus getMessageToShow(long r10) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.FaceHelpMessageDebouncer.getMessageToShow(long):com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus");
    }

    public final void startNewFaceAuthSession(long j) {
        Log.d("FaceHelpMessageDebouncer", "startNewFaceAuthSession at startTime=" + this.startTime);
        this.startTime = j;
        this.helpFaceAuthStatuses.clear();
        this.lastMessageIdShown = null;
    }
}
