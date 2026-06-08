package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideActivityEmbeddingControllerFactory implements Provider {
    public static Optional provideActivityEmbeddingController(Context context, ShellInit shellInit, Transitions transitions) {
        Optional optionalOfNullable = Optional.ofNullable(ActivityEmbeddingController.create(context, shellInit, transitions));
        optionalOfNullable.getClass();
        return optionalOfNullable;
    }
}
