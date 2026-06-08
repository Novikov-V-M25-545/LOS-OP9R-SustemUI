package com.android.systemui.application.impl;

import android.os.Trace;
import com.android.systemui.CoreStartable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemUIApplicationImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SystemUIApplicationImpl f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SystemUIApplicationImpl systemUIApplicationImpl = this.f$0;
        String str = this.f$1;
        CoreStartable[] coreStartableArr = systemUIApplicationImpl.mServices;
        int length = coreStartableArr.length - 1;
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, str + ".newInstance()");
        }
        try {
            try {
                Class[] clsArr = new Class[0];
                CoreStartable coreStartable = (CoreStartable) Class.forName(str).getDeclaredConstructor(null).newInstance(null);
                Trace.endSection();
                SystemUIApplicationImpl.startStartable(coreStartable);
                coreStartableArr[length] = coreStartable;
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
