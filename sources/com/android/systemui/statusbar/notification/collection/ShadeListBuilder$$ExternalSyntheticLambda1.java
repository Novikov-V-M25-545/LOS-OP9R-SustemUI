package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda1 implements Comparator {
    public /* synthetic */ ShadeListBuilder f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare;
        ShadeListBuilder shadeListBuilder = this.f$0;
        PipelineEntry pipelineEntry = (PipelineEntry) obj;
        PipelineEntry pipelineEntry2 = (PipelineEntry) obj2;
        NotifSection notifSection = pipelineEntry.attachState.section;
        int i = notifSection != null ? notifSection.index : -1;
        NotifSection notifSection2 = pipelineEntry2.attachState.section;
        int iCompare2 = Integer.compare(i, notifSection2 != null ? notifSection2.index : -1);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        NotifSection notifSection3 = pipelineEntry.attachState.section;
        if (notifSection3 != pipelineEntry2.attachState.section) {
            throw new RuntimeException("Entry ordering should only be done within sections");
        }
        NotifComparator notifComparator = notifSection3 != null ? notifSection3.comparator : null;
        if (notifComparator != null && (iCompare = notifComparator.compare(pipelineEntry, pipelineEntry2)) != 0) {
            return iCompare;
        }
        for (int i2 = 0; i2 < ((ArrayList) shadeListBuilder.mNotifComparators).size(); i2++) {
            int iCompare3 = ((NotifComparator) ((ArrayList) shadeListBuilder.mNotifComparators).get(i2)).compare(pipelineEntry, pipelineEntry2);
            if (iCompare3 != 0) {
                return iCompare3;
            }
        }
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        int rank = listEntryAsListEntry != null ? listEntryAsListEntry.getRepresentativeEntry().mRanking.getRank() : Integer.MAX_VALUE;
        ListEntry listEntryAsListEntry2 = pipelineEntry2.asListEntry();
        int iCompare4 = Integer.compare(rank, listEntryAsListEntry2 != null ? listEntryAsListEntry2.getRepresentativeEntry().mRanking.getRank() : Integer.MAX_VALUE);
        if (iCompare4 != 0) {
            return iCompare4;
        }
        ListEntry listEntryAsListEntry3 = pipelineEntry.asListEntry();
        long when = listEntryAsListEntry3 != null ? listEntryAsListEntry3.getRepresentativeEntry().mSbn.getNotification().getWhen() : -2147483648L;
        ListEntry listEntryAsListEntry4 = pipelineEntry2.asListEntry();
        return Long.compare(when, listEntryAsListEntry4 != null ? listEntryAsListEntry4.getRepresentativeEntry().mSbn.getNotification().getWhen() : -2147483648L) * (-1);
    }
}
