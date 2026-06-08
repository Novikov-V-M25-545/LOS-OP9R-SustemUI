package com.android.systemui.scene.domain.interactor;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DualShadeEducationInteractor$repeatWhenUserSelected$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $cancellable;
    /* synthetic */ int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualShadeEducationInteractor$repeatWhenUserSelected$3(Continuation continuation, Function2 function2) {
        super(2, continuation);
        this.$cancellable = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DualShadeEducationInteractor$repeatWhenUserSelected$3 dualShadeEducationInteractor$repeatWhenUserSelected$3 = new DualShadeEducationInteractor$repeatWhenUserSelected$3(continuation, this.$cancellable);
        dualShadeEducationInteractor$repeatWhenUserSelected$3.I$0 = ((Number) obj).intValue();
        return dualShadeEducationInteractor$repeatWhenUserSelected$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DualShadeEducationInteractor$repeatWhenUserSelected$3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Log.isLoggable("DualShadeEducation", 3)) {
                ExifInterface$$ExternalSyntheticOutline0.m(i, "Selected user changed to ", "DualShadeEducation");
            }
            Function2 function2 = this.$cancellable;
            Integer num = new Integer(i);
            this.I$0 = i;
            this.label = 1;
            if (function2.invoke(num, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
