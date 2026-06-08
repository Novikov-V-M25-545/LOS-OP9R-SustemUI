package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class KeyguardBypassController$listenForQsExpandedChange$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardBypassController this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$listenForQsExpandedChange$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            KeyguardBypassController keyguardBypassController = this.this$0;
            boolean z = keyguardBypassController.qsExpanded != zBooleanValue;
            keyguardBypassController.qsExpanded = zBooleanValue;
            if (z && !zBooleanValue) {
                keyguardBypassController.maybePerformPendingUnlock();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardBypassController$listenForQsExpandedChange$1(KeyguardBypassController keyguardBypassController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardBypassController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardBypassController$listenForQsExpandedChange$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardBypassController$listenForQsExpandedChange$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow qsExpansion = ((ShadeInteractorImpl) ((ShadeInteractor) this.this$0.shadeInteractorLazy.get())).baseShadeInteractor.getQsExpansion();
            KeyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1 keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1 = new KeyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1();
            keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1);
            KeyguardBypassController keyguardBypassController = this.this$0;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = keyguardBypassController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
