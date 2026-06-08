package com.android.wm.shell.appzoomout;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayLayout;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TopLevelZoomOutDisplayAreaOrganizer extends DisplayAreaOrganizer {
    public Context context;
    public float cornerRadius;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isCujOnSuccessPath;
    public Map mDisplayAreaTokenMap;
    public DisplayLayout mDisplayLayout;
    public float mProgress;

    public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("TopLevelZoomDisplayAreaOrganizer.onDisplayAreaAppeared");
        if (displayAreaInfo.displayId == 0) {
            ((ArrayMap) this.mDisplayAreaTokenMap).put(displayAreaInfo.token, surfaceControl);
        }
    }

    public final void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        SurfaceControl surfaceControl = (SurfaceControl) ((ArrayMap) this.mDisplayAreaTokenMap).get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        ((ArrayMap) this.mDisplayAreaTokenMap).remove(displayAreaInfo.token);
    }

    public final void setProgress(float f, long j, Handler handler) {
        SurfaceControl surfaceControl;
        float f2 = this.mProgress;
        if (f2 == f) {
            return;
        }
        if (f == 1.0f) {
            this.isCujOnSuccessPath = true;
        }
        if (f2 == 0.0f && f > 0.0f && (surfaceControl = (SurfaceControl) CollectionsKt.firstOrNull(((ArrayMap) this.mDisplayAreaTokenMap).values())) != null) {
            this.interactionJankMonitor.begin(surfaceControl, this.context, handler, 132);
        }
        if (f2 > 0.0f && f == 0.0f) {
            if (this.isCujOnSuccessPath) {
                this.interactionJankMonitor.end(132);
            } else {
                this.interactionJankMonitor.cancel(132);
            }
            this.isCujOnSuccessPath = false;
        }
        this.mProgress = f;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        for (SurfaceControl surfaceControl2 : ((ArrayMap) this.mDisplayAreaTokenMap).values()) {
            float f3 = this.mProgress;
            if (f3 == 0.0f) {
                transaction.setCrop(surfaceControl2, null).setScale(surfaceControl2, 1.0f, 1.0f).setPosition(surfaceControl2, 0.0f, 0.0f).setCornerRadius(surfaceControl2, 0.0f);
            } else {
                DisplayLayout displayLayout = this.mDisplayLayout;
                int i = displayLayout.mWidth;
                float f4 = i;
                float f5 = displayLayout.mHeight;
                float fDpToPx = displayLayout.dpToPx(16);
                float fDpToPx2 = 1.0f - ((((fDpToPx - this.mDisplayLayout.dpToPx(4)) * 2.0f) * f3) / Math.max(i, r6));
                float f6 = fDpToPx * f3;
                float f7 = 1.0f - fDpToPx2;
                float f8 = f7 * f4 * 0.5f;
                float f9 = f7 * f5 * 0.5f;
                float f10 = f6 - f8;
                float f11 = f6 - f9;
                transaction.setCrop(surfaceControl2, f10, f11, f4 - f10, f5 - f11).setCornerRadius(surfaceControl2, this.cornerRadius * fDpToPx2).setScale(surfaceControl2, fDpToPx2, fDpToPx2).setPosition(surfaceControl2, f8, f9).setFrameTimelineVsync(j);
            }
        }
        transaction.apply();
    }

    public final void unregisterOrganizer() {
        super.unregisterOrganizer();
        setProgress(0.0f, 0L, null);
    }
}
