package com.android.wm.shell.compatui;

import android.util.Pair;
import android.view.View;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUILayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CompatUILayout f$0;

    public /* synthetic */ CompatUILayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        CompatUILayout compatUILayout = this.f$0;
        switch (i) {
            case 0:
                CompatUIWindowManager compatUIWindowManager = compatUILayout.mWindowManager;
                compatUIWindowManager.mOnRestartButtonClicked.accept(Pair.create(compatUIWindowManager.mTaskInfo, compatUIWindowManager.mTaskListener));
                break;
            default:
                int i2 = CompatUILayout.$r8$clinit;
                compatUILayout.setViewVisibility(R.id.size_compat_hint, false);
                break;
        }
    }
}
