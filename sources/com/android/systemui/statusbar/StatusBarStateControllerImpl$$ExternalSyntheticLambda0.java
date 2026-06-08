package com.android.systemui.statusbar;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarStateControllerImpl$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ StatusBarStateController.StateListener f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((SysuiStatusBarStateController$RankedListener) obj).mListener.equals(this.f$0);
    }
}
