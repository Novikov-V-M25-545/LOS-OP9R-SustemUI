package com.android.systemui.shade;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.ScopedUnfoldTransitionProgressProvider;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = new ScopedUnfoldTransitionProgressProvider((NaturalRotationUnfoldProgressProvider) obj);
                scopedUnfoldTransitionProgressProvider.setReadyToHandleTransition(true);
                return scopedUnfoldTransitionProgressProvider;
            default:
                StatusBarStateController statusBarStateController = (StatusBarStateController) obj;
                return Boolean.valueOf(statusBarStateController.getState() == 0 || statusBarStateController.getState() == 2);
        }
    }
}
