package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyConfig$removeCallback$1$1 implements Predicate {
    public /* synthetic */ WeakReference $callback;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        PrivacyConfig.Callback callback = (PrivacyConfig.Callback) ((WeakReference) obj).get();
        if (callback != null) {
            return callback.equals(this.$callback.get());
        }
        return true;
    }
}
