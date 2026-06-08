package com.android.systemui.biometrics.ui.viewmodel;

import android.R;
import android.content.Context;
import android.hardware.biometrics.FallbackOption;
import com.android.systemui.biometrics.domain.model.BiometricPromptRequest;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.NegativeButtonState;
import com.android.systemui.biometrics.ui.PositiveButtonState;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel$special$$inlined$combine$2$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ PromptViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptViewModel$special$$inlined$combine$2$3(PromptViewModel promptViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promptViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$special$$inlined$combine$2$3 promptViewModel$special$$inlined$combine$2$3 = new PromptViewModel$special$$inlined$combine$2$3(this.this$0, (Continuation) obj3);
        promptViewModel$special$$inlined$combine$2$3.L$0 = (FlowCollector) obj;
        promptViewModel$special$$inlined$combine$2$3.L$1 = (Object[]) obj2;
        return promptViewModel$special$$inlined$combine$2$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        List list2;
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
            PositiveButtonState positiveButtonState = (PositiveButtonState) objArr[6];
            PromptKind promptKind = (PromptKind) obj7;
            BiometricPromptRequest.Biometric biometric = (BiometricPromptRequest.Biometric) obj6;
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            PromptAuthState promptAuthState = (PromptAuthState) obj3;
            PromptSize promptSize = (PromptSize) obj2;
            boolean z = ((!zBooleanValue2 || !zBooleanValue) ? zBooleanValue2 ? 1 : 0 : 2) + ((biometric == null || (list2 = biometric.fallbackOptions) == null) ? 0 : list2.size()) >= 2;
            boolean zIsSmall = PromptSizeKt.isSmall(promptSize);
            NegativeButtonState.Gone gone = NegativeButtonState.Gone.INSTANCE;
            Object cancel = gone;
            if (!zIsSmall) {
                if (promptAuthState.isAuthenticated) {
                    cancel = gone;
                    if (Intrinsics.areEqual(positiveButtonState, PositiveButtonState.Confirm.INSTANCE)) {
                        cancel = new NegativeButtonState.Cancel(this.this$0.context.getString(R.string.cancel));
                    }
                } else {
                    if ((biometric != null ? biometric.negativeButtonText : null) != null && !StringsKt.isBlank(biometric.negativeButtonText)) {
                        String str = biometric.negativeButtonText;
                        NegativeButtonState.SetNegative setNegative = new NegativeButtonState.SetNegative();
                        setNegative.text = str;
                        VarHandle.storeStoreFence();
                        cancel = setNegative;
                    } else if (z) {
                        String string = this.this$0.context.getString(com.android.wm.shell.R.string.biometric_dialog_fallback_button);
                        NegativeButtonState.FallbackOptions fallbackOptions = new NegativeButtonState.FallbackOptions();
                        fallbackOptions.text = string;
                        VarHandle.storeStoreFence();
                        cancel = fallbackOptions;
                    } else if (zBooleanValue2) {
                        Context context = this.this$0.context;
                        String string2 = Intrinsics.areEqual(promptKind, PromptKind.Pin.INSTANCE) ? context.getString(com.android.wm.shell.R.string.biometric_dialog_use_pin) : Intrinsics.areEqual(promptKind, PromptKind.Password.INSTANCE) ? context.getString(com.android.wm.shell.R.string.biometric_dialog_use_password) : Intrinsics.areEqual(promptKind, PromptKind.Pattern.INSTANCE) ? context.getString(com.android.wm.shell.R.string.biometric_dialog_use_pattern) : "";
                        NegativeButtonState.UseCredential useCredential = new NegativeButtonState.UseCredential();
                        useCredential.text = string2;
                        VarHandle.storeStoreFence();
                        cancel = useCredential;
                    } else {
                        if (((biometric == null || (list = biometric.fallbackOptions) == null) ? 0 : list.size()) == 1) {
                            biometric.getClass();
                            String string3 = ((FallbackOption) biometric.fallbackOptions.get(0)).getText().toString();
                            NegativeButtonState.SingleFallback singleFallback = new NegativeButtonState.SingleFallback();
                            singleFallback.text = string3;
                            VarHandle.storeStoreFence();
                            cancel = singleFallback;
                        } else {
                            cancel = new NegativeButtonState.Cancel(this.this$0.context.getString(R.string.cancel));
                        }
                    }
                }
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(cancel, this) == coroutineSingletons) {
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
