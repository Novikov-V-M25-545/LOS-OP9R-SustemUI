package com.android.systemui.controls.controller;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatefulControlSubscriber$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ StatefulControlSubscriber f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatefulControlSubscriber statefulControlSubscriber = this.f$0;
        if (statefulControlSubscriber.subscriptionOpen) {
            statefulControlSubscriber.subscriptionOpen = false;
            Log.i("StatefulControlSubscriber", "onComplete receive from '" + statefulControlSubscriber.provider.componentName + "'");
        }
        return Unit.INSTANCE;
    }
}
