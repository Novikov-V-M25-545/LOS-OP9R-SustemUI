package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.R;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideUnfoldBackgroundControllerFactory implements Provider {
    public static UnfoldBackgroundController provideUnfoldBackgroundController(Context context) {
        UnfoldBackgroundController unfoldBackgroundController = new UnfoldBackgroundController();
        unfoldBackgroundController.mSplitScreenVisible = false;
        unfoldBackgroundController.mBackgroundColor = UnfoldBackgroundController.getRGBColorFromId(R.color.unfold_background, context);
        unfoldBackgroundController.mSplitScreenBackgroundColor = UnfoldBackgroundController.getRGBColorFromId(R.color.split_divider_background, context);
        VarHandle.storeStoreFence();
        return unfoldBackgroundController;
    }
}
