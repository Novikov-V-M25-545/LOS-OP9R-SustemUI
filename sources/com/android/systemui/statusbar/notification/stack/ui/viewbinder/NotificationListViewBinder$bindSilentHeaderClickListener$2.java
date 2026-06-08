package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderController;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.SectionHeaderView;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewBinder$bindSilentHeaderClickListener$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ StateFlow $hasClearableAlertingNotifications;
        public /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
        public /* synthetic */ NotificationStackScrollLayout $parentView;
        public /* synthetic */ NotificationListViewBinder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NotificationListViewBinder notificationListViewBinder = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
            boolean z = !((Boolean) this.$hasClearableAlertingNotifications.getValue()).booleanValue();
            boolean z2 = !((Boolean) this.$hasNonClearableSilentNotifications.getValue()).booleanValue();
            notificationListViewBinder.getClass();
            notificationStackScrollLayout.clearNotifications(2, z, z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$bindSilentHeaderClickListener$2(NotificationListViewBinder notificationListViewBinder, NotificationStackScrollLayout notificationStackScrollLayout, StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationListViewBinder;
        this.$parentView = notificationStackScrollLayout;
        this.$hasNonClearableSilentNotifications = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$bindSilentHeaderClickListener$2 notificationListViewBinder$bindSilentHeaderClickListener$2 = new NotificationListViewBinder$bindSilentHeaderClickListener$2(this.this$0, this.$parentView, this.$hasNonClearableSilentNotifications, continuation);
        notificationListViewBinder$bindSilentHeaderClickListener$2.L$0 = obj;
        return notificationListViewBinder$bindSilentHeaderClickListener$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((NotificationListViewBinder$bindSilentHeaderClickListener$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SafeFlow safeFlow = this.this$0.viewModel.hasClearableAlertingNotifications;
                this.L$0 = null;
                this.label = 1;
                obj = FlowKt.stateIn(safeFlow, coroutineScope, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                ResultKt.throwOnFailure(obj);
            }
            NotificationListViewBinder notificationListViewBinder = this.this$0;
            SectionHeaderController sectionHeaderController = notificationListViewBinder.silentHeaderController;
            NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
            StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = notificationListViewBinder;
            anonymousClass1.$parentView = notificationStackScrollLayout;
            anonymousClass1.$hasClearableAlertingNotifications = (StateFlow) obj;
            anonymousClass1.$hasNonClearableSilentNotifications = stateFlow;
            VarHandle.storeStoreFence();
            SectionHeaderNodeControllerImpl sectionHeaderNodeControllerImpl = (SectionHeaderNodeControllerImpl) sectionHeaderController;
            sectionHeaderNodeControllerImpl.clearAllClickListener = anonymousClass1;
            SectionHeaderView sectionHeaderView = sectionHeaderNodeControllerImpl._view;
            if (sectionHeaderView != null) {
                sectionHeaderView.mOnClearClickListener = anonymousClass1;
                sectionHeaderView.mClearAllButton.setOnClickListener(anonymousClass1);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        } catch (Throwable th) {
            SectionHeaderController sectionHeaderController2 = this.this$0.silentHeaderController;
            AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
            SectionHeaderNodeControllerImpl sectionHeaderNodeControllerImpl2 = (SectionHeaderNodeControllerImpl) sectionHeaderController2;
            sectionHeaderNodeControllerImpl2.clearAllClickListener = anonymousClass2;
            SectionHeaderView sectionHeaderView2 = sectionHeaderNodeControllerImpl2._view;
            if (sectionHeaderView2 != null) {
                sectionHeaderView2.mOnClearClickListener = anonymousClass2;
                sectionHeaderView2.mClearAllButton.setOnClickListener(anonymousClass2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder$bindSilentHeaderClickListener$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }
}
