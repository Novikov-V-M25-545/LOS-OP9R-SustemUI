package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda1 implements OnReorderingAllowedListener {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
    public final void onReorderingAllowed() {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        AvalancheController avalancheController = headsUpManagerImpl.mAvalancheController;
        if (!avalancheController.enableAtRuntime) {
            avalancheController.enableAtRuntime = true;
        }
        if (headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.isEmpty()) {
            return;
        }
        ((NotificationStackScrollLayout) headsUpManagerImpl.mAnimationStateHandler.f$0).mHeadsUpGoingAwayAnimationsAllowed = false;
        for (NotificationEntry notificationEntry : headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed) {
            if (notificationEntry != null) {
                String str = notificationEntry.key;
                if (headsUpManagerImpl.isHeadsUpEntry(str)) {
                    headsUpManagerImpl.removeEntry(str, "mOnReorderingAllowedListener");
                }
            }
        }
        headsUpManagerImpl.mEntriesToRemoveWhenReorderingAllowed.clear();
        ((NotificationStackScrollLayout) headsUpManagerImpl.mAnimationStateHandler.f$0).mHeadsUpGoingAwayAnimationsAllowed = true;
    }
}
