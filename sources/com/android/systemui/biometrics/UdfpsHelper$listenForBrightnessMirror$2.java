package com.android.systemui.biometrics;

import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class UdfpsHelper$listenForBrightnessMirror$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ UdfpsHelper this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsHelper$listenForBrightnessMirror$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ UdfpsHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.view.setVisibility(!((Boolean) obj).booleanValue() ? 0 : 8);
                    break;
                default:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    UdfpsHelper udfpsHelper = this.this$0;
                    udfpsHelper.view.setVisibility(zBooleanValue ? 0 : 8);
                    if (udfpsHelper.view.getVisibility() == 0) {
                        udfpsHelper.brightnessToAlpha();
                        udfpsHelper.alphaAnimator.cancel();
                        udfpsHelper.alphaAnimator.start();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UdfpsHelper$listenForBrightnessMirror$2(UdfpsHelper udfpsHelper, Continuation continuation) {
        super(2, continuation);
        this.this$0 = udfpsHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UdfpsHelper$listenForBrightnessMirror$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((UdfpsHelper$listenForBrightnessMirror$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowIsShowing = this.this$0.brightnessMirrorShowingInteractor.isShowing();
            UdfpsHelper udfpsHelper = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = udfpsHelper;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlowIsShowing.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
