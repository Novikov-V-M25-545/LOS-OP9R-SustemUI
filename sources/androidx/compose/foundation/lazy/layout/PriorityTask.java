package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PriorityTask {
    public final int priority;
    public final PrefetchHandleProvider.HandleAndRequestImpl request;

    public PriorityTask(int i, PrefetchHandleProvider.HandleAndRequestImpl handleAndRequestImpl) {
        this.priority = i;
        this.request = handleAndRequestImpl;
    }
}
