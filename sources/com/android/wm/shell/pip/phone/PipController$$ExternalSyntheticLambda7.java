package com.android.wm.shell.pip.phone;

import android.graphics.Point;
import android.graphics.Rect;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.pip.PipBoundsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda7 implements TabletopModeController.OnTabletopModeChangedListener {
    public /* synthetic */ PipController f$0;

    @Override // com.android.wm.shell.common.TabletopModeController.OnTabletopModeChangedListener
    public final void onTabletopModeChanged(boolean z) {
        PipController pipController = this.f$0;
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = pipController.mMovePipInResponseToKeepClearAreasChangeCallback;
        ShellExecutor shellExecutor = pipController.mMainExecutor;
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
        if (pipController.mPipTransitionState.hasEnteredPip()) {
            Rect bounds = pipBoundsState.getBounds();
            Point point = pipController.mPipDisplayLayoutState.mScreenEdgeInsets;
            if ((point.y * 2) + bounds.height() > displayBounds.height() / 2) {
                return;
            }
            HandlerExecutor handlerExecutor = (HandlerExecutor) shellExecutor;
            handlerExecutor.removeCallbacks(pipController$$ExternalSyntheticLambda3);
            handlerExecutor.execute(pipController$$ExternalSyntheticLambda3);
        }
    }
}
