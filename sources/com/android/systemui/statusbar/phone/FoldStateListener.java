package com.android.systemui.statusbar.phone;

import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Trace;
import com.android.systemui.shade.ShadeController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldStateListener implements DeviceStateManager.DeviceStateCallback {
    public CentralSurfacesImpl$$ExternalSyntheticLambda17 listener;
    public Boolean wasFolded;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnFoldStateChangeListener {
    }

    public final void onDeviceStateChanged(DeviceState deviceState) {
        boolean zHasProperty = deviceState.hasProperty(11);
        boolean zHasProperty2 = deviceState.hasProperty(13);
        if (Intrinsics.areEqual(this.wasFolded, Boolean.valueOf(zHasProperty))) {
            return;
        }
        this.wasFolded = Boolean.valueOf(zHasProperty);
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.listener.f$0;
        Trace.beginSection("CentralSurfaces#onFoldedStateChanged");
        ShadeController shadeController = centralSurfacesImpl.mShadeController;
        boolean zIsShadeFullyOpen = shadeController.isShadeFullyOpen();
        boolean zIsExpandingOrCollapsing = shadeController.isExpandingOrCollapsing();
        if (zIsShadeFullyOpen && !zHasProperty2 && centralSurfacesImpl.mState == 0) {
            centralSurfacesImpl.mStatusBarStateController.mLeaveOpenOnKeyguardHide = true;
        }
        if (centralSurfacesImpl.mState != 0 && (zIsShadeFullyOpen || zIsExpandingOrCollapsing)) {
            centralSurfacesImpl.mCloseQsBeforeScreenOff = true;
        }
        Trace.endSection();
    }
}
