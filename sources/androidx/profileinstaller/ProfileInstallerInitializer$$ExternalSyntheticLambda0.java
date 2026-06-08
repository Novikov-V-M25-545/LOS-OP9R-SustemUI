package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.Random;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProfileInstallerInitializer$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ ProfileInstallerInitializer f$0;
    public /* synthetic */ Context f$1;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ProfileInstallerInitializer profileInstallerInitializer = this.f$0;
        Context context = this.f$1;
        profileInstallerInitializer.getClass();
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        int iNextInt = new Random().nextInt(Math.max(1000, 1));
        ProfileInstallerInitializer$$ExternalSyntheticLambda1 profileInstallerInitializer$$ExternalSyntheticLambda1 = new ProfileInstallerInitializer$$ExternalSyntheticLambda1(0);
        profileInstallerInitializer$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        handlerCreateAsync.postDelayed(profileInstallerInitializer$$ExternalSyntheticLambda1, iNextInt + 5000);
    }
}
