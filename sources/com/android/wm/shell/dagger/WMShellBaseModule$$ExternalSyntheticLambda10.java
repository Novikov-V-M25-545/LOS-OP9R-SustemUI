package com.android.wm.shell.dagger;

import android.content.Context;
import android.provider.Settings;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShellBaseModule$$ExternalSyntheticLambda10 implements IntConsumer {
    public /* synthetic */ Context f$0;

    @Override // java.util.function.IntConsumer
    public final void accept(int i) {
        Settings.Secure.putInt(this.f$0.getContentResolver(), "compat_ui_education_showing", i);
    }
}
