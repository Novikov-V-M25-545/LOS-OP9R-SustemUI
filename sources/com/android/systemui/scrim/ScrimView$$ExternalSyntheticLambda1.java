package com.android.systemui.scrim;

import com.android.internal.colorextraction.ColorExtractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ ColorExtractor.GradientColors f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        ColorExtractor.GradientColors gradientColors = this.f$1;
        boolean z = this.f$2;
        synchronized (scrimView.mColorLock) {
            try {
                if (scrimView.mColors.equals(gradientColors)) {
                    return;
                }
                scrimView.mColors.set(gradientColors);
                scrimView.updateColorWithTint(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
