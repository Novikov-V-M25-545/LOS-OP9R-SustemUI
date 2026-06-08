package com.android.wm.shell.startingsurface;

import android.window.SplashScreenView;
import com.android.wm.shell.startingsurface.SplashscreenWindowCreator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenWindowCreator$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplashscreenWindowCreator.SplashScreenViewSupplier f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SplashscreenWindowCreator.SplashScreenViewSupplier splashScreenViewSupplier = this.f$0;
                SplashScreenView splashScreenView = (SplashScreenView) obj;
                synchronized (splashScreenViewSupplier) {
                    splashScreenViewSupplier.mView = splashScreenView;
                    splashScreenViewSupplier.mIsViewSet = true;
                    splashScreenViewSupplier.notify();
                    break;
                }
                return;
            default:
                SplashscreenWindowCreator.SplashScreenViewSupplier splashScreenViewSupplier2 = this.f$0;
                Runnable runnable = (Runnable) obj;
                synchronized (splashScreenViewSupplier2) {
                    splashScreenViewSupplier2.mUiThreadInitTask = runnable;
                    break;
                }
                return;
        }
    }
}
