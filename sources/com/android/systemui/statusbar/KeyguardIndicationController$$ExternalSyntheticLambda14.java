package com.android.systemui.statusbar;

import android.content.res.Resources;
import com.android.wm.shell.R;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda14 implements Supplier {
    public /* synthetic */ Resources f$0;
    public /* synthetic */ CharSequence f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.getString(R.string.do_disclosure_with_name, this.f$1);
    }
}
