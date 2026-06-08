package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.core.Transition;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((FooterActionsViewModel) obj).power;
            default:
                return Float.valueOf(((Number) ((Transition.TransitionAnimationState) obj).value$delegate.getValue()).floatValue());
        }
    }
}
