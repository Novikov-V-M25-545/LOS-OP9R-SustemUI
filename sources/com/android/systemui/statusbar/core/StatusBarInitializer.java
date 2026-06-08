package com.android.systemui.statusbar.core;

import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface StatusBarInitializer extends CoreStartable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnStatusBarViewUpdatedListener {
        void onStatusBarViewUpdated(PhoneStatusBarViewController phoneStatusBarViewController, PhoneStatusBarTransitions phoneStatusBarTransitions);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface StatusBarViewLifecycleListener {
        void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent);

        default void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        }
    }
}
