package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.stack.NotificationActivityStarterScope;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceViewExtKt;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SummarizationOnboardingViewBinder {
    public final NotificationActivityStarter activityStarter;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            SummarizationOnboardingViewBinder.this.bind(null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ OnboardingAffordanceView $view;
        final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SummarizationOnboardingViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03861 implements FlowCollector {
                public /* synthetic */ SummarizationOnboardingViewModel $viewModel;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    this.$viewModel.dismissAffordance();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OnboardingAffordanceView onboardingAffordanceView, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.$viewModel = summarizationOnboardingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$view, this.$viewModel, continuation);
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
                    Flow onDismissClicked = OnboardingAffordanceViewExtKt.getOnDismissClicked(this.$view);
                    SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$viewModel;
                    C03861 c03861 = new C03861();
                    c03861.$viewModel = summarizationOnboardingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (onDismissClicked.collect(c03861, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03872 extends SuspendLambda implements Function2 {
            final /* synthetic */ OnboardingAffordanceView $view;
            final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
            int label;
            final /* synthetic */ SummarizationOnboardingViewBinder this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ OnboardingAffordanceView $view;
                public /* synthetic */ SummarizationOnboardingViewModel $viewModel;
                public /* synthetic */ SummarizationOnboardingViewBinder this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03881 extends SuspendLambda implements Function2 {
                    final /* synthetic */ SummarizationOnboardingViewModel $viewModel;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03881(SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.$viewModel = summarizationOnboardingViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C03881 c03881 = new C03881(this.$viewModel, continuation);
                        c03881.L$0 = obj;
                        return c03881;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03881) create((NotificationActivityStarterScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        NotificationActivityStarterScope notificationActivityStarterScope = (NotificationActivityStarterScope) this.L$0;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            NotificationActivityStarter.SettingsIntent settingsIntent = SummarizationOnboardingViewBinderKt.settingsIntent;
                            this.L$0 = null;
                            this.label = 1;
                            if (notificationActivityStarterScope.startSettingsIntent(settingsIntent, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.$viewModel.dismissAffordance();
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    OnboardingAffordanceView onboardingAffordanceView = this.$view;
                    NotificationActivityStarter notificationActivityStarter = this.this$0.activityStarter;
                    C03881 c03881 = new C03881(this.$viewModel, null);
                    NotificationActivityStarterScope notificationActivityStarterScope = new NotificationActivityStarterScope();
                    notificationActivityStarterScope.starter = notificationActivityStarter;
                    notificationActivityStarterScope.view = onboardingAffordanceView;
                    VarHandle.storeStoreFence();
                    Object objInvoke = c03881.invoke(notificationActivityStarterScope, continuation);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    Unit unit = Unit.INSTANCE;
                    if (objInvoke != coroutineSingletons) {
                        objInvoke = unit;
                    }
                    return objInvoke == coroutineSingletons ? objInvoke : unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03872(OnboardingAffordanceView onboardingAffordanceView, SummarizationOnboardingViewBinder summarizationOnboardingViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
                super(2, continuation);
                this.$view = onboardingAffordanceView;
                this.this$0 = summarizationOnboardingViewBinder;
                this.$viewModel = summarizationOnboardingViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03872(this.$view, this.this$0, this.$viewModel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03872) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow onTurnOnClicked = OnboardingAffordanceViewExtKt.getOnTurnOnClicked(this.$view);
                    OnboardingAffordanceView onboardingAffordanceView = this.$view;
                    SummarizationOnboardingViewBinder summarizationOnboardingViewBinder = this.this$0;
                    SummarizationOnboardingViewModel summarizationOnboardingViewModel = this.$viewModel;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$view = onboardingAffordanceView;
                    anonymousClass1.this$0 = summarizationOnboardingViewBinder;
                    anonymousClass1.$viewModel = summarizationOnboardingViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (onTurnOnClicked.collect(anonymousClass1, this) == coroutineSingletons) {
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
        public AnonymousClass2(OnboardingAffordanceView onboardingAffordanceView, SummarizationOnboardingViewBinder summarizationOnboardingViewBinder, SummarizationOnboardingViewModel summarizationOnboardingViewModel, Continuation continuation) {
            super(2, continuation);
            this.$view = onboardingAffordanceView;
            this.$viewModel = summarizationOnboardingViewModel;
            this.this$0 = summarizationOnboardingViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.this$0, this.$viewModel, continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$view, this.$viewModel, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C03872(this.$view, this.this$0, this.$viewModel, null), 3);
            return Unit.INSTANCE;
        }
    }

    public SummarizationOnboardingViewBinder(NotificationActivityStarter notificationActivityStarter) {
        this.activityStarter = notificationActivityStarter;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel r5, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 == r2) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$1
            com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView r4 = (com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView) r4
            java.lang.Object r4 = r0.L$0
            com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel r4 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel) r4
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r7)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2 r7 = new com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder$bind$2
            r1 = 0
            r7.<init>(r6, r4, r5, r1)
            r0.L$0 = r1
            r0.L$1 = r1
            r0.label = r2
            com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenAttachedToWindow(r6, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewbinder.SummarizationOnboardingViewBinder.bind(com.android.systemui.statusbar.notification.stack.ui.viewmodel.SummarizationOnboardingViewModel, com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }
}
