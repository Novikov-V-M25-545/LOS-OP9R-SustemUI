package com.android.systemui.shared.rotation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$RotationWatcher$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RotationButtonController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onRotationWatcherChanged(this.f$1, this.f$2);
    }
}
