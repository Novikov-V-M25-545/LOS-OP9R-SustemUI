package com.android.wm.shell.pip2.phone;

import android.graphics.Point;
import android.graphics.Rect;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda3 implements TabletopModeController.OnTabletopModeChangedListener {
    public /* synthetic */ PipController f$0;

    @Override // com.android.wm.shell.common.TabletopModeController.OnTabletopModeChangedListener
    public final void onTabletopModeChanged(boolean z) {
        PipController pipController = this.f$0;
        PipBoundsState pipBoundsState = pipController.mPipBoundsState;
        if (!z) {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(1, null);
            return;
        }
        Rect displayBounds = pipBoundsState.mPipDisplayLayoutState.getDisplayBounds();
        pipController.mTabletopModeController.getClass();
        if (TabletopModeController.PREFER_TOP_HALF_IN_TABLETOP) {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(1, new Rect(displayBounds.left, displayBounds.centerY(), displayBounds.right, displayBounds.bottom));
        } else {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(1, new Rect(displayBounds.left, displayBounds.top, displayBounds.right, displayBounds.centerY()));
        }
        if (pipController.mPipTransitionState.isInPip()) {
            Rect bounds = pipBoundsState.getBounds();
            Point point = pipController.mPipDisplayLayoutState.mScreenEdgeInsets;
            if ((point.y * 2) + bounds.height() > displayBounds.height() / 2) {
                return;
            }
            Rect rectAdjust = pipController.mPipKeepClearAlgorithm.adjust(pipBoundsState, pipController.mPipBoundsAlgorithm);
            if (rectAdjust.equals(pipBoundsState.getBounds())) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -9189681249412891228L, 0, String.valueOf(pipBoundsState.getBounds()), String.valueOf(rectAdjust));
            }
            pipController.mPipTouchHandler.mMotionHelper.moveToBounds(rectAdjust);
        }
    }
}
