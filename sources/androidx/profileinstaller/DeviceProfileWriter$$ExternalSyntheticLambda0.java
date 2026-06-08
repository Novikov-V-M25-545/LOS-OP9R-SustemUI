package androidx.profileinstaller;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeviceProfileWriter$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DeviceProfileWriter f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DeviceProfileWriter deviceProfileWriter = this.f$0;
        deviceProfileWriter.mDiagnostics.onResultReceived(this.f$1, this.f$2);
    }
}
