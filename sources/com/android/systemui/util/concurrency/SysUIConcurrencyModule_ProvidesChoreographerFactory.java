package com.android.systemui.util.concurrency;

import android.view.Choreographer;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUIConcurrencyModule_ProvidesChoreographerFactory implements Provider {
    public static Choreographer providesChoreographer() {
        Choreographer choreographer = Choreographer.getInstance();
        choreographer.getClass();
        return choreographer;
    }
}
