package com.android.systemui.biometrics.ui.binder;

import android.view.inputmethod.InputMethodManager;
import android.widget.ImeAwareEditText;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.lifecycle.LifecycleOwner;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.ui.CredentialPasswordView;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialPasswordViewBinder$bind$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ CredentialView.Host $host;
    final /* synthetic */ InputMethodManager $imeManager;
    final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
    final /* synthetic */ ImeAwareEditText $passwordField;
    final /* synthetic */ boolean $requestFocusForInput;
    final /* synthetic */ CredentialPasswordView $view;
    final /* synthetic */ CredentialViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ InputMethodManager $imeManager;
        final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
        final /* synthetic */ ImeAwareEditText $passwordField;
        final /* synthetic */ CredentialPasswordView $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ InputMethodManager $imeManager;
            final /* synthetic */ CredentialPasswordView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00541 implements FlowCollector {
                public /* synthetic */ InputMethodManager $imeManager;
                public /* synthetic */ CredentialPasswordView $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    if (((BiometricPromptView) obj) != BiometricPromptView.CREDENTIAL) {
                        this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialPasswordView credentialPasswordView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$imeManager = inputMethodManager;
                this.$view = credentialPasswordView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$viewModel, this.$imeManager, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                StateFlowImpl stateFlowImpl = this.$viewModel.currentView;
                InputMethodManager inputMethodManager = this.$imeManager;
                CredentialPasswordView credentialPasswordView = this.$view;
                C00541 c00541 = new C00541();
                c00541.$imeManager = inputMethodManager;
                c00541.$view = credentialPasswordView;
                VarHandle.storeStoreFence();
                this.label = 1;
                stateFlowImpl.collect(c00541, this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ InputMethodManager $imeManager;
            final /* synthetic */ ImeAwareEditText $passwordField;
            final /* synthetic */ CredentialPasswordView $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Boolean bool = (Boolean) obj2;
                    bool.booleanValue();
                    return new Pair((byte[]) obj, bool);
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$2$4, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00554 implements FlowCollector {
                public /* synthetic */ CredentialView.Host $host;
                public /* synthetic */ InputMethodManager $imeManager;
                public /* synthetic */ ImeAwareEditText $passwordField;
                public /* synthetic */ CredentialPasswordView $view;
                public /* synthetic */ CredentialViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Pair pair = (Pair) obj;
                    byte[] bArr = (byte[]) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    Unit unit = Unit.INSTANCE;
                    if (bArr == null) {
                        this.$passwordField.setText("");
                        return unit;
                    }
                    this.$imeManager.hideSoftInputFromWindow(this.$view.getWindowToken(), 0);
                    ((AuthContainerView) this.$host).onCredentialMatched(zBooleanValue, bArr);
                    Object objEmit = this.$viewModel._validatedAttestation.emit(null, continuation);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (objEmit != coroutineSingletons) {
                        objEmit = unit;
                    }
                    return objEmit == coroutineSingletons ? objEmit : unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialPasswordView credentialPasswordView, CredentialView.Host host, ImeAwareEditText imeAwareEditText, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$imeManager = inputMethodManager;
                this.$view = credentialPasswordView;
                this.$host = host;
                this.$passwordField = imeAwareEditText;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(credentialViewModel.validatedAttestation, credentialViewModel.isCredentialAllowed, AnonymousClass3.INSTANCE);
                    InputMethodManager inputMethodManager = this.$imeManager;
                    CredentialPasswordView credentialPasswordView = this.$view;
                    CredentialView.Host host = this.$host;
                    CredentialViewModel credentialViewModel2 = this.$viewModel;
                    ImeAwareEditText imeAwareEditText = this.$passwordField;
                    C00554 c00554 = new C00554();
                    c00554.$imeManager = inputMethodManager;
                    c00554.$view = credentialPasswordView;
                    c00554.$host = host;
                    c00554.$viewModel = credentialViewModel2;
                    c00554.$passwordField = imeAwareEditText;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(c00554, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1$4$4, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00564 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnBackInvokedCallback $onBackInvokedCallback;
            final /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00564(OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackInvokedCallback onBackInvokedCallback, Continuation continuation) {
                super(2, continuation);
                this.$onBackInvokedDispatcher = onBackInvokedDispatcher;
                this.$onBackInvokedCallback = onBackInvokedCallback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00564(this.$onBackInvokedDispatcher, this.$onBackInvokedCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C00564) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                this.$onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackInvokedCallback);
                this.label = 1;
                DelayKt.awaitCancellation(this);
                return coroutineSingletons;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(CredentialPasswordView credentialPasswordView, CredentialViewModel credentialViewModel, InputMethodManager inputMethodManager, CredentialView.Host host, ImeAwareEditText imeAwareEditText, OnBackInvokedCallback onBackInvokedCallback, Continuation continuation) {
            super(2, continuation);
            this.$view = credentialPasswordView;
            this.$viewModel = credentialViewModel;
            this.$imeManager = inputMethodManager;
            this.$host = host;
            this.$passwordField = imeAwareEditText;
            this.$onBackInvokedCallback = onBackInvokedCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$view, this.$viewModel, this.$imeManager, this.$host, this.$passwordField, this.$onBackInvokedCallback, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass4.invokeSuspend(unit);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$viewModel, this.$imeManager, this.$view, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$imeManager, this.$view, this.$host, this.$passwordField, null), 7);
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.$view.findOnBackInvokedDispatcher();
            if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00564(onBackInvokedDispatcherFindOnBackInvokedDispatcher, this.$onBackInvokedCallback, null), 7);
                OnBackInvokedCallback onBackInvokedCallback = this.$onBackInvokedCallback;
                CredentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0 credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0 = new CredentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0();
                credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0.f$0 = onBackInvokedDispatcherFindOnBackInvokedDispatcher;
                credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0.f$1 = onBackInvokedCallback;
                VarHandle.storeStoreFence();
                ((JobSupport) jobLaunchTraced$default).invokeOnCompletion(credentialPasswordViewBinder$bind$1$4$$ExternalSyntheticLambda0);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialPasswordViewBinder$bind$1(CredentialViewModel credentialViewModel, ImeAwareEditText imeAwareEditText, boolean z, OnBackInvokedCallback onBackInvokedCallback, CredentialPasswordView credentialPasswordView, InputMethodManager inputMethodManager, CredentialView.Host host, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = credentialViewModel;
        this.$passwordField = imeAwareEditText;
        this.$requestFocusForInput = z;
        this.$onBackInvokedCallback = onBackInvokedCallback;
        this.$view = credentialPasswordView;
        this.$imeManager = inputMethodManager;
        this.$host = host;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CredentialPasswordViewBinder$bind$1 credentialPasswordViewBinder$bind$1 = new CredentialPasswordViewBinder$bind$1(this.$viewModel, this.$passwordField, this.$requestFocusForInput, this.$onBackInvokedCallback, this.$view, this.$imeManager, this.$host, (Continuation) obj3);
        credentialPasswordViewBinder$bind$1.L$0 = (LifecycleOwner) obj;
        return credentialPasswordViewBinder$bind$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x011c, code lost:
    
        if (androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle(r0, r14, r4, r13) != r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8 A[PHI: r2 r14
  0x00a8: PHI (r2v7 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) = 
  (r2v6 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel)
  (r2v14 com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel)
 binds: [B:29:0x00a5, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r14v14 java.lang.Object) = (r14v11 java.lang.Object), (r14v0 java.lang.Object) binds: [B:29:0x00a5, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.CredentialPasswordViewBinder$bind$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
