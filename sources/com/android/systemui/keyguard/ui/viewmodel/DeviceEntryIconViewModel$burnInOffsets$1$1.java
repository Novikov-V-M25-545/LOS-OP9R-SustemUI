package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryIconViewModel$burnInOffsets$1$1 extends SuspendLambda implements Function4 {
    final /* synthetic */ ShadeInteractor $shadeInteractor;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardState.values().length];
            try {
                KeyguardState.Companion companion = KeyguardState.Companion;
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KeyguardState.Companion companion2 = KeyguardState.Companion;
                iArr[6] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewModel$burnInOffsets$1$1(ShadeInteractor shadeInteractor, Continuation continuation) {
        super(4, continuation);
        this.$shadeInteractor = shadeInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        DeviceEntryIconViewModel$burnInOffsets$1$1 deviceEntryIconViewModel$burnInOffsets$1$1 = new DeviceEntryIconViewModel$burnInOffsets$1$1(this.$shadeInteractor, (Continuation) obj4);
        deviceEntryIconViewModel$burnInOffsets$1$1.L$0 = (TransitionStep) obj;
        deviceEntryIconViewModel$burnInOffsets$1$1.L$1 = (BurnInOffsets) obj2;
        deviceEntryIconViewModel$burnInOffsets$1$1.L$2 = (BurnInOffsets) obj3;
        return deviceEntryIconViewModel$burnInOffsets$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransitionStep transitionStep = (TransitionStep) this.L$0;
        BurnInOffsets burnInOffsets = (BurnInOffsets) this.L$1;
        BurnInOffsets burnInOffsets2 = (BurnInOffsets) this.L$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) ((ShadeInteractorImpl) this.$shadeInteractor).isAnyFullyExpanded.$$delegate_0.getValue()).booleanValue();
        KeyguardState keyguardState = transitionStep.to;
        KeyguardState keyguardState2 = transitionStep.from;
        KeyguardState keyguardState3 = KeyguardState.AOD;
        if (keyguardState == keyguardState3) {
            int iOrdinal = keyguardState2.ordinal();
            if (iOrdinal != 4 && (iOrdinal != 6 || zBooleanValue)) {
                return burnInOffsets2;
            }
        } else {
            if (keyguardState2 != keyguardState3) {
                return new BurnInOffsets(0, 0, 0.0f);
            }
            if (WhenMappings.$EnumSwitchMapping$0[keyguardState.ordinal()] != 2) {
                return new BurnInOffsets(0, 0, 0.0f);
            }
        }
        return burnInOffsets;
    }
}
