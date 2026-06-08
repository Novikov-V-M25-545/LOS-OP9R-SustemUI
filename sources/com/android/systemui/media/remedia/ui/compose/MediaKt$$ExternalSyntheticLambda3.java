package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Animatable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Animatable animatable = this.f$0;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        switch (i) {
            case 0:
                reusableGraphicsLayerScope.m459setCompositingStrategyaDBOjCE(2);
                reusableGraphicsLayerScope.setAlpha(1.0f - ((Number) animatable.internalState.value$delegate.getValue()).floatValue());
                break;
            default:
                reusableGraphicsLayerScope.m459setCompositingStrategyaDBOjCE(2);
                reusableGraphicsLayerScope.setAlpha(((Number) animatable.internalState.value$delegate.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
