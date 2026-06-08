package com.android.systemui.keyguard;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lifecycle {
    public final ArrayList mObservers = new ArrayList();

    public final void addObserver(Object obj) {
        ArrayList arrayList = this.mObservers;
        Objects.requireNonNull(obj);
        arrayList.add(obj);
    }

    public final void dispatch(Consumer consumer) {
        for (int i = 0; i < this.mObservers.size(); i++) {
            Object obj = this.mObservers.get(i);
            String str = Trace.isTagEnabled(4096L) ? "dispatch#" + consumer.toString() : null;
            boolean z = str != null;
            if (z) {
                str.getClass();
                Trace.traceBegin(4096L, str);
            }
            try {
                consumer.accept(obj);
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }
}
