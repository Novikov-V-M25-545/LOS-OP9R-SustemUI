package com.android.settingslib;

import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RestrictedPreferenceHelper$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ RestrictedPreferenceHelper f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.mContext.getString(R.string.disabled_by_admin_summary_text);
    }
}
