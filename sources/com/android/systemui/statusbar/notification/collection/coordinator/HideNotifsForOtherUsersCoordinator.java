package com.android.systemui.statusbar.notification.collection.coordinator;

import android.util.SparseArray;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideNotifsForOtherUsersCoordinator implements Coordinator {
    public AnonymousClass1 mFilter;
    public NotificationLockscreenUserManager mLockscreenUserManager;
    public AnonymousClass2 mUserChangedListener;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.HideNotifsForOtherUsersCoordinator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ HideNotifsForOtherUsersCoordinator this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onCurrentProfilesChanged(SparseArray sparseArray) {
            StringBuilder sb = new StringBuilder("onCurrentProfilesChanged: user=");
            HideNotifsForOtherUsersCoordinator hideNotifsForOtherUsersCoordinator = this.this$0;
            sb.append(((NotificationLockscreenUserManagerImpl) hideNotifsForOtherUsersCoordinator.mLockscreenUserManager).mCurrentUserId);
            sb.append(" profiles={");
            for (int i = 0; i < sparseArray.size(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                sb.append(sparseArray.keyAt(i));
            }
            sb.append("}");
            hideNotifsForOtherUsersCoordinator.mFilter.invalidateList(sb.toString());
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPreGroupFilter(this.mFilter);
        NotificationLockscreenUserManager notificationLockscreenUserManager = this.mLockscreenUserManager;
        ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mListeners.add(this.mUserChangedListener);
    }
}
