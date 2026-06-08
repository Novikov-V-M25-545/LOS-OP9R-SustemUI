package com.android.wm.shell.common.pip;

import android.graphics.Rect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipDoubleTapHelper {
    public static int nextSizeSpec(PipBoundsState pipBoundsState, Rect rect) {
        boolean z = pipBoundsState.getBounds().width() == pipBoundsState.mMaxSize.x && pipBoundsState.getBounds().height() == pipBoundsState.mMaxSize.y;
        boolean z2 = pipBoundsState.getBounds().width() == pipBoundsState.mNormalBounds.width() && pipBoundsState.getBounds().height() == pipBoundsState.mNormalBounds.height();
        if (z2 && rect.width() == pipBoundsState.mNormalBounds.width() && rect.height() == pipBoundsState.mNormalBounds.height()) {
            return 1;
        }
        if (z && rect.width() == pipBoundsState.mMaxSize.x && rect.height() == pipBoundsState.mMaxSize.y) {
            return 0;
        }
        if (z2 || z) {
            return 2;
        }
        return pipBoundsState.getBounds().width() > (pipBoundsState.mMaxSize.x + pipBoundsState.mMinSize.x) / 2 ? 0 : 1;
    }
}
