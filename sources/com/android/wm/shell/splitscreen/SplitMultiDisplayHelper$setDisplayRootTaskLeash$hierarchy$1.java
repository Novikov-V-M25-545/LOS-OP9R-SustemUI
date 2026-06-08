package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitMultiDisplayHelper;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitMultiDisplayHelper$setDisplayRootTaskLeash$hierarchy$1 implements Function {
    public static final SplitMultiDisplayHelper$setDisplayRootTaskLeash$hierarchy$1 INSTANCE = new SplitMultiDisplayHelper$setDisplayRootTaskLeash$hierarchy$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return new SplitMultiDisplayHelper.SplitTaskHierarchy();
    }
}
