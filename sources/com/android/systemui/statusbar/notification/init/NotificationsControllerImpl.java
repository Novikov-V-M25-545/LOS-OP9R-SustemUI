package com.android.systemui.statusbar.notification.init;

import android.service.notification.SnoozeCriterion;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.notification.AnimatedImageNotificationManager;
import com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$1;
import com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$2;
import com.android.systemui.statusbar.notification.AnimatedImageNotificationManager$bind$3;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationClicker;
import com.android.systemui.statusbar.notification.NotificationClickerLogger;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographerImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda7;
import com.android.systemui.statusbar.notification.collection.TargetSdkResolver;
import com.android.systemui.statusbar.notification.collection.TargetSdkResolver$initialize$1;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import com.android.systemui.statusbar.notification.collection.coordinator.NotifCoordinatorsImpl;
import com.android.systemui.statusbar.notification.collection.inflation.BindEventManagerImpl;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderImpl;
import com.android.systemui.statusbar.notification.collection.init.NotifPipelineInitializer;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionInconsistencyTracker;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager$attach$1;
import com.android.systemui.statusbar.notification.collection.render.ShadeViewManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineInitializer;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineLogger;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.util.Assert;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsControllerImpl implements NotificationsController {
    public final AnimatedImageNotificationManager animatedImageNotificationManager;
    public final NotificationClicker.Builder clickerBuilder;
    public final Lazy commonNotifCollection;
    public final NotifBindPipelineInitializer notifBindPipelineInitializer;
    public final Lazy notifPipeline;
    public final Lazy notifPipelineInitializer;
    public final NotificationListener notificationListener;
    public final NotificationRowBinderImpl notificationRowBinder;
    public final NotificationMediaManager notificationsMediaManager;
    public final PeopleSpaceWidgetManager peopleSpaceWidgetManager;
    public final TargetSdkResolver targetSdkResolver;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.init.NotificationsControllerImpl$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotifCollectionListener {
        public /* synthetic */ NotificationListContainer $listContainer;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.$listContainer).this$0.mView;
            notificationStackScrollLayout.getClass();
            ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
            NotificationSwipeHelper notificationSwipeHelper = notificationStackScrollLayout.mSwipeHelper;
            if (expandableNotificationRow == notificationSwipeHelper.mTranslatingParentView) {
                notificationSwipeHelper.setTranslatingParentView(null);
            }
        }
    }

    public NotificationsControllerImpl(NotificationListener notificationListener, Lazy lazy, Lazy lazy2, TargetSdkResolver targetSdkResolver, Lazy lazy3, NotifBindPipelineInitializer notifBindPipelineInitializer, NotificationRowBinderImpl notificationRowBinderImpl, NotificationMediaManager notificationMediaManager, NotificationClicker.Builder builder, AnimatedImageNotificationManager animatedImageNotificationManager, PeopleSpaceWidgetManager peopleSpaceWidgetManager) {
        this.notificationListener = notificationListener;
        this.commonNotifCollection = lazy;
        this.notifPipeline = lazy2;
        this.targetSdkResolver = targetSdkResolver;
        this.notifPipelineInitializer = lazy3;
        this.notifBindPipelineInitializer = notifBindPipelineInitializer;
        this.notificationRowBinder = notificationRowBinderImpl;
        this.notificationsMediaManager = notificationMediaManager;
        this.clickerBuilder = builder;
        this.animatedImageNotificationManager = animatedImageNotificationManager;
        this.peopleSpaceWidgetManager = peopleSpaceWidgetManager;
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public final void initialize(StatusBarNotificationPresenter statusBarNotificationPresenter, NotificationListContainer notificationListContainer, NotificationActivityStarter notificationActivityStarter) {
        NotificationListener notificationListener = this.notificationListener;
        notificationListener.registerAsSystemService();
        Lazy lazy = this.notifPipeline;
        NotifPipeline notifPipeline = (NotifPipeline) lazy.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$listContainer = notificationListContainer;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass1);
        NotificationClicker.Builder builder = this.clickerBuilder;
        NotificationClickerLogger notificationClickerLogger = builder.mLogger;
        PowerInteractor powerInteractor = builder.mPowerInteractor;
        NotificationClicker notificationClicker = new NotificationClicker();
        NotificationClicker.AnonymousClass1 anonymousClass12 = new NotificationClicker.AnonymousClass1();
        VarHandle.storeStoreFence();
        notificationClicker.mOnDragSuccessListener = anonymousClass12;
        notificationClicker.mLogger = notificationClickerLogger;
        notificationClicker.mPowerInteractor = powerInteractor;
        VarHandle.storeStoreFence();
        NotificationRowBinderImpl notificationRowBinderImpl = this.notificationRowBinder;
        notificationRowBinderImpl.mNotificationClicker = notificationClicker;
        notificationRowBinderImpl.mPresenter = statusBarNotificationPresenter;
        notificationRowBinderImpl.mListContainer = notificationListContainer;
        IconManager iconManager = notificationRowBinderImpl.mIconManager;
        ((NotifPipeline) iconManager.notifCollection).addCollectionListener(iconManager.entryListener);
        NotifBindPipelineInitializer notifBindPipelineInitializer = this.notifBindPipelineInitializer;
        NotifBindPipeline notifBindPipeline = notifBindPipelineInitializer.mNotifBindPipeline;
        RowContentBindStage rowContentBindStage = notifBindPipelineInitializer.mRowContentBindStage;
        NotifBindPipelineLogger notifBindPipelineLogger = notifBindPipeline.mLogger;
        String name = rowContentBindStage.getClass().getName();
        LogBuffer logBuffer = notifBindPipelineLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifBindPipeline", LogLevel.INFO, new NotifBindPipelineLogger$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain).str1 = name;
        logBuffer.commit(logMessageObtain);
        notifBindPipeline.mStage = rowContentBindStage;
        NotifBindPipeline$$ExternalSyntheticLambda1 notifBindPipeline$$ExternalSyntheticLambda1 = new NotifBindPipeline$$ExternalSyntheticLambda1();
        notifBindPipeline$$ExternalSyntheticLambda1.f$0 = notifBindPipeline;
        VarHandle.storeStoreFence();
        rowContentBindStage.mBindRequestListener = notifBindPipeline$$ExternalSyntheticLambda1;
        AnimatedImageNotificationManager animatedImageNotificationManager = this.animatedImageNotificationManager;
        HeadsUpManager headsUpManager = animatedImageNotificationManager.headsUpManager;
        AnimatedImageNotificationManager$bind$1 animatedImageNotificationManager$bind$1 = new AnimatedImageNotificationManager$bind$1();
        animatedImageNotificationManager$bind$1.this$0 = animatedImageNotificationManager;
        VarHandle.storeStoreFence();
        ((HeadsUpManagerImpl) headsUpManager).addListener(animatedImageNotificationManager$bind$1);
        StatusBarStateController statusBarStateController = animatedImageNotificationManager.statusBarStateController;
        AnimatedImageNotificationManager$bind$2 animatedImageNotificationManager$bind$2 = new AnimatedImageNotificationManager$bind$2();
        animatedImageNotificationManager$bind$2.this$0 = animatedImageNotificationManager;
        VarHandle.storeStoreFence();
        statusBarStateController.addCallback(animatedImageNotificationManager$bind$2);
        BindEventManagerImpl bindEventManagerImpl = animatedImageNotificationManager.bindEventManager;
        AnimatedImageNotificationManager$bind$3 animatedImageNotificationManager$bind$3 = new AnimatedImageNotificationManager$bind$3();
        animatedImageNotificationManager$bind$3.$tmp0 = animatedImageNotificationManager;
        VarHandle.storeStoreFence();
        bindEventManagerImpl.listeners.listeners.addIfAbsent(animatedImageNotificationManager$bind$3);
        NotifPipelineInitializer notifPipelineInitializer = (NotifPipelineInitializer) this.notifPipelineInitializer.get();
        notifPipelineInitializer.mDumpManager.registerDumpable("NotifPipeline", notifPipelineInitializer);
        notifPipelineInitializer.mNotificationService = notificationListener;
        notifPipelineInitializer.mNotifInflater.mNotificationRowBinder = notificationRowBinderImpl;
        ((NotifCoordinatorsImpl) notifPipelineInitializer.mNotifPluggableCoordinators).attach(notifPipelineInitializer.mPipelineWrapper);
        ShadeViewManager shadeViewManagerCreate = notifPipelineInitializer.mShadeViewManagerFactory.create(notificationListContainer);
        notifPipelineInitializer.mShadeViewManager = shadeViewManagerCreate;
        RenderStageManager renderStageManager = notifPipelineInitializer.mRenderStageManager;
        renderStageManager.viewRenderer = shadeViewManagerCreate.viewRenderer;
        ShadeListBuilder shadeListBuilder = notifPipelineInitializer.mListBuilder;
        RenderStageManager$attach$1 renderStageManager$attach$1 = new RenderStageManager$attach$1();
        renderStageManager$attach$1.$tmp0 = renderStageManager;
        VarHandle.storeStoreFence();
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mOnRenderListListener = renderStageManager$attach$1;
        NotifCollection notifCollection = notifPipelineInitializer.mNotifCollection;
        Assert.isMainThread();
        shadeListBuilder.mDumpManager.registerDumpable("ShadeListBuilder", shadeListBuilder);
        NotificationInteractionTracker notificationInteractionTracker = shadeListBuilder.mInteractionTracker;
        notifCollection.getClass();
        Assert.isMainThread();
        notifCollection.mNotifCollectionListeners.addIfAbsent(notificationInteractionTracker);
        ShadeListBuilder.AnonymousClass1 anonymousClass13 = shadeListBuilder.mReadyForBuildListener;
        Assert.isMainThread();
        notifCollection.mBuildListener = anonymousClass13;
        NotifPipelineChoreographerImpl notifPipelineChoreographerImpl = shadeListBuilder.mChoreographer;
        ShadeListBuilder$$ExternalSyntheticLambda7 shadeListBuilder$$ExternalSyntheticLambda7 = new ShadeListBuilder$$ExternalSyntheticLambda7();
        shadeListBuilder$$ExternalSyntheticLambda7.f$0 = shadeListBuilder;
        VarHandle.storeStoreFence();
        notifPipelineChoreographerImpl.listeners.addIfAbsent(shadeListBuilder$$ExternalSyntheticLambda7);
        GroupCoalescer groupCoalescer = notifPipelineInitializer.mGroupCoalescer;
        Assert.isMainThread();
        if (notifCollection.mAttached) {
            throw new RuntimeException("attach() called twice");
        }
        notifCollection.mAttached = true;
        notifCollection.mDumpManager.registerDumpable("NotifCollection", notifCollection);
        groupCoalescer.mHandler = notifCollection.mNotifHandler;
        NotifCollectionInconsistencyTracker notifCollectionInconsistencyTracker = notifCollection.mInconsistencyTracker;
        Map map = notifCollection.mNotificationSet;
        Objects.requireNonNull(map);
        NotifCollection$$ExternalSyntheticLambda3 notifCollection$$ExternalSyntheticLambda3 = new NotifCollection$$ExternalSyntheticLambda3(0);
        notifCollection$$ExternalSyntheticLambda3.f$0 = map;
        VarHandle.storeStoreFence();
        NotifCollection$$ExternalSyntheticLambda3 notifCollection$$ExternalSyntheticLambda32 = new NotifCollection$$ExternalSyntheticLambda3(1);
        notifCollection$$ExternalSyntheticLambda32.f$0 = groupCoalescer;
        VarHandle.storeStoreFence();
        if (notifCollectionInconsistencyTracker.attached) {
            throw new RuntimeException("attach() called twice");
        }
        notifCollectionInconsistencyTracker.attached = true;
        notifCollectionInconsistencyTracker.collectedKeySetAccessor = notifCollection$$ExternalSyntheticLambda3;
        notifCollectionInconsistencyTracker.coalescedKeySetAccessor = notifCollection$$ExternalSyntheticLambda32;
        NotificationListener notificationListener2 = notifPipelineInitializer.mNotificationService;
        GroupCoalescer.AnonymousClass1 anonymousClass14 = groupCoalescer.mListener;
        if (notificationListener2.mNotificationHandlers.contains(anonymousClass14)) {
            throw new IllegalArgumentException("Listener is already added");
        }
        notificationListener2.mNotificationHandlers.add(anonymousClass14);
        Log.d("NotifPipeline", "Notif pipeline initialized. rendering=true");
        CommonNotifCollection commonNotifCollection = (CommonNotifCollection) lazy.get();
        TargetSdkResolver targetSdkResolver = this.targetSdkResolver;
        targetSdkResolver.getClass();
        TargetSdkResolver$initialize$1 targetSdkResolver$initialize$1 = new TargetSdkResolver$initialize$1();
        targetSdkResolver$initialize$1.this$0 = targetSdkResolver;
        VarHandle.storeStoreFence();
        ((NotifPipeline) commonNotifCollection).addCollectionListener(targetSdkResolver$initialize$1);
        this.notificationsMediaManager.getClass();
        PeopleSpaceWidgetManager.AnonymousClass2 anonymousClass2 = this.peopleSpaceWidgetManager.mListener;
        if (notificationListener.mNotificationHandlers.contains(anonymousClass2)) {
            throw new IllegalArgumentException("Listener is already added");
        }
        notificationListener.mNotificationHandlers.add(anonymousClass2);
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public final void resetUserExpandedStates() {
        Iterator it = ((NotifPipeline) ((CommonNotifCollection) this.commonNotifCollection.get())).getAllNotifs().iterator();
        while (it.hasNext()) {
            ExpandableNotificationRow expandableNotificationRow = ((NotificationEntry) it.next()).row;
            if (expandableNotificationRow != null) {
                boolean zIsExpanded = expandableNotificationRow.isExpanded(false);
                expandableNotificationRow.mHasUserChangedExpansion = false;
                expandableNotificationRow.mUserExpanded = false;
                if (zIsExpanded != expandableNotificationRow.isExpanded(false)) {
                    if (expandableNotificationRow.mIsSummaryWithChildren) {
                        NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                        if (notificationChildrenContainer.mIsMinimized) {
                            boolean z = notificationChildrenContainer.mUserLocked;
                            if (z) {
                                notificationChildrenContainer.setUserLocked(z);
                            }
                            notificationChildrenContainer.updateHeaderVisibility(true);
                        }
                    }
                    expandableNotificationRow.notifyHeightChanged(false);
                }
                expandableNotificationRow.updateShelfIconColor();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.init.NotificationsController
    public final void setNotificationSnoozed(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
        SnoozeCriterion snoozeCriterion = snoozeOption.getSnoozeCriterion();
        NotificationListener notificationListener = this.notificationListener;
        if (snoozeCriterion != null) {
            notificationListener.snoozeNotification(statusBarNotification.getKey(), snoozeOption.getSnoozeCriterion().getId());
        } else {
            notificationListener.snoozeNotification(statusBarNotification.getKey(), ((long) (snoozeOption.getMinutesToSnoozeFor() * 60)) * 1000);
        }
    }
}
