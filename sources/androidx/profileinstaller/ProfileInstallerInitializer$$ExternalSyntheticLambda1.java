package androidx.profileinstaller;

import android.content.Context;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProfileInstallerInitializer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ ProfileInstallerInitializer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                ProfileInstallerInitializer$$ExternalSyntheticLambda1 profileInstallerInitializer$$ExternalSyntheticLambda1 = new ProfileInstallerInitializer$$ExternalSyntheticLambda1(1);
                profileInstallerInitializer$$ExternalSyntheticLambda1.f$0 = context;
                VarHandle.storeStoreFence();
                threadPoolExecutor.execute(profileInstallerInitializer$$ExternalSyntheticLambda1);
                break;
            default:
                ProfileInstaller.writeProfile(context, new ProfileInstallReceiver$$ExternalSyntheticLambda0(), ProfileInstaller.EMPTY_DIAGNOSTICS, false);
                break;
        }
    }
}
