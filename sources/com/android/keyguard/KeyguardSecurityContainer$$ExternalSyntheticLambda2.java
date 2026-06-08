package com.android.keyguard;

import android.view.ViewGroup;
import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainer$$ExternalSyntheticLambda2 implements Supplier {
    public /* synthetic */ KeyguardSecurityContainer f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Supplier
    public final Object get() {
        return ((ViewGroup) this.f$0).mContext.getString(R.string.kg_failed_attempts_almost_at_erase_profile, Integer.valueOf(this.f$1), Integer.valueOf(this.f$2));
    }
}
