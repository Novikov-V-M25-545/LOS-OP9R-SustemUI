package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.os.Trace;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationListViewBinder$reinflateAndBindEmptyShade$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ EmptyShadeViewModel $emptyShadeViewModel;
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
    public NotificationListViewBinder$reinflateAndBindEmptyShade$3(NotificationStackScrollLayout notificationStackScrollLayout, NotificationListViewBinder notificationListViewBinder, EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
        super(2, continuation);
        this.$parentView = notificationStackScrollLayout;
        this.this$0 = notificationListViewBinder;
        this.$emptyShadeViewModel = emptyShadeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationListViewBinder$reinflateAndBindEmptyShade$3 notificationListViewBinder$reinflateAndBindEmptyShade$3 = new NotificationListViewBinder$reinflateAndBindEmptyShade$3(this.$parentView, this.this$0, this.$emptyShadeViewModel, continuation);
        notificationListViewBinder$reinflateAndBindEmptyShade$3.L$0 = obj;
        return notificationListViewBinder$reinflateAndBindEmptyShade$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationListViewBinder$reinflateAndBindEmptyShade$3) create((EmptyShadeView) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        long j;
        String str;
        int iIndexOfChild;
        EmptyShadeView emptyShadeView = (EmptyShadeView) this.L$0;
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
            } catch (Throwable th) {
                th = th;
                Trace.asyncTraceForTrackEnd(j, str, i);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        NotificationStackScrollLayout notificationStackScrollLayout = this.$parentView;
        NotificationListViewBinder notificationListViewBinder = this.this$0;
        EmptyShadeViewModel emptyShadeViewModel = this.$emptyShadeViewModel;
        int iNextInt = ThreadLocalRandom.current().nextInt();
        Trace.asyncTraceForTrackBegin(4096L, "AsyncTraces", "bind EmptyShadeView", iNextInt);
        try {
            StackScrollerDecorView stackScrollerDecorView = notificationStackScrollLayout.mEmptyShadeView;
            if (stackScrollerDecorView != null) {
                iIndexOfChild = notificationStackScrollLayout.indexOfChild(stackScrollerDecorView);
                notificationStackScrollLayout.removeView(notificationStackScrollLayout.mEmptyShadeView);
            } else {
                iIndexOfChild = -1;
            }
            notificationStackScrollLayout.mEmptyShadeView = emptyShadeView;
            notificationStackScrollLayout.addView(emptyShadeView, iIndexOfChild);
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
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new NotificationListViewBinder$bindEmptyShade$2(emptyShadeView, emptyShadeViewModel, notificationListViewBinder, null));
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
        } catch (Throwable th2) {
            th = th2;
            i = iNextInt;
            j = 4096;
            str = "AsyncTraces";
            Trace.asyncTraceForTrackEnd(j, str, i);
            throw th;
        }
    }
}
