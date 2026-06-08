package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.binder.IconViewBinder;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelCommon;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MobileIconBinder {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View $activityContainer;
        final /* synthetic */ ImageView $activityIn;
        final /* synthetic */ ImageView $activityOut;
        final /* synthetic */ MutableStateFlow $decorTint;
        final /* synthetic */ StatusBarIconView $dotView;
        final /* synthetic */ ImageView $endSideRoamingView;
        final /* synthetic */ MutableStateFlow $iconTint;
        final /* synthetic */ ImageView $iconView;
        final /* synthetic */ Ref$BooleanRef $isCollecting;
        final /* synthetic */ MobileViewLogger $logger;
        final /* synthetic */ SignalDrawable $mobileDrawable;
        final /* synthetic */ ViewGroup $mobileGroupView;
        final /* synthetic */ FrameLayout $networkTypeContainer;
        final /* synthetic */ ImageView $networkTypeView;
        final /* synthetic */ Space $roamingSpace;
        final /* synthetic */ ImageView $roamingView;
        final /* synthetic */ ViewGroup $view;
        final /* synthetic */ LocationBasedMobileViewModel $viewModel;
        final /* synthetic */ MutableStateFlow $visibilityState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03971 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03981 extends SuspendLambda implements Function2 {
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03991 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04001 implements FlowCollector {
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            VerboseMobileViewLogger verboseMobileViewLogger = locationBasedMobileViewModel.verboseLogger;
                            if (verboseMobileViewLogger != null) {
                                ViewGroup viewGroup = this.$view;
                                int subscriptionId = locationBasedMobileViewModel.commonImpl.getSubscriptionId();
                                LogBuffer logBuffer = verboseMobileViewLogger.buffer;
                                LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", LogLevel.VERBOSE, new VerboseMobileViewLogger$$ExternalSyntheticLambda0(2), null);
                                ((LogMessageImpl) logMessageObtain).str1 = Integer.toHexString(System.identityHashCode(viewGroup));
                                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                                logMessageImpl.int1 = subscriptionId;
                                logMessageImpl.bool1 = zBooleanValue;
                                logBuffer.commit(logMessageObtain);
                            }
                            this.$view.setVisibility(zBooleanValue ? 0 : 8);
                            this.$view.requestLayout();
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03991(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03991(this.$viewModel, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((C03991) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            StateFlow stateFlowIsVisible = this.$viewModel.isVisible();
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            C04001 c04001 = new C04001();
                            c04001.$viewModel = locationBasedMobileViewModel;
                            c04001.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (stateFlowIsVisible.collect(c04001, this) == coroutineSingletons) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03981(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$view = viewGroup;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C03981 c03981 = new C03981(this.$viewModel, this.$view, continuation);
                    c03981.L$0 = obj;
                    return c03981;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C03981 c03981 = (C03981) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c03981.invokeSuspend(unit);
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
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03991(this.$viewModel, this.$view, null), 7);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03971(LifecycleOwner lifecycleOwner, LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$viewModel = locationBasedMobileViewModel;
                this.$view = viewGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03971(this.$$this$repeatWhenAttached, this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03971) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.CREATED;
                    C03981 c03981 = new C03981(this.$viewModel, this.$view, null);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03981, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ View $activityContainer;
            final /* synthetic */ ImageView $activityIn;
            final /* synthetic */ ImageView $activityOut;
            final /* synthetic */ MutableStateFlow $decorTint;
            final /* synthetic */ StatusBarIconView $dotView;
            final /* synthetic */ ImageView $endSideRoamingView;
            final /* synthetic */ MutableStateFlow $iconTint;
            final /* synthetic */ ImageView $iconView;
            final /* synthetic */ Ref$BooleanRef $isCollecting;
            final /* synthetic */ MobileViewLogger $logger;
            final /* synthetic */ SignalDrawable $mobileDrawable;
            final /* synthetic */ ViewGroup $mobileGroupView;
            final /* synthetic */ FrameLayout $networkTypeContainer;
            final /* synthetic */ ImageView $networkTypeView;
            final /* synthetic */ Space $roamingSpace;
            final /* synthetic */ ImageView $roamingView;
            final /* synthetic */ ViewGroup $view;
            final /* synthetic */ LocationBasedMobileViewModel $viewModel;
            final /* synthetic */ MutableStateFlow $visibilityState;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04011 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $activityContainer;
                final /* synthetic */ ImageView $activityIn;
                final /* synthetic */ ImageView $activityOut;
                final /* synthetic */ MutableStateFlow $decorTint;
                final /* synthetic */ StatusBarIconView $dotView;
                final /* synthetic */ ImageView $endSideRoamingView;
                final /* synthetic */ MutableStateFlow $iconTint;
                final /* synthetic */ ImageView $iconView;
                final /* synthetic */ Ref$BooleanRef $isCollecting;
                final /* synthetic */ MobileViewLogger $logger;
                final /* synthetic */ SignalDrawable $mobileDrawable;
                final /* synthetic */ ViewGroup $mobileGroupView;
                final /* synthetic */ FrameLayout $networkTypeContainer;
                final /* synthetic */ ImageView $networkTypeView;
                final /* synthetic */ Space $roamingSpace;
                final /* synthetic */ ImageView $roamingView;
                final /* synthetic */ ViewGroup $view;
                final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                final /* synthetic */ MutableStateFlow $visibilityState;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04021 extends SuspendLambda implements Function2 {
                    final /* synthetic */ StatusBarIconView $dotView;
                    final /* synthetic */ ViewGroup $mobileGroupView;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ MutableStateFlow $visibilityState;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04031 implements FlowCollector {
                        public /* synthetic */ Object $dotView;
                        public /* synthetic */ Object $mobileGroupView;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;

                        public /* synthetic */ C04031(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    int iIntValue = ((Number) obj).intValue();
                                    ViewGroup viewGroup = (ViewGroup) this.$mobileGroupView;
                                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.$dotView;
                                    if (iIntValue == 0) {
                                        viewGroup.setVisibility(0);
                                        statusBarIconView.setVisibility(8);
                                    } else if (iIntValue == 1) {
                                        viewGroup.setVisibility(4);
                                        statusBarIconView.setVisibility(0);
                                    } else if (iIntValue == 2) {
                                        viewGroup.setVisibility(4);
                                        statusBarIconView.setVisibility(4);
                                    }
                                    ((ViewGroup) this.$view).requestLayout();
                                    break;
                                default:
                                    Icon.Resource resource = (Icon.Resource) obj;
                                    MutableStateFlow mutableStateFlow = (MutableStateFlow) this.$view;
                                    ((FrameLayout) this.$mobileGroupView).setBackgroundResource(resource != null ? resource.resId : 0);
                                    if ((resource != null ? Integer.valueOf(resource.resId) : null) != null) {
                                        ((FrameLayout) this.$mobileGroupView).setBackgroundTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).tint));
                                        ((ImageView) this.$dotView).setImageTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).contrast));
                                    } else {
                                        ((ImageView) this.$dotView).setImageTintList(ColorStateList.valueOf(((MobileIconColors) mutableStateFlow.getValue()).tint));
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04021(MutableStateFlow mutableStateFlow, ViewGroup viewGroup, StatusBarIconView statusBarIconView, ViewGroup viewGroup2, Continuation continuation) {
                        super(2, continuation);
                        this.$visibilityState = mutableStateFlow;
                        this.$mobileGroupView = viewGroup;
                        this.$dotView = statusBarIconView;
                        this.$view = viewGroup2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04021(this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$view, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((C04021) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$visibilityState;
                            ViewGroup viewGroup = this.$mobileGroupView;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            ViewGroup viewGroup2 = this.$view;
                            C04031 c04031 = new C04031(0);
                            c04031.$mobileGroupView = viewGroup;
                            c04031.$dotView = statusBarIconView;
                            c04031.$view = viewGroup2;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c04031, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$10, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass10 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityOut;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass10(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityOut = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass10(this.$viewModel, this.$activityOut, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityOutVisible = this.$viewModel.commonImpl.getActivityOutVisible();
                            ImageView imageView = this.$activityOut;
                            AnonymousClass6.C04091 c04091 = new AnonymousClass6.C04091(i2);
                            c04091.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityOutVisible.collect(c04091, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$11, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass11 extends SuspendLambda implements Function2 {
                    final /* synthetic */ View $activityContainer;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass11(LocationBasedMobileViewModel locationBasedMobileViewModel, View view, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityContainer = view;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass11(this.$viewModel, this.$activityContainer, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityContainerVisible = this.$viewModel.commonImpl.getActivityContainerVisible();
                            View view = this.$activityContainer;
                            AnonymousClass3.C04081 c04081 = new AnonymousClass3.C04081(i2);
                            c04081.$view = view;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityContainerVisible.collect(c04081, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$12, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass12 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityIn;
                    final /* synthetic */ ImageView $activityOut;
                    final /* synthetic */ StatusBarIconView $dotView;
                    final /* synthetic */ ImageView $endSideRoamingView;
                    final /* synthetic */ MutableStateFlow $iconTint;
                    final /* synthetic */ ImageView $iconView;
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ ImageView $roamingView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$12$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04041 implements FlowCollector {
                        public /* synthetic */ ImageView $activityIn;
                        public /* synthetic */ ImageView $activityOut;
                        public /* synthetic */ StatusBarIconView $dotView;
                        public /* synthetic */ ImageView $endSideRoamingView;
                        public /* synthetic */ ImageView $iconView;
                        public /* synthetic */ FrameLayout $networkTypeContainer;
                        public /* synthetic */ ImageView $networkTypeView;
                        public /* synthetic */ ImageView $roamingView;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            MobileIconColors mobileIconColors = (MobileIconColors) obj;
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(mobileIconColors.tint);
                            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(mobileIconColors.contrast);
                            this.$iconView.setImageTintList(colorStateListValueOf);
                            if (this.$viewModel.commonImpl.getNetworkTypeBackground().getValue() != null) {
                                this.$networkTypeContainer.setBackgroundTintList(colorStateListValueOf);
                                this.$networkTypeView.setImageTintList(colorStateListValueOf2);
                            } else {
                                this.$networkTypeView.setImageTintList(colorStateListValueOf);
                            }
                            this.$roamingView.setImageTintList(colorStateListValueOf);
                            this.$endSideRoamingView.setImageTintList(colorStateListValueOf);
                            this.$activityIn.setImageTintList(colorStateListValueOf);
                            this.$activityOut.setImageTintList(colorStateListValueOf);
                            this.$dotView.setDecorColor(mobileIconColors.tint);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass12(MutableStateFlow mutableStateFlow, ImageView imageView, LocationBasedMobileViewModel locationBasedMobileViewModel, FrameLayout frameLayout, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, StatusBarIconView statusBarIconView, Continuation continuation) {
                        super(2, continuation);
                        this.$iconTint = mutableStateFlow;
                        this.$iconView = imageView;
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$networkTypeContainer = frameLayout;
                        this.$networkTypeView = imageView2;
                        this.$roamingView = imageView3;
                        this.$endSideRoamingView = imageView4;
                        this.$activityIn = imageView5;
                        this.$activityOut = imageView6;
                        this.$dotView = statusBarIconView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass12(this.$iconTint, this.$iconView, this.$viewModel, this.$networkTypeContainer, this.$networkTypeView, this.$roamingView, this.$endSideRoamingView, this.$activityIn, this.$activityOut, this.$dotView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$iconTint;
                            ImageView imageView = this.$iconView;
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            ImageView imageView2 = this.$networkTypeView;
                            ImageView imageView3 = this.$roamingView;
                            ImageView imageView4 = this.$endSideRoamingView;
                            ImageView imageView5 = this.$activityIn;
                            ImageView imageView6 = this.$activityOut;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            C04041 c04041 = new C04041();
                            c04041.$iconView = imageView;
                            c04041.$viewModel = locationBasedMobileViewModel;
                            c04041.$networkTypeContainer = frameLayout;
                            c04041.$networkTypeView = imageView2;
                            c04041.$roamingView = imageView3;
                            c04041.$endSideRoamingView = imageView4;
                            c04041.$activityIn = imageView5;
                            c04041.$activityOut = imageView6;
                            c04041.$dotView = statusBarIconView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c04041, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$13, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass13 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MutableStateFlow $decorTint;
                    final /* synthetic */ StatusBarIconView $dotView;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass13(MutableStateFlow mutableStateFlow, StatusBarIconView statusBarIconView, Continuation continuation) {
                        super(2, continuation);
                        this.$decorTint = mutableStateFlow;
                        this.$dotView = statusBarIconView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass13(this.$decorTint, this.$dotView, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            MutableStateFlow mutableStateFlow = this.$decorTint;
                            StatusBarIconView statusBarIconView = this.$dotView;
                            AnonymousClass3.C04081 c04081 = new AnonymousClass3.C04081(2);
                            c04081.$view = statusBarIconView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (mutableStateFlow.collect(c04081, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04052 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $iconView;
                    final /* synthetic */ SignalDrawable $mobileDrawable;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$2$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C04061 extends SuspendLambda implements Function3 {
                        /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            C04061 c04061 = new C04061(3, (Continuation) obj3);
                            c04061.L$0 = (SignalIconModel) obj;
                            c04061.L$1 = (SignalIconModel) obj2;
                            return c04061.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            SignalIconModel signalIconModel = (SignalIconModel) this.L$0;
                            SignalIconModel signalIconModel2 = (SignalIconModel) this.L$1;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            boolean z = true;
                            if (signalIconModel != null && (!(signalIconModel instanceof SignalIconModel.Cellular) || !(signalIconModel2 instanceof SignalIconModel.Cellular) || ((SignalIconModel.Cellular) signalIconModel).numberOfLevels == ((SignalIconModel.Cellular) signalIconModel2).numberOfLevels)) {
                                z = false;
                            }
                            return new Pair(Boolean.valueOf(z), signalIconModel2);
                        }
                    }

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$2$2, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04072 implements FlowCollector {
                        public /* synthetic */ ImageView $iconView;
                        public /* synthetic */ Object $mobileDrawable;
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ ViewGroup $view;
                        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

                        public /* synthetic */ C04072(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    Pair pair = (Pair) obj;
                                    SignalDrawable signalDrawable = (SignalDrawable) this.$mobileDrawable;
                                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                                    boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                                    SignalIconModel signalIconModel = (SignalIconModel) pair.component2();
                                    if (signalIconModel instanceof SignalIconModel.Cellular) {
                                        SignalIconModel.Cellular cellular = (SignalIconModel.Cellular) signalIconModel;
                                        int signalDrawableState = cellular.toSignalDrawableState();
                                        VerboseMobileViewLogger verboseMobileViewLogger = locationBasedMobileViewModel.verboseLogger;
                                        MobileIconViewModelCommon mobileIconViewModelCommon = locationBasedMobileViewModel.commonImpl;
                                        if (verboseMobileViewLogger != null) {
                                            ViewGroup viewGroup = this.$view;
                                            int subscriptionId = mobileIconViewModelCommon.getSubscriptionId();
                                            LogBuffer logBuffer = verboseMobileViewLogger.buffer;
                                            LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", LogLevel.VERBOSE, new VerboseMobileViewLogger$$ExternalSyntheticLambda0(0), null);
                                            ((LogMessageImpl) logMessageObtain).str1 = Integer.toHexString(System.identityHashCode(viewGroup));
                                            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                                            logMessageImpl.int1 = subscriptionId;
                                            logMessageImpl.int2 = cellular.level;
                                            logMessageImpl.long1 = cellular.numberOfLevels;
                                            logMessageImpl.long2 = signalDrawableState;
                                            logMessageImpl.bool1 = cellular.showExclamationMark;
                                            logMessageImpl.bool2 = zBooleanValue;
                                            logBuffer.commit(logMessageObtain);
                                        }
                                        this.$iconView.setImageDrawable(signalDrawable);
                                        signalDrawable.setLevel(signalDrawableState);
                                        VerboseMobileViewLogger verboseMobileViewLogger2 = locationBasedMobileViewModel.verboseLogger;
                                        if (verboseMobileViewLogger2 != null) {
                                            ViewGroup viewGroup2 = this.$view;
                                            int subscriptionId2 = mobileIconViewModelCommon.getSubscriptionId();
                                            int iUnpackLevel = signalDrawable.unpackLevel(signalDrawable.getLevel());
                                            LogBuffer logBuffer2 = verboseMobileViewLogger2.buffer;
                                            LogMessage logMessageObtain2 = logBuffer2.obtain("VerboseMobileViewLogger", LogLevel.VERBOSE, new VerboseMobileViewLogger$$ExternalSyntheticLambda0(1), null);
                                            ((LogMessageImpl) logMessageObtain2).str1 = Integer.toHexString(System.identityHashCode(viewGroup2));
                                            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                                            logMessageImpl2.int1 = subscriptionId2;
                                            logMessageImpl2.int2 = iUnpackLevel;
                                            logBuffer2.commit(logMessageObtain2);
                                        }
                                    } else if (signalIconModel instanceof SignalIconModel.Satellite) {
                                        VerboseMobileViewLogger verboseMobileViewLogger3 = locationBasedMobileViewModel.verboseLogger;
                                        if (verboseMobileViewLogger3 != null) {
                                            ViewGroup viewGroup3 = this.$view;
                                            int subscriptionId3 = locationBasedMobileViewModel.commonImpl.getSubscriptionId();
                                            LogBuffer logBuffer3 = verboseMobileViewLogger3.buffer;
                                            LogMessage logMessageObtain3 = logBuffer3.obtain("VerboseMobileViewLogger", LogLevel.VERBOSE, new VerboseMobileViewLogger$$ExternalSyntheticLambda0(4), null);
                                            ((LogMessageImpl) logMessageObtain3).str1 = Integer.toHexString(System.identityHashCode(viewGroup3));
                                            LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
                                            logMessageImpl3.int1 = subscriptionId3;
                                            logMessageImpl3.int2 = ((SignalIconModel.Satellite) signalIconModel).level;
                                            logBuffer3.commit(logMessageObtain3);
                                        }
                                        IconViewBinder.bind(((SignalIconModel.Satellite) signalIconModel).icon, this.$iconView);
                                    }
                                    if (zBooleanValue) {
                                        this.$iconView.requestLayout();
                                    }
                                    break;
                                default:
                                    Icon.Resource resource = (Icon.Resource) obj;
                                    LocationBasedMobileViewModel locationBasedMobileViewModel2 = this.$viewModel;
                                    VerboseMobileViewLogger verboseMobileViewLogger4 = locationBasedMobileViewModel2.verboseLogger;
                                    if (verboseMobileViewLogger4 != null) {
                                        ViewGroup viewGroup4 = this.$view;
                                        int subscriptionId4 = locationBasedMobileViewModel2.commonImpl.getSubscriptionId();
                                        LogBuffer logBuffer4 = verboseMobileViewLogger4.buffer;
                                        LogMessage logMessageObtain4 = logBuffer4.obtain("VerboseMobileViewLogger", LogLevel.VERBOSE, new VerboseMobileViewLogger$$ExternalSyntheticLambda0(3), null);
                                        ((LogMessageImpl) logMessageObtain4).str1 = Integer.toHexString(System.identityHashCode(viewGroup4));
                                        LogMessageImpl logMessageImpl4 = (LogMessageImpl) logMessageObtain4;
                                        logMessageImpl4.int1 = subscriptionId4;
                                        logMessageImpl4.bool1 = resource != null;
                                        logMessageImpl4.int2 = resource != null ? resource.resId : -1;
                                        logBuffer4.commit(logMessageObtain4);
                                    }
                                    if (resource != null) {
                                        IconViewBinder.bind(resource, this.$iconView);
                                    }
                                    int visibility = ((FrameLayout) this.$mobileDrawable).getVisibility();
                                    ((FrameLayout) this.$mobileDrawable).setVisibility(resource != null ? 0 : 8);
                                    if (visibility != ((FrameLayout) this.$mobileDrawable).getVisibility()) {
                                        this.$view.requestLayout();
                                    }
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C04052(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, ImageView imageView, SignalDrawable signalDrawable, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                        this.$iconView = imageView;
                        this.$mobileDrawable = signalDrawable;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C04052(this.$viewModel, this.$view, this.$iconView, this.$mobileDrawable, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C04052) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            SafeFlow safeFlowPairwiseBy = FlowKt.pairwiseBy(this.$viewModel.commonImpl.getIcon(), (Object) null, new C04061(3, null));
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            ImageView imageView = this.$iconView;
                            SignalDrawable signalDrawable = this.$mobileDrawable;
                            C04072 c04072 = new C04072(0);
                            c04072.$viewModel = locationBasedMobileViewModel;
                            c04072.$view = viewGroup;
                            c04072.$iconView = imageView;
                            c04072.$mobileDrawable = signalDrawable;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (safeFlowPairwiseBy.collect(c04072, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$3$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04081 implements FlowCollector {
                        public final /* synthetic */ int $r8$classId;
                        public /* synthetic */ Object $view;

                        public /* synthetic */ C04081(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    MobileContentDescription$Cellular mobileContentDescription$Cellular = (MobileContentDescription$Cellular) obj;
                                    ViewGroup viewGroup = (ViewGroup) this.$view;
                                    viewGroup.setContentDescription(mobileContentDescription$Cellular != null ? mobileContentDescription$Cellular.loadContentDescription(viewGroup.getContext()) : null);
                                    break;
                                case 1:
                                    ((View) this.$view).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                default:
                                    ((StatusBarIconView) this.$view).setDecorColor(((Number) obj).intValue());
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass3(this.$viewModel, this.$view, continuation);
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
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.commonImpl.getContentDescription());
                            ViewGroup viewGroup = this.$view;
                            C04081 c04081 = new C04081(0);
                            c04081.$view = viewGroup;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c04081, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ ViewGroup $view;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, FrameLayout frameLayout, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$view = viewGroup;
                        this.$networkTypeContainer = frameLayout;
                        this.$networkTypeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.$viewModel, this.$view, this.$networkTypeContainer, this.$networkTypeView, continuation);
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
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.commonImpl.getNetworkTypeIcon());
                            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                            ViewGroup viewGroup = this.$view;
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            ImageView imageView = this.$networkTypeView;
                            C04052.C04072 c04072 = new C04052.C04072(i2);
                            c04072.$viewModel = locationBasedMobileViewModel;
                            c04072.$view = viewGroup;
                            c04072.$mobileDrawable = frameLayout;
                            c04072.$iconView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c04072, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$5, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    final /* synthetic */ MutableStateFlow $iconTint;
                    final /* synthetic */ FrameLayout $networkTypeContainer;
                    final /* synthetic */ ImageView $networkTypeView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(LocationBasedMobileViewModel locationBasedMobileViewModel, FrameLayout frameLayout, MutableStateFlow mutableStateFlow, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$networkTypeContainer = frameLayout;
                        this.$iconTint = mutableStateFlow;
                        this.$networkTypeView = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.$viewModel, this.$networkTypeContainer, this.$iconTint, this.$networkTypeView, continuation);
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
                            StateFlow networkTypeBackground = this.$viewModel.commonImpl.getNetworkTypeBackground();
                            FrameLayout frameLayout = this.$networkTypeContainer;
                            MutableStateFlow mutableStateFlow = this.$iconTint;
                            ImageView imageView = this.$networkTypeView;
                            C04021.C04031 c04031 = new C04021.C04031(i2);
                            c04031.$mobileGroupView = frameLayout;
                            c04031.$view = mutableStateFlow;
                            c04031.$dotView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (networkTypeBackground.collect(c04031, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$6, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $endSideRoamingView;
                    final /* synthetic */ Space $roamingSpace;
                    final /* synthetic */ ImageView $roamingView;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$6$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    public final class C04091 implements FlowCollector {
                        public /* synthetic */ ImageView $endSideRoamingView;
                        public final /* synthetic */ int $r8$classId;

                        public /* synthetic */ C04091(int i) {
                            this.$r8$classId = i;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            switch (this.$r8$classId) {
                                case 0:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                case 1:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                                default:
                                    this.$endSideRoamingView.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, ImageView imageView2, Space space, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$endSideRoamingView = imageView;
                        this.$roamingView = imageView2;
                        this.$roamingSpace = space;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.$viewModel, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, continuation);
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
                            Flow flowDistinctUntilChanged = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.$viewModel.commonImpl.getRoaming());
                            ImageView imageView = this.$endSideRoamingView;
                            C04091 c04091 = new C04091(0);
                            c04091.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowDistinctUntilChanged.collect(c04091, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$1$2$1$9, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass9 extends SuspendLambda implements Function2 {
                    final /* synthetic */ ImageView $activityIn;
                    final /* synthetic */ LocationBasedMobileViewModel $viewModel;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass9(LocationBasedMobileViewModel locationBasedMobileViewModel, ImageView imageView, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = locationBasedMobileViewModel;
                        this.$activityIn = imageView;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass9(this.$viewModel, this.$activityIn, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            Flow activityInVisible = this.$viewModel.commonImpl.getActivityInVisible();
                            ImageView imageView = this.$activityIn;
                            AnonymousClass6.C04091 c04091 = new AnonymousClass6.C04091(2);
                            c04091.$endSideRoamingView = imageView;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (activityInVisible.collect(c04091, this) == coroutineSingletons) {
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
                public C04011(View view, ViewGroup viewGroup, ViewGroup viewGroup2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, SignalDrawable signalDrawable, StatusBarIconView statusBarIconView, MobileViewLogger mobileViewLogger, LocationBasedMobileViewModel locationBasedMobileViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3) {
                    super(2, continuation);
                    this.$logger = mobileViewLogger;
                    this.$view = viewGroup;
                    this.$viewModel = locationBasedMobileViewModel;
                    this.$isCollecting = ref$BooleanRef;
                    this.$visibilityState = mutableStateFlow;
                    this.$mobileGroupView = viewGroup2;
                    this.$dotView = statusBarIconView;
                    this.$iconView = imageView;
                    this.$mobileDrawable = signalDrawable;
                    this.$networkTypeContainer = frameLayout;
                    this.$networkTypeView = imageView2;
                    this.$iconTint = mutableStateFlow2;
                    this.$endSideRoamingView = imageView3;
                    this.$roamingView = imageView4;
                    this.$roamingSpace = space;
                    this.$activityIn = imageView5;
                    this.$activityOut = imageView6;
                    this.$activityContainer = view;
                    this.$decorTint = mutableStateFlow3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    MobileViewLogger mobileViewLogger = this.$logger;
                    ViewGroup viewGroup = this.$view;
                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    MutableStateFlow mutableStateFlow = this.$visibilityState;
                    ViewGroup viewGroup2 = this.$mobileGroupView;
                    StatusBarIconView statusBarIconView = this.$dotView;
                    ImageView imageView = this.$iconView;
                    SignalDrawable signalDrawable = this.$mobileDrawable;
                    FrameLayout frameLayout = this.$networkTypeContainer;
                    ImageView imageView2 = this.$networkTypeView;
                    MutableStateFlow mutableStateFlow2 = this.$iconTint;
                    ImageView imageView3 = this.$endSideRoamingView;
                    ImageView imageView4 = this.$roamingView;
                    Space space = this.$roamingSpace;
                    C04011 c04011 = new C04011(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, this.$activityIn, this.$activityOut, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, continuation, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
                    c04011.L$0 = obj;
                    return c04011;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((C04011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                        MobileViewLogger mobileViewLogger = this.$logger;
                        ViewGroup viewGroup = this.$view;
                        LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                        mobileViewLogger.collectionStatuses.put(Integer.toHexString(System.identityHashCode(viewGroup)), Boolean.TRUE);
                        LogBuffer logBuffer = mobileViewLogger.buffer;
                        LogMessage logMessageObtain = logBuffer.obtain("MobileViewLogger", LogLevel.INFO, new MobileViewLogger$$ExternalSyntheticLambda0(3), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = Integer.toHexString(System.identityHashCode(viewGroup));
                        logMessageImpl.str2 = Integer.toHexString(System.identityHashCode(locationBasedMobileViewModel));
                        logMessageImpl.str3 = locationBasedMobileViewModel.location.name();
                        logBuffer.commit(logMessageObtain);
                        this.$isCollecting.element = true;
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04021(this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$view, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C04052(this.$viewModel, this.$view, this.$iconView, this.$mobileDrawable, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$viewModel, this.$view, this.$networkTypeContainer, this.$networkTypeView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.$viewModel, this.$networkTypeContainer, this.$iconTint, this.$networkTypeView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.$viewModel, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(this.$viewModel, this.$activityIn, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(this.$viewModel, this.$activityOut, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(this.$viewModel, this.$activityContainer, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass12(this.$iconTint, this.$iconView, this.$viewModel, this.$networkTypeContainer, this.$networkTypeView, this.$roamingView, this.$endSideRoamingView, this.$activityIn, this.$activityOut, this.$dotView, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass13(this.$decorTint, this.$dotView, null), 7);
                        this.L$0 = null;
                        this.label = 1;
                        DelayKt.awaitCancellation(this);
                        return coroutineSingletons;
                    } catch (Throwable th) {
                        this.$isCollecting.element = false;
                        MobileViewLogger mobileViewLogger2 = this.$logger;
                        ViewGroup viewGroup2 = this.$view;
                        LocationBasedMobileViewModel locationBasedMobileViewModel2 = this.$viewModel;
                        mobileViewLogger2.collectionStatuses.put(Integer.toHexString(System.identityHashCode(viewGroup2)), Boolean.FALSE);
                        LogBuffer logBuffer2 = mobileViewLogger2.buffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("MobileViewLogger", LogLevel.INFO, new MobileViewLogger$$ExternalSyntheticLambda0(0), null);
                        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                        logMessageImpl2.str1 = Integer.toHexString(System.identityHashCode(viewGroup2));
                        logMessageImpl2.str2 = Integer.toHexString(System.identityHashCode(locationBasedMobileViewModel2));
                        logMessageImpl2.str3 = locationBasedMobileViewModel2.location.name();
                        logBuffer2.commit(logMessageObtain2);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LifecycleOwner lifecycleOwner, MobileViewLogger mobileViewLogger, ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, ViewGroup viewGroup2, StatusBarIconView statusBarIconView, ImageView imageView, SignalDrawable signalDrawable, FrameLayout frameLayout, ImageView imageView2, MutableStateFlow mutableStateFlow2, ImageView imageView3, ImageView imageView4, Space space, ImageView imageView5, ImageView imageView6, View view, MutableStateFlow mutableStateFlow3, Continuation continuation) {
                super(2, continuation);
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$logger = mobileViewLogger;
                this.$view = viewGroup;
                this.$viewModel = locationBasedMobileViewModel;
                this.$isCollecting = ref$BooleanRef;
                this.$visibilityState = mutableStateFlow;
                this.$mobileGroupView = viewGroup2;
                this.$dotView = statusBarIconView;
                this.$iconView = imageView;
                this.$mobileDrawable = signalDrawable;
                this.$networkTypeContainer = frameLayout;
                this.$networkTypeView = imageView2;
                this.$iconTint = mutableStateFlow2;
                this.$endSideRoamingView = imageView3;
                this.$roamingView = imageView4;
                this.$roamingSpace = space;
                this.$activityIn = imageView5;
                this.$activityOut = imageView6;
                this.$activityContainer = view;
                this.$decorTint = mutableStateFlow3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$$this$repeatWhenAttached, this.$logger, this.$view, this.$viewModel, this.$isCollecting, this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$iconView, this.$mobileDrawable, this.$networkTypeContainer, this.$networkTypeView, this.$iconTint, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, this.$activityIn, this.$activityOut, this.$activityContainer, this.$decorTint, continuation);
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
                    LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    MobileViewLogger mobileViewLogger = this.$logger;
                    ViewGroup viewGroup = this.$view;
                    LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
                    Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
                    MutableStateFlow mutableStateFlow = this.$visibilityState;
                    ViewGroup viewGroup2 = this.$mobileGroupView;
                    StatusBarIconView statusBarIconView = this.$dotView;
                    ImageView imageView = this.$iconView;
                    SignalDrawable signalDrawable = this.$mobileDrawable;
                    FrameLayout frameLayout = this.$networkTypeContainer;
                    ImageView imageView2 = this.$networkTypeView;
                    MutableStateFlow mutableStateFlow2 = this.$iconTint;
                    ImageView imageView3 = this.$endSideRoamingView;
                    ImageView imageView4 = this.$roamingView;
                    Space space = this.$roamingSpace;
                    C04011 c04011 = new C04011(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, this.$activityIn, this.$activityOut, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, null, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04011, this) == coroutineSingletons) {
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
        public AnonymousClass1(View view, ViewGroup viewGroup, ViewGroup viewGroup2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, Space space, SignalDrawable signalDrawable, StatusBarIconView statusBarIconView, MobileViewLogger mobileViewLogger, LocationBasedMobileViewModel locationBasedMobileViewModel, Continuation continuation, Ref$BooleanRef ref$BooleanRef, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, MutableStateFlow mutableStateFlow3) {
            super(3, continuation);
            this.$viewModel = locationBasedMobileViewModel;
            this.$view = viewGroup;
            this.$logger = mobileViewLogger;
            this.$isCollecting = ref$BooleanRef;
            this.$visibilityState = mutableStateFlow;
            this.$mobileGroupView = viewGroup2;
            this.$dotView = statusBarIconView;
            this.$iconView = imageView;
            this.$mobileDrawable = signalDrawable;
            this.$networkTypeContainer = frameLayout;
            this.$networkTypeView = imageView2;
            this.$iconTint = mutableStateFlow2;
            this.$endSideRoamingView = imageView3;
            this.$roamingView = imageView4;
            this.$roamingSpace = space;
            this.$activityIn = imageView5;
            this.$activityOut = imageView6;
            this.$activityContainer = view;
            this.$decorTint = mutableStateFlow3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            LocationBasedMobileViewModel locationBasedMobileViewModel = this.$viewModel;
            ViewGroup viewGroup = this.$view;
            MobileViewLogger mobileViewLogger = this.$logger;
            Ref$BooleanRef ref$BooleanRef = this.$isCollecting;
            MutableStateFlow mutableStateFlow = this.$visibilityState;
            ViewGroup viewGroup2 = this.$mobileGroupView;
            StatusBarIconView statusBarIconView = this.$dotView;
            ImageView imageView = this.$iconView;
            SignalDrawable signalDrawable = this.$mobileDrawable;
            FrameLayout frameLayout = this.$networkTypeContainer;
            ImageView imageView2 = this.$networkTypeView;
            MutableStateFlow mutableStateFlow2 = this.$iconTint;
            ImageView imageView3 = this.$endSideRoamingView;
            ImageView imageView4 = this.$roamingView;
            Space space = this.$roamingSpace;
            ImageView imageView5 = this.$activityIn;
            ImageView imageView6 = this.$activityOut;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$activityContainer, viewGroup, viewGroup2, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, (Continuation) obj3, ref$BooleanRef, mutableStateFlow, mutableStateFlow2, this.$decorTint);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C03971(lifecycleOwner, this.$viewModel, this.$view, null), 7);
            CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle()), null, null, null, new AnonymousClass2(lifecycleOwner, this.$logger, this.$view, this.$viewModel, this.$isCollecting, this.$visibilityState, this.$mobileGroupView, this.$dotView, this.$iconView, this.$mobileDrawable, this.$networkTypeContainer, this.$networkTypeView, this.$iconTint, this.$endSideRoamingView, this.$roamingView, this.$roamingSpace, this.$activityIn, this.$activityOut, this.$activityContainer, this.$decorTint, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ModernStatusBarViewBinding {
        public /* synthetic */ StateFlowImpl $decorTint;
        public /* synthetic */ StateFlowImpl $iconTint;
        public /* synthetic */ Ref$BooleanRef $isCollecting;
        public /* synthetic */ LocationBasedMobileViewModel $viewModel;
        public /* synthetic */ StateFlowImpl $visibilityState;

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean getShouldIconBeVisible() {
            return ((Boolean) this.$viewModel.isVisible().getValue()).booleanValue();
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final boolean isCollecting() {
            return this.$isCollecting.element;
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onDecorTintChanged(int i) {
            this.$decorTint.updateState(null, Integer.valueOf(i));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onIconTintChanged(int i, int i2) {
            this.$iconTint.updateState(null, new MobileIconColors(i, i2));
        }

        @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
        public final void onVisibilityStateChanged(int i) {
            this.$visibilityState.updateState(null, Integer.valueOf(i));
        }
    }

    public static final AnonymousClass2 bind(ViewGroup viewGroup, LocationBasedMobileViewModel locationBasedMobileViewModel, int i, MobileViewLogger mobileViewLogger) {
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.requireViewById(R.id.mobile_group);
        View viewRequireViewById = viewGroup.requireViewById(R.id.inout_container);
        ImageView imageView = (ImageView) viewGroup.requireViewById(R.id.mobile_in);
        ImageView imageView2 = (ImageView) viewGroup.requireViewById(R.id.mobile_out);
        ImageView imageView3 = (ImageView) viewGroup.requireViewById(R.id.mobile_type);
        FrameLayout frameLayout = (FrameLayout) viewGroup.requireViewById(R.id.mobile_type_container);
        ImageView imageView4 = (ImageView) viewGroup.requireViewById(R.id.mobile_signal);
        SignalDrawable signalDrawable = new SignalDrawable(viewGroup.getContext());
        ImageView imageView5 = (ImageView) viewGroup.requireViewById(R.id.mobile_roaming);
        Space space = (Space) viewGroup.requireViewById(R.id.mobile_roaming_space);
        ImageView imageView6 = (ImageView) viewGroup.requireViewById(R.id.mobile_roaming_updated);
        StatusBarIconView statusBarIconView = (StatusBarIconView) viewGroup.requireViewById(R.id.status_bar_dot);
        viewGroup.setVisibility(((Boolean) locationBasedMobileViewModel.isVisible().getValue()).booleanValue() ? 0 : 8);
        imageView4.setVisibility(0);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(i));
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(new MobileIconColors(-1, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT));
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(-1);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new AnonymousClass1(viewRequireViewById, viewGroup, viewGroup2, frameLayout, imageView4, imageView3, imageView6, imageView5, imageView, imageView2, space, signalDrawable, statusBarIconView, mobileViewLogger, locationBasedMobileViewModel, null, ref$BooleanRef, stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow3), 3);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$viewModel = locationBasedMobileViewModel;
        anonymousClass2.$visibilityState = stateFlowImplMutableStateFlow;
        anonymousClass2.$iconTint = stateFlowImplMutableStateFlow2;
        anonymousClass2.$decorTint = stateFlowImplMutableStateFlow3;
        anonymousClass2.$isCollecting = ref$BooleanRef;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }
}
