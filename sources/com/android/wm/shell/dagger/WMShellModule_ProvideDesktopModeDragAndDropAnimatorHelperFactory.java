package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopModeDragAndDropAnimatorHelperFactory implements Provider {
    public static DesktopModeDragAndDropAnimatorHelper provideDesktopModeDragAndDropAnimatorHelper() {
        WMShellModule$$ExternalSyntheticLambda1 wMShellModule$$ExternalSyntheticLambda1 = new WMShellModule$$ExternalSyntheticLambda1();
        DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelper = new DesktopModeDragAndDropAnimatorHelper();
        desktopModeDragAndDropAnimatorHelper.transactionSupplier = wMShellModule$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return desktopModeDragAndDropAnimatorHelper;
    }
}
