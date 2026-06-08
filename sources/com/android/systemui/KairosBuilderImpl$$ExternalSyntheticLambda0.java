package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KairosBuilderImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KairosBuilderImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KairosBuilderImpl kairosBuilderImpl = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        List list = kairosBuilderImpl._startables;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        kairosBuilderImpl._startables = null;
        return Unit.INSTANCE;
    }
}
