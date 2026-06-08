package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlowLineMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int[] f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Placeable[] f$4;
    public /* synthetic */ FlowMeasurePolicy f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ LayoutDirection f$7;
    public /* synthetic */ int[] f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CrossAxisAlignment crossAxisAlignment;
        int[] iArr = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        Placeable[] placeableArr = this.f$4;
        FlowMeasurePolicy flowMeasurePolicy = this.f$5;
        int i4 = this.f$6;
        LayoutDirection layoutDirection = this.f$7;
        int[] iArr2 = this.f$9;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i5 = iArr != null ? iArr[i] : 0;
        for (int i6 = i2; i6 < i3; i6++) {
            Placeable placeable = placeableArr[i6];
            placeable.getClass();
            Object parentData = placeable.getParentData();
            RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
            if (rowColumnParentData == null || (crossAxisAlignment = rowColumnParentData.crossAxisAlignment) == null) {
                crossAxisAlignment = flowMeasurePolicy.crossAxisAlignment;
            }
            placementScope.place(placeable, iArr2[i6 - i2], crossAxisAlignment.align$foundation_layout(i4 - placeable.getMeasuredHeight(), layoutDirection) + i5, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
