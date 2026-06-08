package com.android.systemui.util.kotlin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisposableHandles implements DisposableHandle {
    public final List handles = new ArrayList();

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        Iterator it = this.handles.iterator();
        while (it.hasNext()) {
            ((DisposableHandle) it.next()).dispose();
        }
        this.handles.clear();
    }

    public final void plusAssign(DisposableHandle disposableHandle) {
        this.handles.add(disposableHandle);
    }
}
