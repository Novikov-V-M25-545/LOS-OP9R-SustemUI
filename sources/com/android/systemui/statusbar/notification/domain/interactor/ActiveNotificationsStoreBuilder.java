package com.android.systemui.statusbar.notification.domain.interactor;

import android.content.Context;
import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationGroupModel;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActiveNotificationsStoreBuilder {
    public ActiveNotificationsStore.Builder builder;
    public Context context;
    public ActiveNotificationsStore existingModels;
    public SectionStyleProvider sectionStyleProvider;

    public static void flatMapToRankingsMap(ListEntry listEntry, ArrayMap arrayMap) {
        if (listEntry instanceof NotificationEntry) {
            arrayMap.put(listEntry.key, Integer.valueOf(((NotificationEntry) listEntry).mRanking.getRank()));
            return;
        }
        if (listEntry instanceof GroupEntry) {
            GroupEntry groupEntry = (GroupEntry) listEntry;
            NotificationEntry notificationEntry = groupEntry.mSummary;
            if (notificationEntry != null) {
                arrayMap.put(notificationEntry.key, Integer.valueOf(notificationEntry.mRanking.getRank()));
            }
            for (NotificationEntry notificationEntry2 : groupEntry.mUnmodifiableChildren) {
                arrayMap.put(notificationEntry2.key, Integer.valueOf(notificationEntry2.mRanking.getRank()));
            }
        }
    }

    public final ActiveNotificationGroupModel toModel(GroupEntry groupEntry) {
        NotificationEntry notificationEntry = groupEntry.mSummary;
        ActiveNotificationGroupModel activeNotificationGroupModel = null;
        if (notificationEntry == null) {
            return null;
        }
        ActiveNotificationModel model = toModel(notificationEntry);
        List<NotificationEntry> list = groupEntry.mUnmodifiableChildren;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (NotificationEntry notificationEntry2 : list) {
            notificationEntry2.getClass();
            arrayList.add(toModel(notificationEntry2));
        }
        ActiveNotificationsStore activeNotificationsStore = this.existingModels;
        String str = groupEntry.key;
        ActiveNotificationGroupModel activeNotificationGroupModel2 = (ActiveNotificationGroupModel) activeNotificationsStore.groups.get(str);
        if (activeNotificationGroupModel2 != null) {
            if (Intrinsics.areEqual(str, activeNotificationGroupModel2.key) && model.equals(activeNotificationGroupModel2.summary) && arrayList.equals(activeNotificationGroupModel2.children)) {
                activeNotificationGroupModel = activeNotificationGroupModel2;
            }
            if (activeNotificationGroupModel != null) {
                return activeNotificationGroupModel;
            }
        }
        ActiveNotificationGroupModel activeNotificationGroupModel3 = new ActiveNotificationGroupModel();
        activeNotificationGroupModel3.key = str;
        activeNotificationGroupModel3.summary = model;
        activeNotificationGroupModel3.children = arrayList;
        VarHandle.storeStoreFence();
        return activeNotificationGroupModel3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.systemui.statusbar.notification.shared.ActiveNotificationModel toModel(com.android.systemui.statusbar.notification.collection.NotificationEntry r32) {
        /*
            Method dump skipped, instruction units count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsStoreBuilder.toModel(com.android.systemui.statusbar.notification.collection.NotificationEntry):com.android.systemui.statusbar.notification.shared.ActiveNotificationModel");
    }
}
