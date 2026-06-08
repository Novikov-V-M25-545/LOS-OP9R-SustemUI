package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaOutputComponent$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Transition transition = (Transition) obj;
                return Boolean.valueOf(Intrinsics.areEqual(transition.getCurrentState(), transition.targetState$delegate.getValue()) && !transition.isRunning());
            default:
                ((MediaOutputComponent) obj).viewModel.onBarClick(null);
                return Boolean.TRUE;
        }
    }
}
