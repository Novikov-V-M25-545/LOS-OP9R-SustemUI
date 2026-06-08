package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeListBuilder f$0;

    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    public Integer getRank(Object obj) {
        int i;
        PipelineEntry pipelineEntry = (PipelineEntry) obj;
        if (this.f$0.getStabilityManager().isEntryReorderingAllowed(pipelineEntry)) {
            return null;
        }
        ListAttachState listAttachState = pipelineEntry.attachState;
        ListAttachState listAttachState2 = pipelineEntry.previousAttachState;
        NotifSection notifSection = listAttachState.section;
        int i2 = notifSection != null ? notifSection.index : -1;
        NotifSection notifSection2 = listAttachState2.section;
        if (i2 == (notifSection2 != null ? notifSection2.index : -1) && (i = listAttachState2.stableIndex) != -1) {
            return Integer.valueOf(i);
        }
        return null;
    }
}
