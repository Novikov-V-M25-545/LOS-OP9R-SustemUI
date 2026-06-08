package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DraggableAnchorsNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ DraggableAnchorsNode f$1;
    public /* synthetic */ Placeable f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MeasureScope measureScope = this.f$0;
        DraggableAnchorsNode draggableAnchorsNode = this.f$1;
        Placeable placeable = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        float fPositionOf = measureScope.isLookingAhead() ? draggableAnchorsNode.state.getAnchors().positionOf(draggableAnchorsNode.state.targetValue$delegate.getValue()) : draggableAnchorsNode.state.requireOffset();
        Orientation orientation = draggableAnchorsNode.orientation;
        float f = orientation == Orientation.Horizontal ? fPositionOf : 0.0f;
        if (orientation != Orientation.Vertical) {
            fPositionOf = 0.0f;
        }
        placementScope.motionFrameOfReferencePlacement = true;
        placementScope.place(placeable, MathKt.roundToInt(f), MathKt.roundToInt(fPositionOf), 0.0f);
        placementScope.motionFrameOfReferencePlacement = false;
        return Unit.INSTANCE;
    }
}
