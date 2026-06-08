package com.android.systemui.tuner;

import android.provider.Settings;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TunerServiceImpl$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ TunerServiceImpl f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        TunerServiceImpl tunerServiceImpl = this.f$0;
        return Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, this.f$1, tunerServiceImpl.mCurrentUser);
    }
}
