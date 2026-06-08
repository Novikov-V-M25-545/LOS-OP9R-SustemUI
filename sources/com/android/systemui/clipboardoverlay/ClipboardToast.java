package com.android.systemui.clipboardoverlay;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardToast extends Toast.Callback {
    public Context mContext;
    public Toast mCopiedToast;

    @Override // android.widget.Toast.Callback
    public final void onToastHidden() {
        super.onToastHidden();
        this.mCopiedToast = null;
    }
}
