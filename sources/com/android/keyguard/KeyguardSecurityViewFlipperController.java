package com.android.keyguard;

import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.android.keyguard.KeyguardInputViewController;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.util.ViewController;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSecurityViewFlipperController extends ViewController {
    public AsyncLayoutInflater mAsyncLayoutInflater;
    public List mChildren;
    public FeatureFlags mFeatureFlags;
    public KeyguardInputViewController.Factory mKeyguardSecurityViewControllerFactory;
    public List mOnViewInflatedListeners;
    public Set mSecurityModeInProgress;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnViewInflatedCallback {
        void onViewInflated(KeyguardInputViewController keyguardInputViewController);
    }

    static {
        boolean z = KeyguardConstants.DEBUG;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getSecurityView(com.android.keyguard.KeyguardSecurityModel.SecurityMode r5, com.android.keyguard.KeyguardSecurityCallback r6, com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback r7) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityViewFlipperController.getSecurityView(com.android.keyguard.KeyguardSecurityModel$SecurityMode, com.android.keyguard.KeyguardSecurityCallback, com.android.keyguard.KeyguardSecurityViewFlipperController$OnViewInflatedCallback):void");
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
    }
}
