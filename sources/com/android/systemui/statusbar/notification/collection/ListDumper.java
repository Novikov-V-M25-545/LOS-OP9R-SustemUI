package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.NotificationInteractionTracker;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.BubbleCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ListDumper {
    public static void dumpEntry(PipelineEntry pipelineEntry, String str, String str2, StringBuilder sb, boolean z, boolean z2) {
        sb.append(str2);
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        sb.append(str.length() == 1 ? " " : "");
        sb.append(NotificationUtils.logKey(pipelineEntry));
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        ListAttachState listAttachState = pipelineEntry.attachState;
        NotificationEntry representativeEntry = listEntryAsListEntry == null ? null : listEntryAsListEntry.getRepresentativeEntry();
        if (z) {
            sb.append(" (parent=");
            sb.append(NotificationUtils.logKey(listAttachState.parent));
            sb.append(")");
            if (representativeEntry != null) {
                sb.append(" rank=");
                sb.append(representativeEntry.mRanking.getRank());
            }
        }
        if (listAttachState.section != null) {
            sb.append(" section=");
            sb.append(listAttachState.section.label);
        }
        if (listEntryAsListEntry != null) {
            Objects.requireNonNull(representativeEntry);
            ListAttachState listAttachState2 = representativeEntry.attachState;
            StringBuilder sb2 = new StringBuilder();
            if (!representativeEntry.mLifetimeExtenders.isEmpty()) {
                int size = ((ArrayList) representativeEntry.mLifetimeExtenders).size();
                String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = ((NotifLifetimeExtender) ((ArrayList) representativeEntry.mLifetimeExtenders).get(i)).getName();
                }
                sb2.append("lifetimeExtenders=");
                sb2.append(Arrays.toString(strArr));
                sb2.append(" ");
            }
            if (!representativeEntry.mDismissInterceptors.isEmpty()) {
                int size2 = ((ArrayList) representativeEntry.mDismissInterceptors).size();
                String[] strArr2 = new String[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    ((BubbleCoordinator.AnonymousClass2) ((ArrayList) representativeEntry.mDismissInterceptors).get(i2)).getClass();
                    strArr2[i2] = "BubbleCoordinator";
                }
                sb2.append("dismissInterceptors=");
                sb2.append(Arrays.toString(strArr2));
                sb2.append(" ");
            }
            NotifFilter notifFilter = listAttachState2.excludingFilter;
            SuppressedAttachState suppressedAttachState = listAttachState2.suppressedChanges;
            if (notifFilter != null) {
                sb2.append("filter=");
                sb2.append(listAttachState2.excludingFilter.mName);
                sb2.append(" ");
            }
            if (listAttachState2.promoter != null) {
                sb2.append("promoter=");
                sb2.append(listAttachState2.promoter.mName);
                sb2.append(" ");
            }
            if (representativeEntry.mCancellationReason != -1) {
                sb2.append("cancellationReason=");
                sb2.append(representativeEntry.mCancellationReason);
                sb2.append(" ");
            }
            if (representativeEntry.mDismissState != NotificationEntry.DismissState.NOT_DISMISSED) {
                sb2.append("dismissState=");
                sb2.append(representativeEntry.mDismissState);
                sb2.append(" ");
            }
            if (suppressedAttachState.parent != null) {
                sb2.append("suppressedParent=");
                sb2.append(NotificationUtils.logKey(suppressedAttachState.parent));
                sb2.append(" ");
            }
            if (suppressedAttachState.section != null) {
                sb2.append("suppressedSection=");
                sb2.append(suppressedAttachState.section.label);
                sb2.append(" ");
            }
            if (z2) {
                sb2.append("interacted=yes ");
            }
            String string = sb2.toString();
            if (!string.isEmpty()) {
                sb.append("\n\t");
                sb.append(str2);
                sb.append(string);
            }
        }
        sb.append("\n");
    }

    public static String dumpTree(List list, NotificationInteractionTracker notificationInteractionTracker, String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        String strConcat = str.concat("  ");
        int i = 0;
        while (i < list.size()) {
            PipelineEntry pipelineEntry = (PipelineEntry) list.get(i);
            String str4 = str2 + i;
            Boolean bool = (Boolean) notificationInteractionTracker.interactions.get(NotificationUtils.logKey(pipelineEntry));
            dumpEntry(pipelineEntry, str4, str, sb, true, bool != null ? bool.booleanValue() : false);
            if (pipelineEntry instanceof GroupEntry) {
                GroupEntry groupEntry = (GroupEntry) pipelineEntry;
                NotificationEntry notificationEntry = groupEntry.mSummary;
                if (notificationEntry != null) {
                    String strConcat2 = str4.concat(":*");
                    Boolean bool2 = (Boolean) notificationInteractionTracker.interactions.get(NotificationUtils.logKey(notificationEntry));
                    boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
                    str3 = strConcat;
                    dumpEntry(notificationEntry, strConcat2, str3, sb, true, zBooleanValue);
                } else {
                    str3 = strConcat;
                }
                dumpTree(groupEntry.mUnmodifiableChildren, notificationInteractionTracker, str3, str4.concat("."));
            } else {
                str3 = strConcat;
                if (pipelineEntry instanceof BundleEntry) {
                    dumpTree(((BundleEntry) pipelineEntry).children, notificationInteractionTracker, str3, str4.concat("."));
                }
            }
            i++;
            strConcat = str3;
        }
        return sb.toString();
    }
}
