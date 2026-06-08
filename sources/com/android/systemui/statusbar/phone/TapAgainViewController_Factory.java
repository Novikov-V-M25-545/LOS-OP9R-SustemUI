package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.TapAgainViewController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TapAgainViewController_Factory implements Provider {
    public static TapAgainViewController newInstance(TapAgainView tapAgainView, DelayableExecutor delayableExecutor, ConfigurationController configurationController) {
        TapAgainViewController tapAgainViewController = new TapAgainViewController(tapAgainView);
        TapAgainViewController.AnonymousClass1 anonymousClass1 = new TapAgainViewController.AnonymousClass1();
        anonymousClass1.this$0 = tapAgainViewController;
        VarHandle.storeStoreFence();
        tapAgainViewController.mConfigurationListener = anonymousClass1;
        tapAgainViewController.mDelayableExecutor = delayableExecutor;
        tapAgainViewController.mConfigurationController = configurationController;
        tapAgainViewController.mDoubleTapTimeMs = 1200L;
        VarHandle.storeStoreFence();
        return tapAgainViewController;
    }
}
