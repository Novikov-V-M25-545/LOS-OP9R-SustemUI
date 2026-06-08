package com.android.wm.shell.compatui;

import android.view.View;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUILayout$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ CompatUILayout f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        CompatUILayout compatUILayout = this.f$0.mWindowManager.mLayout;
        if (compatUILayout != null) {
            compatUILayout.setViewVisibility(R.id.size_compat_hint, true);
        }
        return true;
    }
}
