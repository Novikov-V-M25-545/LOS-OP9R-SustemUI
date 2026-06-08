package com.android.systemui.keyguard.dagger;

import com.android.systemui.util.ThreadAssert;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardModule_ProvidesThreadAssertFactory implements Provider {
    public static ThreadAssert providesThreadAssert() {
        return new ThreadAssert();
    }
}
