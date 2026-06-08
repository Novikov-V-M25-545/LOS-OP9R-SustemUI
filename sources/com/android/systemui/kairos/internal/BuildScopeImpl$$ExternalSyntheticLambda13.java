package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda13 implements Function2 {
    public /* synthetic */ AtomicReference f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ BuildScopeImpl$effectScope$1 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AtomicReference atomicReference = this.f$0;
        Function3 function3 = this.f$1;
        BuildScopeImpl$effectScope$1 buildScopeImpl$effectScope$1 = this.f$2;
        EvalScope evalScope = (EvalScope) obj;
        if (atomicReference.get() instanceof Maybe.Present) {
            function3.invoke(evalScope, buildScopeImpl$effectScope$1, obj2);
        }
        return Unit.INSTANCE;
    }
}
