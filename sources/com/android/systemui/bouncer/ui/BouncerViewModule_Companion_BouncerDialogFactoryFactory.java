package com.android.systemui.bouncer.ui;

import android.content.Context;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BouncerViewModule_Companion_BouncerDialogFactoryFactory implements Provider {
    public static BouncerViewModule$Companion$bouncerDialogFactory$1 bouncerDialogFactory(Context context) {
        BouncerViewModule$Companion$bouncerDialogFactory$1 bouncerViewModule$Companion$bouncerDialogFactory$1 = new BouncerViewModule$Companion$bouncerDialogFactory$1();
        bouncerViewModule$Companion$bouncerDialogFactory$1.$context = context;
        VarHandle.storeStoreFence();
        return bouncerViewModule$Companion$bouncerDialogFactory$1;
    }
}
