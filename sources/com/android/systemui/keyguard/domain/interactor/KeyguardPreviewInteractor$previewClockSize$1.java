package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardPreviewInteractor$previewClockSize$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardPreviewInteractor$previewClockSize$1 keyguardPreviewInteractor$previewClockSize$1 = new KeyguardPreviewInteractor$previewClockSize$1(3, (Continuation) obj3);
        keyguardPreviewInteractor$previewClockSize$1.L$0 = (ClockSizeSetting) obj;
        keyguardPreviewInteractor$previewClockSize$1.L$1 = (ClockSizeSetting) obj2;
        return keyguardPreviewInteractor$previewClockSize$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClockSizeSetting clockSizeSetting = (ClockSizeSetting) this.L$0;
        ClockSizeSetting clockSizeSetting2 = (ClockSizeSetting) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return clockSizeSetting == null ? clockSizeSetting2 : clockSizeSetting;
    }
}
