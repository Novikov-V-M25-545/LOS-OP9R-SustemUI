package com.android.keyguard;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardUnfoldTransition$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ StatusBarStateController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.getState() == 1);
    }
}
