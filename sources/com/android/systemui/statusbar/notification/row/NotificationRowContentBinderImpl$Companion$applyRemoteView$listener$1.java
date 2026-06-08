package com.android.systemui.statusbar.notification.row;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.android.internal.widget.ImageMessageConsumer;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 implements RemoteViews.OnViewAppliedListener {
    public /* synthetic */ NotificationRowContentBinderImpl.ApplyCallback $applyCallback;
    public /* synthetic */ NotificationRowContentBinder.InflationCallback $callback;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ View $existingView;
    public /* synthetic */ NotificationViewWrapper $existingWrapper;
    public /* synthetic */ int $inflationId;
    public /* synthetic */ boolean $isMinimized;
    public /* synthetic */ boolean $isNewView;
    public /* synthetic */ NotificationRowContentBinderLogger $logger;
    public /* synthetic */ RemoteViews $newContentView;
    public /* synthetic */ ViewGroup $parentLayout;
    public /* synthetic */ int $reInflateFlags;
    public /* synthetic */ NotifRemoteViewCache $remoteViewCache;
    public /* synthetic */ RemoteViews.InteractionHandler $remoteViewClickHandler;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationProgress $result;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationTaskTracker $runningInflations;

    public final void onError(Exception exc) {
        View viewApply;
        try {
            if (this.$isNewView) {
                viewApply = this.$newContentView.apply(this.$result.packageContext, this.$parentLayout, this.$remoteViewClickHandler);
            } else {
                this.$newContentView.reapply(this.$result.packageContext, this.$existingView, this.$remoteViewClickHandler);
                viewApply = this.$existingView;
                viewApply.getClass();
            }
            Log.wtf("NotifContentInflater", "Async Inflation failed but normal inflation finished normally.", exc);
            viewApply.getClass();
            onViewApplied(viewApply);
        } catch (Exception unused) {
            this.$runningInflations.remoteViews.remove(Integer.valueOf(this.$inflationId));
            NotificationRowContentBinderImpl.InflationTaskTracker inflationTaskTracker = this.$runningInflations;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            NotificationRowContentBinder.InflationCallback inflationCallback = this.$callback;
            NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.$logger;
            Assert.isMainThread();
            notificationRowContentBinderLogger.logAsyncTaskException(expandableNotificationRow != null ? expandableNotificationRow.mLoggingKey : null, "applying view", exc);
            inflationTaskTracker.cancelAll();
            if (inflationCallback != null) {
                inflationCallback.handleInflationException(exc);
            }
        }
    }

    public final void onViewApplied(View view) {
        String strIsValidView = NotificationRowContentBinderImpl.Companion.isValidView(view, this.$entry, this.$row.getResources());
        if (strIsValidView != null) {
            NotificationRowContentBinderImpl.Companion.handleInflationError(this.$runningInflations, new InflationException(strIsValidView), this.$row, this.$entry, this.$callback, this.$logger, "applied invalid view");
            this.$runningInflations.remoteViews.remove(Integer.valueOf(this.$inflationId));
            return;
        }
        if (this.$isNewView) {
            this.$applyCallback.setResultView(view);
        } else {
            NotificationViewWrapper notificationViewWrapper = this.$existingWrapper;
            if (notificationViewWrapper != null) {
                notificationViewWrapper.onReinflated();
            }
        }
        this.$runningInflations.remoteViews.remove(Integer.valueOf(this.$inflationId));
        NotificationRowContentBinderImpl.Companion.finishIfDone(this.$result, this.$isMinimized, this.$reInflateFlags, this.$remoteViewCache, this.$runningInflations, this.$callback, this.$entry, this.$row, this.$logger);
    }

    public final void onViewInflated(View view) {
        if (view instanceof ImageMessageConsumer) {
            ((ImageMessageConsumer) view).setImageResolver(this.$row.mImageResolver);
        }
    }
}
