package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ColumnMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable[] f$0;
    public /* synthetic */ ColumnMeasurePolicy f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ MeasureScope f$4;
    public /* synthetic */ int[] f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable[] placeableArr = this.f$0;
        ColumnMeasurePolicy columnMeasurePolicy = this.f$1;
        int i = this.f$2;
        MeasureScope measureScope = this.f$4;
        int[] iArr = this.f$5;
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
            LayoutDirection layoutDirection = measureScope.getLayoutDirection();
            CrossAxisAlignment crossAxisAlignment = rowColumnParentData != null ? rowColumnParentData.crossAxisAlignment : null;
            placementScope.place(placeable, crossAxisAlignment != null ? crossAxisAlignment.align$foundation_layout(i - placeable.width, layoutDirection) : columnMeasurePolicy.horizontalAlignment.align(placeable.width, i, layoutDirection), iArr[i3], 0.0f);
            i2++;
            i3 = i4;
        }
        return Unit.INSTANCE;
    }
}
