package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Unconfined;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ ContextScope f$1;
    public /* synthetic */ NameData f$2;
    public /* synthetic */ BuildScopeImpl f$3;
    public /* synthetic */ SuspendLambda f$4;
    public /* synthetic */ Ref$ObjectRef f$5;
    public /* synthetic */ CoalescingMutableEvents f$6;

    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ContextScope contextScope = this.f$1;
        NameData nameData = this.f$2;
        BuildScopeImpl buildScopeImpl = this.f$3;
        ?? r6 = this.f$4;
        Ref$ObjectRef ref$ObjectRef2 = this.f$5;
        CoalescingMutableEvents coalescingMutableEvents = this.f$6;
        EvalScope evalScope = (EvalScope) obj;
        if (ref$ObjectRef.element != null) {
            throw new IllegalStateException(("[" + nameData + "] already activated").toString());
        }
        BuildScopeImpl$buildEvents$inputNode$1$2 buildScopeImpl$buildEvents$inputNode$1$2 = new BuildScopeImpl$buildEvents$inputNode$1$2(evalScope, buildScopeImpl, contextScope, nameData, r6, ref$ObjectRef2, coalescingMutableEvents, null);
        CoroutineStart coroutineStart = CoroutineStart.UNDISPATCHED;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Unconfined unconfined = Dispatchers.Unconfined;
        unconfined.getClass();
        ref$ObjectRef.element = BuildersKt.launch(contextScope, CoroutineContext.DefaultImpls.plus(unconfined, emptyCoroutineContext), coroutineStart, buildScopeImpl$buildEvents$inputNode$1$2);
        return Unit.INSTANCE;
    }
}
