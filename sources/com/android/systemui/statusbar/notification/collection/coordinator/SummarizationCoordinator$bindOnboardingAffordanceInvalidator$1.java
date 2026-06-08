package com.android.systemui.statusbar.notification.collection.coordinator;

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
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 $invalidator;
    int label;
    final /* synthetic */ SummarizationCoordinator this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 $invalidator;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$invalidator.invalidateList("summarization onboarding view changed");
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1(SummarizationCoordinator summarizationCoordinator, SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = summarizationCoordinator;
        this.$invalidator = summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1(this.this$0, this.$invalidator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReadonlyStateFlow readonlyStateFlow = this.this$0.onboardingAffordanceManager.view;
            SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = this.$invalidator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$invalidator = summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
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
