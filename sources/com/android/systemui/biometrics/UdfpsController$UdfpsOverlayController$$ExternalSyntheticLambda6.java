package com.android.systemui.biometrics;

import android.view.MotionEvent;
import com.android.systemui.biometrics.UdfpsController;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ UdfpsController.UdfpsOverlayController f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(UdfpsController.m937$$Nest$monTouch(UdfpsController.this, this.f$1, (MotionEvent) obj2));
    }
}
