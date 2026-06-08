package androidx.compose.foundation.layout;

import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RowMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable[] f$0;
    public /* synthetic */ RowMeasurePolicy f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int[] f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable[] placeableArr = this.f$0;
        RowMeasurePolicy rowMeasurePolicy = this.f$1;
        int i = this.f$2;
        int[] iArr = this.f$4;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int length = placeableArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Placeable placeable = placeableArr[i2];
            int i4 = i3 + 1;
            placeable.getClass();
            Object parentData = placeable.getParentData();
            RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
            CrossAxisAlignment crossAxisAlignment = rowColumnParentData != null ? rowColumnParentData.crossAxisAlignment : null;
            placementScope.place(placeable, iArr[i3], crossAxisAlignment != null ? crossAxisAlignment.align$foundation_layout(i - placeable.height, LayoutDirection.Ltr) : ((BiasAlignment.Vertical) rowMeasurePolicy.verticalAlignment).align(placeable.height, i), 0.0f);
            i2++;
            i3 = i4;
        }
        return Unit.INSTANCE;
    }
}
