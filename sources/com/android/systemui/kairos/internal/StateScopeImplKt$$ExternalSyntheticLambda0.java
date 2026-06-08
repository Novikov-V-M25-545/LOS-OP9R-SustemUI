package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StateScopeImplKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ EventsInit f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EventsInit eventsInit = this.f$0;
        ((Integer) obj3).getClass();
        return (EventsImpl) EventsKt.getInit(eventsInit).connect((EvalScope) obj);
    }
}
