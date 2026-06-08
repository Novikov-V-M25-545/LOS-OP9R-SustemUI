package com.android.systemui.biometrics.ui.binder;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.hardware.face.FaceManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.NegativeButtonState;
import com.android.systemui.biometrics.ui.PositiveButtonState;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.biometrics.ui.viewmodel.PromptMessage;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ AccessibilityManager $accessibilityManager;
        final /* synthetic */ Spaghetti $adapter;
        final /* synthetic */ View $backgroundView;
        final /* synthetic */ Ref$BooleanRef $boundSize;
        final /* synthetic */ Button $cancelButton;
        final /* synthetic */ Button $confirmationButton;
        final /* synthetic */ Button $credentialFallbackButton;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ TextView $descriptionView;
        final /* synthetic */ Button $fallbackButton;
        final /* synthetic */ LottieAnimationView $iconView;
        final /* synthetic */ TextView $indicatorMessageView;
        final /* synthetic */ Animator.AnimatorListener $jankListener;
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ TextView $logoDescriptionView;
        final /* synthetic */ ImageView $logoView;
        final /* synthetic */ MSDLPlayer $msdlPlayer;
        final /* synthetic */ Button $negativeButton;
        final /* synthetic */ Button $retryButton;
        final /* synthetic */ TextView $subtitleView;
        final /* synthetic */ int $textColorError;
        final /* synthetic */ int $textColorHint;
        final /* synthetic */ TextView $titleView;
        final /* synthetic */ UdfpsAccessibilityOverlay $udfpsGuidanceView;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ View $view;
        final /* synthetic */ PromptViewModel $viewModel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements View.OnClickListener {
            public /* synthetic */ Spaghetti.Callback $legacyCallback;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$legacyCallback.onUserCanceled();
                        break;
                    case 1:
                        this.$legacyCallback.onButtonNegative();
                        break;
                    default:
                        this.$legacyCallback.onFallbackOptionPressed(0);
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class ViewOnClickListenerC00482 implements View.OnClickListener {
            public /* synthetic */ Spaghetti.Callback $legacyCallback;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PromptViewModel $viewModel;

            public /* synthetic */ ViewOnClickListenerC00482(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.onSwitchToCredential();
                        this.$legacyCallback.onUseDeviceCredential();
                        break;
                    case 1:
                        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.$viewModel.promptSelectorInteractor;
                        StateFlowImpl stateFlowImpl = promptSelectorInteractorImpl._currentView;
                        BiometricPromptView biometricPromptView = BiometricPromptView.FALLBACK;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, biometricPromptView);
                        promptSelectorInteractorImpl.logEvent(3);
                        this.$legacyCallback.onPauseAuthentication();
                        break;
                    default:
                        PromptViewModel.showAuthenticating$default(this.$viewModel, null, 1);
                        this.$legacyCallback.onButtonTryAgain();
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass4 implements View.OnClickListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PromptViewModel $viewModel;

            public /* synthetic */ AnonymousClass4(int i) {
                this.$r8$classId = i;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$viewModel.confirmAuthenticated();
                        break;
                    default:
                        this.$viewModel.confirmAuthenticated();
                        break;
                }
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ LottieAnimationView $iconView;
            final /* synthetic */ PromptViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$6$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ Object $iconView;
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ Object $viewModel;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object value;
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            if (!((Boolean) obj).booleanValue()) {
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.$iconView;
                                RepeatWhenAttachedKt.repeatWhenAttached$default(lottieAnimationView, null, new PromptIconViewBinder$bind$1(((PromptViewModel) this.$viewModel).getIconViewModel(), lottieAnimationView, null), 3);
                            }
                            return unit;
                        case 1:
                            FingerprintStartMode fingerprintStartMode = (FingerprintStartMode) obj;
                            if (((FingerprintStartMode) this.$iconView) == FingerprintStartMode.Pending && fingerprintStartMode == FingerprintStartMode.Delayed) {
                                ((Spaghetti.Callback) this.$viewModel).onStartDelayedFingerprintSensor();
                            }
                            return unit;
                        case 2:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            View view = (View) this.$iconView;
                            Spaghetti.Callback callback = (Spaghetti.Callback) this.$viewModel;
                            BiometricViewBinder$bind$2$8$1$2$1 biometricViewBinder$bind$2$8$1$2$1 = new BiometricViewBinder$bind$2$8$1$2$1();
                            biometricViewBinder$bind$2$8$1$2$1.$dismissOnClick = zBooleanValue;
                            biometricViewBinder$bind$2$8$1$2$1.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            view.setOnClickListener(biometricViewBinder$bind$2$8$1$2$1);
                            return unit;
                        case 3:
                            PromptViewModel.HapticsToPlay hapticsToPlay = (PromptViewModel.HapticsToPlay) obj;
                            if (hapticsToPlay instanceof PromptViewModel.HapticsToPlay.MSDL) {
                                PromptViewModel.HapticsToPlay.MSDL msdl = (PromptViewModel.HapticsToPlay.MSDL) hapticsToPlay;
                                ((MSDLPlayer) this.$iconView).playToken(msdl.token, msdl.properties);
                            } else if (!(hapticsToPlay instanceof PromptViewModel.HapticsToPlay.None)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            StateFlowImpl stateFlowImpl = ((PromptViewModel) this.$viewModel)._hapticsToPlay;
                            do {
                                value = stateFlowImpl.getValue();
                            } while (!stateFlowImpl.compareAndSet(value, PromptViewModel.HapticsToPlay.None.INSTANCE));
                            return unit;
                        default:
                            PositiveButtonState positiveButtonState = (PositiveButtonState) obj;
                            if (positiveButtonState instanceof PositiveButtonState.Confirm) {
                                ((Button) this.$iconView).setVisibility(0);
                                ((Button) this.$viewModel).setVisibility(8);
                            } else if (positiveButtonState instanceof PositiveButtonState.TryAgain) {
                                ((Button) this.$iconView).setVisibility(8);
                                ((Button) this.$viewModel).setVisibility(0);
                            } else {
                                if (!(positiveButtonState instanceof PositiveButtonState.Gone)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ((Button) this.$iconView).setVisibility(8);
                                ((Button) this.$viewModel).setVisibility(8);
                            }
                            return unit;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(PromptViewModel promptViewModel, LottieAnimationView lottieAnimationView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$iconView = lottieAnimationView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$viewModel, this.$iconView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PromptViewModel promptViewModel = this.$viewModel;
                    Flow flow = promptViewModel.hideSensorIcon;
                    LottieAnimationView lottieAnimationView = this.$iconView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$iconView = lottieAnimationView;
                    anonymousClass1.$viewModel = promptViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ PromptViewModel $viewModel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$legacyCallback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$viewModel, this.$legacyCallback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
            
                if (r1.$$delegate_0.collect(r4, r6) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r6.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r3) goto L1c
                    if (r1 != r2) goto L14
                    java.lang.Object r6 = r6.L$0
                    com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode r6 = (com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode) r6
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L52
                L14:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L30
                L20:
                    kotlin.ResultKt.throwOnFailure(r7)
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r7 = r6.$viewModel
                    kotlinx.coroutines.flow.ReadonlyStateFlow r7 = r7.fingerprintStartMode
                    r6.label = r3
                    java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r6, r7)
                    if (r7 != r0) goto L30
                    goto L51
                L30:
                    com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode r7 = (com.android.systemui.biometrics.ui.viewmodel.FingerprintStartMode) r7
                    com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r1 = r6.$viewModel
                    kotlinx.coroutines.flow.ReadonlyStateFlow r1 = r1.fingerprintStartMode
                    com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$6$1 r4 = new com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$6$1
                    com.android.systemui.biometrics.ui.binder.Spaghetti$Callback r5 = r6.$legacyCallback
                    r4.<init>(r3)
                    r4.$iconView = r7
                    r4.$viewModel = r5
                    java.lang.invoke.VarHandle.storeStoreFence()
                    r7 = 0
                    r6.L$0 = r7
                    r6.label = r2
                    kotlinx.coroutines.flow.StateFlow r7 = r1.$$delegate_0
                    java.lang.Object r6 = r7.collect(r4, r6)
                    if (r6 != r0) goto L52
                L51:
                    return r0
                L52:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.BiometricViewBinder.AnonymousClass2.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            final /* synthetic */ AccessibilityManager $accessibilityManager;
            final /* synthetic */ View $backgroundView;
            final /* synthetic */ Button $cancelButton;
            final /* synthetic */ Button $confirmationButton;
            final /* synthetic */ Button $credentialFallbackButton;
            final /* synthetic */ Button $fallbackButton;
            final /* synthetic */ LottieAnimationView $iconView;
            final /* synthetic */ TextView $indicatorMessageView;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ MSDLPlayer $msdlPlayer;
            final /* synthetic */ Button $negativeButton;
            final /* synthetic */ Button $retryButton;
            final /* synthetic */ TextView $subtitleView;
            final /* synthetic */ int $textColorError;
            final /* synthetic */ int $textColorHint;
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ View $view;
            final /* synthetic */ PromptViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $backgroundView;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C00491 extends SuspendLambda implements Function3 {
                    /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        C00491 c00491 = new C00491(3, (Continuation) obj3);
                        c00491.L$0 = (PromptAuthState) obj;
                        c00491.L$1 = (PromptSize) obj2;
                        return c00491.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
                        PromptSize promptSize = (PromptSize) this.L$1;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        boolean z = false;
                        if (!promptAuthState.isAuthenticated && promptSize != PromptSize.SMALL && promptSize != PromptSize.LARGE) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(PromptViewModel promptViewModel, View view, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$backgroundView = view;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(this.$viewModel, this.$backgroundView, this.$legacyCallback, continuation);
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
                        PromptViewModel promptViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(promptViewModel.isAuthenticated, promptViewModel.size, new C00491(3, null));
                        View view = this.$backgroundView;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass6.AnonymousClass1 anonymousClass1 = new AnonymousClass6.AnonymousClass1(2);
                        anonymousClass1.$iconView = view;
                        anonymousClass1.$viewModel = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$15, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass15 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ LottieAnimationView $iconView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$15$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ AccessibilityManager $accessibilityManager;
                    public /* synthetic */ LottieAnimationView $iconView;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ PromptViewModel $viewModel;

                    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$15$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class ViewOnTouchListenerC00501 implements View.OnTouchListener {
                        public /* synthetic */ PromptViewModel $viewModel;

                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            PromptViewModel promptViewModel = this.$viewModel;
                            StateFlowImpl stateFlowImpl = promptViewModel._isOverlayTouched;
                            if (motionEvent.getActionMasked() == 0) {
                                Boolean bool = Boolean.TRUE;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, bool);
                                if (((PromptAuthState) promptViewModel._isAuthenticated.getValue()).needsUserConfirmation) {
                                    promptViewModel.confirmAuthenticated();
                                }
                                return true;
                            }
                            if (motionEvent.getActionMasked() != 1) {
                                return false;
                            }
                            Boolean bool2 = Boolean.FALSE;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool2);
                            return false;
                        }
                    }

                    public /* synthetic */ AnonymousClass1(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                LottieAnimationView lottieAnimationView = this.$iconView;
                                if (zBooleanValue && !this.$accessibilityManager.isEnabled()) {
                                    PromptViewModel promptViewModel = this.$viewModel;
                                    ViewOnTouchListenerC00501 viewOnTouchListenerC00501 = new ViewOnTouchListenerC00501();
                                    viewOnTouchListenerC00501.$viewModel = promptViewModel;
                                    VarHandle.storeStoreFence();
                                    lottieAnimationView.setOnTouchListener(viewOnTouchListenerC00501);
                                } else {
                                    lottieAnimationView.setOnTouchListener(null);
                                }
                                break;
                            default:
                                Pair pair = (Pair) obj;
                                boolean zBooleanValue2 = ((Boolean) pair.component1()).booleanValue();
                                PromptAuthState promptAuthState = (PromptAuthState) pair.component2();
                                if (this.$accessibilityManager.isEnabled() && zBooleanValue2 && promptAuthState.isAuthenticated) {
                                    LottieAnimationView lottieAnimationView2 = this.$iconView;
                                    PromptViewModel promptViewModel2 = this.$viewModel;
                                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(1);
                                    anonymousClass4.$viewModel = promptViewModel2;
                                    VarHandle.storeStoreFence();
                                    lottieAnimationView2.setOnClickListener(anonymousClass4);
                                }
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass15(PromptViewModel promptViewModel, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$accessibilityManager = accessibilityManager;
                    this.$iconView = lottieAnimationView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass15(this.$viewModel, this.$accessibilityManager, this.$iconView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PromptViewModel promptViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = promptViewModel.isIconConfirmButton;
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        LottieAnimationView lottieAnimationView = this.$iconView;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                        anonymousClass1.$accessibilityManager = accessibilityManager;
                        anonymousClass1.$iconView = lottieAnimationView;
                        anonymousClass1.$viewModel = promptViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$16, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass16 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ LottieAnimationView $iconView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$16$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        return new Pair(bool, (PromptAuthState) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass16(PromptViewModel promptViewModel, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$accessibilityManager = accessibilityManager;
                    this.$iconView = lottieAnimationView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass16(this.$viewModel, this.$accessibilityManager, this.$iconView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass16) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PromptViewModel promptViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(promptViewModel.isIconConfirmButton, promptViewModel.isAuthenticated, AnonymousClass3.INSTANCE);
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        LottieAnimationView lottieAnimationView = this.$iconView;
                        PromptViewModel promptViewModel2 = this.$viewModel;
                        AnonymousClass15.AnonymousClass1 anonymousClass1 = new AnonymousClass15.AnonymousClass1(i2);
                        anonymousClass1.$accessibilityManager = accessibilityManager;
                        anonymousClass1.$iconView = lottieAnimationView;
                        anonymousClass1.$viewModel = promptViewModel2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$17, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass17 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $backgroundView;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ TextView $subtitleView;
                final /* synthetic */ PromptViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$17$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ CoroutineScope $$this$launch;
                    public /* synthetic */ View $backgroundView;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ TextView $subtitleView;

                    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$17$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C00511 extends SuspendLambda implements Function2 {
                        final /* synthetic */ PromptAuthState $authState;
                        final /* synthetic */ Spaghetti.Callback $legacyCallback;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C00511(PromptAuthState promptAuthState, Spaghetti.Callback callback, Continuation continuation) {
                            super(2, continuation);
                            this.$authState = promptAuthState;
                            this.$legacyCallback = callback;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C00511(this.$authState, this.$legacyCallback, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C00511) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                long j = this.$authState.delay;
                                this.label = 1;
                                if (DelayKt.delay(j, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            if (this.$authState.isAuthenticatedAndExplicitlyConfirmed()) {
                                this.$legacyCallback.onAuthenticatedAndConfirmed();
                            } else {
                                this.$legacyCallback.onAuthenticated();
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        PromptAuthState promptAuthState = (PromptAuthState) obj;
                        if (promptAuthState.isAuthenticated) {
                            this.$subtitleView.setImportantForAccessibility(2);
                            this.$backgroundView.setOnClickListener(null);
                            this.$backgroundView.setImportantForAccessibility(2);
                        }
                        if (promptAuthState.isAuthenticated && !promptAuthState.needsUserConfirmation) {
                            CoroutineTracingKt.launchTraced$default(this.$$this$launch, null, null, null, new C00511(promptAuthState, this.$legacyCallback, null), 7);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass17(PromptViewModel promptViewModel, TextView textView, View view, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$subtitleView = textView;
                    this.$backgroundView = view;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass17 anonymousClass17 = new AnonymousClass17(this.$viewModel, this.$subtitleView, this.$backgroundView, this.$legacyCallback, continuation);
                    anonymousClass17.L$0 = obj;
                    return anonymousClass17;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass17) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.isAuthenticated;
                        TextView textView = this.$subtitleView;
                        View view = this.$backgroundView;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$subtitleView = textView;
                        anonymousClass1.$backgroundView = view;
                        anonymousClass1.$$this$launch = coroutineScope;
                        anonymousClass1.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.L$0 = null;
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$18, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass18 extends SuspendLambda implements Function2 {
                final /* synthetic */ AccessibilityManager $accessibilityManager;
                final /* synthetic */ TextView $indicatorMessageView;
                final /* synthetic */ int $textColorError;
                final /* synthetic */ int $textColorHint;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$18$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ AccessibilityManager $accessibilityManager;
                    public /* synthetic */ TextView $indicatorMessageView;
                    public /* synthetic */ int $textColorError;
                    public /* synthetic */ int $textColorHint;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        PromptMessage promptMessage = (PromptMessage) obj;
                        boolean z = promptMessage instanceof PromptMessage.Error;
                        TextView textView = this.$indicatorMessageView;
                        promptMessage.getClass();
                        textView.setText(promptMessage instanceof PromptMessage.Error ? ((PromptMessage.Error) promptMessage).errorMessage : promptMessage instanceof PromptMessage.Help ? ((PromptMessage.Help) promptMessage).helpMessage : "");
                        this.$indicatorMessageView.setTextColor(z ? this.$textColorError : this.$textColorHint);
                        this.$indicatorMessageView.setSelected((this.$accessibilityManager.isEnabled() && this.$accessibilityManager.isTouchExplorationEnabled()) ? false : true);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass18(PromptViewModel promptViewModel, TextView textView, int i, int i2, AccessibilityManager accessibilityManager, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$indicatorMessageView = textView;
                    this.$textColorError = i;
                    this.$textColorHint = i2;
                    this.$accessibilityManager = accessibilityManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass18(this.$viewModel, this.$indicatorMessageView, this.$textColorError, this.$textColorHint, this.$accessibilityManager, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass18) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.message;
                        TextView textView = this.$indicatorMessageView;
                        int i2 = this.$textColorError;
                        int i3 = this.$textColorHint;
                        AccessibilityManager accessibilityManager = this.$accessibilityManager;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$indicatorMessageView = textView;
                        anonymousClass1.$textColorError = i2;
                        anonymousClass1.$textColorHint = i3;
                        anonymousClass1.$accessibilityManager = accessibilityManager;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$19, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass19 extends SuspendLambda implements Function2 {
                final /* synthetic */ MSDLPlayer $msdlPlayer;
                final /* synthetic */ VibratorHelper $vibratorHelper;
                final /* synthetic */ View $view;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass19(PromptViewModel promptViewModel, VibratorHelper vibratorHelper, View view, MSDLPlayer mSDLPlayer, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$vibratorHelper = vibratorHelper;
                    this.$view = view;
                    this.$msdlPlayer = mSDLPlayer;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass19(this.$viewModel, this.$vibratorHelper, this.$view, this.$msdlPlayer, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass19) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PromptViewModel promptViewModel = this.$viewModel;
                        ReadonlyStateFlow readonlyStateFlow = promptViewModel.hapticsToPlay;
                        MSDLPlayer mSDLPlayer = this.$msdlPlayer;
                        AnonymousClass6.AnonymousClass1 anonymousClass1 = new AnonymousClass6.AnonymousClass1(3);
                        anonymousClass1.$iconView = mSDLPlayer;
                        anonymousClass1.$viewModel = promptViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00522 extends SuspendLambda implements Function2 {
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ Object $legacyCallback;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ AnonymousClass1(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                if (((Boolean) obj).booleanValue()) {
                                    ((Spaghetti.Callback) this.$legacyCallback).onUserCanceled();
                                }
                                break;
                            case 1:
                                Pair pair = (Pair) obj;
                                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                                if (zBooleanValue && zBooleanValue2) {
                                    ((Spaghetti.Callback) this.$legacyCallback).onButtonTryAgain();
                                }
                                break;
                            default:
                                ((TextView) this.$legacyCallback).setVisibility(((Boolean) obj).booleanValue() ? 0 : 4);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00522(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00522(this.$viewModel, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((C00522) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$viewModel.isShadeInteracted;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                        anonymousClass1.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$20, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass20 extends SuspendLambda implements Function2 {
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$20$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
                    public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                    public AnonymousClass3() {
                        super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        Boolean bool2 = (Boolean) obj2;
                        bool2.booleanValue();
                        return new Pair(bool, bool2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass20(PromptViewModel promptViewModel, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass20(this.$viewModel, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass20) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        PromptViewModel promptViewModel = this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(promptViewModel.canTryAgainNow, promptViewModel.hasFingerOnSensor, AnonymousClass3.INSTANCE);
                        Spaghetti.Callback callback = this.$legacyCallback;
                        C00522.AnonymousClass1 anonymousClass1 = new C00522.AnonymousClass1(i2);
                        anonymousClass1.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ TextView $indicatorMessageView;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(PromptViewModel promptViewModel, TextView textView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$indicatorMessageView = textView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.$viewModel, this.$indicatorMessageView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = this.$viewModel.isIndicatorMessageVisible;
                        TextView textView = this.$indicatorMessageView;
                        C00522.AnonymousClass1 anonymousClass1 = new C00522.AnonymousClass1(2);
                        anonymousClass1.$legacyCallback = textView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $confirmationButton;
                final /* synthetic */ Button $retryButton;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(PromptViewModel promptViewModel, Button button, Button button2, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$confirmationButton = button;
                    this.$retryButton = button2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.$viewModel, this.$confirmationButton, this.$retryButton, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.positiveButtonState;
                        Button button = this.$confirmationButton;
                        Button button2 = this.$retryButton;
                        AnonymousClass6.AnonymousClass1 anonymousClass1 = new AnonymousClass6.AnonymousClass1(4);
                        anonymousClass1.$iconView = button;
                        anonymousClass1.$viewModel = button2;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ Button $cancelButton;
                final /* synthetic */ Button $credentialFallbackButton;
                final /* synthetic */ Button $fallbackButton;
                final /* synthetic */ Spaghetti.Callback $legacyCallback;
                final /* synthetic */ Button $negativeButton;
                final /* synthetic */ PromptViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$2$8$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass1 implements FlowCollector {
                    public /* synthetic */ Button $cancelButton;
                    public /* synthetic */ Button $credentialFallbackButton;
                    public /* synthetic */ Button $fallbackButton;
                    public /* synthetic */ Spaghetti.Callback $legacyCallback;
                    public /* synthetic */ Button $negativeButton;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        NegativeButtonState negativeButtonState = (NegativeButtonState) obj;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        this.$negativeButton.setVisibility(8);
                        this.$cancelButton.setVisibility(8);
                        this.$credentialFallbackButton.setVisibility(8);
                        this.$fallbackButton.setVisibility(8);
                        if (negativeButtonState instanceof NegativeButtonState.Cancel) {
                            this.$cancelButton.setText(((NegativeButtonState.Cancel) negativeButtonState).text);
                            this.$cancelButton.setVisibility(0);
                        } else if (negativeButtonState instanceof NegativeButtonState.SetNegative) {
                            this.$negativeButton.setText(((NegativeButtonState.SetNegative) negativeButtonState).text);
                            this.$negativeButton.setVisibility(0);
                            Button button = this.$negativeButton;
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                            anonymousClass1.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            button.setOnClickListener(anonymousClass1);
                        } else if (negativeButtonState instanceof NegativeButtonState.SingleFallback) {
                            this.$negativeButton.setText(((NegativeButtonState.SingleFallback) negativeButtonState).text);
                            this.$negativeButton.setVisibility(0);
                            Button button2 = this.$negativeButton;
                            AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
                            anonymousClass12.$legacyCallback = callback;
                            VarHandle.storeStoreFence();
                            button2.setOnClickListener(anonymousClass12);
                        } else if (negativeButtonState instanceof NegativeButtonState.UseCredential) {
                            this.$credentialFallbackButton.setText(((NegativeButtonState.UseCredential) negativeButtonState).text);
                            this.$credentialFallbackButton.setVisibility(0);
                        } else if (negativeButtonState instanceof NegativeButtonState.FallbackOptions) {
                            this.$fallbackButton.setText(((NegativeButtonState.FallbackOptions) negativeButtonState).text);
                            this.$fallbackButton.setVisibility(0);
                        } else {
                            if (!(negativeButtonState instanceof NegativeButtonState.Gone)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.$negativeButton.setVisibility(8);
                            this.$cancelButton.setVisibility(8);
                            this.$credentialFallbackButton.setVisibility(8);
                            this.$fallbackButton.setVisibility(8);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(PromptViewModel promptViewModel, Button button, Button button2, Button button3, Button button4, Spaghetti.Callback callback, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = promptViewModel;
                    this.$negativeButton = button;
                    this.$cancelButton = button2;
                    this.$credentialFallbackButton = button3;
                    this.$fallbackButton = button4;
                    this.$legacyCallback = callback;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$legacyCallback, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = this.$viewModel.negativeButtonState;
                        Button button = this.$negativeButton;
                        Button button2 = this.$cancelButton;
                        Button button3 = this.$credentialFallbackButton;
                        Button button4 = this.$fallbackButton;
                        Spaghetti.Callback callback = this.$legacyCallback;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$negativeButton = button;
                        anonymousClass1.$cancelButton = button2;
                        anonymousClass1.$credentialFallbackButton = button3;
                        anonymousClass1.$fallbackButton = button4;
                        anonymousClass1.$legacyCallback = callback;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(PromptViewModel promptViewModel, View view, Spaghetti.Callback callback, TextView textView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, View view2, AccessibilityManager accessibilityManager, LottieAnimationView lottieAnimationView, TextView textView2, int i, int i2, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = promptViewModel;
                this.$backgroundView = view;
                this.$legacyCallback = callback;
                this.$indicatorMessageView = textView;
                this.$confirmationButton = button;
                this.$retryButton = button2;
                this.$negativeButton = button3;
                this.$cancelButton = button4;
                this.$credentialFallbackButton = button5;
                this.$fallbackButton = button6;
                this.$view = view2;
                this.$accessibilityManager = accessibilityManager;
                this.$iconView = lottieAnimationView;
                this.$subtitleView = textView2;
                this.$textColorError = i;
                this.$textColorHint = i2;
                this.$vibratorHelper = vibratorHelper;
                this.$msdlPlayer = mSDLPlayer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$viewModel, this.$backgroundView, this.$legacyCallback, this.$indicatorMessageView, this.$confirmationButton, this.$retryButton, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$view, this.$accessibilityManager, this.$iconView, this.$subtitleView, this.$textColorError, this.$textColorHint, this.$vibratorHelper, this.$msdlPlayer, continuation);
                anonymousClass8.L$0 = obj;
                return anonymousClass8;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass8 anonymousClass8 = (AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass8.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$viewModel, this.$backgroundView, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00522(this.$viewModel, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$indicatorMessageView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$confirmationButton, this.$retryButton, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$negativeButton, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass15(this.$viewModel, this.$accessibilityManager, this.$iconView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass16(this.$viewModel, this.$accessibilityManager, this.$iconView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass17(this.$viewModel, this.$subtitleView, this.$backgroundView, this.$legacyCallback, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass18(this.$viewModel, this.$indicatorMessageView, this.$textColorError, this.$textColorHint, this.$accessibilityManager, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass19(this.$viewModel, this.$vibratorHelper, this.$view, this.$msdlPlayer, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass20(this.$viewModel, this.$legacyCallback, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PromptViewModel promptViewModel, View view, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, UdfpsAccessibilityOverlay udfpsAccessibilityOverlay, LinearLayout linearLayout, Spaghetti.Callback callback, Button button, Button button2, Button button3, Button button4, Button button5, Spaghetti spaghetti, Ref$BooleanRef ref$BooleanRef, Animator.AnimatorListener animatorListener, LottieAnimationView lottieAnimationView, View view2, TextView textView5, Button button6, AccessibilityManager accessibilityManager, int i, int i2, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = promptViewModel;
            this.$view = view;
            this.$logoView = imageView;
            this.$logoDescriptionView = textView;
            this.$titleView = textView2;
            this.$subtitleView = textView3;
            this.$descriptionView = textView4;
            this.$udfpsGuidanceView = udfpsAccessibilityOverlay;
            this.$customizedViewContainer = linearLayout;
            this.$legacyCallback = callback;
            this.$cancelButton = button;
            this.$credentialFallbackButton = button2;
            this.$fallbackButton = button3;
            this.$confirmationButton = button4;
            this.$retryButton = button5;
            this.$adapter = spaghetti;
            this.$boundSize = ref$BooleanRef;
            this.$jankListener = animatorListener;
            this.$iconView = lottieAnimationView;
            this.$backgroundView = view2;
            this.$indicatorMessageView = textView5;
            this.$negativeButton = button6;
            this.$accessibilityManager = accessibilityManager;
            this.$textColorError = i;
            this.$textColorHint = i2;
            this.$vibratorHelper = vibratorHelper;
            this.$msdlPlayer = mSDLPlayer;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$viewModel, this.$view, this.$logoView, this.$logoDescriptionView, this.$titleView, this.$subtitleView, this.$descriptionView, this.$udfpsGuidanceView, this.$customizedViewContainer, this.$legacyCallback, this.$cancelButton, this.$credentialFallbackButton, this.$fallbackButton, this.$confirmationButton, this.$retryButton, this.$adapter, this.$boundSize, this.$jankListener, this.$iconView, this.$backgroundView, this.$indicatorMessageView, this.$negativeButton, this.$accessibilityManager, this.$textColorError, this.$textColorHint, this.$vibratorHelper, this.$msdlPlayer, (Continuation) obj3);
            anonymousClass2.L$0 = (LifecycleOwner) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:19:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x02ed A[LOOP:0: B:29:0x02e7->B:31:0x02ed, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0338  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x033f  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x03bb  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x047a  */
        /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r4v37, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
        /* JADX WARN: Type inference failed for: r4v45 */
        /* JADX WARN: Type inference failed for: r4v46 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r49) {
            /*
                Method dump skipped, instruction units count: 1596
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.BiometricViewBinder.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Spaghetti bind(final ConstraintLayout constraintLayout, PromptViewModel promptViewModel, AuthContainerView.AnonymousClass1 anonymousClass1, View view, Spaghetti.Callback callback, CoroutineScope coroutineScope, VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer) {
        Object systemService = constraintLayout.getContext().getSystemService((Class<Object>) AccessibilityManager.class);
        systemService.getClass();
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        int color = constraintLayout.getResources().getColor(R.color.biometric_dialog_error, constraintLayout.getContext().getTheme());
        TypedArray typedArrayObtainStyledAttributes = constraintLayout.getContext().obtainStyledAttributes(R.style.TextAppearance_AuthCredential_Indicator, new int[]{android.R.attr.textColor});
        int i = 0;
        int color2 = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = (ImageView) constraintLayout.requireViewById(R.id.logo);
        TextView textView = (TextView) constraintLayout.requireViewById(R.id.logo_description);
        TextView textView2 = (TextView) constraintLayout.requireViewById(R.id.title);
        TextView textView3 = (TextView) constraintLayout.requireViewById(R.id.subtitle);
        TextView textView4 = (TextView) constraintLayout.requireViewById(R.id.description);
        LinearLayout linearLayout = (LinearLayout) constraintLayout.requireViewById(R.id.customized_view_container);
        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = (UdfpsAccessibilityOverlay) constraintLayout.requireViewById(R.id.biometric_prompt_udfps_accessibility_overlay);
        textView2.setSelected((accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        textView3.setSelected((accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) ? false : true);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) constraintLayout.requireViewById(R.id.biometric_icon);
        TextView textView5 = (TextView) constraintLayout.requireViewById(R.id.indicator);
        Button button = (Button) constraintLayout.requireViewById(R.id.button_negative);
        Button button2 = (Button) constraintLayout.requireViewById(R.id.button_cancel);
        Button button3 = (Button) constraintLayout.requireViewById(R.id.button_use_credential);
        Button button4 = (Button) constraintLayout.requireViewById(R.id.button_fallback);
        Button button5 = (Button) constraintLayout.requireViewById(R.id.button_confirm);
        Button button6 = (Button) constraintLayout.requireViewById(R.id.button_try_again);
        ComposeView composeView = (ComposeView) constraintLayout.requireViewById(R.id.fallback_view);
        BiometricViewBinder$$ExternalSyntheticLambda0 biometricViewBinder$$ExternalSyntheticLambda0 = new BiometricViewBinder$$ExternalSyntheticLambda0(i);
        biometricViewBinder$$ExternalSyntheticLambda0.f$0 = promptViewModel;
        biometricViewBinder$$ExternalSyntheticLambda0.f$1 = callback;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(1336480721, true, biometricViewBinder$$ExternalSyntheticLambda0));
        ViewCompat.setAccessibilityDelegate(button2, new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.BiometricViewBinder$bind$cancelDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat.mInfo);
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, constraintLayout.getContext().getString(R.string.biometric_dialog_cancel_authentication)));
            }
        });
        Context applicationContext = constraintLayout.getContext().getApplicationContext();
        Spaghetti spaghetti = new Spaghetti();
        spaghetti.view = constraintLayout;
        spaghetti.viewModel = promptViewModel;
        spaghetti.applicationContext = applicationContext;
        spaghetti.applicationScope = coroutineScope;
        spaghetti.modalities = new BiometricModalities(null, null);
        List listAsList = Arrays.asList(7, 9);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList, 10));
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add(FaceManager.getErrorString(spaghetti.applicationContext, ((Number) it.next()).intValue(), 0));
        }
        spaghetti.lockoutErrorStrings = arrayList;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(constraintLayout, null, new AnonymousClass2(promptViewModel, constraintLayout, imageView, textView, textView2, textView3, textView4, udfpsAccessibilityOverlay, linearLayout, callback, button2, button3, button4, button5, button6, spaghetti, new Ref$BooleanRef(), anonymousClass1, lottieAnimationView, view, textView5, button, accessibilityManager, color, color2, vibratorHelper, mSDLPlayer, null), 3);
        return spaghetti;
    }
}
