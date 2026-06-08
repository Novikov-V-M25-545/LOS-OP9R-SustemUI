package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.os.Handler;
import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipInteractionHandler {
    public Context mContext;
    public Handler mHandler;
    public InteractionJankMonitor mInteractionJankMonitor;

    public final void begin(SurfaceControl surfaceControl, int i) {
        this.mInteractionJankMonitor.begin(surfaceControl, this.mContext, this.mHandler, 35, i != 0 ? i != 1 ? i != 2 ? "" : "ENTER_PIP" : "EXIT_PIP_TO_SPLIT" : "EXIT_PIP");
    }
}
