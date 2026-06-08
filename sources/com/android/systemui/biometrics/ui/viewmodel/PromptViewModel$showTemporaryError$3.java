package com.android.systemui.biometrics.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.ui.viewmodel.PromptMessage;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.google.android.msdl.data.model.MSDLToken;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptViewModel$showTemporaryError$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $authenticateAfterError;
    final /* synthetic */ BiometricModality $failedModality;
    final /* synthetic */ boolean $hapticFeedback;
    final /* synthetic */ String $message;
    final /* synthetic */ String $messageAfterError;
    final /* synthetic */ Function2 $suppressIf;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PromptViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showTemporaryError$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $authenticateAfterError;
        final /* synthetic */ String $messageAfterError;
        int label;
        final /* synthetic */ PromptViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PromptViewModel promptViewModel, boolean z, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = promptViewModel;
            this.$authenticateAfterError = z;
            this.$messageAfterError = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$authenticateAfterError, this.$messageAfterError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.this$0.messageDelay;
                this.label = 1;
                if (DelayKt.delay(j, this) != coroutineSingletons) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$authenticateAfterError) {
                PromptViewModel.showAuthenticating$default(this.this$0, this.$messageAfterError, 2);
                return unit;
            }
            PromptViewModel promptViewModel = this.this$0;
            String str = this.$messageAfterError;
            this.label = 2;
            promptViewModel.showHelp(str);
            return unit == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptViewModel$showTemporaryError$3(PromptViewModel promptViewModel, boolean z, BiometricModality biometricModality, Function2 function2, String str, boolean z2, String str2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = promptViewModel;
        this.$hapticFeedback = z;
        this.$failedModality = biometricModality;
        this.$suppressIf = function2;
        this.$message = str;
        this.$authenticateAfterError = z2;
        this.$messageAfterError = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PromptViewModel$showTemporaryError$3 promptViewModel$showTemporaryError$3 = new PromptViewModel$showTemporaryError$3(this.this$0, this.$hapticFeedback, this.$failedModality, this.$suppressIf, this.$message, this.$authenticateAfterError, this.$messageAfterError, continuation);
        promptViewModel$showTemporaryError$3.L$0 = obj;
        return promptViewModel$showTemporaryError$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PromptViewModel$showTemporaryError$3 promptViewModel$showTemporaryError$3 = (PromptViewModel$showTemporaryError$3) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        promptViewModel$showTemporaryError$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        boolean z = ((PromptAuthState) this.this$0._isAuthenticated.getValue()).isAuthenticated;
        Unit unit = Unit.INSTANCE;
        if (!z) {
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(this.$failedModality == BiometricModality.Face, this.this$0._canTryAgainNow, null);
            boolean zBooleanValue = ((Boolean) this.$suppressIf.invoke(this.this$0._message.getValue(), this.this$0.history)).booleanValue();
            PromptHistoryImpl promptHistoryImpl = this.this$0.history;
            BiometricModality biometricModality = this.$failedModality;
            promptHistoryImpl.getClass();
            if (biometricModality != BiometricModality.None) {
                promptHistoryImpl.failures.add(biometricModality);
            }
            if (!zBooleanValue) {
                StateFlowImpl stateFlowImpl = this.this$0._isAuthenticating;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                StateFlowImpl stateFlowImpl2 = this.this$0._isAuthenticated;
                PromptAuthState promptAuthState = new PromptAuthState(false, (BiometricModality) null, false, 14);
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, promptAuthState);
                StateFlowImpl stateFlowImpl3 = this.this$0._forceMediumSize;
                Boolean bool2 = Boolean.TRUE;
                stateFlowImpl3.getClass();
                stateFlowImpl3.updateState(null, bool2);
                StateFlowImpl stateFlowImpl4 = this.this$0._message;
                String str = this.$message;
                PromptMessage.Error error = new PromptMessage.Error();
                error.errorMessage = str;
                VarHandle.storeStoreFence();
                stateFlowImpl4.getClass();
                stateFlowImpl4.updateState(null, error);
                if (this.$hapticFeedback) {
                    PromptViewModel promptViewModel = this.this$0;
                    promptViewModel.getClass();
                    PromptViewModel.HapticsToPlay.MSDL msdl = new PromptViewModel.HapticsToPlay.MSDL(MSDLToken.FAILURE, promptViewModel.authInteractionProperties);
                    StateFlowImpl stateFlowImpl5 = promptViewModel._hapticsToPlay;
                    stateFlowImpl5.getClass();
                    stateFlowImpl5.updateState(null, msdl);
                }
                Job job = this.this$0.messageJob;
                if (job != null) {
                    job.cancel(null);
                }
                PromptViewModel promptViewModel2 = this.this$0;
                promptViewModel2.messageJob = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(promptViewModel2, this.$authenticateAfterError, this.$messageAfterError, null), 7);
                return unit;
            }
        } else if (((PromptAuthState) this.this$0._isAuthenticated.getValue()).needsUserConfirmation && this.$hapticFeedback) {
            PromptViewModel promptViewModel3 = this.this$0;
            promptViewModel3.getClass();
            PromptViewModel.HapticsToPlay.MSDL msdl2 = new PromptViewModel.HapticsToPlay.MSDL(MSDLToken.FAILURE, promptViewModel3.authInteractionProperties);
            StateFlowImpl stateFlowImpl6 = promptViewModel3._hapticsToPlay;
            stateFlowImpl6.getClass();
            stateFlowImpl6.updateState(null, msdl2);
            return unit;
        }
        return unit;
    }
}
