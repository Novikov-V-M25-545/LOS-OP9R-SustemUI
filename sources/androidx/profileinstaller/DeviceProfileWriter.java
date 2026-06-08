package androidx.profileinstaller;

import android.content.res.AssetManager;
import androidx.profileinstaller.ProfileInstaller;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceProfileWriter {
    public String mApkName;
    public AssetManager mAssetManager;
    public File mCurProfile;
    public boolean mDeviceSupportsAotProfile;
    public ProfileInstaller.DiagnosticsCallback mDiagnostics;
    public Executor mExecutor;
    public DexProfileData[] mProfile;
    public byte[] mTranscodedProfile;

    public final void result(int i, Object obj) {
        Executor executor = this.mExecutor;
        DeviceProfileWriter$$ExternalSyntheticLambda0 deviceProfileWriter$$ExternalSyntheticLambda0 = new DeviceProfileWriter$$ExternalSyntheticLambda0();
        deviceProfileWriter$$ExternalSyntheticLambda0.f$0 = this;
        deviceProfileWriter$$ExternalSyntheticLambda0.f$1 = i;
        deviceProfileWriter$$ExternalSyntheticLambda0.f$2 = obj;
        VarHandle.storeStoreFence();
        executor.execute(deviceProfileWriter$$ExternalSyntheticLambda0);
    }
}
