package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerDefaults$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ PagerState f$0;
    public /* synthetic */ LayoutDirection f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PagerState pagerState = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        float fFloatValue3 = ((Float) obj3).floatValue();
        boolean zIsScrollingForward = PagerSnapLayoutInfoProviderKt.isScrollingForward(pagerState, fFloatValue);
        if (pagerState.getLayoutInfo().orientation != Orientation.Vertical && layoutDirection != LayoutDirection.Ltr) {
            zIsScrollingForward = !zIsScrollingForward;
        }
        int i = pagerState.getLayoutInfo().pageSize;
        float fDragGestureDelta = i == 0 ? 0.0f : PagerSnapLayoutInfoProviderKt.dragGestureDelta(pagerState) / i;
        float f = fDragGestureDelta - ((int) fDragGestureDelta);
        char c = Math.abs(fFloatValue) >= pagerState.density.mo58toPx0680j_4(SnapFlingBehaviorKt.MinFlingVelocityDp) ? fFloatValue > 0.0f ? (char) 1 : (char) 2 : (char) 0;
        if (c == 0) {
            fFloatValue2 = Math.abs(f) > 0.5f ? fFloatValue3 : fFloatValue3;
        } else if (c != 1) {
            if (c != 2) {
                fFloatValue2 = 0.0f;
            }
        }
        return Float.valueOf(fFloatValue2);
    }
}
