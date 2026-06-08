package com.android.systemui.controls.controller;

import android.service.controls.IControlsSubscription;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatefulControlSubscriber$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatefulControlSubscriber f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StatefulControlSubscriber$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                StatefulControlSubscriber statefulControlSubscriber = this.f$0;
                String str = (String) this.f$1;
                if (statefulControlSubscriber.subscriptionOpen) {
                    statefulControlSubscriber.subscriptionOpen = false;
                    Log.e("StatefulControlSubscriber", "onError receive from '" + statefulControlSubscriber.provider.componentName + "': " + str);
                }
                break;
            default:
                StatefulControlSubscriber statefulControlSubscriber2 = this.f$0;
                IControlsSubscription iControlsSubscription = (IControlsSubscription) this.f$1;
                statefulControlSubscriber2.subscriptionOpen = true;
                statefulControlSubscriber2.subscription = iControlsSubscription;
                statefulControlSubscriber2.provider.startSubscription(iControlsSubscription, statefulControlSubscriber2.requestLimit);
                break;
        }
        return Unit.INSTANCE;
    }
}
