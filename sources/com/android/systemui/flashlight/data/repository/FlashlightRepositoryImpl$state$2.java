package com.android.systemui.flashlight.data.repository;

import com.android.systemui.flashlight.shared.logger.FlashlightLogger$$ExternalSyntheticLambda0;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FlashlightRepositoryImpl$state$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$state$2(FlashlightRepositoryImpl flashlightRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightRepositoryImpl$state$2 flashlightRepositoryImpl$state$2 = new FlashlightRepositoryImpl$state$2(this.this$0, continuation);
        flashlightRepositoryImpl$state$2.L$0 = obj;
        return flashlightRepositoryImpl$state$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightRepositoryImpl$state$2) create((FlashlightModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlashlightModel flashlightModel = (FlashlightModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlashlightRepositoryImpl flashlightRepositoryImpl = this.this$0;
            this.L$0 = flashlightModel;
            this.label = 1;
            if (FlashlightRepositoryImpl.access$updateSecureSettings(flashlightRepositoryImpl, flashlightModel, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        LogBuffer logBuffer = this.this$0.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("Flashlight", LogLevel.DEBUG, new FlashlightLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).str1 = flashlightModel.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
