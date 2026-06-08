package com.android.wm.shell.pip.phone;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                int i = this.f$1;
                int i2 = PipController.$r8$clinit;
                ((PipController) obj).setLauncherKeepClearAreaHeight(i, z);
                break;
            default:
                boolean z2 = this.f$0;
                int i3 = this.f$1;
                int i4 = PipController.$r8$clinit;
                ((PipController) obj).setLauncherKeepClearAreaHeight(i3, z2);
                break;
        }
    }
}
