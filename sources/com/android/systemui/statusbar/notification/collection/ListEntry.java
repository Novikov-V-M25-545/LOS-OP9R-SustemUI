package com.android.systemui.statusbar.notification.collection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ListEntry extends PipelineEntry {
    public int bucket;
    public final long creationTime;

    public ListEntry(String str, long j) {
        super(str);
        this.creationTime = j;
        this.bucket = 5;
    }

    public abstract NotificationEntry getRepresentativeEntry();

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public final ListEntry asListEntry() {
        return this;
    }
}
