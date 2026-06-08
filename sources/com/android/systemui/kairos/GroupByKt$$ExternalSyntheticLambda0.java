package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GroupByKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EventsInit f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return (EventsImpl) EventsKt.getInit(this.f$0).connect((EvalScope) obj);
    }
}
