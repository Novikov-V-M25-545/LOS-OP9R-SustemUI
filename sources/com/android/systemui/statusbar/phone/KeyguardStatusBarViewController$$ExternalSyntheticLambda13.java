package com.android.systemui.statusbar.phone;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    public /* synthetic */ KeyguardStatusBarViewController$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                keyguardStatusBarViewController.getClass();
                keyguardStatusBarViewController.mSystemEventAnimatorAlpha = f.floatValue();
                keyguardStatusBarViewController.updateViewState();
                break;
            default:
                ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setTranslationX(f.floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
