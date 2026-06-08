package com.android.systemui.util.service;

import com.android.systemui.util.service.ObservableServiceConnection;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda12 implements Predicate {
    public /* synthetic */ ObservableServiceConnection.Callback f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((WeakReference) obj).get() == this.f$0;
    }
}
