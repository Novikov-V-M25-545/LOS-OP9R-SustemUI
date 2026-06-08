package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                State state = (State) this.f$0;
                State state2 = (State) this.f$1;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                reusableGraphicsLayerScope.setTranslationX(((Number) state.getValue()).floatValue());
                reusableGraphicsLayerScope.setTranslationY(((Number) state2.getValue()).floatValue());
                break;
            default:
                RegionBoxState regionBoxState = (RegionBoxState) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                regionBoxState.dragEnd();
                Rect rect = regionBoxState.getRect();
                if (rect != null) {
                    function1.invoke(new android.graphics.Rect(MathKt.roundToInt(rect.left), MathKt.roundToInt(rect.top), MathKt.roundToInt(rect.right), MathKt.roundToInt(rect.bottom)));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
