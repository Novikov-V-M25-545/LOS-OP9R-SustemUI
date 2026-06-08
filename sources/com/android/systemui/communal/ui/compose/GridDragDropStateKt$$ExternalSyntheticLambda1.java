package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridDragDropStateKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GridDragDropState gridDragDropState = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        State state = this.f$2;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (gridDragDropState.dragDropState.m955getDraggingItemOffsetF1C5BW0() >> 32));
        if (LayoutDirection.Ltr != layoutDirection) {
            fIntBitsToFloat = -fIntBitsToFloat;
        }
        reusableGraphicsLayerScope.setTranslationX(fIntBitsToFloat);
        reusableGraphicsLayerScope.setTranslationY(Float.intBitsToFloat((int) (gridDragDropState.dragDropState.m955getDraggingItemOffsetF1C5BW0() & 4294967295L)));
        reusableGraphicsLayerScope.setAlpha(((Number) state.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
