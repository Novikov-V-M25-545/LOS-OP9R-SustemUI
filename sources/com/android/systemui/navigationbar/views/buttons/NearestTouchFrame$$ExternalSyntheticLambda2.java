package com.android.systemui.navigationbar.views.buttons;

import android.graphics.Rect;
import android.view.View;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NearestTouchFrame$$ExternalSyntheticLambda2 implements Predicate {
    public /* synthetic */ NearestTouchFrame f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        NearestTouchFrame nearestTouchFrame = this.f$0;
        return ((Rect) nearestTouchFrame.mTouchableRegions.get((View) obj)).contains(this.f$1, this.f$2);
    }
}
