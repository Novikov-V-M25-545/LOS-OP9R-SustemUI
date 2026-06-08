package com.android.systemui.dreams.suppression;

import com.android.systemui.dreams.suppression.shared.model.DreamSuppression$InVehicle;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DreamSuppressionStartable$startInVehicleDetection$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DreamSuppressionStartable this$0;

    /* JADX INFO: renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$startInVehicleDetection$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((DreamSuppression$InVehicle) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DreamSuppression$InVehicle dreamSuppression$InVehicle = (DreamSuppression$InVehicle) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(!dreamSuppression$InVehicle.isSuppressed());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.dreams.suppression.DreamSuppressionStartable$startInVehicleDetection$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DreamSuppressionStartable this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DreamSuppressionStartable dreamSuppressionStartable, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dreamSuppressionStartable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((DreamSuppression$InVehicle) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DreamSuppression$InVehicle dreamSuppression$InVehicle = (DreamSuppression$InVehicle) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger logger = this.this$0.logger;
            DreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0 dreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0 = new DreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0();
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, dreamSuppressionStartable$startInVehicleDetection$1$3$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(dreamSuppression$InVehicle.isSuppressed());
            logMessageObtain.setStr1("DreamSuppression.".concat(dreamSuppression$InVehicle.getClass().getSimpleName()));
            logger.getBuffer().commit(logMessageObtain);
            if (dreamSuppression$InVehicle.isSuppressed()) {
                this.this$0.powerManager.suppressAmbientDisplay("DreamSuppression.".concat(dreamSuppression$InVehicle.getClass().getSimpleName()), 1);
            } else {
                this.this$0.powerManager.suppressAmbientDisplay("DreamSuppression.".concat(DreamSuppression$InVehicle.class.getSimpleName()), false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSuppressionStartable$startInVehicleDetection$1(DreamSuppressionStartable dreamSuppressionStartable, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dreamSuppressionStartable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DreamSuppressionStartable$startInVehicleDetection$1 dreamSuppressionStartable$startInVehicleDetection$1 = new DreamSuppressionStartable$startInVehicleDetection$1(this.this$0, continuation);
        dreamSuppressionStartable$startInVehicleDetection$1.L$0 = obj;
        return dreamSuppressionStartable$startInVehicleDetection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DreamSuppressionStartable$startInVehicleDetection$1 dreamSuppressionStartable$startInVehicleDetection$1 = (DreamSuppressionStartable$startInVehicleDetection$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        dreamSuppressionStartable$startInVehicleDetection$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.activityRecognitionRepository.getClass();
        DreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1 dreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1 = new DreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1();
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.dropWhile(FlowKt.distinctUntilChanged(dreamSuppressionStartable$startInVehicleDetection$1$invokeSuspend$$inlined$map$1), new AnonymousClass2(2, null)), new AnonymousClass3(this.this$0, null)), coroutineScope);
        return Unit.INSTANCE;
    }
}
