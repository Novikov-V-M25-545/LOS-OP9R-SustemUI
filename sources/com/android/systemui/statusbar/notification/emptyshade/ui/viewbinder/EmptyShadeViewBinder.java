package com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EmptyShadeViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
        final /* synthetic */ StackScrollerDecorView $view;
        final /* synthetic */ EmptyShadeViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03572 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $view;
            final /* synthetic */ EmptyShadeViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ StackScrollerDecorView $view;

                public /* synthetic */ AnonymousClass1(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            String str = (String) obj;
                            EmptyShadeView emptyShadeView = (EmptyShadeView) this.$view;
                            if (!Objects.equals(emptyShadeView.mTextString, str)) {
                                emptyShadeView.mTextString = str;
                                emptyShadeView.mEmptyText.setText(str);
                            }
                            break;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            EmptyShadeView emptyShadeView2 = (EmptyShadeView) this.$view;
                            int i = zBooleanValue ? 0 : 8;
                            if (emptyShadeView2.mFooterVisibility != i) {
                                emptyShadeView2.mFooterVisibility = i;
                                emptyShadeView2.setSecondaryVisible(i == 0, false, null);
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03572(EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = emptyShadeViewModel;
                this.$view = stackScrollerDecorView;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03572(this.$viewModel, this.$view, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03572) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flow = (Flow) this.$viewModel.text$delegate.getValue();
                    StackScrollerDecorView stackScrollerDecorView = this.$view;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.$view = stackScrollerDecorView;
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ StackScrollerDecorView $view;
            final /* synthetic */ EmptyShadeViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
                super(2, continuation);
                this.$view = stackScrollerDecorView;
                this.$viewModel = emptyShadeViewModel;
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
                    EmptyShadeView emptyShadeView = (EmptyShadeView) this.$view;
                    EmptyShadeViewModel emptyShadeViewModel = this.$viewModel;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(this, new EmptyShadeViewBinder$bindFooter$2(emptyShadeView, emptyShadeViewModel, null)) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
            final /* synthetic */ StackScrollerDecorView $view;
            final /* synthetic */ EmptyShadeViewModel $viewModel;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bind$2$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
                public /* synthetic */ StackScrollerDecorView $view;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    EmptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0 emptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0 = new EmptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0();
                    emptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0.f$0 = notificationActivityStarter;
                    emptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0.f$1 = (NotificationActivityStarter.SettingsIntent) obj;
                    VarHandle.storeStoreFence();
                    StackScrollerDecorView stackScrollerDecorView = this.$view;
                    EmptyShadeViewBinder$sam$android_view_View_OnClickListener$0 emptyShadeViewBinder$sam$android_view_View_OnClickListener$0 = new EmptyShadeViewBinder$sam$android_view_View_OnClickListener$0();
                    emptyShadeViewBinder$sam$android_view_View_OnClickListener$0.function = emptyShadeViewBinder$bind$2$4$1$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    stackScrollerDecorView.setOnClickListener(emptyShadeViewBinder$sam$android_view_View_OnClickListener$0);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(NotificationActivityStarter notificationActivityStarter, EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = emptyShadeViewModel;
                this.$view = stackScrollerDecorView;
                this.$notificationActivityStarter = notificationActivityStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$notificationActivityStarter, this.$viewModel, this.$view, continuation);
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
                    Flow flow = (Flow) this.$viewModel.onClick$delegate.getValue();
                    StackScrollerDecorView stackScrollerDecorView = this.$view;
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.$view = stackScrollerDecorView;
                    anonymousClass1.$notificationActivityStarter = notificationActivityStarter;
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
        public AnonymousClass2(NotificationActivityStarter notificationActivityStarter, EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
            super(2, continuation);
            this.$view = stackScrollerDecorView;
            this.$viewModel = emptyShadeViewModel;
            this.$notificationActivityStarter = notificationActivityStarter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            StackScrollerDecorView stackScrollerDecorView = this.$view;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$notificationActivityStarter, this.$viewModel, stackScrollerDecorView, continuation);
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
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StackScrollerDecorView stackScrollerDecorView = this.$view;
            if (!(stackScrollerDecorView instanceof EmptyShadeView)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03572(this.$viewModel, stackScrollerDecorView, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.$viewModel, this.$view, null), 7);
            return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.$notificationActivityStarter, this.$viewModel, this.$view, null), 7);
        }
    }

    public static Object bind(NotificationActivityStarter notificationActivityStarter, EmptyShadeViewModel emptyShadeViewModel, StackScrollerDecorView stackScrollerDecorView, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(notificationActivityStarter, emptyShadeViewModel, stackScrollerDecorView, null));
    }
}
