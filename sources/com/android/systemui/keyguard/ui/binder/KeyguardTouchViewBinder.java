package com.android.systemui.keyguard.ui.binder;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.SnapshotViewBindingKt;
import com.android.systemui.lifecycle.SysUiViewModelKt;
import com.android.systemui.lifecycle.WindowLifecycleState;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticLambda9;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardTouchViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ FalsingManager $falsingManager;
        final /* synthetic */ Function2 $onSingleTap;
        final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
        final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02321 extends SuspendLambda implements Function2 {
            final /* synthetic */ FalsingManager $falsingManager;
            final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
            final /* synthetic */ Function2 $onSingleTap;
            final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
            final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $viewModelFactory;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02331 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02341 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;

                    public /* synthetic */ C02341(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        int i = this.$r8$classId;
                        Unit unit = Unit.INSTANCE;
                        switch (i) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                                udfpsAccessibilityOverlayOverlappingTouchHandlingView.setContentDescription(zBooleanValue ? udfpsAccessibilityOverlayOverlappingTouchHandlingView.getResources().getString(R.string.accessibility_desc_lock_screen) : null);
                                break;
                            default:
                                this.$view.overlappingAccessibilityViewBounds = (Rect) obj;
                                break;
                        }
                        return unit;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02331(MutableStateFlow mutableStateFlow, UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, Continuation continuation) {
                    super(2, continuation);
                    this.$isLongPressHandlingEnabled = mutableStateFlow;
                    this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02331(this.$isLongPressHandlingEnabled, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((C02331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$isLongPressHandlingEnabled;
                        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                        C02341 c02341 = new C02341(0);
                        c02341.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c02341, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function3 {
                final /* synthetic */ FalsingManager $falsingManager;
                final /* synthetic */ MutableStateFlow $isLongPressHandlingEnabled;
                final /* synthetic */ Function2 $onSingleTap;
                final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class AnonymousClass2 implements TouchHandlingView.Listener {
                    public /* synthetic */ FalsingManager $falsingManager;
                    public /* synthetic */ Function2 $onSingleTap;
                    public /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;

                    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
                    public final void onLongPressDetected(View view, boolean z) {
                        if (z || !this.$falsingManager.isFalseLongTap(1)) {
                            KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = this.$viewModel;
                            MSDLPlayer mSDLPlayer = keyguardTouchHandlingViewModel.msdlPlayer;
                            MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
                            MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                            mSDLPlayer.playToken(mSDLToken, null);
                            KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor = keyguardTouchHandlingViewModel.interactor;
                            if (((Boolean) keyguardTouchHandlingInteractor.isLongPressHandlingEnabled.$$delegate_0.getValue()).booleanValue()) {
                                if (z) {
                                    StateFlowImpl stateFlowImpl = keyguardTouchHandlingInteractor._shouldOpenSettings;
                                    Boolean bool = Boolean.TRUE;
                                    stateFlowImpl.getClass();
                                    stateFlowImpl.updateState(null, bool);
                                    return;
                                }
                                StateFlowImpl stateFlowImpl2 = keyguardTouchHandlingInteractor._isMenuVisible;
                                Boolean bool2 = Boolean.TRUE;
                                stateFlowImpl2.getClass();
                                stateFlowImpl2.updateState(null, bool2);
                                keyguardTouchHandlingInteractor.scheduleAutomaticMenuHiding();
                                keyguardTouchHandlingInteractor.logger.log(KeyguardTouchHandlingInteractor.LogEvents.LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN);
                            }
                        }
                    }

                    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
                    public final void onSingleTapDetected(int i, int i2) {
                        if (this.$falsingManager.isFalseTap(1)) {
                            return;
                        }
                        this.$onSingleTap.invoke(Integer.valueOf(i), Integer.valueOf(i2));
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder$bind$1$1$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C02353 extends SuspendLambda implements Function2 {
                    final /* synthetic */ UdfpsAccessibilityOverlayOverlappingTouchHandlingView $view;
                    final /* synthetic */ KeyguardTouchHandlingViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C02353(KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel, UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = keyguardTouchHandlingViewModel;
                        this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C02353(this.$viewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C02353) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$viewModel.accessibilityOverlayBoundsWhenListeningForUdfps;
                            UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                            C02331.C02341 c02341 = new C02331.C02341(i2);
                            c02341.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(c02341, this) == coroutineSingletons) {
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
                public AnonymousClass3(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, MutableStateFlow mutableStateFlow, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
                    super(3, continuation);
                    this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                    this.$isLongPressHandlingEnabled = mutableStateFlow;
                    this.$falsingManager = falsingManager;
                    this.$onSingleTap = function2;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$view, this.$isLongPressHandlingEnabled, this.$falsingManager, this.$onSingleTap, (Continuation) obj3);
                    anonymousClass3.L$0 = (CoroutineScope) obj;
                    anonymousClass3.L$1 = (KeyguardTouchHandlingViewModel) obj2;
                    anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel = (KeyguardTouchHandlingViewModel) this.L$1;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                    }
                    ResultKt.throwOnFailure(obj);
                    UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                    MutableStateFlow mutableStateFlow = this.$isLongPressHandlingEnabled;
                    KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0 = new KeyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0();
                    keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$0 = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                    keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$1 = keyguardTouchHandlingViewModel;
                    keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0.f$2 = mutableStateFlow;
                    VarHandle.storeStoreFence();
                    SnapshotViewBindingKt.setSnapshotBinding$default(udfpsAccessibilityOverlayOverlappingTouchHandlingView, keyguardTouchViewBinder$bind$1$1$3$$ExternalSyntheticLambda0);
                    UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView2 = this.$view;
                    FalsingManager falsingManager = this.$falsingManager;
                    Function2 function2 = this.$onSingleTap;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.$falsingManager = falsingManager;
                    anonymousClass2.$viewModel = keyguardTouchHandlingViewModel;
                    anonymousClass2.$onSingleTap = function2;
                    VarHandle.storeStoreFence();
                    udfpsAccessibilityOverlayOverlappingTouchHandlingView2.listener = anonymousClass2;
                    BuildersKt.launch$default(coroutineScope, null, null, new C02353(keyguardTouchHandlingViewModel, udfpsAccessibilityOverlayOverlappingTouchHandlingView2, null), 3);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    DelayKt.awaitCancellation(this);
                    return coroutineSingletons;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02321(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, MutableStateFlow mutableStateFlow, KeyguardTouchHandlingViewModel.Factory factory, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
                super(2, continuation);
                this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
                this.$isLongPressHandlingEnabled = mutableStateFlow;
                this.$viewModelFactory = factory;
                this.$falsingManager = falsingManager;
                this.$onSingleTap = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02321 c02321 = new C02321(this.$view, this.$isLongPressHandlingEnabled, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, continuation);
                c02321.L$0 = obj;
                return c02321;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C02321) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardTouchViewBinder#viewModel.isLongPressHandlingEnabled", null, null, new C02331(this.$isLongPressHandlingEnabled, this.$view, null), 6);
                UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = this.$view;
                WindowLifecycleState windowLifecycleState = WindowLifecycleState.ATTACHED;
                KeyguardTouchHandlingViewModel.Factory factory = this.$viewModelFactory;
                KeyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0 keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new KeyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0();
                keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = factory;
                VarHandle.storeStoreFence();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(udfpsAccessibilityOverlayOverlappingTouchHandlingView, this.$isLongPressHandlingEnabled, this.$falsingManager, this.$onSingleTap, null);
                this.L$0 = null;
                this.label = 1;
                SysUiViewModelKt.viewModel(udfpsAccessibilityOverlayOverlappingTouchHandlingView, "KeyguardTouchViewBinderViewModel", windowLifecycleState, keyguardTouchViewBinder$bind$1$1$$ExternalSyntheticLambda0, anonymousClass3, this);
                return coroutineSingletons;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, KeyguardTouchHandlingViewModel.Factory factory, FalsingManager falsingManager, Function2 function2, Continuation continuation) {
            super(3, continuation);
            this.$view = udfpsAccessibilityOverlayOverlappingTouchHandlingView;
            this.$viewModelFactory = factory;
            this.$falsingManager = falsingManager;
            this.$onSingleTap = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C02321 c02321 = new C02321(this.$view, stateFlowImplMutableStateFlow, this.$viewModelFactory, this.$falsingManager, this.$onSingleTap, null);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02321, this) == coroutineSingletons) {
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

    public static final void bind(UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView, KeyguardTouchHandlingViewModel.Factory factory, NotificationPanelViewController$$ExternalSyntheticLambda9 notificationPanelViewController$$ExternalSyntheticLambda9, FalsingManager falsingManager) {
        udfpsAccessibilityOverlayOverlappingTouchHandlingView.accessibilityHintLongPressAction = new AccessibilityNodeInfo.AccessibilityAction(32, udfpsAccessibilityOverlayOverlappingTouchHandlingView.getResources().getString(R.string.lock_screen_settings));
        RepeatWhenAttachedKt.repeatWhenAttached$default(udfpsAccessibilityOverlayOverlappingTouchHandlingView, null, new AnonymousClass1(udfpsAccessibilityOverlayOverlappingTouchHandlingView, factory, falsingManager, notificationPanelViewController$$ExternalSyntheticLambda9, null), 3);
    }
}
