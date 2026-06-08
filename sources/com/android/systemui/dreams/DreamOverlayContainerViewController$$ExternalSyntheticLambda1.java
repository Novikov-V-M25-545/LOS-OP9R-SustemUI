package com.android.systemui.dreams;

import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayContainerViewController$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ DreamOverlayContainerViewController f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DreamOverlayContainerViewController dreamOverlayContainerViewController = this.f$0;
        Boolean bool = (Boolean) obj2;
        Boolean bool2 = (Boolean) obj3;
        Boolean bool3 = (Boolean) obj4;
        dreamOverlayContainerViewController.getClass();
        boolean z = true;
        boolean z2 = ((Boolean) obj).booleanValue() || bool.booleanValue();
        dreamOverlayContainerViewController.mAnyBouncerShowing = z2;
        if (!z2 && !bool2.booleanValue() && !bool3.booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
