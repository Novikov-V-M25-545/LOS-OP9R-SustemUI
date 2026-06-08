package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.common.shared.model.NotificationContainerBounds;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardInteractor$notificationContainerBounds$2$1 extends SuspendLambda implements Function6 {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public KeyguardInteractor$notificationContainerBounds$2$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        int iIntValue = ((Number) obj5).intValue();
        KeyguardInteractor$notificationContainerBounds$2$1 keyguardInteractor$notificationContainerBounds$2$1 = new KeyguardInteractor$notificationContainerBounds$2$1((Continuation) obj6);
        keyguardInteractor$notificationContainerBounds$2$1.L$0 = (FlowCollector) obj;
        keyguardInteractor$notificationContainerBounds$2$1.L$1 = (NotificationContainerBounds) obj2;
        keyguardInteractor$notificationContainerBounds$2$1.Z$0 = zBooleanValue;
        keyguardInteractor$notificationContainerBounds$2$1.Z$1 = zBooleanValue2;
        keyguardInteractor$notificationContainerBounds$2$1.I$0 = iIntValue;
        return keyguardInteractor$notificationContainerBounds$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        NotificationContainerBounds notificationContainerBoundsCopy$default = (NotificationContainerBounds) this.L$1;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        Unit unit = Unit.INSTANCE;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            if (z2) {
                notificationContainerBoundsCopy$default = NotificationContainerBounds.copy$default(notificationContainerBoundsCopy$default, 0.0f, notificationContainerBoundsCopy$default.bottom - i, false, 5);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.Z$0 = z;
            this.Z$1 = z2;
            this.I$0 = i;
            this.label = 1;
            if (flowCollector.emit(notificationContainerBoundsCopy$default, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
