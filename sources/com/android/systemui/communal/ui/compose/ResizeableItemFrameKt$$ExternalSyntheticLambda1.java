package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ AnchoredDraggableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        float f = this.f$1;
        AnchoredDraggableState anchoredDraggableState = this.f$2;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        float density = ((reusableGraphicsLayerScope.graphicsDensity.getDensity() * f) + (Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L)) / 2)) * i;
        float floatValue = anchoredDraggableState.offset$delegate.getFloatValue();
        Float fValueOf = Float.valueOf(floatValue);
        if ((Float.floatToRawIntBits(floatValue) & Integer.MAX_VALUE) >= 2139095040) {
            fValueOf = null;
        }
        reusableGraphicsLayerScope.setTranslationY(density + (fValueOf != null ? fValueOf.floatValue() : 0.0f));
        return Unit.INSTANCE;
    }
}
