package com.android.systemui.shade.domain.interactor;

import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.ShadeTraceLogger;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplaysInteractorImpl$moveShadeWindowTo$6 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$IntRef $currentId;
    final /* synthetic */ int $destinationId;
    int label;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ Ref$IntRef $currentId;
        final /* synthetic */ int $destinationId;
        int label;
        final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Ref$IntRef ref$IntRef, Continuation continuation) {
            super(1, continuation);
            this.this$0 = shadeDisplaysInteractorImpl;
            this.$destinationId = i;
            this.$currentId = ref$IntRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$destinationId, this.$currentId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl = this.this$0;
                int i2 = this.$destinationId;
                ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0 shadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0 = new ShadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0();
                shadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0.f$0 = shadeDisplaysInteractorImpl;
                shadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0.f$1 = i2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (ShadeDisplaysInteractorImpl.access$collapseAndExpandShadeIfNeeded(shadeDisplaysInteractorImpl, i2, shadeDisplaysInteractorImpl$moveShadeWindowTo$6$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl2 = this.this$0;
            int i3 = this.$destinationId;
            if (shadeDisplaysInteractorImpl2.shadeContext.getDisplayId() != i3) {
                Log.wtf("ShadeDisplaysInteractor", MutableVectorKt$$ExternalSyntheticOutline0.m(shadeDisplaysInteractorImpl2.shadeContext.getDisplayId(), i3, "Shade context display id doesn't match the expected one after the move. actual=", " expected=", ". This means something wrong happened while trying to move the shade. Flag reparentWindowTokenApi=true"));
            }
            ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl = this.this$0.shadePositionRepository;
            int i4 = this.$destinationId;
            StateFlowImpl stateFlowImpl = shadeDisplaysRepositoryImpl._committedDisplayId;
            Integer numValueOf = Integer.valueOf(i4);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, numValueOf);
            LogBuffer logBuffer = this.this$0.logBuffer;
            LogLevel logLevel = LogLevel.DEBUG;
            Ref$IntRef ref$IntRef = this.$currentId;
            int i5 = this.$destinationId;
            LogMessage logMessageObtain = logBuffer.obtain("ShadeDisplaysInteractor", logLevel, new ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0(3), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = ref$IntRef.element;
            logMessageImpl.int2 = i5;
            logBuffer.commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplaysInteractorImpl$moveShadeWindowTo$6(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, int i, Ref$IntRef ref$IntRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shadeDisplaysInteractorImpl;
        this.$destinationId = i;
        this.$currentId = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShadeDisplaysInteractorImpl$moveShadeWindowTo$6(this.this$0, this.$destinationId, this.$currentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeDisplaysInteractorImpl$moveShadeWindowTo$6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ShadeTraceLogger shadeTraceLogger = ShadeTraceLogger.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$destinationId, this.$currentId, null);
            this.label = 1;
            if (shadeTraceLogger.traceReparenting(anonymousClass1, this) == coroutineSingletons) {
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
