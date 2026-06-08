package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasureResult;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    public /* synthetic */ LazyGridState $lazyGridState;
    public /* synthetic */ SnapPosition$Start $snapPosition;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateApproachOffset(float f, float f2) {
        float fAbs = Math.abs(f2);
        LazyGridMeasureResult layoutInfo = this.$lazyGridState.getLayoutInfo();
        int iSizeOnMainAxis = 0;
        if (!layoutInfo.visibleItemsInfo.isEmpty()) {
            int size = layoutInfo.visibleItemsInfo.size();
            Iterator it = layoutInfo.visibleItemsInfo.iterator();
            while (it.hasNext()) {
                iSizeOnMainAxis += LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis((LazyGridItemInfo) it.next(), layoutInfo.orientation);
            }
            iSizeOnMainAxis /= size;
        }
        float f3 = fAbs - iSizeOnMainAxis;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        return Math.signum(f2) * f3;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float calculateSnapOffset(float r17) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1.calculateSnapOffset(float):float");
    }
}
