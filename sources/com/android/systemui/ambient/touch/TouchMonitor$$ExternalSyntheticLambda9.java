package com.android.systemui.ambient.touch;

import com.android.systemui.ambient.touch.TouchMonitor;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchMonitor$$ExternalSyntheticLambda9 implements Predicate {
    public /* synthetic */ Set f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return !this.f$0.contains((TouchMonitor.TouchSessionImpl) obj);
    }
}
