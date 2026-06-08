package com.android.systemui.plugins.keyguard.ui.clocks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClockEventListeners {
    public static final int $stable = 8;
    private final List listeners = new ArrayList();

    public final boolean attach(ClockEventListener clockEventListener) {
        return this.listeners.add(clockEventListener);
    }

    public final boolean detach(ClockEventListener clockEventListener) {
        return this.listeners.remove(clockEventListener);
    }

    public final void fire(Function1 function1) {
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            function1.invoke((ClockEventListener) it.next());
        }
    }
}
