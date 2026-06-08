package com.android.wm.shell.desktopmode.education;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AppToWebEducationController$1$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AppToWebEducationController this$0;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ AppToWebEducationController this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Object objUpdateFeatureUsedTimestampMillis = this.this$0.appToWebEducationDatastoreRepository.updateFeatureUsedTimestampMillis(continuation);
            return objUpdateFeatureUsedTimestampMillis == CoroutineSingletons.COROUTINE_SUSPENDED ? objUpdateFeatureUsedTimestampMillis : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppToWebEducationController$1$2(AppToWebEducationController appToWebEducationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = appToWebEducationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppToWebEducationController$1$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppToWebEducationController$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppToWebEducationController appToWebEducationController = this.this$0;
            this.label = 1;
            obj = AppToWebEducationController.access$isFeatureUsed(appToWebEducationController, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        AppToWebEducationController appToWebEducationController2 = this.this$0;
        SharedFlowImpl sharedFlowImpl = appToWebEducationController2.windowDecorCaptionRepository.appToWebUsageFlow;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = appToWebEducationController2;
        VarHandle.storeStoreFence();
        this.label = 2;
        sharedFlowImpl.collect(anonymousClass1, this);
        return coroutineSingletons;
    }
}
