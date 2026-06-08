package com.android.systemui.statusbar;

import android.app.Notification;
import android.app.RemoteInputHistoryItem;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputNotificationRebuilder {
    public Context mContext;

    public StatusBarNotification rebuildWithRemoteInputInserted(NotificationEntry notificationEntry, CharSequence charSequence, boolean z, String str, Uri uri) {
        RemoteInputHistoryItem[] remoteInputHistoryItemArr;
        StatusBarNotification statusBarNotification = notificationEntry.mSbn;
        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(this.mContext, statusBarNotification.getNotification().clone());
        if (notificationEntry.remoteInputs == null) {
            notificationEntry.remoteInputs = new ArrayList();
        }
        if (charSequence != null || uri != null) {
            notificationEntry.remoteInputs.add(0, uri != null ? new RemoteInputHistoryItem(str, uri, charSequence) : new RemoteInputHistoryItem(charSequence));
        }
        Parcelable[] parcelableArray = statusBarNotification.getNotification().extras.getParcelableArray("android.remoteInputHistoryItems");
        if (parcelableArray != null) {
            final int i = 0;
            remoteInputHistoryItemArr = (RemoteInputHistoryItem[]) Stream.concat(notificationEntry.remoteInputs.stream(), Arrays.stream(parcelableArray).map(new RemoteInputNotificationRebuilder$$ExternalSyntheticLambda0())).toArray(new IntFunction() { // from class: com.android.systemui.statusbar.RemoteInputNotificationRebuilder$$ExternalSyntheticLambda1
                @Override // java.util.function.IntFunction
                public final Object apply(int i2) {
                    switch (i) {
                        case 0:
                            return new RemoteInputHistoryItem[i2];
                        default:
                            return new RemoteInputHistoryItem[i2];
                    }
                }
            });
        } else {
            final int i2 = 1;
            remoteInputHistoryItemArr = (RemoteInputHistoryItem[]) notificationEntry.remoteInputs.toArray(new IntFunction() { // from class: com.android.systemui.statusbar.RemoteInputNotificationRebuilder$$ExternalSyntheticLambda1
                @Override // java.util.function.IntFunction
                public final Object apply(int i22) {
                    switch (i2) {
                        case 0:
                            return new RemoteInputHistoryItem[i22];
                        default:
                            return new RemoteInputHistoryItem[i22];
                    }
                }
            });
        }
        builderRecoverBuilder.setRemoteInputHistory(remoteInputHistoryItemArr);
        builderRecoverBuilder.setShowRemoteInputSpinner(z);
        builderRecoverBuilder.setHideSmartReplies(true);
        Notification notificationBuild = builderRecoverBuilder.build();
        notificationBuild.contentView = statusBarNotification.getNotification().contentView;
        notificationBuild.bigContentView = statusBarNotification.getNotification().bigContentView;
        notificationBuild.headsUpContentView = statusBarNotification.getNotification().headsUpContentView;
        return new StatusBarNotification(statusBarNotification.getPackageName(), statusBarNotification.getOpPkg(), statusBarNotification.getId(), statusBarNotification.getTag(), statusBarNotification.getUid(), statusBarNotification.getInitialPid(), notificationBuild, statusBarNotification.getUser(), statusBarNotification.getOverrideGroupKey(), statusBarNotification.getPostTime());
    }
}
