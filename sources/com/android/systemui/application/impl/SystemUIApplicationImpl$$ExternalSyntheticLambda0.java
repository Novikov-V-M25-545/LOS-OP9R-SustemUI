package com.android.systemui.application.impl;

import android.os.Trace;
import com.android.systemui.CoreStartable;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemUIApplicationImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SystemUIApplicationImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Map.Entry f$3;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIApplicationImpl systemUIApplicationImpl = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        Map.Entry entry = this.f$3;
        CoreStartable[] coreStartableArr = systemUIApplicationImpl.mServices;
        Provider provider = (Provider) entry.getValue();
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, "Provider<" + str + ">.get()");
        }
        CoreStartable coreStartable = (CoreStartable) provider.get();
        Trace.endSection();
        SystemUIApplicationImpl.startStartable(coreStartable);
        coreStartableArr[i] = coreStartable;
    }
}
