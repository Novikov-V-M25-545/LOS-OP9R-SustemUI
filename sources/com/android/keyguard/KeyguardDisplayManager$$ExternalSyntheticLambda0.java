package com.android.keyguard;

import android.media.MediaRouter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardDisplayManager f$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        keyguardDisplayManager.mMediaRouter = (MediaRouter) keyguardDisplayManager.mContext.getSystemService(MediaRouter.class);
    }
}
