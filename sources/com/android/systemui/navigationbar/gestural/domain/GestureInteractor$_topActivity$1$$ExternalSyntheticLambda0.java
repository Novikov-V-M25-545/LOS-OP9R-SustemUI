package com.android.systemui.navigationbar.gestural.domain;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureInteractor$_topActivity$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ GestureInteractor f$0;
    public /* synthetic */ GestureInteractor$_topActivity$1$taskListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        GestureInteractor gestureInteractor = this.f$0;
        gestureInteractor.taskStackChangeListeners.unregisterTaskStackListener(this.f$1);
        return Unit.INSTANCE;
    }
}
