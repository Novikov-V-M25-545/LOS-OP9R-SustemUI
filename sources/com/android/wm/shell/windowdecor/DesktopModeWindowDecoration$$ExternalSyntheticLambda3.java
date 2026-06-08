package com.android.wm.shell.windowdecor;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecoration$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ DesktopModeWindowDecoration f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        desktopModeWindowDecoration.getClass();
        if (((Boolean) obj).booleanValue() || z) {
            desktopModeWindowDecoration.updateExclusionRegion(z2);
        }
    }
}
