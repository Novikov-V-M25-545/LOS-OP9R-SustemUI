package com.android.systemui.statusbar.notification.footer.ui.viewbinder;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindFooter$2$disposableHandle$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FooterViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindWhileAttached$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ View.OnClickListener $clearAllNotifications;
        final /* synthetic */ FooterView $footer;
        final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
        final /* synthetic */ FooterViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder$bindWhileAttached$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03591 extends SuspendLambda implements Function2 {
            final /* synthetic */ View.OnClickListener $clearAllNotifications;
            final /* synthetic */ FooterView $footer;
            final /* synthetic */ NotificationActivityStarter $notificationActivityStarter;
            final /* synthetic */ FooterViewModel $viewModel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03591(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
                super(2, continuation);
                this.$footer = footerView;
                this.$viewModel = footerViewModel;
                this.$clearAllNotifications = onClickListener;
                this.$notificationActivityStarter = notificationActivityStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03591(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03591) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FooterView footerView = this.$footer;
                    FooterViewModel footerViewModel = this.$viewModel;
                    View.OnClickListener onClickListener = this.$clearAllNotifications;
                    NotificationActivityStarter notificationActivityStarter = this.$notificationActivityStarter;
                    this.label = 1;
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new FooterViewBinder$bind$2(footerView, footerViewModel, onClickListener, notificationActivityStarter, null));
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FooterView footerView, FooterViewModel footerViewModel, View.OnClickListener onClickListener, NotificationActivityStarter notificationActivityStarter, Continuation continuation) {
            super(3, continuation);
            this.$footer = footerView;
            this.$viewModel = footerViewModel;
            this.$clearAllNotifications = onClickListener;
            this.$notificationActivityStarter = notificationActivityStarter;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, (Continuation) obj3);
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
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new C03591(this.$footer, this.$viewModel, this.$clearAllNotifications, this.$notificationActivityStarter, null), 7);
            return Unit.INSTANCE;
        }
    }

    public static RepeatWhenAttachedKt$repeatWhenAttached$1 bindWhileAttached(FooterView footerView, FooterViewModel footerViewModel, NotificationListViewBinder$bindFooter$2$disposableHandle$1 notificationListViewBinder$bindFooter$2$disposableHandle$1, NotificationActivityStarter notificationActivityStarter) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(footerView, null, new AnonymousClass1(footerView, footerViewModel, notificationListViewBinder$bindFooter$2$disposableHandle$1, notificationActivityStarter, null), 3);
    }
}
