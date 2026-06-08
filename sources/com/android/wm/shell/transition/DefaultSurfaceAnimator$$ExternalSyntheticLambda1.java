package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultSurfaceAnimator$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f$0;
        ValueAnimator valueAnimator = this.f$1;
        Runnable runnable = this.f$2;
        arrayList.remove(valueAnimator);
        runnable.run();
    }
}
