package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.notification.AssistantFeedbackController;
import com.android.systemui.statusbar.notification.FeedbackIcon;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.collection.render.RenderStageManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowAppearanceCoordinator implements Coordinator {
    public NotificationEntry entryToExpand;
    public boolean mAlwaysExpandNonGroupedNotification;
    public AssistantFeedbackController mAssistantFeedbackController;
    public boolean mAutoExpandFirstNotification;
    public SectionStyleProvider mSectionStyleProvider;
    public NotifCollection notifCollection;
    public NotificationSettingsInteractor notificationSettingsInteractor;
    public int numActiveBundles;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeRenderListListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
        public final void onBeforeRenderList$1(List list) {
            ListEntry listEntryAsListEntry;
            NotificationEntry representativeEntry;
            RowAppearanceCoordinator rowAppearanceCoordinator = this.$tmp0;
            PipelineEntry pipelineEntry = (PipelineEntry) CollectionsKt.firstOrNull(list);
            NotificationEntry notificationEntry = null;
            if (pipelineEntry != null && (listEntryAsListEntry = pipelineEntry.asListEntry()) != null && (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) != null) {
                SectionStyleProvider sectionStyleProvider = rowAppearanceCoordinator.mSectionStyleProvider;
                NotifSection notifSection = representativeEntry.attachState.section;
                notifSection.getClass();
                Set set = sectionStyleProvider.lowPrioritySections;
                if (set == null) {
                    set = null;
                }
                if (!set.contains(notifSection.sectioner)) {
                    notificationEntry = representativeEntry;
                }
            }
            rowAppearanceCoordinator.entryToExpand = notificationEntry;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements OnAfterRenderListListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener
        public final void onAfterRenderList(List list) {
            RowAppearanceCoordinator rowAppearanceCoordinator = this.$tmp0;
            rowAppearanceCoordinator.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof BundleEntry) {
                    arrayList.add(obj);
                }
            }
            rowAppearanceCoordinator.numActiveBundles = arrayList.size();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass3 implements OnAfterRenderEntryListener {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderEntryListener
        public final void onAfterRenderEntry(NotificationEntry notificationEntry, ExpandableNotificationRowController expandableNotificationRowController) {
            RowAppearanceCoordinator rowAppearanceCoordinator = this.$tmp0;
            boolean z = true;
            if ((rowAppearanceCoordinator.numActiveBundles <= 1 || !notificationEntry.isBundled() || (notificationEntry.mSbn.isGroup() && !rowAppearanceCoordinator.notifCollection.isOnlyChildInGroup(notificationEntry))) && (notificationEntry.isBundled() || (!rowAppearanceCoordinator.mAlwaysExpandNonGroupedNotification && (!rowAppearanceCoordinator.mAutoExpandFirstNotification || !notificationEntry.equals(rowAppearanceCoordinator.entryToExpand))))) {
                z = false;
            }
            expandableNotificationRowController.setSystemExpanded(z);
            AssistantFeedbackController assistantFeedbackController = rowAppearanceCoordinator.mAssistantFeedbackController;
            FeedbackIcon feedbackIcon = (FeedbackIcon) assistantFeedbackController.mIcons.get(assistantFeedbackController.getFeedbackStatus(notificationEntry.mRanking));
            ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                NotificationHeaderViewWrapper notificationHeaderViewWrapper = notificationChildrenContainer.mGroupHeaderWrapper;
                if (notificationHeaderViewWrapper != null) {
                    notificationHeaderViewWrapper.setFeedbackIcon(feedbackIcon);
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = notificationChildrenContainer.mMinimizedGroupHeaderWrapper;
                if (notificationHeaderViewWrapper2 != null) {
                    notificationHeaderViewWrapper2.setFeedbackIcon(feedbackIcon);
                }
            }
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            if (notificationContentView.mContractedChild != null) {
                notificationContentView.mContractedWrapper.setFeedbackIcon(feedbackIcon);
            }
            if (notificationContentView.mExpandedChild != null) {
                notificationContentView.mExpandedWrapper.setFeedbackIcon(feedbackIcon);
            }
            if (notificationContentView.mHeadsUpChild != null) {
                notificationContentView.mHeadsUpWrapper.setFeedbackIcon(feedbackIcon);
            }
            NotificationContentView notificationContentView2 = expandableNotificationRow.mPublicLayout;
            if (notificationContentView2.mContractedChild != null) {
                notificationContentView2.mContractedWrapper.setFeedbackIcon(feedbackIcon);
            }
            if (notificationContentView2.mExpandedChild != null) {
                notificationContentView2.mExpandedWrapper.setFeedbackIcon(feedbackIcon);
            }
            if (notificationContentView2.mHeadsUpChild != null) {
                notificationContentView2.mHeadsUpWrapper.setFeedbackIcon(feedbackIcon);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.RowAppearanceCoordinator$attach$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass4 {
        public /* synthetic */ RowAppearanceCoordinator $tmp0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$tmp0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addOnBeforeRenderListListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$tmp0 = this;
        VarHandle.storeStoreFence();
        RenderStageManager renderStageManager = notifPipeline.mRenderStageManager;
        renderStageManager.onAfterRenderListListeners.add(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$tmp0 = this;
        VarHandle.storeStoreFence();
        renderStageManager.onAfterRenderEntryListeners.add(anonymousClass3);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$tmp0 = this;
        VarHandle.storeStoreFence();
        renderStageManager.onAfterRenderBundleEntryListeners.add(anonymousClass4);
    }
}
