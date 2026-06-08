package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackedSmartspaceTarget {
    public long alertExceptionExpires;
    public ExecutorImpl.ExecutionToken cancelTimeoutRunnable;
    public String key;
    public boolean shouldFilter;
}
