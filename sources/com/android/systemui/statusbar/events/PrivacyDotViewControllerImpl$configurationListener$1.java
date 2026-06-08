package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLayoutDirectionChanged(boolean z) {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        DelayableExecutor delayableExecutor = privacyDotViewControllerImpl.uiExecutor;
        PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 = new PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1();
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.this$0 = privacyDotViewControllerImpl;
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.this$1 = this;
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.$isRtl = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1);
    }
}
