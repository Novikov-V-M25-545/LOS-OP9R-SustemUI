package com.android.systemui.navigationbar.views.buttons;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NearestTouchFrame$$ExternalSyntheticLambda0 implements Comparator {
    public /* synthetic */ NearestTouchFrame f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        NearestTouchFrame nearestTouchFrame = this.f$0;
        boolean z = nearestTouchFrame.mIsVertical;
        ((View) obj).getLocationInWindow(nearestTouchFrame.mTmpInt);
        int[] iArr = nearestTouchFrame.mTmpInt;
        int i = iArr[z ? 1 : 0] - nearestTouchFrame.mOffset[z ? 1 : 0];
        ((View) obj2).getLocationInWindow(iArr);
        return i - (nearestTouchFrame.mTmpInt[z ? 1 : 0] - nearestTouchFrame.mOffset[z ? 1 : 0]);
    }
}
