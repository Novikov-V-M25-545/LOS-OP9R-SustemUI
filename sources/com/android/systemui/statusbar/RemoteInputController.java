package com.android.systemui.statusbar;

import android.util.ArrayMap;
import android.util.Pair;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputController {
    public ArrayList mCallbacks;
    public NotificationStackScrollLayoutController.AnonymousClass8 mDelegate;
    public Boolean mLastAppliedRemoteInputActive;
    public RemoteInputControllerLogger mLogger;
    public ArrayList mOpen;
    public RemoteInputUriController mRemoteInputUriController;
    public ArrayMap mSpinning;

    public final void apply(RemoteInputEntryAdapter remoteInputEntryAdapter, boolean z) {
        ((HeadsUpManagerImpl) this.mDelegate.this$0.mHeadsUpManager).setRemoteInputActive(remoteInputEntryAdapter.entry, z);
        ExpandableNotificationRow expandableNotificationRow = remoteInputEntryAdapter.entry.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.notifyHeightChanged(true);
        }
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        int size = this.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            ((Callback) this.mCallbacks.get(i)).onRemoteInputActive(zIsRemoteInputActive$2);
        }
        this.mLastAppliedRemoteInputActive = Boolean.valueOf(zIsRemoteInputActive$2);
    }

    public final boolean isRemoteInputActive$2() {
        pruneWeakThenRemoveAndContains((RemoteInputEntryAdapter) null, (RemoteInputEntryAdapter) null, (Object) null);
        return !this.mOpen.isEmpty();
    }

    public final boolean pruneWeakThenRemoveAndContains(RemoteInputEntryAdapter remoteInputEntryAdapter, RemoteInputEntryAdapter remoteInputEntryAdapter2, Object obj) {
        boolean z = false;
        for (int size = this.mOpen.size() - 1; size >= 0; size--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter3 = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) this.mOpen.get(size)).first).get();
            Object obj2 = ((Pair) this.mOpen.get(size)).second;
            boolean z2 = obj == null || obj2 == obj;
            if (remoteInputEntryAdapter3 == null || (remoteInputEntryAdapter3 == remoteInputEntryAdapter2 && z2)) {
                this.mOpen.remove(size);
            } else if (remoteInputEntryAdapter3 == remoteInputEntryAdapter) {
                if (obj == null || obj == obj2) {
                    z = true;
                } else {
                    this.mOpen.remove(size);
                }
            }
        }
        return z;
    }

    public final void removeRemoteInput(NotificationEntry notificationEntry, Object obj, String str) {
        Objects.requireNonNull(notificationEntry);
        if (notificationEntry.mRemoteEditImeVisible && notificationEntry.mRemoteEditImeAnimatingAway) {
            this.mLogger.logRemoveRemoteInput(notificationEntry.key, true, true, pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null), isRemoteInputActive$2(), str, notificationEntry.getNotificationStyle());
            return;
        }
        boolean zPruneWeakThenRemoveAndContains = pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null);
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        this.mLogger.logRemoveRemoteInput(notificationEntry.key, notificationEntry.mRemoteEditImeVisible, notificationEntry.mRemoteEditImeAnimatingAway, zPruneWeakThenRemoveAndContains, zIsRemoteInputActive$2, str, notificationEntry.getNotificationStyle());
        if (!zPruneWeakThenRemoveAndContains) {
            Boolean bool = this.mLastAppliedRemoteInputActive;
            if (bool == null || !bool.booleanValue() || zIsRemoteInputActive$2) {
                return;
            }
            this.mLogger.logRemoteInputApplySkipped(notificationEntry.key, str, notificationEntry.getNotificationStyle());
            return;
        }
        pruneWeakThenRemoveAndContains((NotificationEntry) null, notificationEntry, obj);
        ((HeadsUpManagerImpl) this.mDelegate.this$0.mHeadsUpManager).setRemoteInputActive(notificationEntry, pruneWeakThenRemoveAndContains(notificationEntry, (NotificationEntry) null, (Object) null));
        ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.notifyHeightChanged(true);
        }
        boolean zIsRemoteInputActive$22 = isRemoteInputActive$2();
        int size = this.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            ((Callback) this.mCallbacks.get(i)).onRemoteInputActive(zIsRemoteInputActive$22);
        }
        this.mLastAppliedRemoteInputActive = Boolean.valueOf(zIsRemoteInputActive$22);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean pruneWeakThenRemoveAndContains(com.android.systemui.statusbar.notification.collection.NotificationEntry r8, com.android.systemui.statusbar.notification.collection.NotificationEntry r9, java.lang.Object r10) {
        /*
            r7 = this;
            java.util.ArrayList r0 = r7.mOpen
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        La:
            if (r0 < 0) goto L51
            java.util.ArrayList r4 = r7.mOpen
            java.lang.Object r4 = r4.get(r0)
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r4 = r4.first
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter r4 = (com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter) r4
            java.util.ArrayList r5 = r7.mOpen
            java.lang.Object r5 = r5.get(r0)
            android.util.Pair r5 = (android.util.Pair) r5
            java.lang.Object r5 = r5.second
            if (r10 == 0) goto L2f
            if (r5 != r10) goto L2d
            goto L2f
        L2d:
            r6 = r2
            goto L30
        L2f:
            r6 = r1
        L30:
            if (r4 == 0) goto L49
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = r4.entry
            if (r9 == 0) goto L3b
            if (r4 != r9) goto L3b
            if (r6 == 0) goto L3b
            goto L49
        L3b:
            if (r4 != r8) goto L4e
            if (r10 == 0) goto L47
            if (r10 == r5) goto L47
            java.util.ArrayList r4 = r7.mOpen
            r4.remove(r0)
            goto L4e
        L47:
            r3 = r1
            goto L4e
        L49:
            java.util.ArrayList r4 = r7.mOpen
            r4.remove(r0)
        L4e:
            int r0 = r0 + (-1)
            goto La
        L51:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.RemoteInputController.pruneWeakThenRemoveAndContains(com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.notification.collection.NotificationEntry, java.lang.Object):boolean");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onRemoteInputActive(boolean z) {
        }

        default void onRemoteInputSent(NotificationEntry notificationEntry) {
        }
    }

    public final void removeRemoteInput(RemoteInputEntryAdapter remoteInputEntryAdapter, Object obj, String str) {
        boolean z;
        Objects.requireNonNull(remoteInputEntryAdapter);
        NotificationEntry notificationEntry = remoteInputEntryAdapter.entry;
        boolean z2 = notificationEntry.mRemoteEditImeVisible;
        if (z2 && (z = notificationEntry.mRemoteEditImeAnimatingAway)) {
            this.mLogger.logRemoveRemoteInput(notificationEntry.key, z2, z, pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null), isRemoteInputActive$2(), str, notificationEntry.getNotificationStyle());
            return;
        }
        boolean zPruneWeakThenRemoveAndContains = pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null);
        boolean zIsRemoteInputActive$2 = isRemoteInputActive$2();
        if (!zPruneWeakThenRemoveAndContains) {
            Boolean bool = this.mLastAppliedRemoteInputActive;
            if (bool == null || !bool.booleanValue() || zIsRemoteInputActive$2) {
                return;
            }
            this.mLogger.logRemoteInputApplySkipped(notificationEntry.key, str, notificationEntry.getNotificationStyle());
            return;
        }
        pruneWeakThenRemoveAndContains((RemoteInputEntryAdapter) null, remoteInputEntryAdapter, obj);
        apply(remoteInputEntryAdapter, pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null));
    }
}
