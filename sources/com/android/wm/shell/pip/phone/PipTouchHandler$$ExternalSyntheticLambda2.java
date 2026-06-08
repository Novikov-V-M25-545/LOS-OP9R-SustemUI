package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTouchHandler$$ExternalSyntheticLambda2 implements Function {
    public /* synthetic */ PipTouchHandler f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        PipTouchHandler pipTouchHandler = this.f$0;
        Rect rect = (Rect) obj;
        Rect rect2 = new Rect();
        PipBoundsAlgorithm pipBoundsAlgorithm = pipTouchHandler.mPipBoundsAlgorithm;
        Rect rect3 = pipTouchHandler.mInsetBounds;
        int i = pipTouchHandler.mIsImeShowing ? pipTouchHandler.mImeHeight : 0;
        pipBoundsAlgorithm.getClass();
        PipBoundsAlgorithm.getMovementBounds(rect, rect3, rect2, i);
        return rect2;
    }
}
