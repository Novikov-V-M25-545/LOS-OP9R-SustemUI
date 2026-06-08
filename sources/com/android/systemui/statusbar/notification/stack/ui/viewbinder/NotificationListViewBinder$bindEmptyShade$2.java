package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.ui.AnimatedValue;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewBinder$bindEmptyShade$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ StackScrollerDecorView $emptyShadeView;
    final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StackScrollerDecorView $emptyShadeView;
        final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03761 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $emptyShadeView;
            final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
            int label;
            final /* synthetic */ NotificationListViewBinder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03761(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
                super(2, continuation);
                this.$emptyShadeView = stackScrollerDecorView;
                this.$emptyShadeViewModel = emptyShadeViewModel;
                this.this$0 = notificationListViewBinder;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03761(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03761) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
                    EmptyShadeViewModel emptyShadeViewModel = this.$emptyShadeViewModel;
                    NotificationActivityStarter notificationActivityStarter = (NotificationActivityStarter) this.this$0.notificationActivityStarter.get();
                    this.label = 1;
                    if (EmptyShadeViewBinder.bind(notificationActivityStarter, emptyShadeViewModel, stackScrollerDecorView, this) == coroutineSingletons) {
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
        public AnonymousClass1(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
            super(2, continuation);
            this.$emptyShadeView = stackScrollerDecorView;
            this.$emptyShadeViewModel = emptyShadeViewModel;
            this.this$0 = notificationListViewBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
            C03761 c03761 = new C03761(stackScrollerDecorView, this.$emptyShadeViewModel, this.this$0, null);
            this.label = 1;
            RepeatWhenAttachedKt.repeatWhenAttachedToWindow(stackScrollerDecorView, c03761, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StackScrollerDecorView $emptyShadeView;
        int label;
        final /* synthetic */ NotificationListViewBinder this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ Dumpable $emptyShadeView;
            public final /* synthetic */ int $r8$classId;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindEmptyShade$2$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03771 implements Consumer {
                public /* synthetic */ AnimatedValue $shouldShow;

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AnimatedValue animatedValue = this.$shouldShow;
                    if (animatedValue instanceof AnimatedValue.Animating) {
                        ((AnimatedValue.Animating) animatedValue).onStopAnimating.invoke();
                    }
                }
            }

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object obj2;
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        AnimatedValue animatedValue = (AnimatedValue) obj;
                        StackScrollerDecorView stackScrollerDecorView = (StackScrollerDecorView) this.$emptyShadeView;
                        boolean z = animatedValue instanceof AnimatedValue.Animating;
                        if (z) {
                            obj2 = ((AnimatedValue.Animating) animatedValue).value;
                        } else {
                            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            obj2 = ((AnimatedValue.NotAnimating) animatedValue).value;
                        }
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        C03771 c03771 = new C03771();
                        c03771.$shouldShow = animatedValue;
                        VarHandle.storeStoreFence();
                        stackScrollerDecorView.setVisible(zBooleanValue, z, c03771);
                        return unit;
                    case 1:
                        ((NotificationStackScrollLayout) this.$emptyShadeView).setImportantForAccessibility(((Boolean) obj).booleanValue() ? 1 : 2);
                        return unit;
                    default:
                        ((NotificationStackScrollLayoutController) this.$emptyShadeView).mVisibleStatusBarChips = (Map) obj;
                        return unit;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NotificationListViewBinder notificationListViewBinder, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
            super(2, continuation);
            this.this$0 = notificationListViewBinder;
            this.$emptyShadeView = stackScrollerDecorView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$emptyShadeView, continuation);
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
                Flow flow = (Flow) this.this$0.viewModel.shouldShowEmptyShadeView$delegate.getValue();
                StackScrollerDecorView stackScrollerDecorView = this.$emptyShadeView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$emptyShadeView = stackScrollerDecorView;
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
    public NotificationListViewBinder$bindEmptyShade$2(StackScrollerDecorView stackScrollerDecorView, EmptyShadeViewModel emptyShadeViewModel, NotificationListViewBinder notificationListViewBinder, Continuation continuation) {
        super(2, continuation);
        this.$emptyShadeView = stackScrollerDecorView;
        this.$emptyShadeViewModel = emptyShadeViewModel;
        this.this$0 = notificationListViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindEmptyShade$2 notificationListViewBinder$bindEmptyShade$2 = new NotificationListViewBinder$bindEmptyShade$2(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, continuation);
        notificationListViewBinder$bindEmptyShade$2.L$0 = obj;
        return notificationListViewBinder$bindEmptyShade$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationListViewBinder$bindEmptyShade$2 notificationListViewBinder$bindEmptyShade$2 = (NotificationListViewBinder$bindEmptyShade$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        notificationListViewBinder$bindEmptyShade$2.invokeSuspend(unit);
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
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$emptyShadeView, this.$emptyShadeViewModel, this.this$0, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, this.$emptyShadeView, null), 7);
        return Unit.INSTANCE;
    }
}
