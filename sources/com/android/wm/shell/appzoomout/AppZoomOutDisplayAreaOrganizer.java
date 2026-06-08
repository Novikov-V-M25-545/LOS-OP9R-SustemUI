package com.android.wm.shell.appzoomout;

import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppZoomOutDisplayAreaOrganizer extends DisplayAreaOrganizer {
    public float mCornerRadius;
    public Map mDisplayAreaTokenMap;
    public DisplayLayout mDisplayLayout;
    public Boolean mIsHomeTaskFocused;
    public float mProgress;

    public final void apply() {
        if (this.mIsHomeTaskFocused == null || this.mProgress == -1.0f) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        float f = this.mProgress * (this.mIsHomeTaskFocused.booleanValue() ? 0.05f : 0.025f);
        Map map = this.mDisplayAreaTokenMap;
        AppZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0 appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new AppZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = this;
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$1 = transaction;
        appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$2 = f;
        VarHandle.storeStoreFence();
        ((ArrayMap) map).forEach(appZoomOutDisplayAreaOrganizer$$ExternalSyntheticLambda0);
        transaction.apply();
    }

    public final void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("AppZoomOutDisplayAreaOrganizer.onDisplayAreaAppeared");
        ((ArrayMap) this.mDisplayAreaTokenMap).put(displayAreaInfo.token, surfaceControl);
    }

    public final void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        SurfaceControl surfaceControl = (SurfaceControl) ((ArrayMap) this.mDisplayAreaTokenMap).get(displayAreaInfo.token);
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        ((ArrayMap) this.mDisplayAreaTokenMap).remove(displayAreaInfo.token);
    }

    public final void unregisterOrganizer() {
        super.unregisterOrganizer();
        if (this.mProgress != 0.0f) {
            this.mProgress = 0.0f;
            apply();
        }
        this.mProgress = -1.0f;
        this.mIsHomeTaskFocused = null;
    }
}
