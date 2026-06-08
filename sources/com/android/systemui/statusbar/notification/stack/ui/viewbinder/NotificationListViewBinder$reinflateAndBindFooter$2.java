package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.os.Trace;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewBinder$reinflateAndBindFooter$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FooterViewModel $footerViewModel;
    final /* synthetic */ StateFlow $hasNonClearableSilentNotifications;
    final /* synthetic */ NotificationStackScrollLayout $parentView;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ NotificationListViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationListViewBinder$reinflateAndBindFooter$2(NotificationStackScrollLayout notificationStackScrollLayout, NotificationListViewBinder notificationListViewBinder, FooterViewModel footerViewModel, StateFlow stateFlow, Continuation continuation) {
        super(2, continuation);
        this.$parentView = notificationStackScrollLayout;
        this.this$0 = notificationListViewBinder;
        this.$footerViewModel = footerViewModel;
        this.$hasNonClearableSilentNotifications = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$reinflateAndBindFooter$2 notificationListViewBinder$reinflateAndBindFooter$2 = new NotificationListViewBinder$reinflateAndBindFooter$2(this.$parentView, this.this$0, this.$footerViewModel, this.$hasNonClearableSilentNotifications, continuation);
        notificationListViewBinder$reinflateAndBindFooter$2.L$0 = obj;
        return notificationListViewBinder$reinflateAndBindFooter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$reinflateAndBindFooter$2) create((FooterView) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        int i;
        long j;
        String str;
        int iIndexOfChild;
        FooterView footerView = (FooterView) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        Unit unit = Unit.INSTANCE;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$3;
            j = this.J$0;
            str = (String) this.L$4;
            try {
                ResultKt.throwOnFailure(obj);
                Trace.asyncTraceForTrackEnd(j, str, i);
                return unit;
            } catch (Throwable th2) {
                th = th2;
                Trace.asyncTraceForTrackEnd(j, str, i);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
        NotificationListViewBinder notificationListViewBinder = this.this$0;
        FooterViewModel footerViewModel = this.$footerViewModel;
        StateFlow stateFlow = this.$hasNonClearableSilentNotifications;
        int iNextInt = ThreadLocalRandom.current().nextInt();
        Trace.asyncTraceForTrackBegin(4096L, "AsyncTraces", "bind FooterView", iNextInt);
        try {
            FooterView footerView2 = notificationStackScrollLayout.mFooterView;
            if (footerView2 != null) {
                iIndexOfChild = notificationStackScrollLayout.indexOfChild(footerView2);
                notificationStackScrollLayout.removeView(notificationStackScrollLayout.mFooterView);
            } else {
                iIndexOfChild = -1;
            }
            notificationStackScrollLayout.mFooterView = footerView;
            notificationStackScrollLayout.addView(footerView, iIndexOfChild);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = "AsyncTraces";
            this.L$5 = null;
            this.I$0 = 0;
            this.I$1 = 0;
            this.J$0 = 4096L;
            this.I$2 = 0;
            this.I$3 = iNextInt;
            this.I$4 = 0;
            this.label = 1;
            notificationListViewBinder.getClass();
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new NotificationListViewBinder$bindFooter$2(footerView, footerViewModel, notificationListViewBinder, notificationStackScrollLayout, stateFlow, null));
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = iNextInt;
            j = 4096;
            str = "AsyncTraces";
            Trace.asyncTraceForTrackEnd(j, str, i);
            return unit;
        } catch (Throwable th3) {
            th = th3;
            i = iNextInt;
            j = 4096;
            str = "AsyncTraces";
            Trace.asyncTraceForTrackEnd(j, str, i);
            throw th;
        }
    }
}
