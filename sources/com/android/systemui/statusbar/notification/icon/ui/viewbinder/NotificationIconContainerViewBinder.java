package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor$darkState$$inlined$map$1;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerViewBinder {
    public static final NotificationIconContainerViewBinder INSTANCE = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface IconViewStore {
        StatusBarIconView iconView(String str);
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ int $displayId;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ int $displayId;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03602 extends SuspendLambda implements Function3 {
                final /* synthetic */ ContrastColorUtil $contrastColorUtil;
                final /* synthetic */ StateFlow $iconColors;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03602(StateFlow stateFlow, ContrastColorUtil contrastColorUtil, Continuation continuation) {
                    super(3, continuation);
                    this.$iconColors = stateFlow;
                    this.$contrastColorUtil = contrastColorUtil;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    C03602 c03602 = new C03602(this.$iconColors, this.$contrastColorUtil, (Continuation) obj3);
                    c03602.L$0 = (StatusBarIconView) obj2;
                    return c03602.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.L$0;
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
                    StateFlow stateFlow = this.$iconColors;
                    ContrastColorUtil contrastColorUtil = this.$contrastColorUtil;
                    contrastColorUtil.getClass();
                    this.L$0 = null;
                    this.label = 1;
                    StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1();
                    statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
                    statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1.$contrastColorUtil$inlined = contrastColorUtil;
                    VarHandle.storeStoreFence();
                    Object objCollect = stateFlow.collect(statusBarIconViewBinder$bindIconColors$$inlined$collectTracingEach$1, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, int i, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, Continuation continuation) {
                super(2, continuation);
                this.$view = notificationIconContainer;
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$displayId = i;
                this.$configuration = configurationState;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$viewStore = iconViewStore;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModel, this.$displayId, this.$configuration, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                ContrastColorUtil contrastColorUtil;
                Object objStateIn;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 0;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    contrastColorUtil = ContrastColorUtil.getInstance(this.$view.getContext());
                    NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel = this.$viewModel;
                    StateFlow stateFlowDarkState = notificationIconContainerStatusBarViewModel.darkIconInteractor.repository.darkState(this.$displayId);
                    DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(i2);
                    darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowDarkState;
                    VarHandle.storeStoreFence();
                    NotificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1 notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1 = new NotificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1();
                    notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1.$this_unsafeTransform$inlined = darkIconInteractor$darkState$$inlined$map$1;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.buffer$default(FlowKt.flowOn(notificationIconContainerStatusBarViewModel$iconColors$$inlined$map$1, notificationIconContainerStatusBarViewModel.bgContext), -1, 2));
                    this.L$0 = null;
                    this.L$1 = contrastColorUtil;
                    this.label = 1;
                    objStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, this);
                    if (objStateIn != coroutineSingletons) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ContrastColorUtil contrastColorUtil2 = (ContrastColorUtil) this.L$1;
                ResultKt.throwOnFailure(obj);
                contrastColorUtil = contrastColorUtil2;
                objStateIn = obj;
                SafeFlow safeFlow = this.$viewModel.icons;
                NotificationIconContainer notificationIconContainer = this.$view;
                ConfigurationState configurationState = this.$configuration;
                SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.$failureTracker;
                NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 notificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 = new NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0(0);
                notificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0.f$0 = statusBarIconViewBindingFailureTracker;
                VarHandle.storeStoreFence();
                IconViewStore iconViewStore = this.$viewStore;
                C03602 c03602 = new C03602((StateFlow) objStateIn, contrastColorUtil, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new NotificationIconContainerViewBinder$bindIcons$3(configurationState, systemBarUtilsState, safeFlow, "statusbar", notificationIconContainer, notificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0, iconViewStore, c03602, null));
                if (objCoroutineScope != coroutineSingletons) {
                    objCoroutineScope = unit;
                }
                return objCoroutineScope == coroutineSingletons ? coroutineSingletons : unit;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerStatusBarViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, NotificationIconContainer notificationIconContainer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = notificationIconContainerStatusBarViewModel;
                this.$view = notificationIconContainer;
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
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel.animationsEnabled;
                    NotificationIconContainer notificationIconContainer = this.$view;
                    this.label = 1;
                    NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1();
                    notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1.$receiver$inlined = notificationIconContainer;
                    VarHandle.storeStoreFence();
                    Object objCollect = flow.collect(notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    if (objCollect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NotificationIconContainer notificationIconContainer, NotificationIconContainerStatusBarViewModel notificationIconContainerStatusBarViewModel, int i, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, Continuation continuation) {
            super(2, continuation);
            this.$view = notificationIconContainer;
            this.$viewModel = notificationIconContainerStatusBarViewModel;
            this.$displayId = i;
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$viewStore = iconViewStore;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$viewModel, this.$displayId, this.$configuration, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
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
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$view, this.$viewModel, this.$displayId, this.$configuration, this.$systemBarUtilsState, this.$viewStore, this.$failureTracker, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function3 {
                final /* synthetic */ StateFlow $animsEnabled;
                final /* synthetic */ StateFlow $color;
                final /* synthetic */ StateFlow $tintAlpha;
                /* synthetic */ Object L$0;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03611 extends SuspendLambda implements Function2 {
                    final /* synthetic */ StateFlow $animsEnabled;
                    final /* synthetic */ StateFlow $color;
                    final /* synthetic */ StatusBarIconView $sbiv;
                    final /* synthetic */ StateFlow $tintAlpha;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C03621 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StateFlow $color;
                        final /* synthetic */ StatusBarIconView $sbiv;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C03621(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$color = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C03621(this.$sbiv, this.$color, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C03621) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            StatusBarIconView statusBarIconView = this.$sbiv;
                            StateFlow stateFlow = this.$color;
                            this.label = 1;
                            StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(0);
                            statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
                            VarHandle.storeStoreFence();
                            Object objCollect = stateFlow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, this);
                            if (objCollect != coroutineSingletons) {
                                objCollect = unit;
                            }
                            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                        }
                    }

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$2, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class C03632 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StatusBarIconView $sbiv;
                        final /* synthetic */ StateFlow $tintAlpha;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C03632(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$tintAlpha = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C03632(this.$sbiv, this.$tintAlpha, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((C03632) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            StatusBarIconView statusBarIconView = this.$sbiv;
                            StateFlow stateFlow = this.$tintAlpha;
                            this.label = 1;
                            StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(2);
                            statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
                            VarHandle.storeStoreFence();
                            Object objCollect = stateFlow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, this);
                            if (objCollect != coroutineSingletons) {
                                objCollect = unit;
                            }
                            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                        }
                    }

                    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$1$2$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                    final class AnonymousClass3 extends SuspendLambda implements Function2 {
                        final /* synthetic */ StateFlow $animsEnabled;
                        final /* synthetic */ StatusBarIconView $sbiv;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(StatusBarIconView statusBarIconView, StateFlow stateFlow, Continuation continuation) {
                            super(2, continuation);
                            this.$sbiv = statusBarIconView;
                            this.$animsEnabled = stateFlow;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass3(this.$sbiv, this.$animsEnabled, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                            StatusBarIconView statusBarIconView = this.$sbiv;
                            StateFlow stateFlow = this.$animsEnabled;
                            this.label = 1;
                            StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 = new StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1(1);
                            statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1.$view$inlined = statusBarIconView;
                            VarHandle.storeStoreFence();
                            Object objCollect = stateFlow.collect(statusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1, this);
                            if (objCollect != coroutineSingletons) {
                                objCollect = unit;
                            }
                            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03611(StatusBarIconView statusBarIconView, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, Continuation continuation) {
                        super(2, continuation);
                        this.$sbiv = statusBarIconView;
                        this.$color = stateFlow;
                        this.$tintAlpha = stateFlow2;
                        this.$animsEnabled = stateFlow3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C03611 c03611 = new C03611(this.$sbiv, this.$color, this.$tintAlpha, this.$animsEnabled, continuation);
                        c03611.L$0 = obj;
                        return c03611;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        C03611 c03611 = (C03611) create((CoroutineScope) obj, (Continuation) obj2);
                        Unit unit = Unit.INSTANCE;
                        c03611.invokeSuspend(unit);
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
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03621(this.$sbiv, this.$color, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03632(this.$sbiv, this.$tintAlpha, null), 7);
                        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$sbiv, this.$animsEnabled, null), 7);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, Continuation continuation) {
                    super(3, continuation);
                    this.$color = stateFlow;
                    this.$tintAlpha = stateFlow2;
                    this.$animsEnabled = stateFlow3;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$color, this.$tintAlpha, this.$animsEnabled, (Continuation) obj3);
                    anonymousClass2.L$0 = (StatusBarIconView) obj2;
                    return anonymousClass2.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    StatusBarIconView statusBarIconView = (StatusBarIconView) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        C03611 c03611 = new C03611(statusBarIconView, this.$color, this.$tintAlpha, this.$animsEnabled, null);
                        this.L$0 = null;
                        this.label = 1;
                        if (CoroutineScopeKt.coroutineScope(this, c03611) == coroutineSingletons) {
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
            public AnonymousClass1(ConfigurationState configurationState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, Continuation continuation) {
                super(2, continuation);
                this.$configuration = configurationState;
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$view = notificationIconContainer;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$viewStore = iconViewStore;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$configuration, this.$viewStore, this.$failureTracker, this.$viewModel, this.$view, this.$systemBarUtilsState, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00a7 A[PHI: r1 r3 r8
  0x00a7: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:22:0x00a4, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r3v7 kotlinx.coroutines.flow.StateFlow) = (r3v6 kotlinx.coroutines.flow.StateFlow), (r3v12 kotlinx.coroutines.flow.StateFlow) binds: [B:22:0x00a4, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r8v4 kotlinx.coroutines.flow.StateFlow) = (r8v3 kotlinx.coroutines.flow.StateFlow), (r8v6 kotlinx.coroutines.flow.StateFlow) binds: [B:22:0x00a4, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00ea A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 235
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.AnonymousClass4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bind$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$view = notificationIconContainer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$viewModel, this.$view, continuation);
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
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = this.$viewModel.areContainerChangesAnimated;
                    NotificationIconContainer notificationIconContainer = this.$view;
                    this.label = 1;
                    NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 = new NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1();
                    notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1.$receiver$inlined = notificationIconContainer;
                    VarHandle.storeStoreFence();
                    Object objCollect = flow.collect(notificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1, this);
                    if (objCollect != coroutineSingletons) {
                        objCollect = unit;
                    }
                    if (objCollect == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ConfigurationState configurationState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, Continuation continuation) {
            super(2, continuation);
            this.$view = notificationIconContainer;
            this.$configuration = configurationState;
            this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$viewStore = iconViewStore;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            NotificationIconContainer notificationIconContainer = this.$view;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$configuration, this.$viewStore, this.$failureTracker, this.$viewModel, notificationIconContainer, this.$systemBarUtilsState, continuation);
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
            NotificationIconContainer notificationIconContainer = this.$view;
            notificationIconContainer.mUseIncreasedIconScale = true;
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$configuration, this.$viewStore, this.$failureTracker, this.$viewModel, notificationIconContainer, this.$systemBarUtilsState, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$view, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ ConfigurationState $configuration;
        final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
        final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
        final /* synthetic */ NotificationIconContainer $view;
        final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
        final /* synthetic */ IconViewStore $viewStore;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03651 extends SuspendLambda implements Function2 {
            final /* synthetic */ ConfigurationState $configuration;
            final /* synthetic */ StatusBarIconViewBindingFailureTracker $failureTracker;
            final /* synthetic */ SystemBarUtilsState $systemBarUtilsState;
            final /* synthetic */ NotificationIconContainer $view;
            final /* synthetic */ NotificationIconContainerAlwaysOnDisplayViewModel $viewModel;
            final /* synthetic */ IconViewStore $viewStore;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03651(ConfigurationState configurationState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, Continuation continuation) {
                super(2, continuation);
                this.$view = notificationIconContainer;
                this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
                this.$configuration = configurationState;
                this.$systemBarUtilsState = systemBarUtilsState;
                this.$failureTracker = statusBarIconViewBindingFailureTracker;
                this.$viewStore = iconViewStore;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                NotificationIconContainer notificationIconContainer = this.$view;
                NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.$viewModel;
                ConfigurationState configurationState = this.$configuration;
                SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                return new C03651(configurationState, this.$viewStore, this.$failureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03651) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NotificationIconContainer notificationIconContainer = this.$view;
                    NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.$viewModel;
                    ConfigurationState configurationState = this.$configuration;
                    SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
                    StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.$failureTracker;
                    IconViewStore iconViewStore = this.$viewStore;
                    this.label = 1;
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new AnonymousClass4(configurationState, iconViewStore, statusBarIconViewBindingFailureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, null));
                    if (objCoroutineScope != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objCoroutineScope = unit;
                    }
                    if (objCoroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConfigurationState configurationState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, Continuation continuation) {
            super(3, continuation);
            this.$view = notificationIconContainer;
            this.$viewModel = notificationIconContainerAlwaysOnDisplayViewModel;
            this.$configuration = configurationState;
            this.$systemBarUtilsState = systemBarUtilsState;
            this.$failureTracker = statusBarIconViewBindingFailureTracker;
            this.$viewStore = iconViewStore;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            NotificationIconContainer notificationIconContainer = this.$view;
            NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.$viewModel;
            ConfigurationState configurationState = this.$configuration;
            SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
            StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.$failureTracker;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(configurationState, this.$viewStore, statusBarIconViewBindingFailureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, (Continuation) obj3);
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
            LifecycleCoroutineScopeImpl lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            NotificationIconContainer notificationIconContainer = this.$view;
            NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel = this.$viewModel;
            ConfigurationState configurationState = this.$configuration;
            SystemBarUtilsState systemBarUtilsState = this.$systemBarUtilsState;
            CoroutineTracingKt.launchTraced$default(lifecycleScope, null, null, null, new C03651(configurationState, this.$viewStore, this.$failureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, null), 7);
            return Unit.INSTANCE;
        }
    }

    public static Object bind(ConfigurationState configurationState, IconViewStore iconViewStore, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, NotificationIconContainer notificationIconContainer, SystemBarUtilsState systemBarUtilsState, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass4(configurationState, iconViewStore, statusBarIconViewBindingFailureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public static final RepeatWhenAttachedKt$repeatWhenAttached$1 bindWhileAttached(NotificationIconContainer notificationIconContainer, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, IconViewStore iconViewStore) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(notificationIconContainer, null, new AnonymousClass1(configurationState, iconViewStore, statusBarIconViewBindingFailureTracker, notificationIconContainerAlwaysOnDisplayViewModel, notificationIconContainer, systemBarUtilsState, null), 3);
    }
}
