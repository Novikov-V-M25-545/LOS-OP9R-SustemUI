package androidx.compose.material3;

import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BottomSheetScaffoldKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SheetState sheetState = this.f$0;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        switch (i) {
            case 0:
                AnchoredDraggableState anchoredDraggableState = sheetState.anchoredDraggableState;
                float floatValue = anchoredDraggableState.offset$delegate.getFloatValue();
                float fMinAnchor = anchoredDraggableState.getAnchors().minAnchor();
                float f = floatValue < fMinAnchor ? fMinAnchor - floatValue : 0.0f;
                reusableGraphicsLayerScope.setScaleY(f > 0.0f ? (Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L)) + f) / Float.intBitsToFloat((int) (4294967295L & reusableGraphicsLayerScope.size)) : 1.0f);
                reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
                break;
            default:
                AnchoredDraggableState anchoredDraggableState2 = sheetState.anchoredDraggableState;
                float floatValue2 = anchoredDraggableState2.offset$delegate.getFloatValue();
                float fMinAnchor2 = anchoredDraggableState2.getAnchors().minAnchor();
                float f2 = floatValue2 < fMinAnchor2 ? fMinAnchor2 - floatValue2 : 0.0f;
                reusableGraphicsLayerScope.setScaleY(f2 > 0.0f ? 1 / ((Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L)) + f2) / Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L))) : 1.0f);
                reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
                break;
        }
        return Unit.INSTANCE;
    }
}
