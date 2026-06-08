package com.android.systemui.biometrics.ui.viewmodel;

import android.graphics.Rect;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.ui.BiometricPromptLayoutState;
import com.android.systemui.biometrics.ui.PromptPosition;
import com.android.systemui.biometrics.ui.PromptSize;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$combine$4$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$special$$inlined$combine$4$3 promptViewModel$special$$inlined$combine$4$3 = new PromptViewModel$special$$inlined$combine$4$3(3, (Continuation) obj3);
        promptViewModel$special$$inlined$combine$4$3.L$0 = (FlowCollector) obj;
        promptViewModel$special$$inlined$combine$4$3.L$1 = (Object[]) obj2;
        return promptViewModel$special$$inlined$combine$4$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            Object obj7 = objArr[5];
            Pair pair = (Pair) objArr[6];
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            BiometricPromptLayoutState biometricPromptLayoutState = new BiometricPromptLayoutState();
            biometricPromptLayoutState.activeView = (BiometricPromptView) obj2;
            biometricPromptLayoutState.position = (PromptPosition) obj3;
            biometricPromptLayoutState.size = (PromptSize) obj4;
            biometricPromptLayoutState.hideSensorIcon = zBooleanValue;
            biometricPromptLayoutState.guidelineBounds = (Rect) obj6;
            biometricPromptLayoutState.iconPosition = (Rect) obj7;
            biometricPromptLayoutState.iconSize = pair;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(biometricPromptLayoutState, this) == coroutineSingletons) {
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
