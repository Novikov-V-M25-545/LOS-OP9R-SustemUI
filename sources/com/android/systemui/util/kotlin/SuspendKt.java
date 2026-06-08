package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SuspendKt {

    /* JADX INFO: renamed from: com.android.systemui.util.kotlin.SuspendKt$race$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1[] $blocks;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1[] function1Arr, Continuation continuation) {
            super(2, continuation);
            this.$blocks = function1Arr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blocks, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Job job;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default();
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new SuspendKt$race$2$raceJob$1(this.$blocks, completableDeferredImplCompletableDeferred$default, null), 7);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = jobLaunchTraced$default;
                this.label = 1;
                obj = completableDeferredImplCompletableDeferred$default.awaitInternal(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                job = jobLaunchTraced$default;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            job.cancel(null);
            return obj;
        }
    }

    public static final Object race(Function1[] function1Arr, ContinuationImpl continuationImpl) {
        return CoroutineScopeKt.coroutineScope(continuationImpl, new AnonymousClass2(function1Arr, null));
    }
}
