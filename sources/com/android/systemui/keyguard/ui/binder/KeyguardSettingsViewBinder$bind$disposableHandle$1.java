package com.android.systemui.keyguard.ui.binder;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardSettingsViewBinder$bind$disposableHandle$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ActivityStarter $activityStarter;
    final /* synthetic */ KeyguardRootViewModel $rootViewModel;
    final /* synthetic */ KeyguardTouchHandlingViewModel.Factory $touchHandlingViewModelFactory;
    final /* synthetic */ VibratorHelper $vibratorHelper;
    final /* synthetic */ View $view;
    final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityStarter $activityStarter;
        final /* synthetic */ KeyguardRootViewModel $rootViewModel;
        final /* synthetic */ Lazy $touchHandlingViewModel$delegate;
        final /* synthetic */ VibratorHelper $vibratorHelper;
        final /* synthetic */ View $view;
        final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02201 extends SuspendLambda implements Function2 {
            final /* synthetic */ VibratorHelper $vibratorHelper;
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02211 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ View $view;
                public /* synthetic */ Object $viewModel;

                public /* synthetic */ C02211(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = (KeyguardSettingsMenuViewModel) this.$viewModel;
                            View view = this.$view;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            KeyguardSettingsViewBinder$animateVisibility$1 keyguardSettingsViewBinder$animateVisibility$1 = new KeyguardSettingsViewBinder$animateVisibility$1(0);
                            keyguardSettingsViewBinder$animateVisibility$1.$visible = zBooleanValue;
                            keyguardSettingsViewBinder$animateVisibility$1.$this_animateVisibility = view;
                            VarHandle.storeStoreFence();
                            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.withStartAction(keyguardSettingsViewBinder$animateVisibility$1).alpha(zBooleanValue ? 1.0f : 0.0f);
                            KeyguardSettingsViewBinder$animateVisibility$1 keyguardSettingsViewBinder$animateVisibility$12 = new KeyguardSettingsViewBinder$animateVisibility$1(1);
                            keyguardSettingsViewBinder$animateVisibility$12.$visible = zBooleanValue;
                            keyguardSettingsViewBinder$animateVisibility$12.$this_animateVisibility = view;
                            VarHandle.storeStoreFence();
                            viewPropertyAnimatorAlpha.withEndAction(keyguardSettingsViewBinder$animateVisibility$12).start();
                            if (zBooleanValue) {
                                TextView textView = (TextView) this.$view.requireViewById(R.id.text);
                                View view2 = this.$view;
                                KeyguardSettingsButtonOnTouchListener keyguardSettingsButtonOnTouchListener = new KeyguardSettingsButtonOnTouchListener();
                                keyguardSettingsButtonOnTouchListener.viewModel = keyguardSettingsMenuViewModel;
                                keyguardSettingsButtonOnTouchListener.downPositionDisplayCoords = new PointF();
                                VarHandle.storeStoreFence();
                                view2.setOnTouchListener(keyguardSettingsButtonOnTouchListener);
                                IconViewBinder.bind(keyguardSettingsMenuViewModel.icon, (ImageView) this.$view.requireViewById(R.id.icon));
                                Text.Resource resource = keyguardSettingsMenuViewModel.text;
                                if (resource == null) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                textView.setText(textView.getContext().getString(resource.res));
                                textView.sendAccessibilityEvent(8);
                            }
                            return unit;
                        default:
                            Point point = (Point) obj;
                            if (this.$view.getVisibility() == 0) {
                                Rect rect = new Rect();
                                this.$view.getHitRect(rect);
                                if (!rect.contains(point.x, point.y)) {
                                    ((KeyguardTouchHandlingViewModel) ((Lazy) this.$viewModel).getValue()).interactor.hideMenu();
                                }
                            }
                            return unit;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02201(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$view = view;
                this.$vibratorHelper = vibratorHelper;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02201(this.$viewModel, this.$view, this.$vibratorHelper, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02201) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$viewModel.isVisible);
                    View view = this.$view;
                    KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = this.$viewModel;
                    C02211 c02211 = new C02211(0);
                    c02211.$view = view;
                    c02211.$viewModel = keyguardSettingsMenuViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c02211, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ ActivityStarter $activityStarter;
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02222 implements FlowCollector {
                public /* synthetic */ ActivityStarter $activityStarter;
                public /* synthetic */ View $view;
                public /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((Boolean) obj).getClass();
                    ActivityStarter activityStarter = this.$activityStarter;
                    View view = this.$view;
                    Context context = view.getContext();
                    Intent intent = new Intent("android.intent.action.SET_WALLPAPER");
                    intent.setFlags(268435456);
                    String string = context.getString(R.string.config_wallpaperPickerPackage);
                    string.getClass();
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        intent.setPackage(string);
                    }
                    intent.putExtra("com.android.wallpaper.LAUNCH_SOURCE", "app_launched_keyguard");
                    activityStarter.postStartActivityDismissingKeyguard(intent, 0, ActivityTransitionAnimator.Companion.fromView$default(view, null, 62), view.getContext().getString(R.string.keyguard_unlock_to_customize_ls));
                    StateFlowImpl stateFlowImpl = this.$viewModel.interactor._shouldOpenSettings;
                    Boolean bool = Boolean.FALSE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, ActivityStarter activityStarter, View view, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$activityStarter = activityStarter;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$activityStarter, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel = this.$viewModel;
                ReadonlyStateFlow readonlyStateFlow = keyguardSettingsMenuViewModel.shouldOpenSettings;
                ActivityStarter activityStarter = this.$activityStarter;
                View view = this.$view;
                C02222 c02222 = new C02222();
                c02222.$activityStarter = activityStarter;
                c02222.$view = view;
                c02222.$viewModel = keyguardSettingsMenuViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1$2 keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1$2 = new KeyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1$2();
                keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c02222;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(keyguardSettingsViewBinder$bind$disposableHandle$1$1$2$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != coroutineSingletons) {
                    objCollect = unit;
                }
                return objCollect == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardRootViewModel $rootViewModel;
            final /* synthetic */ Lazy $touchHandlingViewModel$delegate;
            final /* synthetic */ View $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardRootViewModel keyguardRootViewModel, View view, Lazy lazy, Continuation continuation) {
                super(2, continuation);
                this.$rootViewModel = keyguardRootViewModel;
                this.$view = view;
                this.$touchHandlingViewModel$delegate = lazy;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.$rootViewModel, this.$view, this.$touchHandlingViewModel$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SafeFlow safeFlow;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    KeyguardRootViewModel keyguardRootViewModel = this.$rootViewModel;
                    if (keyguardRootViewModel != null && (safeFlow = keyguardRootViewModel.lastRootViewTapPosition) != null) {
                        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(safeFlow);
                        View view = this.$view;
                        Lazy lazy = this.$touchHandlingViewModel$delegate;
                        C02201.C02211 c02211 = new C02201.C02211(i2);
                        c02211.$view = view;
                        c02211.$viewModel = lazy;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull.collect(c02211, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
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

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ View $view;
            final /* synthetic */ KeyguardSettingsMenuViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder$bind$disposableHandle$1$1$4$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C02231 implements FlowCollector {
                public /* synthetic */ View $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ((TextView) this.$view.requireViewById(R.id.text)).setTextSize(0, ((Number) obj).intValue());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = keyguardSettingsMenuViewModel;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$viewModel, this.$view, continuation);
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
                    ChannelFlowTransformLatest channelFlowTransformLatest = this.$viewModel.textSize;
                    View view = this.$view;
                    C02231 c02231 = new C02231();
                    c02231.$view = view;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c02231, this) == coroutineSingletons) {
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
        public AnonymousClass1(ActivityStarter activityStarter, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, KeyguardRootViewModel keyguardRootViewModel, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$activityStarter = activityStarter;
            this.$viewModel = keyguardSettingsMenuViewModel;
            this.$view = view;
            this.$vibratorHelper = vibratorHelper;
            this.$rootViewModel = keyguardRootViewModel;
            this.$touchHandlingViewModel$delegate = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, this.$touchHandlingViewModel$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.isVisible", null, null, new C02201(this.$viewModel, this.$view, this.$vibratorHelper, null), 6);
            ActivityStarter activityStarter = this.$activityStarter;
            if (activityStarter != null) {
                CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.shouldOpenSettings", null, null, new AnonymousClass2(this.$viewModel, activityStarter, this.$view, null), 6);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#rootViewModel?.lastRootViewTapPosition", null, null, new AnonymousClass3(this.$rootViewModel, this.$view, this.$touchHandlingViewModel$delegate, null), 6);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "KeyguardSettingsViewBinder#viewModel.textSize", null, null, new AnonymousClass4(this.$viewModel, this.$view, null), 6);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardSettingsViewBinder$bind$disposableHandle$1(KeyguardTouchHandlingViewModel.Factory factory, ActivityStarter activityStarter, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, View view, VibratorHelper vibratorHelper, KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
        super(3, continuation);
        this.$touchHandlingViewModelFactory = factory;
        this.$activityStarter = activityStarter;
        this.$viewModel = keyguardSettingsMenuViewModel;
        this.$view = view;
        this.$vibratorHelper = vibratorHelper;
        this.$rootViewModel = keyguardRootViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardSettingsViewBinder$bind$disposableHandle$1 keyguardSettingsViewBinder$bind$disposableHandle$1 = new KeyguardSettingsViewBinder$bind$disposableHandle$1(this.$touchHandlingViewModelFactory, this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, (Continuation) obj3);
        keyguardSettingsViewBinder$bind$disposableHandle$1.L$0 = (LifecycleOwner) obj;
        return keyguardSettingsViewBinder$bind$disposableHandle$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTouchHandlingViewModel.Factory factory = this.$touchHandlingViewModelFactory;
            KeyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0 keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0 = new KeyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0();
            keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0.f$0 = factory;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(keyguardSettingsViewBinder$bind$disposableHandle$1$$ExternalSyntheticLambda0);
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityStarter, this.$viewModel, this.$view, this.$vibratorHelper, this.$rootViewModel, lazy, null);
            this.L$0 = null;
            this.L$1 = null;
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
