package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsKt$AnimatedFooterTextButton$$inlined$animateFloat$2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $this_animateValue;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return this.$this_animateValue.targetState$delegate.getValue();
            case 1:
                return this.$this_animateValue.getSegment();
            case 2:
                return this.$this_animateValue.targetState$delegate.getValue();
            case 3:
                return this.$this_animateValue.getSegment();
            case 4:
                return this.$this_animateValue.targetState$delegate.getValue();
            default:
                return this.$this_animateValue.getSegment();
        }
    }
}
