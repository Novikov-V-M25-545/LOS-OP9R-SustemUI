package com.android.systemui.qs.panels.data.repository;

import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPreferencesRepository$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ QSPreferencesRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSPreferencesRepository$special$$inlined$flatMapLatest$2(QSPreferencesRepository qSPreferencesRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = qSPreferencesRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSPreferencesRepository$special$$inlined$flatMapLatest$2 qSPreferencesRepository$special$$inlined$flatMapLatest$2 = new QSPreferencesRepository$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        qSPreferencesRepository$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        qSPreferencesRepository$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return qSPreferencesRepository$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        SharedPreferences sharedPrefs = this.this$0.getSharedPrefs(((UserInfo) ((Pair) obj2).component2()).id);
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SharedPreferencesExt.observe(sharedPrefs), new QSPreferencesRepository$editTooltipShown$lambda$6$$inlined$emitOnStart$1(2, null));
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        QSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2 qSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2 = new QSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2();
        qSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        qSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2.$prefs$inlined = sharedPrefs;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart.collect(qSPreferencesRepository$editTooltipShown$lambda$6$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
