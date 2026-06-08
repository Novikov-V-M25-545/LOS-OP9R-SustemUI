package com.android.systemui.controls.ui;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlsUiControllerImpl$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ControlsUiControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf((((OverflowMenuAdapter) obj).getItemId(((Integer) obj2).intValue()) == 0 && this.f$0.openAppIntent == null) ? false : true);
    }
}
