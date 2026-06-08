package androidx.compose.foundation.pager;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PagerMeasureKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        ArrayList arrayList = (ArrayList) this.f$0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            MeasuredPage measuredPage = (MeasuredPage) arrayList.get(i);
            boolean z = measuredPage.isVertical;
            if (measuredPage.mainAxisLayoutSize == Integer.MIN_VALUE) {
                InlineClassHelperKt.throwIllegalArgumentException("position() should be called first");
            }
            int size2 = measuredPage.placeables.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Placeable placeable = (Placeable) measuredPage.placeables.get(i2);
                int[] iArr = measuredPage.placeableOffsets;
                int i3 = i2 * 2;
                long jM752plusqkQi6aY = IntOffset.m752plusqkQi6aY((((long) iArr[i3]) << 32) | (((long) iArr[i3 + 1]) & 4294967295L), measuredPage.visualOffset);
                if (z) {
                    Placeable.PlacementScope.m571placeWithLayeraW9wM$default(placementScope, placeable, jM752plusqkQi6aY, null, 6);
                } else {
                    Placeable.PlacementScope.m569placeRelativeWithLayeraW9wM$default(placementScope, placeable, jM752plusqkQi6aY, 0.0f, (Function1) null, 6, (Object) null);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
