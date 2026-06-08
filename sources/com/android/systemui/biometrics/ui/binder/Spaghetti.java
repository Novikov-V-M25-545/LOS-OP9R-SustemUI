package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.shared.model.BiometricModalityKt;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Spaghetti {
    public Context applicationContext;
    public CoroutineScope applicationScope;
    public Callback legacyCallback;
    public List lockoutErrorStrings;
    public BiometricModalities modalities;
    public View view;
    public PromptViewModel viewModel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onAuthenticated();

        void onAuthenticatedAndConfirmed();

        void onButtonNegative();

        void onButtonTryAgain();

        void onContentViewMoreOptionsButtonPressed();

        void onError();

        void onFallbackOptionPressed(int i);

        void onPauseAuthentication();

        void onResumeAuthentication();

        void onStartDelayedFingerprintSensor();

        void onUseDeviceCredential();

        void onUserCanceled();
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationFailed$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BiometricModality $failedModality;
        final /* synthetic */ String $failureReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, BiometricModality biometricModality, Continuation continuation) {
            super(2, continuation);
            this.$failureReason = str;
            this.$failedModality = biometricModality;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new AnonymousClass1(this.$failureReason, this.$failedModality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Spaghetti spaghetti = Spaghetti.this;
                PromptViewModel promptViewModel = spaghetti.viewModel;
                String str = this.$failureReason;
                String strAccess$asDefaultHelpMessage = BiometricViewBinderKt.access$asDefaultHelpMessage(spaghetti.modalities, spaghetti.applicationContext);
                boolean hasFingerprint = Spaghetti.this.modalities.getHasFingerprint();
                Spaghetti spaghetti2 = Spaghetti.this;
                BiometricModality biometricModality = this.$failedModality;
                Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 = new Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0();
                spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0.f$0 = spaghetti2;
                spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0.f$1 = biometricModality;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (PromptViewModel.showTemporaryError$default(promptViewModel, str, strAccess$asDefaultHelpMessage, hasFingerprint, spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0, biometricModality, this, 16) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationSucceeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05881 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $modality;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Spaghetti this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05881(int i, Spaghetti spaghetti, Continuation continuation) {
            super(2, continuation);
            this.$modality = i;
            this.this$0 = spaghetti;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C05881(this.$modality, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r0 = r9.L$1
                java.lang.Integer r0 = (java.lang.Integer) r0
                java.lang.Object r9 = r9.L$0
                com.android.systemui.biometrics.shared.model.BiometricModality r9 = (com.android.systemui.biometrics.shared.model.BiometricModality) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto L7c
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1e:
                kotlin.ResultKt.throwOnFailure(r10)
                int r10 = r9.$modality
                com.android.systemui.biometrics.shared.model.BiometricModality r4 = com.android.systemui.biometrics.shared.model.BiometricModalityKt.asBiometricModality(r10)
                com.android.systemui.biometrics.ui.binder.Spaghetti r10 = r9.this$0
                r10.getClass()
                com.android.systemui.biometrics.shared.model.BiometricModality r1 = com.android.systemui.biometrics.shared.model.BiometricModality.Face
                r3 = 0
                if (r4 == r1) goto L32
                goto L52
            L32:
                com.android.systemui.biometrics.shared.model.BiometricModalities r1 = r10.modalities
                boolean r1 = r1.getHasUdfps()
                if (r1 == 0) goto L42
                r10 = 2131952128(0x7f130200, float:1.954069E38)
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                goto L53
            L42:
                com.android.systemui.biometrics.shared.model.BiometricModalities r10 = r10.modalities
                boolean r10 = r10.getHasSfps()
                if (r10 == 0) goto L52
                r10 = 2131952131(0x7f130203, float:1.9540696E38)
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
                goto L53
            L52:
                r10 = r3
            L53:
                com.android.systemui.biometrics.ui.binder.Spaghetti r1 = r9.this$0
                r5 = r3
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r3 = r1.viewModel
                if (r10 == 0) goto L66
                android.content.Context r1 = r1.applicationContext
                int r10 = r10.intValue()
                java.lang.String r10 = r1.getString(r10)
            L64:
                r7 = r10
                goto L69
            L66:
                java.lang.String r10 = ""
                goto L64
            L69:
                r7.getClass()
                r9.L$0 = r5
                r9.L$1 = r5
                r9.label = r2
                r5 = 500(0x1f4, double:2.47E-321)
                r8 = r9
                java.lang.Object r9 = r3.showAuthenticated(r4, r5, r7, r8)
                if (r9 != r0) goto L7c
                return r0
            L7c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.Spaghetti.C05881.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onError$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05891 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05891(String str, Continuation continuation) {
            super(2, continuation);
            this.$error = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new C05891(this.$error, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05891) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(2000, r10) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                kotlin.ResultKt.throwOnFailure(r13)
                r10 = r12
                goto L50
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                kotlin.ResultKt.throwOnFailure(r13)
                r10 = r12
                goto L45
            L1e:
                kotlin.ResultKt.throwOnFailure(r13)
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r4 = r13.viewModel
                java.lang.String r5 = r12.$error
                com.android.systemui.biometrics.shared.model.BiometricModalities r1 = r13.modalities
                android.content.Context r13 = r13.applicationContext
                java.lang.String r6 = com.android.systemui.biometrics.ui.binder.BiometricViewBinderKt.access$asDefaultHelpMessage(r1, r13)
                com.android.systemui.biometrics.ui.binder.Spaghetti r13 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.shared.model.BiometricModalities r13 = r13.modalities
                boolean r7 = r13.getHasFingerprint()
                r12.label = r3
                r8 = 0
                r9 = 0
                r11 = 56
                r10 = r12
                java.lang.Object r12 = com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.showTemporaryError$default(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r12 != r0) goto L45
                goto L4f
            L45:
                r10.label = r2
                r12 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r12, r10)
                if (r12 != r0) goto L50
            L4f:
                return r0
            L50:
                com.android.systemui.biometrics.ui.binder.Spaghetti r12 = com.android.systemui.biometrics.ui.binder.Spaghetti.this
                com.android.systemui.biometrics.ui.binder.Spaghetti$Callback r12 = r12.legacyCallback
                if (r12 == 0) goto L59
                r12.onError()
            L59:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.Spaghetti.C05891.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.Spaghetti$onHelp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05901 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $help;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05901(String str, Continuation continuation) {
            super(2, continuation);
            this.$help = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Spaghetti.this.new C05901(this.$help, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Spaghetti spaghetti = Spaghetti.this;
                PromptViewModel promptViewModel = spaghetti.viewModel;
                String str = this.$help;
                String strAccess$asDefaultHelpMessage = BiometricViewBinderKt.access$asDefaultHelpMessage(spaghetti.modalities, spaghetti.applicationContext);
                boolean hasFingerprint = Spaghetti.this.modalities.getHasFingerprint();
                this.label = 1;
                if (PromptViewModel.showTemporaryError$default(promptViewModel, str, strAccess$asDefaultHelpMessage, hasFingerprint, null, null, this, 40) == coroutineSingletons) {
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

    public final boolean ignoreUnsuccessfulEventsFrom(BiometricModality biometricModality, String str) {
        if (this.modalities.getHasFaceAndFingerprint() && biometricModality == BiometricModality.Face) {
            return (this.modalities.isFaceStrong() && this.lockoutErrorStrings.contains(str)) ? false : true;
        }
        return false;
    }

    public final void onAuthenticationFailed(int i, String str) {
        BiometricModality biometricModalityAsBiometricModality = BiometricModalityKt.asBiometricModality(i);
        this.viewModel.ensureFingerprintHasStarted(true);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(str, biometricModalityAsBiometricModality, null), 7);
    }

    public final void onAuthenticationSucceeded(int i) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C05881(i, this, null), 7);
    }

    public final void onError(int i, String str) {
        if (ignoreUnsuccessfulEventsFrom(BiometricModalityKt.asBiometricModality(i), str)) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C05891(str, null), 7);
    }

    public final void onHelp(int i, String str) {
        if (ignoreUnsuccessfulEventsFrom(BiometricModalityKt.asBiometricModality(i), "")) {
            return;
        }
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C05901(str, null), 7);
    }
}
