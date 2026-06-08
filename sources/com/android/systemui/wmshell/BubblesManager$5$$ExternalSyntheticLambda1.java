package com.android.systemui.wmshell;

import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda6;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow;
        switch (this.$r8$classId) {
            case 0:
                NotificationEntry entry = ((NotifPipeline) this.f$0.this$0.mCommonNotifCollection).mNotifCollection.getEntry((String) this.f$1);
                if (entry != null && entry.mRanking.getImportance() >= 4) {
                    entry.interruption = true;
                    break;
                }
                break;
            case 1:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                String str = (String) this.f$1;
                BubblesManager bubblesManager = anonymousClass5.this$0;
                NotificationEntry entry2 = ((NotifPipeline) bubblesManager.mCommonNotifCollection).mNotifCollection.getEntry(str);
                if (entry2 != null) {
                    Iterator it = bubblesManager.mCallbacks.iterator();
                    while (it.hasNext()) {
                        ((BubbleCoordinator.AnonymousClass3) it.next()).removeNotification(entry2, new DismissedByUserStats(4, ((NotificationVisibilityProviderImpl) bubblesManager.mVisibilityProvider).obtain(entry2)));
                    }
                }
                break;
            case 2:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                String str2 = (String) this.f$1;
                Iterator it2 = anonymousClass52.this$0.mCallbacks.iterator();
                while (it2.hasNext()) {
                    ((BubbleCoordinator.AnonymousClass3) it2.next()).this$0.mNotifFilter.invalidateList(str2);
                }
                break;
            case 3:
                NotificationEntry entry3 = ((NotifPipeline) this.f$0.this$0.mCommonNotifCollection).mNotifCollection.getEntry((String) this.f$1);
                if (entry3 != null && (expandableNotificationRow = entry3.row) != null) {
                    expandableNotificationRow.updateBubbleButton();
                    break;
                }
                break;
            case 4:
                BubblesManager.AnonymousClass5 anonymousClass53 = this.f$0;
                String str3 = (String) this.f$1;
                BubblesManager bubblesManager2 = anonymousClass53.this$0;
                NotificationEntry entry4 = ((NotifPipeline) bubblesManager2.mCommonNotifCollection).mNotifCollection.getEntry(str3);
                if (entry4 != null) {
                    bubblesManager2.onUserChangedBubble(entry4, false);
                }
                break;
            default:
                ((BubbleController$$ExternalSyntheticLambda6) this.f$1).accept(Boolean.valueOf(((NotificationShadeWindowControllerImpl) this.f$0.this$0.mNotificationShadeWindowController).mCurrentState.shadeOrQsExpanded));
                break;
        }
    }
}
