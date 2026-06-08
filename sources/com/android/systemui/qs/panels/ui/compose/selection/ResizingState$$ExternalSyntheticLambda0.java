package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ResizingState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ResizingState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ResizingState resizingState = this.f$0;
        float fMinPosition = resizingState.anchoredDraggableState.getAnchors().minPosition();
        Float fValueOf = Float.valueOf(fMinPosition);
        if (Float.isNaN(fMinPosition)) {
            fValueOf = null;
        }
        float fMaxPosition = resizingState.anchoredDraggableState.getAnchors().maxPosition();
        return new Pair(fValueOf, Float.isNaN(fMaxPosition) ? null : Float.valueOf(fMaxPosition));
    }
}
