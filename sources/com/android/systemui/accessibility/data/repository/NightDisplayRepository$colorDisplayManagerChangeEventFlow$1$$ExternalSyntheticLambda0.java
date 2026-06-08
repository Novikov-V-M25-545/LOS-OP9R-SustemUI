package com.android.systemui.accessibility.data.repository;

import android.hardware.display.NightDisplayListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NightDisplayListener f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.setCallback((NightDisplayListener.Callback) null);
        return Unit.INSTANCE;
    }
}
