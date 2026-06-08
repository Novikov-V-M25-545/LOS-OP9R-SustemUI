package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.ConfigurationStateImpl;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerShelfViewBinder;
import com.android.systemui.statusbar.notification.shelf.ui.viewbinder.NotificationShelfViewBinder;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.DisplaySwitchNotificationsHiderTracker;
import com.android.systemui.statusbar.notification.stack.NotificationRoundnessManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.BundleOnboardingViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationLoggerViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinder;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationListViewBinder {
    public Provider bundleOnboardingBinder;
    public OnboardingAffordanceManager bundleOnboardingMgr;
    public ConfigurationState configuration;
    public FalsingManager falsingManager;
    public DisplaySwitchNotificationsHiderTracker hiderTracker;
    public HeadsUpNotificationViewBinder hunBinder;
    public CoroutineDispatcher inflationDispatcher;
    public NotificationStatsLogger logger;
    public MetricsLogger metricsLogger;
    public NotificationIconContainerShelfViewBinder nicBinder;
    public Provider notificationActivityStarter;
    public SectionHeaderController silentHeaderController;
    public Provider summarizationOnboardingBinder;
    public OnboardingAffordanceManager summarizationOnboardingMgr;
    public SystemClock systemClock;
    public NotificationListViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Lazy $emptyShadeViewModel$delegate;
        final /* synthetic */ Lazy $footerViewModel$delegate;
        final /* synthetic */ NotificationShelf $shelf;
        final /* synthetic */ NotificationStackScrollLayout $view;
        final /* synthetic */ NotificationStackScrollLayoutController $viewController;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03781 extends SuspendLambda implements Function2 {
            final /* synthetic */ Lazy $emptyShadeViewModel$delegate;
            final /* synthetic */ Lazy $footerViewModel$delegate;
            final /* synthetic */ NotificationShelf $shelf;
            final /* synthetic */ NotificationStackScrollLayout $view;
            final /* synthetic */ NotificationStackScrollLayoutController $viewController;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ NotificationListViewBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$10, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        SummarizationOnboardingViewModel summarizationOnboardingViewModel = notificationListViewBinder.viewModel.summarizationOnboarding;
                        Object objCollectLatest = FlowKt.collectLatest(LatestConflatedKt.flatMapLatestConflated(summarizationOnboardingViewModel.interactor.onboardingNeeded, new NotificationListViewBinder$bindSummarizationOnboarding$2(notificationListViewBinder, notificationStackScrollLayout, null)), new NotificationListViewBinder$bindSummarizationOnboarding$3(notificationListViewBinder, summarizationOnboardingViewModel, null), this);
                        if (objCollectLatest != coroutineSingletons) {
                            objCollectLatest = unit;
                        }
                        if (objCollectLatest == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$11, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.this$0, this.$view, continuation);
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
                    NotificationListViewBinder notificationListViewBinder = this.this$0;
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                    this.label = 1;
                    NotificationStatsLogger notificationStatsLogger = notificationListViewBinder.logger;
                    NotificationLoggerViewModel notificationLoggerViewModel = notificationListViewBinder.viewModel.logger;
                    Object objCollectLatest = FlowKt.collectLatest(com.android.systemui.util.kotlin.FlowKt.sample(notificationLoggerViewModel.isLockscreenOrShadeInteractive, FlowKt.flowCombine(notificationLoggerViewModel.isOnLockScreen, notificationLoggerViewModel.activeNotifications, NotificationStatsLoggerBinder$bindLogger$4.INSTANCE), new NotificationStatsLoggerBinder$bindLogger$5(3, Utils.Companion, Utils.Companion.class, "toTriple", "toTriple(Ljava/lang/Object;Lkotlin/Pair;)Lkotlin/Triple;", 4)), new NotificationStatsLoggerBinder$bindLogger$6(notificationStatsLogger, notificationStackScrollLayout, notificationListViewBinder.systemClock, notificationLoggerViewModel, null), this);
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationShelf $shelf;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(NotificationListViewBinder notificationListViewBinder, NotificationShelf notificationShelf, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$shelf = notificationShelf;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, this.$shelf, continuation);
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
                    NotificationListViewBinder notificationListViewBinder = this.this$0;
                    NotificationShelf notificationShelf = this.$shelf;
                    this.label = 1;
                    Object objBind = NotificationShelfViewBinder.bind(notificationListViewBinder.falsingManager, notificationShelf, notificationListViewBinder.nicBinder, notificationListViewBinder.viewModel.shelf, this);
                    if (objBind != coroutineSingletons) {
                        objBind = unit;
                    }
                    return objBind == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayoutController $viewController;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$viewController = notificationStackScrollLayoutController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.this$0, this.$viewController, continuation);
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
                        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 = this.this$0.viewModel.isQsOverlayVisible;
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                        this.label = 1;
                        ((Boolean) flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2.$value$inlined).getClass();
                        notificationStackScrollLayoutController.mView.mAmbientState.getClass();
                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (unit == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                final /* synthetic */ Lazy $footerViewModel$delegate;
                final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Lazy lazy, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$hasNonClearableSilentNotifications = stateFlow;
                    this.$footerViewModel$delegate = lazy;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.this$0, this.$view, this.$hasNonClearableSilentNotifications, this.$footerViewModel$delegate, continuation);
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
                    NotificationListViewBinder notificationListViewBinder = this.this$0;
                    FooterViewModel footerViewModel = (FooterViewModel) this.$footerViewModel$delegate.getValue();
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                    StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
                    this.label = 1;
                    Object objCollectLatest = FlowKt.collectLatest(FlowKt.flowOn(((ConfigurationStateImpl) notificationListViewBinder.configuration).inflateLayout(R.layout.notification_2025_footer, notificationStackScrollLayout), notificationListViewBinder.inflationDispatcher), new NotificationListViewBinder$reinflateAndBindFooter$2(notificationStackScrollLayout, notificationListViewBinder, footerViewModel, stateFlow, null), this);
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ Lazy $emptyShadeViewModel$delegate;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Lazy lazy, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$emptyShadeViewModel$delegate = lazy;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.this$0, this.$view, this.$emptyShadeViewModel$delegate, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                    NotificationListViewBinder notificationListViewBinder = this.this$0;
                    EmptyShadeViewModel emptyShadeViewModel = (EmptyShadeViewModel) this.$emptyShadeViewModel$delegate.getValue();
                    NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                    this.label = 1;
                    Object objCollectLatest = FlowKt.collectLatest(FlowKt.flowOn(((ConfigurationStateImpl) notificationListViewBinder.configuration).inflateLayout(R.layout.status_bar_no_notifications, notificationStackScrollLayout), notificationListViewBinder.inflationDispatcher), new NotificationListViewBinder$reinflateAndBindEmptyShade$3(notificationStackScrollLayout, notificationListViewBinder, emptyShadeViewModel, null), this);
                    if (objCollectLatest != coroutineSingletons) {
                        objCollectLatest = unit;
                    }
                    return objCollectLatest == coroutineSingletons ? coroutineSingletons : unit;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                    this.$hasNonClearableSilentNotifications = stateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.this$0, this.$view, this.$hasNonClearableSilentNotifications, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
                        this.label = 1;
                        notificationListViewBinder.getClass();
                        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new NotificationListViewBinder$bindSilentHeaderClickListener$2(notificationListViewBinder, notificationStackScrollLayout, stateFlow, null));
                        if (objCoroutineScope != coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass7 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass7(this.this$0, this.$view, continuation);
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
                        Flow flow = this.this$0.viewModel.isImportantForAccessibility;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1 anonymousClass1 = new NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1(i2);
                        anonymousClass1.$emptyShadeView = notificationStackScrollLayout;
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayoutController $viewController;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$viewController = notificationStackScrollLayoutController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.this$0, this.$viewController, continuation);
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
                        ChannelFlowTransformLatest channelFlowTransformLatest = this.this$0.viewModel.visibleStatusBarChips;
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                        NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1 anonymousClass1 = new NotificationListViewBinder$bindEmptyShade$2.AnonymousClass2.AnonymousClass1(2);
                        anonymousClass1.$emptyShadeView = notificationStackScrollLayoutController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (channelFlowTransformLatest.collect(anonymousClass1, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindWhileAttached$1$1$9, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                final /* synthetic */ NotificationStackScrollLayout $view;
                int label;
                final /* synthetic */ NotificationListViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = notificationListViewBinder;
                    this.$view = notificationStackScrollLayout;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.this$0, this.$view, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    Unit unit = Unit.INSTANCE;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        NotificationListViewBinder notificationListViewBinder = this.this$0;
                        NotificationStackScrollLayout notificationStackScrollLayout = this.$view;
                        this.label = 1;
                        BundleOnboardingViewModel bundleOnboardingViewModel = notificationListViewBinder.viewModel.bundleOnboarding;
                        Object objCollectLatest = FlowKt.collectLatest(LatestConflatedKt.flatMapLatestConflated(bundleOnboardingViewModel.interactor.onboardingNeeded, new NotificationListViewBinder$bindBundleOnboarding$2(notificationListViewBinder, notificationStackScrollLayout, null)), new NotificationListViewBinder$bindBundleOnboarding$3(notificationListViewBinder, bundleOnboardingViewModel, null), this);
                        if (objCollectLatest != coroutineSingletons) {
                            objCollectLatest = unit;
                        }
                        if (objCollectLatest == coroutineSingletons) {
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
            public C03781(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, NotificationShelf notificationShelf, Lazy lazy, Lazy lazy2, Continuation continuation) {
                super(2, continuation);
                this.$viewController = notificationStackScrollLayoutController;
                this.this$0 = notificationListViewBinder;
                this.$view = notificationStackScrollLayout;
                this.$shelf = notificationShelf;
                this.$footerViewModel$delegate = lazy;
                this.$emptyShadeViewModel$delegate = lazy2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03781 c03781 = new C03781(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, continuation);
                c03781.L$0 = obj;
                return c03781;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03781) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$shelf, null), 7);
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.$viewController;
                    NotificationListViewBinder notificationListViewBinder = this.this$0;
                    NotificationListViewModel notificationListViewModel = notificationListViewBinder.viewModel;
                    DisplaySwitchNotificationsHiderTracker displaySwitchNotificationsHiderTracker = notificationListViewBinder.hiderTracker;
                    NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
                    if (notificationStackScrollLayout.isAttachedToWindow()) {
                        HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 = new HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1();
                        hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1.$this_doOnDetach = notificationStackScrollLayout;
                        hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1.$viewController$inlined = notificationStackScrollLayoutController;
                        VarHandle.storeStoreFence();
                        notificationStackScrollLayout.addOnAttachStateChangeListener(hideNotificationsBinder$bindHideList$$inlined$doOnDetach$1);
                    } else {
                        HideNotificationsBinder.access$bindHideState(notificationStackScrollLayoutController, false);
                    }
                    notificationListViewModel.hideListViewModel.getClass();
                    ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(EmptyFlow.INSTANCE, coroutineScope, SharingStarted.Companion.Lazily, 0);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new HideNotificationsBinder$bindHideList$2(readonlySharedFlowShareIn, notificationStackScrollLayoutController, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new HideNotificationsBinder$bindHideList$3(displaySwitchNotificationsHiderTracker, readonlySharedFlowShareIn, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new HideNotificationsBinder$bindHideList$4(displaySwitchNotificationsHiderTracker, readonlySharedFlowShareIn, null), 7);
                    CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, this.$viewController, null), 7);
                    SafeFlow safeFlow = this.this$0.viewModel.hasNonClearableSilentNotifications;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = FlowKt.stateIn(safeFlow, coroutineScope, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                StateFlow stateFlow = (StateFlow) obj;
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.this$0, this.$view, stateFlow, this.$footerViewModel$delegate, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass5(this.this$0, this.$view, this.$emptyShadeViewModel$delegate, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(this.this$0, this.$view, stateFlow, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass7(this.this$0, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass8(this.this$0, this.$viewController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass9(this.this$0, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass10(this.this$0, this.$view, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass11(this.this$0, this.$view, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationStackScrollLayoutController notificationStackScrollLayoutController, NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, NotificationShelf notificationShelf, Lazy lazy, Lazy lazy2, Continuation continuation) {
            super(3, continuation);
            this.$viewController = notificationStackScrollLayoutController;
            this.this$0 = notificationListViewBinder;
            this.$view = notificationStackScrollLayout;
            this.$shelf = notificationShelf;
            this.$footerViewModel$delegate = lazy;
            this.$emptyShadeViewModel$delegate = lazy2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, (Continuation) obj3);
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
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C03781(this.$viewController, this.this$0, this.$view, this.$shelf, this.$footerViewModel$delegate, this.$emptyShadeViewModel$delegate, null), 7);
            return Unit.INSTANCE;
        }
    }

    public final void bindWhileAttached(NotificationStackScrollLayout notificationStackScrollLayout, NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        int iIndexOfChild;
        int i = 0;
        NotificationShelf notificationShelf = (NotificationShelf) LayoutInflater.from(notificationStackScrollLayout.getContext()).inflate(R.layout.status_bar_notification_shelf, (ViewGroup) notificationStackScrollLayout, false);
        View view = notificationStackScrollLayout.mShelf;
        if (view != null) {
            iIndexOfChild = notificationStackScrollLayout.indexOfChild(view);
            notificationStackScrollLayout.removeView(notificationStackScrollLayout.mShelf);
        } else {
            iIndexOfChild = -1;
        }
        notificationStackScrollLayout.mShelf = notificationShelf;
        notificationStackScrollLayout.addView(notificationShelf, iIndexOfChild);
        AmbientState ambientState = notificationStackScrollLayout.mAmbientState;
        NotificationShelf notificationShelf2 = notificationStackScrollLayout.mShelf;
        ambientState.mShelf = notificationShelf2;
        notificationStackScrollLayout.mStateAnimator.mShelf = notificationShelf2;
        NotificationRoundnessManager notificationRoundnessManager = notificationStackScrollLayout.mController.mNotificationRoundnessManager;
        notificationShelf.mAmbientState = ambientState;
        notificationShelf.mHostLayout = notificationStackScrollLayout;
        notificationShelf.mRoundnessManager = notificationRoundnessManager;
        NotificationListViewBinder$$ExternalSyntheticLambda0 notificationListViewBinder$$ExternalSyntheticLambda0 = new NotificationListViewBinder$$ExternalSyntheticLambda0(i);
        notificationListViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(notificationListViewBinder$$ExternalSyntheticLambda0);
        NotificationListViewBinder$$ExternalSyntheticLambda0 notificationListViewBinder$$ExternalSyntheticLambda02 = new NotificationListViewBinder$$ExternalSyntheticLambda0(1);
        notificationListViewBinder$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(notificationStackScrollLayout, null, new AnonymousClass1(notificationStackScrollLayoutController, this, notificationStackScrollLayout, notificationShelf, lazy, LazyKt__LazyJVMKt.lazy(notificationListViewBinder$$ExternalSyntheticLambda02), null), 3);
    }
}
