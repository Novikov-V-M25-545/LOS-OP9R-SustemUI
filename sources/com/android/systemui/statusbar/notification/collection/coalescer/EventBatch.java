package com.android.systemui.statusbar.notification.collection.coalescer;

import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EventBatch {
    public ExecutorImpl.ExecutionToken mCancelShortTimeout;
    public long mCreatedTimestamp;
    public String mGroupKey;
    public List mMembers;
}
