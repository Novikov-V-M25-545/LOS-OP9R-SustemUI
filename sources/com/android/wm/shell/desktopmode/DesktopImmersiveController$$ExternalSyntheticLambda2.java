package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopImmersiveController$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ DesktopImmersiveController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.addPendingImmersiveTransition(this.f$1, this.f$2, DesktopImmersiveController.Direction.EXIT, (IBinder) obj, false);
        return Unit.INSTANCE;
    }
}
