package com.android.systemui.keyevent.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyEventRepositoryImpl {
    public final CommandQueue commandQueue;
    public final Flow isPowerButtonDown = FlowConflatedKt.conflatedCallbackFlow(new KeyEventRepositoryImpl$isPowerButtonDown$1(this, null));

    public KeyEventRepositoryImpl(CommandQueue commandQueue) {
        this.commandQueue = commandQueue;
    }
}
