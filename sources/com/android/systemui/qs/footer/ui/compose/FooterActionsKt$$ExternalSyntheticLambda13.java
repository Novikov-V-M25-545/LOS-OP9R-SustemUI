package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.core.Transition;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition.TransitionAnimationState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Transition.TransitionAnimationState transitionAnimationState = this.f$0;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        switch (i) {
            case 0:
                reusableGraphicsLayerScope.setAlpha(((Number) transitionAnimationState.value$delegate.getValue()).floatValue());
                break;
            default:
                reusableGraphicsLayerScope.setAlpha(((Number) transitionAnimationState.value$delegate.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
