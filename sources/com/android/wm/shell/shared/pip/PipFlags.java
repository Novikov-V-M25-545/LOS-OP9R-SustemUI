package com.android.wm.shell.shared.pip;

import android.app.AppGlobals;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PipFlags {
    public static final Lazy isPip2ExperimentEnabled$delegate;
    public static final Lazy isPipUmoExperienceEnabled$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static boolean isPip2ExperimentEnabled() {
            return ((Boolean) PipFlags.isPip2ExperimentEnabled$delegate.getValue()).booleanValue();
        }
    }

    static {
        final int i = 0;
        isPip2ExperimentEnabled$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.wm.shell.shared.pip.PipFlags$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(!AppGlobals.getPackageManager().hasSystemFeature("android.software.leanback", 0));
                    default:
                        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
                        return Boolean.FALSE;
                }
            }
        });
        final int i2 = 1;
        isPipUmoExperienceEnabled$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.wm.shell.shared.pip.PipFlags$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(!AppGlobals.getPackageManager().hasSystemFeature("android.software.leanback", 0));
                    default:
                        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
                        return Boolean.FALSE;
                }
            }
        });
    }
}
