package com.android.systemui.communal.widgets;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CommunalWidgetHost$onHostStopListening$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ CommunalWidgetHost this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalWidgetHost$onHostStopListening$1(CommunalWidgetHost communalWidgetHost, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communalWidgetHost;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalWidgetHost$onHostStopListening$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalWidgetHost$onHostStopListening$1 communalWidgetHost$onHostStopListening$1 = (CommunalWidgetHost$onHostStopListening$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        communalWidgetHost$onHostStopListening$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Set setKeySet = ((Map) this.this$0._appWidgetProviders.getValue()).keySet();
        CommunalWidgetHost communalWidgetHost = this.this$0;
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            communalWidgetHost.appWidgetHost.removeListener(((Number) it.next()).intValue());
        }
        this.this$0._appWidgetProviders.setValue(MapsKt.emptyMap());
        return Unit.INSTANCE;
    }
}
