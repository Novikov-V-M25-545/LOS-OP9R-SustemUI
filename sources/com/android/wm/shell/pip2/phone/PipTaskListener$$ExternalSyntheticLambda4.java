package com.android.wm.shell.pip2.phone;

import android.app.PictureInPictureParams;
import com.android.wm.shell.common.pip.PipBoundsState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskListener$$ExternalSyntheticLambda4 implements PipBoundsState.OnPipComponentChangedListener {
    public /* synthetic */ PipTaskListener f$0;

    @Override // com.android.wm.shell.common.pip.PipBoundsState.OnPipComponentChangedListener
    public final void onPipComponentChanged() {
        this.f$0.mPictureInPictureParams = new PictureInPictureParams.Builder().build();
    }
}
