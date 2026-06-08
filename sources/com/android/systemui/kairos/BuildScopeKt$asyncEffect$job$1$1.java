package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl$effectScope$1$async$1$scope$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BuildScopeKt$asyncEffect$job$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ CompletableDeferred $result;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeKt$asyncEffect$job$1$1(CompletableDeferred completableDeferred, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$result = completableDeferred;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BuildScopeKt$asyncEffect$job$1$1 buildScopeKt$asyncEffect$job$1$1 = new BuildScopeKt$asyncEffect$job$1$1(this.$result, this.$block, continuation);
        buildScopeKt$asyncEffect$job$1$1.L$0 = obj;
        return buildScopeKt$asyncEffect$job$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeKt$asyncEffect$job$1$1) create((BuildScopeImpl$effectScope$1$async$1$scope$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableDeferred completableDeferred;
        BuildScopeImpl$effectScope$1$async$1$scope$1 buildScopeImpl$effectScope$1$async$1$scope$1 = (BuildScopeImpl$effectScope$1$async$1$scope$1) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferred completableDeferred2 = this.$result;
            Function2 function2 = this.$block;
            this.L$0 = null;
            this.L$1 = completableDeferred2;
            this.label = 1;
            Object objInvoke = function2.invoke(buildScopeImpl$effectScope$1$async$1$scope$1, this);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objInvoke;
            completableDeferred = completableDeferred2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableDeferred = (CompletableDeferred) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(obj);
        return Unit.INSTANCE;
    }
}
