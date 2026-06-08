package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.systemui.keyguard.shared.model.KeyguardSurfaceBehindModel;
import com.android.systemui.shade.data.repository.FlingInfo;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardSurfaceBehindInteractor$viewParams$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ Context $context;
    final /* synthetic */ Lazy $inWindowLauncherUnlockAnimationInteractor;
    final /* synthetic */ SwipeToDismissInteractor $swipeToDismissInteractor;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardSurfaceBehindInteractor$viewParams$1(Lazy lazy, Context context, SwipeToDismissInteractor swipeToDismissInteractor, Continuation continuation) {
        super(4, continuation);
        this.$inWindowLauncherUnlockAnimationInteractor = lazy;
        this.$context = context;
        this.$swipeToDismissInteractor = swipeToDismissInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        KeyguardSurfaceBehindInteractor$viewParams$1 keyguardSurfaceBehindInteractor$viewParams$1 = new KeyguardSurfaceBehindInteractor$viewParams$1(this.$inWindowLauncherUnlockAnimationInteractor, this.$context, this.$swipeToDismissInteractor, (Continuation) obj4);
        keyguardSurfaceBehindInteractor$viewParams$1.Z$0 = zBooleanValue;
        keyguardSurfaceBehindInteractor$viewParams$1.Z$1 = zBooleanValue2;
        keyguardSurfaceBehindInteractor$viewParams$1.Z$2 = zBooleanValue3;
        return keyguardSurfaceBehindInteractor$viewParams$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return new KeyguardSurfaceBehindModel(z2 ? 1.0f : 0.0f, 30);
        }
        if (z3) {
            return new KeyguardSurfaceBehindModel(0.0f, 30);
        }
        if (((Boolean) ((InWindowLauncherUnlockAnimationInteractor) this.$inWindowLauncherUnlockAnimationInteractor.get()).repository.isLauncherUnderneath.getValue()).booleanValue()) {
            return new KeyguardSurfaceBehindModel(1.0f, 30);
        }
        float f = (int) (200 * this.$context.getResources().getDisplayMetrics().density);
        FlingInfo flingInfo = (FlingInfo) this.$swipeToDismissInteractor.dismissFling.$$delegate_0.getValue();
        return new KeyguardSurfaceBehindModel(1.0f, 0.0f, f, flingInfo != null ? flingInfo.velocity : 0.0f);
    }
}
