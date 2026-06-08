package com.android.systemui.statusbar.notification.row;

import android.app.Notification;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.CancellationSignal;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.ConversationNotificationProcessor;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.row.shared.HeadsUpStatusBarModel;
import com.android.systemui.statusbar.notification.row.shared.NewRemoteViews;
import com.android.systemui.statusbar.notification.row.shared.NotificationContentModel;
import com.android.systemui.statusbar.notification.row.ui.viewbinder.SingleLineViewBinder;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder;
import com.android.systemui.statusbar.policy.SmartReplyStateInflater;
import com.android.systemui.statusbar.policy.SmartReplyStateInflaterImpl;
import com.android.systemui.util.Assert;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl implements NotificationRowContentBinder {
    public static final Companion Companion = new Companion();
    public final ConversationNotificationProcessor conversationProcessor;
    public final HeadsUpStyleProviderImpl headsUpStyleProvider;
    public boolean inflateSynchronously;
    public final Executor inflationExecutor;
    public final NotificationRowContentBinderLogger logger;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 notifLayoutInflaterFactoryProvider;
    public final PromotedNotificationContentExtractor promotedNotificationContentExtractor;
    public final NotificationRemoteInputManager remoteInputManager;
    public final NotifRemoteViewCache remoteViewCache;
    public final SmartReplyStateInflaterImpl smartReplyStateInflater;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ApplyCallback {
        public abstract RemoteViews getRemoteView();

        public abstract void setResultView(View view);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AsyncInflationTask extends AsyncTask implements NotificationRowContentBinder.InflationCallback, InflationTask {
        public NotificationRowContentBinder.BindParams bindParams;
        public RowContentBindStage.AnonymousClass1 callback;
        public CancellationSignal cancellationSignal;
        public ConversationNotificationProcessor conversationProcessor;
        public NotificationEntry entry;
        public HeadsUpStyleProviderImpl headsUpStyleProvider;
        public boolean inflateSynchronously;
        public Executor inflationExecutor;
        public NotificationRowContentBinderLogger logger;
        public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 notifLayoutInflaterFactoryProvider;
        public PromotedNotificationContentExtractor promotedNotificationContentExtractor;
        public int reInflateFlags;
        public NotifRemoteViewCache remoteViewCache;
        public NotificationRemoteInputManager.AnonymousClass1 remoteViewClickHandler;
        public ExpandableNotificationRow row;
        public SmartReplyStateInflaterImpl smartRepliesInflater;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RtlEnabledContext extends ContextWrapper {
            @Override // android.content.ContextWrapper, android.content.Context
            public final ApplicationInfo getApplicationInfo() {
                ApplicationInfo applicationInfo = new ApplicationInfo(super.getApplicationInfo());
                applicationInfo.flags |= 4194304;
                return applicationInfo;
            }
        }

        public static final InflationProgress access$doInBackgroundInternal(AsyncInflationTask asyncInflationTask) throws Throwable {
            HybridNotificationView hybridNotificationViewInflateSingleLineView;
            Set set;
            StatusBarNotification statusBarNotification = asyncInflationTask.entry.mSbn;
            try {
                Notification.addFieldsFromContext(asyncInflationTask.row.getContext().getPackageManager().getApplicationInfoAsUser(statusBarNotification.getPackageName(), LineageHardwareManager.FEATURE_DISPLAY_MODES, UserHandle.getUserId(statusBarNotification.getUid())), statusBarNotification.getNotification());
            } catch (PackageManager.NameNotFoundException unused) {
            }
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(asyncInflationTask.row.getContext(), statusBarNotification.getNotification());
            Context packageContext = statusBarNotification.getPackageContext(asyncInflationTask.row.getContext());
            Context rtlEnabledContext = builderRecoverBuilder.usesTemplate() ? new RtlEnabledContext(packageContext) : packageContext;
            InflationProgress inflationProgressAccess$beginInflationAsync = Companion.access$beginInflationAsync(asyncInflationTask.reInflateFlags, asyncInflationTask.entry, builderRecoverBuilder, asyncInflationTask.bindParams, asyncInflationTask.row.getContext(), rtlEnabledContext, asyncInflationTask.row, asyncInflationTask.notifLayoutInflaterFactoryProvider, asyncInflationTask.headsUpStyleProvider, asyncInflationTask.conversationProcessor, asyncInflationTask.promotedNotificationContentExtractor, asyncInflationTask.logger);
            NotificationContentModel notificationContentModel = inflationProgressAccess$beginInflationAsync.contentModel;
            asyncInflationTask.logger.logAsyncTaskProgress(asyncInflationTask.row.mLoggingKey, "getting existing smart reply state (on wrong thread!)");
            InflatedSmartReplyState inflatedSmartReplyState = asyncInflationTask.row.mPrivateLayout.mCurrentSmartReplyState;
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "inflating smart reply views");
            Context context = rtlEnabledContext;
            Companion.access$inflateSmartReplyViews(inflationProgressAccess$beginInflationAsync, asyncInflationTask.reInflateFlags, asyncInflationTask.entry, asyncInflationTask.row.getContext(), context, inflatedSmartReplyState, asyncInflationTask.smartRepliesInflater, asyncInflationTask.logger);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "inflating single line view");
            SingleLineViewModel singleLineViewModel = notificationContentModel.singleLineViewModel;
            HybridNotificationView hybridNotificationViewInflateSingleLineView2 = null;
            if (singleLineViewModel == null) {
                hybridNotificationViewInflateSingleLineView = null;
            } else {
                boolean z = singleLineViewModel.conversationData != null;
                int i = asyncInflationTask.reInflateFlags;
                NotificationEntry notificationEntry = asyncInflationTask.entry;
                Context context2 = asyncInflationTask.row.getContext();
                NotificationRowContentBinderLogger notificationRowContentBinderLogger = asyncInflationTask.logger;
                if ((i & 16) == 0) {
                    SingleLineViewInflater singleLineViewInflater = SingleLineViewInflater.INSTANCE;
                    hybridNotificationViewInflateSingleLineView = null;
                } else {
                    SingleLineViewInflater.INSTANCE.getClass();
                    hybridNotificationViewInflateSingleLineView = SingleLineViewInflater.inflateSingleLineView(z, i, notificationEntry, context2, notificationRowContentBinderLogger);
                }
            }
            inflationProgressAccess$beginInflationAsync.inflatedSingleLineView = hybridNotificationViewInflateSingleLineView;
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "inflating public single line view");
            SingleLineViewModel singleLineViewModel2 = notificationContentModel.publicSingleLineViewModel;
            if (singleLineViewModel2 != null) {
                boolean z2 = singleLineViewModel2.conversationData != null;
                int i2 = asyncInflationTask.reInflateFlags;
                NotificationEntry notificationEntry2 = asyncInflationTask.entry;
                Context context3 = asyncInflationTask.row.getContext();
                NotificationRowContentBinderLogger notificationRowContentBinderLogger2 = asyncInflationTask.logger;
                if ((i2 & 128) == 0) {
                    SingleLineViewInflater singleLineViewInflater2 = SingleLineViewInflater.INSTANCE;
                } else {
                    SingleLineViewInflater.INSTANCE.getClass();
                    hybridNotificationViewInflateSingleLineView2 = SingleLineViewInflater.inflateSingleLineView(z2, i2, notificationEntry2, context3, notificationRowContentBinderLogger2);
                }
            }
            inflationProgressAccess$beginInflationAsync.inflatedPublicSingleLineView = hybridNotificationViewInflateSingleLineView2;
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "loading RON images");
            inflationProgressAccess$beginInflationAsync.rowImageInflater.loadImagesSynchronously(context);
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "getting row image resolver (on wrong thread!)");
            NotificationInlineImageResolver notificationInlineImageResolver = asyncInflationTask.row.mImageResolver;
            asyncInflationTask.logger.logAsyncTaskProgress(NotificationUtils.logKey(asyncInflationTask.entry), "waiting for preloaded images");
            if (notificationInlineImageResolver.hasCache() && (set = notificationInlineImageResolver.mWantedUriSet) != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() + 1000;
                NotificationInlineImageResolver$$ExternalSyntheticLambda1 notificationInlineImageResolver$$ExternalSyntheticLambda1 = new NotificationInlineImageResolver$$ExternalSyntheticLambda1();
                notificationInlineImageResolver$$ExternalSyntheticLambda1.f$0 = notificationInlineImageResolver;
                notificationInlineImageResolver$$ExternalSyntheticLambda1.f$1 = jElapsedRealtime;
                VarHandle.storeStoreFence();
                set.forEach(notificationInlineImageResolver$$ExternalSyntheticLambda1);
            }
            return inflationProgressAccess$beginInflationAsync;
        }

        @Override // com.android.systemui.statusbar.InflationTask
        public final void abort() {
            this.logger.logAsyncTaskProgress(NotificationUtils.logKey(this.entry), "cancelling inflate");
            cancel(true);
            if (this.cancellationSignal != null) {
                this.logger.logAsyncTaskProgress(NotificationUtils.logKey(this.entry), "cancelling apply");
                CancellationSignal cancellationSignal = this.cancellationSignal;
                cancellationSignal.getClass();
                cancellationSignal.cancel();
            }
            this.logger.logAsyncTaskProgress(NotificationUtils.logKey(this.entry), "aborted");
        }

        @Override // android.os.AsyncTask
        public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            return Result.m2648boximpl(m2579doInBackgroundIoAF18A());
        }

        /* JADX INFO: renamed from: doInBackground-IoAF18A, reason: not valid java name */
        public final Object m2579doInBackgroundIoAF18A() {
            Object objCreateFailure;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "NotificationContentInflater.AsyncInflationTask#doInBackground");
            }
            try {
                try {
                    objCreateFailure = access$doInBackgroundInternal(this);
                } catch (Exception e) {
                    this.logger.logAsyncTaskException(NotificationUtils.logKey(this.entry), "inflating", e);
                    objCreateFailure = ResultKt.createFailure(e);
                }
                return objCreateFailure;
            } finally {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            }
        }

        public final int getReInflateFlags() {
            return this.reInflateFlags;
        }

        public final void handleError(Exception exc) {
            InflationException inflationException;
            NotificationEntry notificationEntry = this.entry;
            notificationEntry.mRunningTask = null;
            StatusBarNotification statusBarNotification = notificationEntry.mSbn;
            Log.e("NotifContentInflater", "couldn't inflate view for notification ".concat(statusBarNotification.getPackageName() + "/0x" + Integer.toHexString(statusBarNotification.getId())), exc);
            RowContentBindStage.AnonymousClass1 anonymousClass1 = this.callback;
            if (anonymousClass1 != null) {
                if (exc instanceof InflationException) {
                    inflationException = (InflationException) exc;
                } else {
                    inflationException = new InflationException("Couldn't inflate contentViews: " + exc);
                }
                anonymousClass1.handleInflationException(inflationException);
            }
            NotificationInlineImageResolver notificationInlineImageResolver = this.row.mImageResolver;
            if (notificationInlineImageResolver.hasCache()) {
                notificationInlineImageResolver.mImageCache.mCache.forEach(new NotificationInlineImageCache$$ExternalSyntheticLambda1());
            }
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException$1(Exception exc) {
            handleError(exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished() {
            this.entry.mRunningTask = null;
            ExpandableNotificationRow expandableNotificationRow = this.row;
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                Trace.beginSection("ExpNotRow#onNotifUpdated (summary)");
            } else {
                Trace.beginSection("ExpNotRow#onNotifUpdated (leaf)");
            }
            for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                notificationContentView.onNotificationUpdated$1();
            }
            expandableNotificationRow.mShowingPublicInitialized = false;
            NotificationMenuRowPlugin notificationMenuRowPlugin = expandableNotificationRow.mMenuRow;
            if (notificationMenuRowPlugin != null) {
                notificationMenuRowPlugin.onNotificationUpdated();
                expandableNotificationRow.mMenuRow.setAppName(expandableNotificationRow.mAppName);
            }
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                NotificationHeaderViewWrapper notificationHeaderViewWrapper = notificationChildrenContainer.mGroupHeaderWrapper;
                if (notificationHeaderViewWrapper != null) {
                    notificationHeaderViewWrapper.mExpandButton.setExpanded(notificationChildrenContainer.mChildrenExpanded);
                }
                expandableNotificationRow.mChildrenContainer.onNotificationUpdated();
            }
            if (expandableNotificationRow.mAnimationRunning) {
                expandableNotificationRow.setAnimationRunning(true);
            }
            if (expandableNotificationRow.mLastChronometerRunning) {
                expandableNotificationRow.setChronometerRunning(true);
            }
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            if (expandableNotificationRow2 != null && expandableNotificationRow2.mIsSummaryWithChildren) {
                expandableNotificationRow2.mChildrenContainer.mGroupingUtil.updateChildrenAppearance();
            }
            expandableNotificationRow.onAttachedChildrenCountChanged();
            expandableNotificationRow.mPublicLayout.updateExpandButtonsDuringLayout(expandableNotificationRow.mShowPublicExpander, false);
            expandableNotificationRow.updateLimits();
            expandableNotificationRow.updateShelfIconColor();
            if (expandableNotificationRow.mUpdateSelfBackgroundOnUpdate) {
                expandableNotificationRow.mUpdateSelfBackgroundOnUpdate = false;
                expandableNotificationRow.updateBackgroundColorsOfSelf();
            }
            Trace.endSection();
            RowContentBindStage.AnonymousClass1 anonymousClass1 = this.callback;
            if (anonymousClass1 != null) {
                anonymousClass1.onAsyncInflationFinished$1();
            }
            NotificationInlineImageResolver notificationInlineImageResolver = this.row.mImageResolver;
            if (notificationInlineImageResolver.hasCache()) {
                NotificationInlineImageCache notificationInlineImageCache = notificationInlineImageResolver.mImageCache;
                Set set = notificationInlineImageCache.mResolver.mWantedUriSet;
                Set setEntrySet = notificationInlineImageCache.mCache.entrySet();
                NotificationInlineImageCache$$ExternalSyntheticLambda0 notificationInlineImageCache$$ExternalSyntheticLambda0 = new NotificationInlineImageCache$$ExternalSyntheticLambda0();
                notificationInlineImageCache$$ExternalSyntheticLambda0.f$0 = set;
                VarHandle.storeStoreFence();
                setEntrySet.removeIf(notificationInlineImageCache$$ExternalSyntheticLambda0);
            }
            NotificationInlineImageResolver notificationInlineImageResolver2 = this.row.mImageResolver;
            if (notificationInlineImageResolver2.hasCache()) {
                notificationInlineImageResolver2.mImageCache.mCache.forEach(new NotificationInlineImageCache$$ExternalSyntheticLambda1());
            }
        }

        @Override // android.os.AsyncTask
        public final void onCancelled(Object obj) {
            Trace.endAsyncSection("NotificationRowContentBinderImpl.AsyncInflationTask", System.identityHashCode(this));
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            AsyncInflationTask asyncInflationTask;
            Trace.endAsyncSection("NotificationRowContentBinderImpl.AsyncInflationTask", System.identityHashCode(this));
            Object objM2650unboximpl = ((Result) obj).m2650unboximpl();
            if (objM2650unboximpl instanceof Result.Failure) {
                asyncInflationTask = this;
            } else {
                asyncInflationTask = this;
                asyncInflationTask.cancellationSignal = Companion.access$apply(this.inflationExecutor, this.inflateSynchronously, this.bindParams.isMinimized, (InflationProgress) objM2650unboximpl, this.reInflateFlags, this.remoteViewCache, this.entry, this.row, this.remoteViewClickHandler, asyncInflationTask, this.logger);
            }
            Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(objM2650unboximpl);
            if (thM2649exceptionOrNullimpl != null) {
                asyncInflationTask.handleError((Exception) thM2649exceptionOrNullimpl);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            Trace.beginAsyncSection("NotificationRowContentBinderImpl.AsyncInflationTask", System.identityHashCode(this));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RemoteViewsUpdater {
            public NotificationEntry entry;
            public int reInflateFlags;
            public NotifRemoteViewCache remoteViewCache;

            public final void setContentView(int i, RemoteViews remoteViews, View view, Function1 function1) {
                SparseArray sparseArray;
                NotificationEntry notificationEntry = this.entry;
                NotifRemoteViewCache notifRemoteViewCache = this.remoteViewCache;
                boolean z = (i & 6) != 0;
                if ((this.reInflateFlags & i) != 0) {
                    if (view != null) {
                        function1.invoke(view);
                        SparseArray sparseArray2 = (SparseArray) ((ArrayMap) ((NotifRemoteViewCacheImpl) notifRemoteViewCache).mNotifCachedContentViews).get(notificationEntry);
                        if (sparseArray2 == null) {
                            return;
                        }
                        sparseArray2.put(i, remoteViews);
                        return;
                    }
                    if (z && remoteViews == null) {
                        function1.invoke(null);
                        ((NotifRemoteViewCacheImpl) notifRemoteViewCache).removeCachedView(notificationEntry, i);
                        return;
                    }
                    NotifRemoteViewCacheImpl notifRemoteViewCacheImpl = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                    if (notifRemoteViewCacheImpl.getCachedView(notificationEntry, i) == null || (sparseArray = (SparseArray) ((ArrayMap) notifRemoteViewCacheImpl.mNotifCachedContentViews).get(notificationEntry)) == null) {
                        return;
                    }
                    sparseArray.put(i, remoteViews);
                }
            }
        }

        public static final CancellationSignal access$apply(Executor executor, boolean z, boolean z2, final InflationProgress inflationProgress, int i, NotifRemoteViewCache notifRemoteViewCache, final NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, NotificationRemoteInputManager.AnonymousClass1 anonymousClass1, AsyncInflationTask asyncInflationTask, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            NotificationContentView notificationContentView;
            InflationTaskTracker inflationTaskTracker;
            Companion companion;
            RemoteViews remoteViews;
            RemoteViews remoteViews2;
            RemoteViews remoteViews3;
            final NotificationRowContentBinderLogger notificationRowContentBinderLogger2 = notificationRowContentBinderLogger;
            Trace.beginAsyncSection("NotificationRowContentBinderImpl#apply", System.identityHashCode(expandableNotificationRow));
            NotificationContentView notificationContentView2 = expandableNotificationRow.mPrivateLayout;
            NotificationContentView notificationContentView3 = expandableNotificationRow.mPublicLayout;
            InflationTaskTracker inflationTaskTracker2 = new InflationTaskTracker();
            inflationTaskTracker2.remoteViews = new HashMap();
            VarHandle.storeStoreFence();
            int i2 = i & 1;
            Companion companion2 = NotificationRowContentBinderImpl.Companion;
            final int i3 = 0;
            if (i2 == 0 || (remoteViews3 = inflationProgress.remoteViews.contracted) == null) {
                notificationContentView = notificationContentView3;
                inflationTaskTracker = inflationTaskTracker2;
                companion = companion2;
            } else {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z3 = !companion2.canReapplyRemoteView(remoteViews3, notifRemoteViewCacheImpl.getCachedView(notificationEntry, 1));
                ApplyCallback applyCallback = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i3) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i3) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying contracted view");
                notificationContentView = notificationContentView3;
                inflationTaskTracker = inflationTaskTracker2;
                companion2.applyRemoteView(executor, z, z2, inflationProgress, i, 1, notifRemoteViewCacheImpl, notificationEntry, expandableNotificationRow, z3, anonymousClass1, asyncInflationTask, notificationContentView2, notificationContentView2.mContractedChild, notificationContentView2.getVisibleWrapper(0), inflationTaskTracker, applyCallback, notificationRowContentBinderLogger2);
                companion = companion2;
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger2;
            }
            if ((i & 2) != 0 && (remoteViews2 = inflationProgress.remoteViews.expanded) != null) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl2 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                final int i4 = 1;
                boolean z4 = !companion.canReapplyRemoteView(remoteViews2, notifRemoteViewCacheImpl2.getCachedView(notificationEntry, 2));
                ApplyCallback applyCallback2 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i4) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i4) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying expanded view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger3 = notificationRowContentBinderLogger2;
                Companion companion3 = companion;
                companion3.applyRemoteView(executor, z, z2, inflationProgress, i, 2, notifRemoteViewCacheImpl2, notificationEntry, expandableNotificationRow, z4, anonymousClass1, asyncInflationTask, notificationContentView2, notificationContentView2.mExpandedChild, notificationContentView2.getVisibleWrapper(1), inflationTaskTracker, applyCallback2, notificationRowContentBinderLogger3);
                companion = companion3;
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger3;
            }
            if ((i & 4) != 0 && (remoteViews = inflationProgress.remoteViews.headsUp) != null) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl3 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z5 = !companion.canReapplyRemoteView(remoteViews, notifRemoteViewCacheImpl3.getCachedView(notificationEntry, 4));
                final int i5 = 2;
                ApplyCallback applyCallback3 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i5) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i5) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying heads up view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger4 = notificationRowContentBinderLogger2;
                Companion companion4 = companion;
                companion4.applyRemoteView(executor, z, z2, inflationProgress, i, 4, notifRemoteViewCacheImpl3, notificationEntry, expandableNotificationRow, z5, anonymousClass1, asyncInflationTask, notificationContentView2, notificationContentView2.mHeadsUpChild, notificationContentView2.getVisibleWrapper(2), inflationTaskTracker, applyCallback3, notificationRowContentBinderLogger4);
                companion = companion4;
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger4;
            }
            if ((i & 8) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl4 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z6 = !companion.canReapplyRemoteView(inflationProgress.remoteViews.f60public, notifRemoteViewCacheImpl4.getCachedView(notificationEntry, 8));
                final int i6 = 3;
                ApplyCallback applyCallback4 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i6) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i6) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying public view");
                NotificationContentView notificationContentView4 = notificationContentView;
                NotificationRowContentBinderLogger notificationRowContentBinderLogger5 = notificationRowContentBinderLogger2;
                Companion companion5 = companion;
                companion5.applyRemoteView(executor, z, z2, inflationProgress, i, 8, notifRemoteViewCacheImpl4, notificationEntry, expandableNotificationRow, z6, anonymousClass1, asyncInflationTask, notificationContentView4, notificationContentView4.mContractedChild, notificationContentView4.getVisibleWrapper(0), inflationTaskTracker, applyCallback4, notificationRowContentBinderLogger5);
                companion = companion5;
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger5;
            }
            NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
            if ((i & 32) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl5 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z7 = !companion.canReapplyRemoteView(inflationProgress.remoteViews.normalGroupHeader, notifRemoteViewCacheImpl5.getCachedView(notificationEntry, 32));
                final int i7 = 4;
                ApplyCallback applyCallback5 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i7) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i7) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying group header view");
                NotificationRowContentBinderLogger notificationRowContentBinderLogger6 = notificationRowContentBinderLogger2;
                Companion companion6 = companion;
                companion6.applyRemoteView(executor, z, z2, inflationProgress, i, 32, notifRemoteViewCacheImpl5, notificationEntry, expandableNotificationRow, z7, anonymousClass1, asyncInflationTask, childrenContainerNonNull, childrenContainerNonNull.mGroupHeader, childrenContainerNonNull.mGroupHeaderWrapper, inflationTaskTracker, applyCallback5, notificationRowContentBinderLogger6);
                companion = companion6;
                notificationRowContentBinderLogger2 = notificationRowContentBinderLogger6;
            }
            if ((i & 64) != 0) {
                NotifRemoteViewCacheImpl notifRemoteViewCacheImpl6 = (NotifRemoteViewCacheImpl) notifRemoteViewCache;
                boolean z8 = !companion.canReapplyRemoteView(inflationProgress.remoteViews.minimizedGroupHeader, notifRemoteViewCacheImpl6.getCachedView(notificationEntry, 64));
                final int i8 = 5;
                ApplyCallback applyCallback6 = new ApplyCallback() { // from class: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$Companion$apply$applyCallback$1
                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final RemoteViews getRemoteView() {
                        switch (i8) {
                            case 0:
                                return inflationProgress.remoteViews.contracted;
                            case 1:
                                return inflationProgress.remoteViews.expanded;
                            case 2:
                                return inflationProgress.remoteViews.headsUp;
                            case 3:
                                RemoteViews remoteViews4 = inflationProgress.remoteViews.f60public;
                                remoteViews4.getClass();
                                return remoteViews4;
                            case 4:
                                RemoteViews remoteViews5 = inflationProgress.remoteViews.normalGroupHeader;
                                remoteViews5.getClass();
                                return remoteViews5;
                            default:
                                RemoteViews remoteViews6 = inflationProgress.remoteViews.minimizedGroupHeader;
                                remoteViews6.getClass();
                                return remoteViews6;
                        }
                    }

                    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.ApplyCallback
                    public final void setResultView(View view) {
                        switch (i8) {
                            case 0:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "contracted view applied");
                                inflationProgress.inflatedContentView = view;
                                break;
                            case 1:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "expanded view applied");
                                inflationProgress.inflatedExpandedView = view;
                                break;
                            case 2:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "heads up view applied");
                                inflationProgress.inflatedHeadsUpView = view;
                                break;
                            case 3:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "public view applied");
                                inflationProgress.inflatedPublicView = view;
                                break;
                            case 4:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "group header view applied");
                                inflationProgress.inflatedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                            default:
                                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "low-priority group header view applied");
                                inflationProgress.inflatedMinimizedGroupHeaderView = (NotificationHeaderView) view;
                                break;
                        }
                    }
                };
                notificationRowContentBinderLogger2.logAsyncTaskProgress(NotificationUtils.logKey(notificationEntry), "applying low priority group header view");
                companion.applyRemoteView(executor, z, z2, inflationProgress, i, 64, notifRemoteViewCacheImpl6, notificationEntry, expandableNotificationRow, z8, anonymousClass1, asyncInflationTask, childrenContainerNonNull, childrenContainerNonNull.mMinimizedGroupHeader, childrenContainerNonNull.mMinimizedGroupHeaderWrapper, inflationTaskTracker, applyCallback6, notificationRowContentBinderLogger2);
            }
            InflationTaskTracker inflationTaskTracker3 = inflationTaskTracker;
            finishIfDone(inflationProgress, z2, i, notifRemoteViewCache, inflationTaskTracker3, asyncInflationTask, notificationEntry, expandableNotificationRow, notificationRowContentBinderLogger);
            CancellationSignal cancellationSignal = new CancellationSignal();
            NotificationRowContentBinderImpl$Companion$apply$1 notificationRowContentBinderImpl$Companion$apply$1 = new NotificationRowContentBinderImpl$Companion$apply$1();
            notificationRowContentBinderImpl$Companion$apply$1.$logger = notificationRowContentBinderLogger;
            notificationRowContentBinderImpl$Companion$apply$1.$entry = notificationEntry;
            notificationRowContentBinderImpl$Companion$apply$1.$row = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$apply$1.$runningInflations = inflationTaskTracker3;
            VarHandle.storeStoreFence();
            cancellationSignal.setOnCancelListener(notificationRowContentBinderImpl$Companion$apply$1);
            return cancellationSignal;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0307  */
        /* JADX WARN: Removed duplicated region for block: B:110:0x0341  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01bc A[Catch: all -> 0x01b2, TryCatch #1 {all -> 0x01b2, blocks: (B:58:0x019c, B:67:0x01b8, B:69:0x01bc, B:71:0x01df, B:74:0x01ea, B:76:0x01ee, B:78:0x01fa, B:81:0x021b, B:83:0x021f, B:85:0x0230, B:87:0x0234, B:89:0x0242, B:79:0x020f, B:72:0x01e4, B:62:0x01aa), top: B:114:0x019c }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01ee A[Catch: all -> 0x01b2, TryCatch #1 {all -> 0x01b2, blocks: (B:58:0x019c, B:67:0x01b8, B:69:0x01bc, B:71:0x01df, B:74:0x01ea, B:76:0x01ee, B:78:0x01fa, B:81:0x021b, B:83:0x021f, B:85:0x0230, B:87:0x0234, B:89:0x0242, B:79:0x020f, B:72:0x01e4, B:62:0x01aa), top: B:114:0x019c }] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0216  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x021f A[Catch: all -> 0x01b2, TryCatch #1 {all -> 0x01b2, blocks: (B:58:0x019c, B:67:0x01b8, B:69:0x01bc, B:71:0x01df, B:74:0x01ea, B:76:0x01ee, B:78:0x01fa, B:81:0x021b, B:83:0x021f, B:85:0x0230, B:87:0x0234, B:89:0x0242, B:79:0x020f, B:72:0x01e4, B:62:0x01aa), top: B:114:0x019c }] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x022d  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0234 A[Catch: all -> 0x01b2, TryCatch #1 {all -> 0x01b2, blocks: (B:58:0x019c, B:67:0x01b8, B:69:0x01bc, B:71:0x01df, B:74:0x01ea, B:76:0x01ee, B:78:0x01fa, B:81:0x021b, B:83:0x021f, B:85:0x0230, B:87:0x0234, B:89:0x0242, B:79:0x020f, B:72:0x01e4, B:62:0x01aa), top: B:114:0x019c }] */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0273  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x027a  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x02a5  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x02b0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.InflationProgress access$beginInflationAsync(int r21, com.android.systemui.statusbar.notification.collection.NotificationEntry r22, android.app.Notification.Builder r23, com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.BindParams r24, android.content.Context r25, android.content.Context r26, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r27, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 r28, com.android.systemui.statusbar.notification.row.HeadsUpStyleProviderImpl r29, com.android.systemui.statusbar.notification.ConversationNotificationProcessor r30, com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor r31, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger r32) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 837
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.Companion.access$beginInflationAsync(int, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.app.Notification$Builder, com.android.systemui.statusbar.notification.row.NotificationRowContentBinder$BindParams, android.content.Context, android.content.Context, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$146, com.android.systemui.statusbar.notification.row.HeadsUpStyleProviderImpl, com.android.systemui.statusbar.notification.ConversationNotificationProcessor, com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractor, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger):com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$InflationProgress");
        }

        public static final Notification.Builder access$createSensitiveContentMessageNotification(Notification notification, Notification.Style style, Context context, Context context2) {
            Notification.Builder builder = new Notification.Builder(context2, notification.getChannelId());
            builder.setContentTitle(notification.extras.getCharSequence("android.title"));
            CharSequence string = context.getString(R.string.redacted_otp_notification_single_line_text);
            if (style instanceof Notification.MessagingStyle) {
                Notification.MessagingStyle messagingStyle = (Notification.MessagingStyle) style;
                Notification.MessagingStyle messagingStyle2 = new Notification.MessagingStyle(messagingStyle.getUser());
                messagingStyle2.setConversationTitle(messagingStyle.getConversationTitle());
                messagingStyle2.setGroupConversation(false);
                messagingStyle2.setConversationType(messagingStyle.getConversationType());
                messagingStyle2.setShortcutIcon(messagingStyle.getShortcutIcon());
                messagingStyle2.setBuilder(builder);
                Notification.MessagingStyle.Message messageFindLatestIncomingMessage = Notification.MessagingStyle.findLatestIncomingMessage(messagingStyle.getMessages());
                if (messageFindLatestIncomingMessage != null) {
                    messagingStyle2.addMessage(new Notification.MessagingStyle.Message(string, messageFindLatestIncomingMessage.getTimestamp(), messageFindLatestIncomingMessage.getSenderPerson()));
                }
                builder.setStyle(messagingStyle2);
            } else {
                builder.setContentText(string).getClass();
            }
            builder.setLargeIcon(notification.getLargeIcon());
            builder.setSmallIcon(notification.getSmallIcon());
            builder.setWhen(notification.getWhen());
            return builder;
        }

        /* JADX WARN: Removed duplicated region for block: B:101:0x0195 A[PHI: r14
  0x0195: PHI (r14v2 com.android.systemui.statusbar.policy.SmartReplyView$SmartReplies) = 
  (r14v1 com.android.systemui.statusbar.policy.SmartReplyView$SmartReplies)
  (r14v1 com.android.systemui.statusbar.policy.SmartReplyView$SmartReplies)
  (r14v6 com.android.systemui.statusbar.policy.SmartReplyView$SmartReplies)
  (r14v6 com.android.systemui.statusbar.policy.SmartReplyView$SmartReplies)
 binds: [B:57:0x00d0, B:58:0x00d2, B:68:0x0107, B:70:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x01d2  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x01db  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0209  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x020e  */
        /* JADX WARN: Removed duplicated region for block: B:137:0x0211  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0184 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:164:0x0214 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0181  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final void access$inflateSmartReplyViews(com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.InflationProgress r23, int r24, com.android.systemui.statusbar.notification.collection.NotificationEntry r25, android.content.Context r26, android.content.Context r27, com.android.systemui.statusbar.policy.InflatedSmartReplyState r28, com.android.systemui.statusbar.policy.SmartReplyStateInflater r29, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger r30) {
            /*
                Method dump skipped, instruction units count: 622
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl.Companion.access$inflateSmartReplyViews(com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl$InflationProgress, int, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.content.Context, android.content.Context, com.android.systemui.statusbar.policy.InflatedSmartReplyState, com.android.systemui.statusbar.policy.SmartReplyStateInflater, com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger):void");
        }

        public static boolean finishIfDone(InflationProgress inflationProgress, boolean z, int i, NotifRemoteViewCache notifRemoteViewCache, InflationTaskTracker inflationTaskTracker, NotificationRowContentBinder.InflationCallback inflationCallback, NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            Assert.isMainThread();
            if (!inflationTaskTracker.remoteViews.isEmpty()) {
                return false;
            }
            notificationRowContentBinderLogger.logAsyncTaskProgress(expandableNotificationRow.mLoggingKey, "finishing");
            RowImageInflater rowImageInflater = inflationProgress.rowImageInflater;
            NewRemoteViews newRemoteViews = inflationProgress.remoteViews;
            NotificationContentModel notificationContentModel = inflationProgress.contentModel;
            expandableNotificationRow.mImageModelIndex = rowImageInflater.getNewImageIndex();
            notificationEntry.getClass();
            HeadsUpStatusBarModel headsUpStatusBarModel = notificationContentModel.headsUpStatusBarModel;
            notificationEntry.mHeadsUpStatusBarText.setValue(headsUpStatusBarModel.privateText);
            notificationEntry.mHeadsUpStatusBarTextPublic.setValue(headsUpStatusBarModel.publicText);
            notificationEntry.mPromotedNotificationContentModels = inflationProgress.promotedContent;
            InflatedSmartReplyState inflatedSmartReplyState = inflationProgress.inflatedSmartReplyState;
            if (inflatedSmartReplyState != null) {
                expandableNotificationRow.mPrivateLayout.mCurrentSmartReplyState = inflatedSmartReplyState;
            }
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            NotificationContentView notificationContentView2 = expandableNotificationRow.mPublicLayout;
            RemoteViewsUpdater remoteViewsUpdater = new RemoteViewsUpdater();
            remoteViewsUpdater.reInflateFlags = i;
            remoteViewsUpdater.entry = notificationEntry;
            remoteViewsUpdater.remoteViewCache = notifRemoteViewCache;
            VarHandle.storeStoreFence();
            remoteViewsUpdater.setContentView(1, newRemoteViews.contracted, inflationProgress.inflatedContentView, new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$1(1, notificationContentView, NotificationContentView.class, "setContractedChild", "setContractedChild(Landroid/view/View;)V", 0));
            remoteViewsUpdater.setContentView(2, newRemoteViews.expanded, inflationProgress.inflatedExpandedView, new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$2(1, notificationContentView, NotificationContentView.class, "setExpandedChild", "setExpandedChild(Landroid/view/View;)V", 0));
            RemoteViews remoteViews = newRemoteViews.expanded;
            InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder = inflationProgress.expandedInflatedSmartReplies;
            NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3 notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3 = new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3(1, notificationContentView, NotificationContentView.class, "setExpandedInflatedSmartReplies", "setExpandedInflatedSmartReplies(Lcom/android/systemui/statusbar/policy/InflatedSmartReplyViewHolder;)V", 0);
            if ((i & 2) != 0) {
                if (remoteViews != null) {
                    notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3.invoke(inflatedSmartReplyViewHolder);
                } else {
                    notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3.invoke(null);
                }
            }
            if ((i & 2) != 0) {
                expandableNotificationRow.mExpandable = newRemoteViews.expanded != null;
                expandableNotificationRow.mPrivateLayout.updateExpandButtonsDuringLayout(expandableNotificationRow.isExpandable(), false);
            }
            remoteViewsUpdater.setContentView(4, newRemoteViews.headsUp, inflationProgress.inflatedHeadsUpView, new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$4(1, notificationContentView, NotificationContentView.class, "setHeadsUpChild", "setHeadsUpChild(Landroid/view/View;)V", 0));
            RemoteViews remoteViews2 = newRemoteViews.headsUp;
            InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder2 = inflationProgress.headsUpInflatedSmartReplies;
            NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5 notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5 = new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5(1, notificationContentView, NotificationContentView.class, "setHeadsUpInflatedSmartReplies", "setHeadsUpInflatedSmartReplies(Lcom/android/systemui/statusbar/policy/InflatedSmartReplyViewHolder;)V", 0);
            if ((i & 4) != 0) {
                if (remoteViews2 != null) {
                    notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5.invoke(inflatedSmartReplyViewHolder2);
                } else {
                    notificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5.invoke(null);
                }
            }
            remoteViewsUpdater.setContentView(8, newRemoteViews.f60public, inflationProgress.inflatedPublicView, new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$6(1, notificationContentView2, NotificationContentView.class, "setContractedChild", "setContractedChild(Landroid/view/View;)V", 0));
            RemoteViews remoteViews3 = newRemoteViews.normalGroupHeader;
            View view = inflationProgress.inflatedGroupHeaderView;
            NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 = new NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0(0);
            notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            remoteViewsUpdater.setContentView(32, remoteViews3, view, notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0);
            RemoteViews remoteViews4 = newRemoteViews.minimizedGroupHeader;
            View view2 = inflationProgress.inflatedMinimizedGroupHeaderView;
            NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02 = new NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0(1);
            notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02.f$0 = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02.f$1 = z;
            VarHandle.storeStoreFence();
            remoteViewsUpdater.setContentView(64, remoteViews4, view2, notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02);
            if ((i & 16) != 0) {
                HybridNotificationView hybridNotificationView = inflationProgress.inflatedSingleLineView;
                SingleLineViewModel singleLineViewModel = notificationContentModel.singleLineViewModel;
                if (hybridNotificationView != null && singleLineViewModel != null) {
                    SingleLineViewBinder.bind(singleLineViewModel, hybridNotificationView);
                    expandableNotificationRow.mPrivateLayout.setSingleLineView(inflationProgress.inflatedSingleLineView);
                }
            }
            if ((i & 128) != 0) {
                HybridNotificationView hybridNotificationView2 = inflationProgress.inflatedPublicSingleLineView;
                SingleLineViewModel singleLineViewModel2 = notificationContentModel.publicSingleLineViewModel;
                if (hybridNotificationView2 != null && singleLineViewModel2 != null) {
                    SingleLineViewBinder.bind(singleLineViewModel2, hybridNotificationView2);
                    expandableNotificationRow.mPublicLayout.setSingleLineView(inflationProgress.inflatedPublicSingleLineView);
                }
            }
            Trace.endAsyncSection("NotificationRowContentBinderImpl#apply", System.identityHashCode(expandableNotificationRow));
            if (inflationCallback == null) {
                return true;
            }
            inflationCallback.onAsyncInflationFinished$1();
            return true;
        }

        public static void handleInflationError(InflationTaskTracker inflationTaskTracker, Exception exc, ExpandableNotificationRow expandableNotificationRow, NotificationEntry notificationEntry, NotificationRowContentBinder.InflationCallback inflationCallback, NotificationRowContentBinderLogger notificationRowContentBinderLogger, String str) {
            Assert.isMainThread();
            notificationRowContentBinderLogger.logAsyncTaskException(expandableNotificationRow != null ? expandableNotificationRow.mLoggingKey : null, str, exc);
            inflationTaskTracker.cancelAll();
            if (inflationCallback != null) {
                inflationCallback.handleInflationException(exc);
            }
        }

        public static final void withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively(RemoteViews remoteViews, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 anonymousClass146, ExpandableNotificationRow expandableNotificationRow, int i) {
            NotifLayoutInflaterFactory notifLayoutInflaterFactoryProvide = anonymousClass146.provide(expandableNotificationRow, i);
            if (remoteViews != null) {
                NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 = new NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1();
                notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1.$layoutInflaterFactory = notifLayoutInflaterFactoryProvide;
                VarHandle.storeStoreFence();
                remoteViews.visitRemoteViews(notificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1);
            }
        }

        public final void applyRemoteView(Executor executor, boolean z, boolean z2, InflationProgress inflationProgress, int i, int i2, NotifRemoteViewCache notifRemoteViewCache, NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, boolean z3, RemoteViews.InteractionHandler interactionHandler, NotificationRowContentBinder.InflationCallback inflationCallback, ViewGroup viewGroup, View view, NotificationViewWrapper notificationViewWrapper, InflationTaskTracker inflationTaskTracker, ApplyCallback applyCallback, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
            CancellationSignal cancellationSignalReapplyAsync;
            RemoteViews remoteView = applyCallback.getRemoteView();
            if (z) {
                try {
                    if (z3) {
                        View viewApply = remoteView.apply(inflationProgress.packageContext, viewGroup, interactionHandler);
                        String strIsValidView = isValidView(viewApply, notificationEntry, expandableNotificationRow.getResources());
                        if (strIsValidView != null) {
                            throw new InflationException(strIsValidView);
                        }
                        applyCallback.setResultView(viewApply);
                        return;
                    }
                    if (view == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    if (notificationViewWrapper == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    remoteView.reapply(inflationProgress.packageContext, view, interactionHandler);
                    String strIsValidView2 = isValidView(view, notificationEntry, expandableNotificationRow.getResources());
                    if (strIsValidView2 != null) {
                        throw new InflationException(strIsValidView2);
                    }
                    notificationViewWrapper.onReinflated();
                    return;
                } catch (Exception e) {
                    handleInflationError(inflationTaskTracker, e, expandableNotificationRow, notificationEntry, inflationCallback, notificationRowContentBinderLogger, "applying view synchronously");
                    inflationTaskTracker.remoteViews.put(Integer.valueOf(i2), new CancellationSignal());
                    return;
                }
            }
            NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 = new NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1();
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$row = expandableNotificationRow;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$entry = notificationEntry;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$runningInflations = inflationTaskTracker;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$callback = inflationCallback;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$logger = notificationRowContentBinderLogger;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$inflationId = i2;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$isNewView = z3;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$applyCallback = applyCallback;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$existingWrapper = notificationViewWrapper;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$result = inflationProgress;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$isMinimized = z2;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$reInflateFlags = i;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$remoteViewCache = notifRemoteViewCache;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$newContentView = remoteView;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$parentLayout = viewGroup;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$remoteViewClickHandler = interactionHandler;
            notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1.$existingView = view;
            VarHandle.storeStoreFence();
            if (z3) {
                cancellationSignalReapplyAsync = remoteView.applyAsync(inflationProgress.packageContext, viewGroup, executor, notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1, interactionHandler);
                cancellationSignalReapplyAsync.getClass();
            } else {
                cancellationSignalReapplyAsync = remoteView.reapplyAsync(inflationProgress.packageContext, view, executor, notificationRowContentBinderImpl$Companion$applyRemoteView$listener$1, interactionHandler);
                cancellationSignalReapplyAsync.getClass();
            }
            inflationTaskTracker.remoteViews.put(Integer.valueOf(i2), cancellationSignalReapplyAsync);
        }

        public final boolean canReapplyRemoteView(RemoteViews remoteViews, RemoteViews remoteViews2) {
            return (remoteViews == null && remoteViews2 == null) || !(remoteViews == null || remoteViews2 == null || remoteViews2.getPackage() == null || remoteViews.getPackage() == null || !Intrinsics.areEqual(remoteViews.getPackage(), remoteViews2.getPackage()) || remoteViews.getLayoutId() != remoteViews2.getLayoutId() || remoteViews2.hasFlags(1));
        }

        public final String isValidView(View view, NotificationEntry notificationEntry, Resources resources) {
            if (notificationEntry.targetSdk < 31) {
                Notification notification = notificationEntry.mSbn.getNotification();
                if (notification.contentView != null || notification.bigContentView != null || notification.headsUpContentView != null) {
                    boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                    if (zIsTagEnabled) {
                        Trace.traceBegin(4096L, "NotificationContentInflater#satisfiesMinHeightRequirement");
                    }
                    try {
                        view.measure(View.MeasureSpec.makeMeasureSpec(resources.getDimensionPixelSize(R.dimen.notification_validation_reference_width), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        z = view.getMeasuredHeight() >= resources.getDimensionPixelSize(R.dimen.notification_validation_minimum_allowed_height);
                    } finally {
                        if (zIsTagEnabled) {
                            Trace.traceEnd(4096L);
                        }
                    }
                }
            }
            if (z) {
                return null;
            }
            return "inflated notification does not meet minimum height requirement";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InflationProgress {
        public final NotificationContentModel contentModel;
        public InflatedSmartReplyViewHolder expandedInflatedSmartReplies;
        public InflatedSmartReplyViewHolder headsUpInflatedSmartReplies;
        public View inflatedContentView;
        public View inflatedExpandedView;
        public NotificationHeaderView inflatedGroupHeaderView;
        public View inflatedHeadsUpView;
        public NotificationHeaderView inflatedMinimizedGroupHeaderView;
        public HybridNotificationView inflatedPublicSingleLineView;
        public View inflatedPublicView;
        public HybridNotificationView inflatedSingleLineView;
        public InflatedSmartReplyState inflatedSmartReplyState;
        public final Context packageContext;
        public final PromotedNotificationContentModels promotedContent;
        public final NewRemoteViews remoteViews;
        public final RowImageInflater rowImageInflater;

        public InflationProgress(Context context, RowImageInflater rowImageInflater, NewRemoteViews newRemoteViews, NotificationContentModel notificationContentModel, PromotedNotificationContentModels promotedNotificationContentModels) {
            this.packageContext = context;
            this.rowImageInflater = rowImageInflater;
            this.remoteViews = newRemoteViews;
            this.contentModel = notificationContentModel;
            this.promotedContent = promotedNotificationContentModels;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InflationTaskTracker {
        public HashMap remoteViews;

        public final void cancelAll() {
            Iterator it = this.remoteViews.values().iterator();
            while (it.hasNext()) {
                ((CancellationSignal) it.next()).cancel();
            }
        }
    }

    public NotificationRowContentBinderImpl(NotifRemoteViewCache notifRemoteViewCache, NotificationRemoteInputManager notificationRemoteInputManager, ConversationNotificationProcessor conversationNotificationProcessor, Executor executor, SmartReplyStateInflaterImpl smartReplyStateInflaterImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 anonymousClass146, HeadsUpStyleProviderImpl headsUpStyleProviderImpl, PromotedNotificationContentExtractor promotedNotificationContentExtractor, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        this.remoteViewCache = notifRemoteViewCache;
        this.remoteInputManager = notificationRemoteInputManager;
        this.conversationProcessor = conversationNotificationProcessor;
        this.inflationExecutor = executor;
        this.smartReplyStateInflater = smartReplyStateInflaterImpl;
        this.notifLayoutInflaterFactoryProvider = anonymousClass146;
        this.headsUpStyleProvider = headsUpStyleProviderImpl;
        this.promotedNotificationContentExtractor = promotedNotificationContentExtractor;
        this.logger = notificationRowContentBinderLogger;
    }

    public final boolean cancelBind(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        boolean z;
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = expandableNotificationRow.mLoggingKey;
            LogBuffer logBuffer = this.logger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotificationRowContentBinder", LogLevel.INFO, new NotificationRowContentBinderLogger$$ExternalSyntheticLambda0(5), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
        }
        return z;
    }

    public final InflationProgress inflateNotificationViews(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow, NotificationRowContentBinder.BindParams bindParams, boolean z, int i, Notification.Builder builder, Context context, SmartReplyStateInflater smartReplyStateInflater, PromotedNotificationContentExtractor promotedNotificationContentExtractor) throws Throwable {
        HybridNotificationView hybridNotificationViewInflateSingleLineView;
        Context context2 = expandableNotificationRow.getContext();
        context2.getClass();
        HeadsUpStyleProviderImpl headsUpStyleProviderImpl = this.headsUpStyleProvider;
        ConversationNotificationProcessor conversationNotificationProcessor = this.conversationProcessor;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass146 anonymousClass146 = this.notifLayoutInflaterFactoryProvider;
        NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.logger;
        InflationProgress inflationProgressAccess$beginInflationAsync = Companion.access$beginInflationAsync(i, notificationEntry, builder, bindParams, context2, context, expandableNotificationRow, anonymousClass146, headsUpStyleProviderImpl, conversationNotificationProcessor, promotedNotificationContentExtractor, notificationRowContentBinderLogger);
        Companion.access$inflateSmartReplyViews(inflationProgressAccess$beginInflationAsync, i, notificationEntry, context2, context, expandableNotificationRow.mPrivateLayout.mCurrentSmartReplyState, smartReplyStateInflater, notificationRowContentBinderLogger);
        NotificationContentModel notificationContentModel = inflationProgressAccess$beginInflationAsync.contentModel;
        SingleLineViewModel singleLineViewModel = notificationContentModel.singleLineViewModel;
        HybridNotificationView hybridNotificationViewInflateSingleLineView2 = null;
        if (singleLineViewModel == null) {
            hybridNotificationViewInflateSingleLineView = null;
        } else {
            boolean z2 = singleLineViewModel.conversationData != null;
            if ((i & 16) == 0) {
                SingleLineViewInflater singleLineViewInflater = SingleLineViewInflater.INSTANCE;
                hybridNotificationViewInflateSingleLineView = null;
            } else {
                SingleLineViewInflater.INSTANCE.getClass();
                hybridNotificationViewInflateSingleLineView = SingleLineViewInflater.inflateSingleLineView(z2, i, notificationEntry, context2, notificationRowContentBinderLogger);
            }
        }
        inflationProgressAccess$beginInflationAsync.inflatedSingleLineView = hybridNotificationViewInflateSingleLineView;
        SingleLineViewModel singleLineViewModel2 = notificationContentModel.publicSingleLineViewModel;
        if (singleLineViewModel2 != null) {
            boolean z3 = singleLineViewModel2.conversationData != null;
            if ((i & 128) == 0) {
                SingleLineViewInflater singleLineViewInflater2 = SingleLineViewInflater.INSTANCE;
            } else {
                SingleLineViewInflater.INSTANCE.getClass();
                hybridNotificationViewInflateSingleLineView2 = SingleLineViewInflater.inflateSingleLineView(z3, i, notificationEntry, context2, notificationRowContentBinderLogger);
            }
        }
        inflationProgressAccess$beginInflationAsync.inflatedPublicSingleLineView = hybridNotificationViewInflateSingleLineView2;
        Companion.access$apply(this.inflationExecutor, z, bindParams.isMinimized, inflationProgressAccess$beginInflationAsync, i, this.remoteViewCache, notificationEntry, expandableNotificationRow, this.remoteInputManager.mInteractionHandler, null, notificationRowContentBinderLogger);
        return inflationProgressAccess$beginInflationAsync;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder
    public void setInflateSynchronously(boolean z) {
        this.inflateSynchronously = z;
    }
}
