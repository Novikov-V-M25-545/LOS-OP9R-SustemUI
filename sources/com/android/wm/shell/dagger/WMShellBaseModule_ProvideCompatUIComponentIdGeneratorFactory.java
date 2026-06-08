package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.impl.DefaultComponentIdGenerator;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideCompatUIComponentIdGeneratorFactory implements Provider {
    public static DefaultComponentIdGenerator provideCompatUIComponentIdGenerator() {
        return new DefaultComponentIdGenerator();
    }
}
