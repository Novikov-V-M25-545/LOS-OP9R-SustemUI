package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.api.CompatUISpec;
import com.android.wm.shell.compatui.components.RestartButtonSpecKt;
import com.android.wm.shell.compatui.impl.DefaultCompatUIRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideCompatUIRepositoryFactory implements Provider {
    public static DefaultCompatUIRepository provideCompatUIRepository() {
        DefaultCompatUIRepository defaultCompatUIRepository = new DefaultCompatUIRepository();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        VarHandle.storeStoreFence();
        CompatUISpec compatUISpec = RestartButtonSpecKt.RestartButtonSpec;
        if (linkedHashMap.get("restartButton") != null) {
            throw new IllegalStateException("Spec with id:restartButton already present");
        }
        linkedHashMap.put("restartButton", compatUISpec);
        return defaultCompatUIRepository;
    }
}
