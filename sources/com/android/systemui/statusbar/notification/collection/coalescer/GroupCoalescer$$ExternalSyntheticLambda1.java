package com.android.systemui.statusbar.notification.collection.coalescer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GroupCoalescer$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ GroupCoalescer f$0;
    public /* synthetic */ EventBatch f$1;

    @Override // java.lang.Runnable
    public final void run() {
        GroupCoalescer groupCoalescer = this.f$0;
        EventBatch eventBatch = this.f$1;
        eventBatch.mCancelShortTimeout = null;
        groupCoalescer.emitBatch(eventBatch);
    }
}
