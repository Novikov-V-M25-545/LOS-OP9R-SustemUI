package com.android.wm.shell.compatui;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CompatUIController$$ExternalSyntheticLambda11 implements Consumer {
    public /* synthetic */ CompatUIController f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((CompatUIWindowManagerAbstract) obj).updateVisibility(this.f$0.showOnDisplay(this.f$1));
    }
}
