package com.android.systemui.bouncer.ui.binder;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityContainerController$$ExternalSyntheticLambda5;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipper;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractorKt;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$special$$inlined$filter$1;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$special$$inlined$map$1;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import com.android.systemui.bouncer.ui.BouncerMessageView;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$1;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBouncerViewBinder$bind$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ BouncerLogger $bouncerLogger;
    final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
    final /* synthetic */ KeyguardBouncerViewBinder$bind$delegate$1 $delegate;
    final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
    final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
    final /* synthetic */ AuthContextPlugins $plugins;
    final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
    final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
    final /* synthetic */ ViewGroup $view;
    final /* synthetic */ KeyguardBouncerViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BouncerLogger $bouncerLogger;
        final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
        final /* synthetic */ KeyguardBouncerViewBinder$bind$delegate$1 $delegate;
        final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
        final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
        final /* synthetic */ AuthContextPlugins $plugins;
        final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
        final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ KeyguardBouncerViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00851 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerLogger $bouncerLogger;
            final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
            final /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
            final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
            final /* synthetic */ AuthContextPlugins $plugins;
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$3, reason: invalid class name */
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

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass4 implements FlowCollector {
                public /* synthetic */ BouncerLogger $bouncerLogger;
                public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                public /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
                public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                public /* synthetic */ ViewGroup $view;
                public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$1$4$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C00861 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
                    public /* synthetic */ BouncerLogger $bouncerLogger;
                    public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                    public /* synthetic */ GlanceableHubToPrimaryBouncerTransitionViewModel $glanceableHubToPrimaryBouncerTransitionViewModel;
                    public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

                    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
                    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
                        BouncerLogger bouncerLogger = this.$bouncerLogger;
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        keyguardSecurityContainerController.getClass();
                        keyguardSecurityContainerController.showPrimarySecurityScreen();
                        keyguardSecurityContainerController.setInitialMessage();
                        GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = this.$glanceableHubToPrimaryBouncerTransitionViewModel;
                        boolean z = keyguardSecurityContainerController.mLastOrientation == 2;
                        if (glanceableHubToPrimaryBouncerTransitionViewModel.communalSettingsInteractor.repository.getV2FlagEnabled() && ((Boolean) glanceableHubToPrimaryBouncerTransitionViewModel.communalSceneInteractor.isIdleOnCommunal.$$delegate_0.getValue()).booleanValue() && !((KeyguardStateControllerImpl) glanceableHubToPrimaryBouncerTransitionViewModel.keyguardStateController).isKeyguardScreenRotationAllowed() && z) {
                            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                            keyguardSecurityContainer.setTranslationY(0.0f);
                            keyguardSecurityContainer.setAlpha(0.0f);
                            keyguardSecurityContainer.mIsAppearAnimationDelayed = true;
                        } else {
                            keyguardSecurityContainerController.appear();
                        }
                        keyguardSecurityContainerController.onResume(1);
                        bouncerLogger.buffer.log("BouncerLog", LogLevel.DEBUG, "Binding BouncerMessageView", null);
                        BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                        KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                        BouncerMessageView bouncerMessageView = (BouncerMessageView) ((KeyguardInputView) keyguardInputViewController.mView).mBouncerMessageView;
                        if (bouncerMessageView != null) {
                            BouncerMessageViewBinder.bind(bouncerMessageView, bouncerMessageInteractor, factory, bouncerLogger);
                        }
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    emit((Pair) obj, continuation);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(kotlin.Pair r7, kotlin.coroutines.Continuation r8) {
                    /*
                        Method dump skipped, instruction units count: 245
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2.AnonymousClass1.C00851.AnonymousClass4.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00851(KeyguardBouncerViewModel keyguardBouncerViewModel, ViewGroup viewGroup, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$view = viewGroup;
                this.$securityContainerController = keyguardSecurityContainerController;
                this.$bouncerMessageInteractor = bouncerMessageInteractor;
                this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
                this.$bouncerLogger = bouncerLogger;
                this.$messageAreaControllerFactory = factory;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00851(this.$viewModel, this.$view, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00851) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    SafeFlow safeFlowSample = FlowKt.sample(keyguardBouncerViewModel.isShowing, keyguardBouncerViewModel.isTransitionToGoneFinished, AnonymousClass3.INSTANCE);
                    ViewGroup viewGroup = this.$view;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    KeyguardBouncerViewModel keyguardBouncerViewModel2 = this.$viewModel;
                    BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                    GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = this.$glanceableHubToPrimaryBouncerTransitionViewModel;
                    BouncerLogger bouncerLogger = this.$bouncerLogger;
                    KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                    anonymousClass4.$view = viewGroup;
                    anonymousClass4.$securityContainerController = keyguardSecurityContainerController;
                    anonymousClass4.$viewModel = keyguardBouncerViewModel2;
                    anonymousClass4.$bouncerMessageInteractor = bouncerMessageInteractor;
                    anonymousClass4.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
                    anonymousClass4.$bouncerLogger = bouncerLogger;
                    anonymousClass4.$messageAreaControllerFactory = factory;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.label = 1;
                    if (safeFlowSample.collect(anonymousClass4, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$10, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass10 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$10$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00871 implements FlowCollector {
                public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                public /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
                public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).getClass();
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    keyguardSecurityContainerController.mKeyguardSecurityCallback.finish(this.$selectedUserInteractor.getSelectedUserId());
                    this.$viewModel.interactor.repository._keyguardAuthenticatedBiometrics.setValue(null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
                this.$selectedUserInteractor = selectedUserInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.$viewModel, this.$securityContainerController, this.$selectedUserInteractor, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = keyguardBouncerViewModel.keyguardAuthenticated;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    SelectedUserInteractor selectedUserInteractor = this.$selectedUserInteractor;
                    C00871 c00871 = new C00871();
                    c00871.$securityContainerController = keyguardSecurityContainerController;
                    c00871.$selectedUserInteractor = selectedUserInteractor;
                    c00871.$viewModel = keyguardBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(c00871, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$11, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass11 extends SuspendLambda implements Function2 {
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(KeyguardBouncerViewModel keyguardBouncerViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass11(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                ViewGroup viewGroup = this.$view;
                KeyguardBouncerViewBinder$bind$2$1$11$$ExternalSyntheticLambda0 keyguardBouncerViewBinder$bind$2$1$11$$ExternalSyntheticLambda0 = new KeyguardBouncerViewBinder$bind$2$1$11$$ExternalSyntheticLambda0();
                keyguardBouncerViewBinder$bind$2$1$11$$ExternalSyntheticLambda0.f$0 = viewGroup;
                VarHandle.storeStoreFence();
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = keyguardBouncerViewModel.interactor.isBackButtonEnabled;
                AnonymousClass3.C00891 c00891 = new AnonymousClass3.C00891(2);
                c00891.$bouncerMessageInteractor = viewGroup;
                VarHandle.storeStoreFence();
                this.label = 1;
                KeyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2 keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2 = new KeyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2();
                keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2.$this_unsafeFlow = c00891;
                keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2.$systemUiVisibility$inlined = keyguardBouncerViewBinder$bind$2$1$11$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerLogger $bouncerLogger;
            final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
            final /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
            final /* synthetic */ AuthContextPlugins $plugins;
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function4 {
                public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

                public AnonymousClass3() {
                    super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
                }

                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    Boolean bool2 = (Boolean) obj2;
                    bool2.booleanValue();
                    Boolean bool3 = (Boolean) obj3;
                    bool3.booleanValue();
                    return new Triple(bool, bool2, bool3);
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass4 implements FlowCollector {
                public /* synthetic */ BouncerLogger $bouncerLogger;
                public /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
                public /* synthetic */ KeyguardMessageAreaController.Factory $messageAreaControllerFactory;
                public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                public /* synthetic */ ViewGroup $view;

                /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$2$4$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C00881 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
                    public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;

                    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
                    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
                        KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                        keyguardSecurityContainer.setScaleX(1.0f);
                        keyguardSecurityContainer.setScaleY(1.0f);
                        Runnable runnable = keyguardSecurityContainerController.mCancelAction;
                        if (runnable != null) {
                            runnable.run();
                        }
                        keyguardSecurityContainerController.mDismissAction = null;
                        keyguardSecurityContainerController.mCancelAction = null;
                        keyguardSecurityContainerController.reset$1();
                        keyguardSecurityContainerController.onPause();
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Triple triple = (Triple) obj;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
                    if (!((Boolean) triple.component3()).booleanValue()) {
                        int i = 1;
                        if (zBooleanValue && !zBooleanValue2) {
                            C00881 c00881 = new C00881();
                            c00881.$securityContainerController = keyguardSecurityContainerController;
                            VarHandle.storeStoreFence();
                            KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mSecurityModel.getSecurityMode(keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId());
                            KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController = keyguardSecurityContainerController.mSecurityViewFlipperController;
                            ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController.mView).removeAllViews();
                            keyguardSecurityViewFlipperController.mChildren.clear();
                            KeyguardSecurityContainerController.AnonymousClass3 anonymousClass3 = keyguardSecurityContainerController.mKeyguardSecurityCallback;
                            KeyguardSecurityContainerController$$ExternalSyntheticLambda5 keyguardSecurityContainerController$$ExternalSyntheticLambda5 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda5(2);
                            keyguardSecurityContainerController$$ExternalSyntheticLambda5.f$0 = keyguardSecurityContainerController;
                            keyguardSecurityContainerController$$ExternalSyntheticLambda5.f$1 = c00881;
                            VarHandle.storeStoreFence();
                            keyguardSecurityViewFlipperController.getSecurityView(securityMode, anonymousClass3, keyguardSecurityContainerController$$ExternalSyntheticLambda5);
                            keyguardSecurityContainerController.mViewMediatorCallback.this$0.resetStateLocked(true);
                        } else if (!zBooleanValue && zBooleanValue2) {
                            this.$view.setVisibility(0);
                            BouncerLogger bouncerLogger = this.$bouncerLogger;
                            BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                            KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                            keyguardSecurityContainerController.prepareToShow();
                            KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 = new KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1();
                            keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$securityContainerController = keyguardSecurityContainerController;
                            keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$bouncerLogger = bouncerLogger;
                            keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$bouncerMessageInteractor = bouncerMessageInteractor;
                            keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.$messageAreaControllerFactory = factory;
                            VarHandle.storeStoreFence();
                            KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController2 = keyguardSecurityContainerController.mSecurityViewFlipperController;
                            ((KeyguardSecurityViewFlipper) keyguardSecurityViewFlipperController2.mView).removeAllViews();
                            keyguardSecurityViewFlipperController2.mChildren.clear();
                            KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.SecureLockDeviceBiometricAuth;
                            keyguardSecurityContainerController.mCurrentSecurityMode = securityMode2;
                            KeyguardSecurityContainerController.AnonymousClass3 anonymousClass32 = keyguardSecurityContainerController.mKeyguardSecurityCallback;
                            KeyguardSecurityContainerController$$ExternalSyntheticLambda5 keyguardSecurityContainerController$$ExternalSyntheticLambda52 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda5(i);
                            keyguardSecurityContainerController$$ExternalSyntheticLambda52.f$0 = keyguardSecurityContainerController;
                            keyguardSecurityContainerController$$ExternalSyntheticLambda52.f$1 = keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1;
                            VarHandle.storeStoreFence();
                            keyguardSecurityViewFlipperController2.getSecurityView(securityMode2, anonymousClass32, keyguardSecurityContainerController$$ExternalSyntheticLambda52);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, ViewGroup viewGroup, BouncerLogger bouncerLogger, BouncerMessageInteractor bouncerMessageInteractor, KeyguardMessageAreaController.Factory factory, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
                this.$view = viewGroup;
                this.$bouncerLogger = bouncerLogger;
                this.$bouncerMessageInteractor = bouncerMessageInteractor;
                this.$messageAreaControllerFactory = factory;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$securityContainerController, this.$view, this.$bouncerLogger, this.$bouncerMessageInteractor, this.$messageAreaControllerFactory, continuation);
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
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = kotlinx.coroutines.flow.FlowKt.combine(keyguardBouncerViewModel.requiresPrimaryAuthForSecureLockDevice, keyguardBouncerViewModel.requiresStrongBiometricAuthForSecureLockDevice, keyguardBouncerViewModel.isReadyToDismissSecureLockDeviceOnUnlock, AnonymousClass3.INSTANCE);
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    ViewGroup viewGroup = this.$view;
                    BouncerLogger bouncerLogger = this.$bouncerLogger;
                    BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                    KeyguardMessageAreaController.Factory factory = this.$messageAreaControllerFactory;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                    anonymousClass4.$securityContainerController = keyguardSecurityContainerController;
                    anonymousClass4.$view = viewGroup;
                    anonymousClass4.$bouncerLogger = bouncerLogger;
                    anonymousClass4.$bouncerMessageInteractor = bouncerMessageInteractor;
                    anonymousClass4.$messageAreaControllerFactory = factory;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine.collect(anonymousClass4, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$3$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00891 implements FlowCollector {
                public /* synthetic */ Object $bouncerMessageInteractor;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C00891(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            if (((Boolean) obj).booleanValue()) {
                                BouncerMessageInteractor bouncerMessageInteractor = (BouncerMessageInteractor) this.$bouncerMessageInteractor;
                                if (bouncerMessageInteractor.isSecureLockDeviceEnabled()) {
                                    BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
                                    bouncerMessageInteractor.setMessage(BouncerMessageInteractorKt.toMessage(new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), Integer.valueOf(R.string.keyguard_face_successful_unlock_confirm_button))), null);
                                }
                            }
                            break;
                        case 1:
                            Pair pair = (Pair) obj;
                            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
                            if (zBooleanValue) {
                                BouncerMessageInteractor bouncerMessageInteractor2 = (BouncerMessageInteractor) this.$bouncerMessageInteractor;
                                Lazy lazy = bouncerMessageInteractor2.secureLockDeviceInteractor;
                                if (bouncerMessageInteractor2.isSecureLockDeviceEnabled()) {
                                    if (!zBooleanValue2) {
                                        BouncerMessageStrings bouncerMessageStrings2 = BouncerMessageStrings.INSTANCE;
                                        bouncerMessageInteractor2.setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.authRequiredForSecureLockDeviceStrongBiometricAuth(((Boolean) ((StateFlow) ((SecureLockDeviceInteractor) lazy.get()).hasFingerprint$delegate.getValue()).getValue()).booleanValue(), ((Boolean) ((StateFlow) ((SecureLockDeviceInteractor) lazy.get()).hasFace$delegate.getValue()).getValue()).booleanValue())), null);
                                    } else {
                                        BouncerMessageStrings bouncerMessageStrings3 = BouncerMessageStrings.INSTANCE;
                                        bouncerMessageInteractor2.setMessage(BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.incorrectFaceInput(BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor2.getCurrentSecurityMode()), ((Boolean) ((StateFlow) ((SecureLockDeviceInteractor) lazy.get()).hasFingerprint$delegate.getValue()).getValue()).booleanValue())), null);
                                    }
                                }
                            }
                            break;
                        default:
                            ((ViewGroup) this.$bouncerMessageInteractor).setSystemUiVisibility(((Number) obj).intValue());
                            break;
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardBouncerViewModel keyguardBouncerViewModel, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$bouncerMessageInteractor = bouncerMessageInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$viewModel, this.$bouncerMessageInteractor, continuation);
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
                    ReadonlyStateFlow readonlyStateFlow = this.$viewModel.showConfirmBiometricAuthButton;
                    BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                    C00891 c00891 = new C00891(0);
                    c00891.$bouncerMessageInteractor = bouncerMessageInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c00891, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ BouncerMessageInteractor $bouncerMessageInteractor;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$4$3, reason: invalid class name */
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
            public AnonymousClass4(KeyguardBouncerViewModel keyguardBouncerViewModel, BouncerMessageInteractor bouncerMessageInteractor, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$bouncerMessageInteractor = bouncerMessageInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$bouncerMessageInteractor, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = kotlinx.coroutines.flow.FlowKt.flowCombine(keyguardBouncerViewModel.showTryAgainButton, keyguardBouncerViewModel.showingError, AnonymousClass3.INSTANCE);
                    BouncerMessageInteractor bouncerMessageInteractor = this.$bouncerMessageInteractor;
                    AnonymousClass3.C00891 c00891 = new AnonymousClass3.C00891(i2);
                    c00891.$bouncerMessageInteractor = bouncerMessageInteractor;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(c00891, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$securityContainerController, continuation);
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
                    PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$1 = this.$viewModel.startingToHide;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841 c00841 = new KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841(3);
                    c00841.$securityContainerController = keyguardSecurityContainerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (primaryBouncerInteractor$special$$inlined$map$1.collect(c00841, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$viewModel, this.$securityContainerController, continuation);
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
                    FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = this.$viewModel.startDisappearAnimation;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841 c00841 = new KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841(4);
                    c00841.$securityContainerController = keyguardSecurityContainerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(c00841, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$viewModel, this.$securityContainerController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$1 = this.$viewModel.isInteractable;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841 c00841 = new KeyguardBouncerViewBinder$bind$1.AnonymousClass1.C00831.C00841(5);
                    c00841.$securityContainerController = keyguardSecurityContainerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (primaryBouncerInteractor$special$$inlined$map$1.collect(c00841, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$8, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$8$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00901 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
                public /* synthetic */ KeyguardBouncerViewModel $viewModel;

                public /* synthetic */ C00901(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Boolean) obj).getClass();
                            this.$securityContainerController.updateResources();
                            StateFlowImpl stateFlowImpl = this.$viewModel.interactor.repository._resourceUpdateRequests;
                            Boolean bool = Boolean.FALSE;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool);
                            break;
                        default:
                            BouncerShowMessageModel bouncerShowMessageModel = (BouncerShowMessageModel) obj;
                            this.$securityContainerController.showMessage(bouncerShowMessageModel.message, bouncerShowMessageModel.colorStateList, true);
                            this.$viewModel.interactor.repository._showMessage.setValue(null);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.$viewModel, this.$securityContainerController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$1 = keyguardBouncerViewModel.updateResources;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    C00901 c00901 = new C00901(0);
                    c00901.$securityContainerController = keyguardSecurityContainerController;
                    c00901.$viewModel = keyguardBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (primaryBouncerInteractor$special$$inlined$filter$1.collect(c00901, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2$1$9, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass9 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardSecurityContainerController $securityContainerController;
            final /* synthetic */ KeyguardBouncerViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardSecurityContainerController keyguardSecurityContainerController, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardBouncerViewModel;
                this.$securityContainerController = keyguardSecurityContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass9(this.$viewModel, this.$securityContainerController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                    FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = keyguardBouncerViewModel.bouncerShowMessage;
                    KeyguardSecurityContainerController keyguardSecurityContainerController = this.$securityContainerController;
                    AnonymousClass8.C00901 c00901 = new AnonymousClass8.C00901(i2);
                    c00901.$securityContainerController = keyguardSecurityContainerController;
                    c00901.$viewModel = keyguardBouncerViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.collect(c00901, this) == coroutineSingletons) {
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
        public AnonymousClass1(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1, ViewGroup viewGroup, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = keyguardBouncerViewModel;
            this.$delegate = keyguardBouncerViewBinder$bind$delegate$1;
            this.$view = viewGroup;
            this.$securityContainerController = keyguardSecurityContainerController;
            this.$bouncerMessageInteractor = bouncerMessageInteractor;
            this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
            this.$bouncerLogger = bouncerLogger;
            this.$messageAreaControllerFactory = factory;
            this.$selectedUserInteractor = selectedUserInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$delegate, this.$view, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
                KeyguardBouncerViewModel keyguardBouncerViewModel = this.$viewModel;
                KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1 = this.$delegate;
                BouncerViewImpl bouncerViewImpl = keyguardBouncerViewModel.view;
                bouncerViewImpl.getClass();
                bouncerViewImpl._delegate = new WeakReference(keyguardBouncerViewBinder$bind$delegate$1);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00851(this.$viewModel, this.$view, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$securityContainerController, this.$view, this.$bouncerLogger, this.$bouncerMessageInteractor, this.$messageAreaControllerFactory, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$bouncerMessageInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$bouncerMessageInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$securityContainerController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$securityContainerController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.$securityContainerController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.$securityContainerController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(this.$viewModel, this.$securityContainerController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(this.$viewModel, this.$securityContainerController, this.$selectedUserInteractor, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(this.$viewModel, this.$view, null), 7);
                this.L$0 = null;
                this.label = 1;
                DelayKt.awaitCancellation(this);
                return coroutineSingletons;
            } catch (Throwable th) {
                BouncerViewImpl bouncerViewImpl2 = this.$viewModel.view;
                bouncerViewImpl2.getClass();
                bouncerViewImpl2._delegate = new WeakReference(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardBouncerViewBinder$bind$2(KeyguardBouncerViewModel keyguardBouncerViewModel, KeyguardBouncerViewBinder$bind$delegate$1 keyguardBouncerViewBinder$bind$delegate$1, ViewGroup viewGroup, KeyguardSecurityContainerController keyguardSecurityContainerController, BouncerMessageInteractor bouncerMessageInteractor, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, BouncerLogger bouncerLogger, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = keyguardBouncerViewModel;
        this.$delegate = keyguardBouncerViewBinder$bind$delegate$1;
        this.$view = viewGroup;
        this.$securityContainerController = keyguardSecurityContainerController;
        this.$bouncerMessageInteractor = bouncerMessageInteractor;
        this.$glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
        this.$bouncerLogger = bouncerLogger;
        this.$messageAreaControllerFactory = factory;
        this.$selectedUserInteractor = selectedUserInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardBouncerViewBinder$bind$2 keyguardBouncerViewBinder$bind$2 = new KeyguardBouncerViewBinder$bind$2(this.$viewModel, this.$delegate, this.$view, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, (Continuation) obj3);
        keyguardBouncerViewBinder$bind$2.L$0 = (LifecycleOwner) obj;
        return keyguardBouncerViewBinder$bind$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$delegate, this.$view, this.$securityContainerController, this.$bouncerMessageInteractor, this.$glanceableHubToPrimaryBouncerTransitionViewModel, this.$bouncerLogger, this.$messageAreaControllerFactory, this.$selectedUserInteractor, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
