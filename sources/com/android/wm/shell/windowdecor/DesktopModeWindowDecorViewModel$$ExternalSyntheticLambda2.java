package com.android.wm.shell.windowdecor;

import android.graphics.Region;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.f$0;
        desktopModeWindowDecorViewModel.getClass();
        int iIntValue = ((Integer) obj).intValue();
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda8 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda8();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8.f$0 = iIntValue;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8.f$1 = (Region) obj2;
        VarHandle.storeStoreFence();
        desktopModeWindowDecorViewModel.forAllWindowDecorations(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8, false);
        return Unit.INSTANCE;
    }
}
