package com.android.wm.shell.pip.phone;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipInputConsumer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipInputConsumer f$0;

    public /* synthetic */ PipInputConsumer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipInputConsumer pipInputConsumer = this.f$0;
        switch (i) {
            case 0:
                PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = pipInputConsumer.mRegistrationListener;
                if (pipController$$ExternalSyntheticLambda5 != null) {
                    pipController$$ExternalSyntheticLambda5.f$0.onRegistrationChanged(pipInputConsumer.mInputEventReceiver != null);
                }
                break;
            default:
                PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda52 = pipInputConsumer.mRegistrationListener;
                if (pipController$$ExternalSyntheticLambda52 != null) {
                    pipController$$ExternalSyntheticLambda52.f$0.onRegistrationChanged(false);
                }
                break;
        }
    }
}
