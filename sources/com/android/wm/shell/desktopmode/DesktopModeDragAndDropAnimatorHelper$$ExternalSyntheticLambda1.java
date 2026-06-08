package com.android.wm.shell.desktopmode;

import com.android.wm.shell.transition.Transitions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Transitions.TransitionFinishCallback) obj).onTransitionFinished(null);
                break;
            default:
                ((DesktopModeDragAndDropAnimatorHelper$$ExternalSyntheticLambda1) obj).invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
