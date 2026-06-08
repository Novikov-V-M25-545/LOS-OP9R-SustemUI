package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.telecom.TelecomManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.domain.interactor.PromptCredentialInteractor$special$$inlined$map$1;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.biometrics.shared.model.FallbackOptionModel;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.BiometricPromptHeaderViewModelImpl;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.biometrics.ui.viewmodel.RemainingAttempts;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialViewBinder$bind$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ boolean $animatePanel;
    final /* synthetic */ ImageButton $backButton;
    final /* synthetic */ Button $cancelButton;
    final /* synthetic */ LinearLayout $customizedViewContainer;
    final /* synthetic */ TextView $descriptionView;
    final /* synthetic */ Button $emergencyButtonView;
    final /* synthetic */ Ref$ObjectRef $errorTimer;
    final /* synthetic */ TextView $errorView;
    final /* synthetic */ Button $fallbackButton;
    final /* synthetic */ CredentialView.Host $host;
    final /* synthetic */ ImageView $iconView;
    final /* synthetic */ Spaghetti.Callback $legacyCallback;
    final /* synthetic */ long $maxErrorDuration;
    final /* synthetic */ AuthPanelController $panelViewController;
    final /* synthetic */ AuthContextPlugins $plugins;
    final /* synthetic */ TextView $subtitleView;
    final /* synthetic */ TextView $titleView;
    final /* synthetic */ ViewGroup $view;
    final /* synthetic */ CredentialViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageButton $backButton;
        final /* synthetic */ Button $cancelButton;
        final /* synthetic */ LinearLayout $customizedViewContainer;
        final /* synthetic */ TextView $descriptionView;
        final /* synthetic */ Button $emergencyButtonView;
        final /* synthetic */ Ref$ObjectRef $errorTimer;
        final /* synthetic */ TextView $errorView;
        final /* synthetic */ Button $fallbackButton;
        final /* synthetic */ CredentialView.Host $host;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ Spaghetti.Callback $legacyCallback;
        final /* synthetic */ long $maxErrorDuration;
        final /* synthetic */ AuthContextPlugins $plugins;
        final /* synthetic */ TextView $subtitleView;
        final /* synthetic */ TextView $titleView;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ CredentialViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00612 extends SuspendLambda implements Function2 {
            final /* synthetic */ LinearLayout $customizedViewContainer;
            final /* synthetic */ TextView $descriptionView;
            final /* synthetic */ Button $emergencyButtonView;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ TextView $subtitleView;
            final /* synthetic */ TextView $titleView;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ LinearLayout $customizedViewContainer;
                public /* synthetic */ TextView $descriptionView;
                public /* synthetic */ Button $emergencyButtonView;
                public /* synthetic */ ImageView $iconView;
                public /* synthetic */ Spaghetti.Callback $legacyCallback;
                public /* synthetic */ TextView $subtitleView;
                public /* synthetic */ TextView $titleView;
                public /* synthetic */ ViewGroup $view;
                public /* synthetic */ CredentialViewModel $viewModel;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class ViewOnClickListenerC00621 implements View.OnClickListener {
                    public /* synthetic */ ViewGroup $view;
                    public /* synthetic */ CredentialViewModel $viewModel;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CredentialViewModel credentialViewModel = this.$viewModel;
                        Context context = this.$view.getContext();
                        credentialViewModel.getClass();
                        Object systemService = context.getSystemService((Class<Object>) TelecomManager.class);
                        systemService.getClass();
                        context.startActivity(((TelecomManager) systemService).createLaunchEmergencyDialerIntent(null).setFlags(335544320));
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    BiometricPromptHeaderViewModelImpl biometricPromptHeaderViewModelImpl = (BiometricPromptHeaderViewModelImpl) ((CredentialHeaderViewModel) obj);
                    this.$titleView.setText(biometricPromptHeaderViewModelImpl.title);
                    this.$view.announceForAccessibility(biometricPromptHeaderViewModelImpl.title);
                    CredentialViewBinderKt.access$setTextOrHide(this.$subtitleView, biometricPromptHeaderViewModelImpl.subtitle);
                    CredentialViewBinderKt.access$setTextOrHide(this.$descriptionView, biometricPromptHeaderViewModelImpl.description);
                    RepeatWhenAttachedKt.repeatWhenAttached$default(this.$customizedViewContainer, null, new BiometricCustomizedViewBinder$bind$1(biometricPromptHeaderViewModelImpl.contentView, this.$legacyCallback, null), 3);
                    ImageView imageView = this.$iconView;
                    if (imageView != null) {
                        imageView.setImageDrawable(biometricPromptHeaderViewModelImpl.icon);
                    }
                    if (biometricPromptHeaderViewModelImpl.showEmergencyCallButton) {
                        this.$emergencyButtonView.setVisibility(0);
                        Button button = this.$emergencyButtonView;
                        ViewGroup viewGroup = this.$view;
                        ViewOnClickListenerC00621 viewOnClickListenerC00621 = new ViewOnClickListenerC00621();
                        viewOnClickListenerC00621.$viewModel = credentialViewModel;
                        viewOnClickListenerC00621.$view = viewGroup;
                        VarHandle.storeStoreFence();
                        button.setOnClickListener(viewOnClickListenerC00621);
                    }
                    if (((Boolean) credentialViewModel.animateContents.$$delegate_0.getValue()).booleanValue()) {
                        ViewGroup viewGroup2 = this.$view;
                        viewGroup2.setTranslationY(viewGroup2.getResources().getDimension(R.dimen.biometric_dialog_credential_translation_offset));
                        viewGroup2.setAlpha(0.0f);
                        CredentialViewBinderKt$animateCredentialViewIn$1 credentialViewBinderKt$animateCredentialViewIn$1 = new CredentialViewBinderKt$animateCredentialViewIn$1();
                        credentialViewBinderKt$animateCredentialViewIn$1.$this_animateCredentialViewIn = viewGroup2;
                        VarHandle.storeStoreFence();
                        viewGroup2.postOnAnimation(credentialViewBinderKt$animateCredentialViewIn$1);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00612(CredentialViewModel credentialViewModel, TextView textView, ViewGroup viewGroup, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$titleView = textView;
                this.$view = viewGroup;
                this.$subtitleView = textView2;
                this.$descriptionView = textView3;
                this.$customizedViewContainer = linearLayout;
                this.$legacyCallback = callback;
                this.$iconView = imageView;
                this.$emergencyButtonView = button;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00612(this.$viewModel, this.$titleView, this.$view, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00612) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = credentialViewModel.header;
                    TextView textView = this.$titleView;
                    ViewGroup viewGroup = this.$view;
                    TextView textView2 = this.$subtitleView;
                    TextView textView3 = this.$descriptionView;
                    LinearLayout linearLayout = this.$customizedViewContainer;
                    Spaghetti.Callback callback = this.$legacyCallback;
                    ImageView imageView = this.$iconView;
                    Button button = this.$emergencyButtonView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$titleView = textView;
                    anonymousClass1.$view = viewGroup;
                    anonymousClass1.$subtitleView = textView2;
                    anonymousClass1.$descriptionView = textView3;
                    anonymousClass1.$customizedViewContainer = linearLayout;
                    anonymousClass1.$legacyCallback = callback;
                    anonymousClass1.$iconView = imageView;
                    anonymousClass1.$emergencyButtonView = button;
                    anonymousClass1.$viewModel = credentialViewModel;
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ Button $cancelButton;
            final /* synthetic */ Ref$ObjectRef $errorTimer;
            final /* synthetic */ TextView $errorView;
            final /* synthetic */ long $maxErrorDuration;
            final /* synthetic */ CredentialViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                final /* synthetic */ Ref$ObjectRef $errorTimer;
                final /* synthetic */ long $maxErrorDuration;
                final /* synthetic */ CredentialViewModel $viewModel;
                /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C00631 extends SuspendLambda implements Function2 {
                    final /* synthetic */ long $maxErrorDuration;
                    final /* synthetic */ CredentialViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C00631(long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$maxErrorDuration = j;
                        this.$viewModel = credentialViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C00631(this.$maxErrorDuration, this.$viewModel, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C00631) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            long j = this.$maxErrorDuration;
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
                        this.$viewModel.promptCredentialInteractor._verificationError.setValue(null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, long j, CredentialViewModel credentialViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$errorTimer = ref$ObjectRef;
                    this.$$this$launch = coroutineScope;
                    this.$maxErrorDuration = j;
                    this.$viewModel = credentialViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$errorTimer, this.$$this$launch, this.$maxErrorDuration, this.$viewModel, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((String) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass1.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    String str = (String) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Job job = (Job) this.$errorTimer.element;
                    if (job != null) {
                        job.cancel(null);
                    }
                    if (!StringsKt.isBlank(str)) {
                        this.$errorTimer.element = CoroutineTracingKt.launchTraced$default(this.$$this$launch, null, null, null, new C00631(this.$maxErrorDuration, this.$viewModel, null), 7);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$3$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00642 implements FlowCollector {
                public /* synthetic */ Button $cancelButton;
                public /* synthetic */ TextView $errorView;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    String str = (String) obj;
                    boolean z = str == null || StringsKt.isBlank(str);
                    this.$errorView.setVisibility(z ? this.$cancelButton != null ? 4 : 8 : 0);
                    TextView textView = this.$errorView;
                    if (z) {
                        str = "";
                    }
                    textView.setText(str);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(CredentialViewModel credentialViewModel, Ref$ObjectRef ref$ObjectRef, long j, TextView textView, Button button, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$errorTimer = ref$ObjectRef;
                this.$maxErrorDuration = j;
                this.$errorView = textView;
                this.$cancelButton = button;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(credentialViewModel.errorMessage, new AnonymousClass1(this.$errorTimer, coroutineScope, this.$maxErrorDuration, credentialViewModel, null));
                    TextView textView = this.$errorView;
                    Button button = this.$cancelButton;
                    C00642 c00642 = new C00642();
                    c00642.$errorView = textView;
                    c00642.$cancelButton = button;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.label = 1;
                    if (flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach.collect(c00642, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$4$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00652 implements FlowCollector {
                public /* synthetic */ CredentialView.Host $host;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C00652(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            RemainingAttempts remainingAttempts = (RemainingAttempts) obj;
                            CredentialView.Host host = this.$host;
                            Integer num = remainingAttempts.remaining;
                            num.getClass();
                            ((AuthContainerView) host).onCredentialAttemptsRemaining(num.intValue(), remainingAttempts.message);
                            break;
                        default:
                            if (((Boolean) obj).booleanValue()) {
                                AuthContainerView authContainerView = (AuthContainerView) this.$host;
                                authContainerView.sendEarlyUserCanceled();
                                authContainerView.animateAway(3, true);
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(CredentialViewModel credentialViewModel, CredentialView.Host host, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$host = host;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$host, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                ReadonlyStateFlow readonlyStateFlow = this.$viewModel.remainingAttempts;
                CredentialView.Host host = this.$host;
                C00652 c00652 = new C00652(0);
                c00652.$host = host;
                VarHandle.storeStoreFence();
                this.label = 1;
                CredentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1$2 credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1$2 = new CredentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1$2();
                credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c00652;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(credentialViewBinder$bind$2$2$4$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ CredentialView.Host $host;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(CredentialViewModel credentialViewModel, CredentialView.Host host, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$host = host;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$viewModel, this.$host, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ReadonlyStateFlow readonlyStateFlow = this.$viewModel.isShadeInteracted;
                    CredentialView.Host host = this.$host;
                    AnonymousClass4.C00652 c00652 = new AnonymousClass4.C00652(i2);
                    c00652.$host = host;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c00652, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            final /* synthetic */ ImageButton $backButton;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$6$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ Object $backButton;
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Button button;
                    switch (this.$r8$classId) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            ImageButton imageButton = (ImageButton) this.$backButton;
                            if (imageButton != null) {
                                imageButton.setVisibility(zBooleanValue ? 0 : 8);
                            }
                            break;
                        default:
                            if (((Boolean) obj).booleanValue() && (button = (Button) this.$backButton) != null) {
                                button.setVisibility(0);
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(CredentialViewModel credentialViewModel, ImageButton imageButton, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$backButton = imageButton;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$viewModel, this.$backButton, continuation);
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
                    PromptCredentialInteractor$special$$inlined$map$1 promptCredentialInteractor$special$$inlined$map$1 = this.$viewModel.isBackButtonVisible;
                    ImageButton imageButton = this.$backButton;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$backButton = imageButton;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (promptCredentialInteractor$special$$inlined$map$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass7 extends SuspendLambda implements Function2 {
            final /* synthetic */ Button $fallbackButton;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(CredentialViewModel credentialViewModel, Button button, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$fallbackButton = button;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$viewModel, this.$fallbackButton, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.showFallbackButton;
                    Button button = this.$fallbackButton;
                    AnonymousClass6.AnonymousClass1 anonymousClass1 = new AnonymousClass6.AnonymousClass1(i2);
                    anonymousClass1.$backButton = button;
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

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass8 extends SuspendLambda implements Function2 {
            final /* synthetic */ Button $fallbackButton;
            final /* synthetic */ Spaghetti.Callback $legacyCallback;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ CredentialViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ Button $fallbackButton;
                public /* synthetic */ Spaghetti.Callback $legacyCallback;
                public /* synthetic */ ViewGroup $view;
                public /* synthetic */ CredentialViewModel $viewModel;

                /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.CredentialViewBinder$bind$2$2$8$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class ViewOnClickListenerC00661 implements View.OnClickListener {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $viewModel;

                    public /* synthetic */ ViewOnClickListenerC00661(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (this.$r8$classId) {
                            case 0:
                                PromptSelectorInteractorImpl promptSelectorInteractorImpl = ((CredentialViewModel) this.$viewModel).promptSelectorInteractor;
                                StateFlowImpl stateFlowImpl = promptSelectorInteractorImpl._currentView;
                                BiometricPromptView biometricPromptView = BiometricPromptView.FALLBACK;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, biometricPromptView);
                                promptSelectorInteractorImpl.logEvent(3);
                                break;
                            default:
                                ((Spaghetti.Callback) this.$viewModel).onFallbackOptionPressed(0);
                                break;
                        }
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    List list = (List) obj;
                    int i = 0;
                    int i2 = 1;
                    if (list.size() > 1) {
                        Button button = this.$fallbackButton;
                        if (button != null) {
                            button.setText(this.$view.getContext().getString(R.string.biometric_dialog_fallback_button));
                        }
                        Button button2 = this.$fallbackButton;
                        if (button2 != null) {
                            CredentialViewModel credentialViewModel = this.$viewModel;
                            ViewOnClickListenerC00661 viewOnClickListenerC00661 = new ViewOnClickListenerC00661(i);
                            viewOnClickListenerC00661.$viewModel = credentialViewModel;
                            VarHandle.storeStoreFence();
                            button2.setOnClickListener(viewOnClickListenerC00661);
                        }
                    } else if (list.size() == 1) {
                        Button button3 = this.$fallbackButton;
                        if (button3 != null) {
                            button3.setText(((FallbackOptionModel) list.get(0)).text);
                        }
                        Button button4 = this.$fallbackButton;
                        if (button4 != null) {
                            Spaghetti.Callback callback = this.$legacyCallback;
                            ViewOnClickListenerC00661 viewOnClickListenerC006612 = new ViewOnClickListenerC00661(i2);
                            viewOnClickListenerC006612.$viewModel = callback;
                            VarHandle.storeStoreFence();
                            button4.setOnClickListener(viewOnClickListenerC006612);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(CredentialViewModel credentialViewModel, Button button, ViewGroup viewGroup, Spaghetti.Callback callback, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = credentialViewModel;
                this.$fallbackButton = button;
                this.$view = viewGroup;
                this.$legacyCallback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.$viewModel, this.$fallbackButton, this.$view, this.$legacyCallback, continuation);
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
                    CredentialViewModel credentialViewModel = this.$viewModel;
                    PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$1 = credentialViewModel.fallbackOptions;
                    Button button = this.$fallbackButton;
                    ViewGroup viewGroup = this.$view;
                    Spaghetti.Callback callback = this.$legacyCallback;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$fallbackButton = button;
                    anonymousClass1.$view = viewGroup;
                    anonymousClass1.$viewModel = credentialViewModel;
                    anonymousClass1.$legacyCallback = callback;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (promptRepositoryImpl$special$$inlined$map$1.collect(anonymousClass1, this) == coroutineSingletons) {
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
        public AnonymousClass2(ViewGroup viewGroup, CredentialViewModel credentialViewModel, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Ref$ObjectRef ref$ObjectRef, long j, TextView textView4, Button button2, CredentialView.Host host, ImageButton imageButton, Button button3, Continuation continuation) {
            super(2, continuation);
            this.$view = viewGroup;
            this.$viewModel = credentialViewModel;
            this.$titleView = textView;
            this.$subtitleView = textView2;
            this.$descriptionView = textView3;
            this.$customizedViewContainer = linearLayout;
            this.$legacyCallback = callback;
            this.$iconView = imageView;
            this.$emergencyButtonView = button;
            this.$errorTimer = ref$ObjectRef;
            this.$maxErrorDuration = j;
            this.$errorView = textView4;
            this.$cancelButton = button2;
            this.$host = host;
            this.$backButton = imageButton;
            this.$fallbackButton = button3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C00612(this.$viewModel, this.$titleView, this.$view, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$host, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$host, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$backButton, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.$viewModel, this.$fallbackButton, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.$viewModel, this.$fallbackButton, this.$view, this.$legacyCallback, null), 7);
                this.L$0 = null;
                this.label = 1;
                DelayKt.awaitCancellation(this);
                return coroutineSingletons;
            } catch (Throwable unused) {
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialViewBinder$bind$2(boolean z, AuthPanelController authPanelController, ViewGroup viewGroup, CredentialViewModel credentialViewModel, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, Spaghetti.Callback callback, ImageView imageView, Button button, Ref$ObjectRef ref$ObjectRef, long j, TextView textView4, Button button2, CredentialView.Host host, ImageButton imageButton, Button button3, Continuation continuation) {
        super(3, continuation);
        this.$animatePanel = z;
        this.$panelViewController = authPanelController;
        this.$view = viewGroup;
        this.$viewModel = credentialViewModel;
        this.$titleView = textView;
        this.$subtitleView = textView2;
        this.$descriptionView = textView3;
        this.$customizedViewContainer = linearLayout;
        this.$legacyCallback = callback;
        this.$iconView = imageView;
        this.$emergencyButtonView = button;
        this.$errorTimer = ref$ObjectRef;
        this.$maxErrorDuration = j;
        this.$errorView = textView4;
        this.$cancelButton = button2;
        this.$host = host;
        this.$backButton = imageButton;
        this.$fallbackButton = button3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CredentialViewBinder$bind$2 credentialViewBinder$bind$2 = new CredentialViewBinder$bind$2(this.$animatePanel, this.$panelViewController, this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, (Continuation) obj3);
        credentialViewBinder$bind$2.L$0 = (LifecycleOwner) obj;
        return credentialViewBinder$bind$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$animatePanel) {
                AuthPanelController authPanelController = this.$panelViewController;
                authPanelController.mUseFullScreen = true;
                int i2 = authPanelController.mContainerWidth;
                int i3 = authPanelController.mContainerHeight;
                if (i2 == 0 || i3 == 0) {
                    Log.w("BiometricPrompt/AuthPanelController", "Not done measuring yet");
                } else {
                    authPanelController.mMargin = 0;
                    authPanelController.mCornerRadius = 0.0f;
                    authPanelController.mContentWidth = i2;
                    authPanelController.mContentHeight = i3;
                    authPanelController.mPanelView.invalidateOutline();
                }
            }
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$viewModel, this.$titleView, this.$subtitleView, this.$descriptionView, this.$customizedViewContainer, this.$legacyCallback, this.$iconView, this.$emergencyButtonView, this.$errorTimer, this.$maxErrorDuration, this.$errorView, this.$cancelButton, this.$host, this.$backButton, this.$fallbackButton, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass2, this) == coroutineSingletons) {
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
