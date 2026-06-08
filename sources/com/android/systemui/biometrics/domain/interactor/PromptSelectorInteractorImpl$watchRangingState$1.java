package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.IIdentityCheckStateListener;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.shared.model.WatchRangingState;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptSelectorInteractorImpl$watchRangingState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PromptSelectorInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptSelectorInteractorImpl$watchRangingState$1(PromptSelectorInteractorImpl promptSelectorInteractorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = promptSelectorInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PromptSelectorInteractorImpl$watchRangingState$1 promptSelectorInteractorImpl$watchRangingState$1 = new PromptSelectorInteractorImpl$watchRangingState$1(this.this$0, continuation);
        promptSelectorInteractorImpl$watchRangingState$1.L$0 = obj;
        return promptSelectorInteractorImpl$watchRangingState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PromptSelectorInteractorImpl$watchRangingState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.this$0;
        final PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0 = new PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0();
        promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.f$0 = promptSelectorInteractorImpl;
        promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.f$1 = producerScope;
        VarHandle.storeStoreFence();
        IIdentityCheckStateListener iIdentityCheckStateListener = new IIdentityCheckStateListener.Stub() { // from class: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$watchRangingState$1$identityCheckStateListener$1
            public final void onWatchRangingStateChanged(int i2) {
                promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i2));
            }
        };
        WatchRangingState watchRangingState = WatchRangingState.WATCH_RANGING_IDLE;
        promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda0.invoke(new Integer(0));
        BiometricManager biometricManager = this.this$0.biometricManager;
        if (biometricManager != null) {
            biometricManager.registerIdentityCheckStateListener(iIdentityCheckStateListener);
        }
        PromptSelectorInteractorImpl promptSelectorInteractorImpl2 = this.this$0;
        PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 = new PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1();
        promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1.f$0 = promptSelectorInteractorImpl2;
        promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1.f$1 = iIdentityCheckStateListener;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(promptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1, this);
        return coroutineSingletons;
    }
}
