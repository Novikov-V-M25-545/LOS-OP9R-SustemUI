package com.android.systemui.statusbar.phone.fragment.dagger;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.phone.PhoneStatusBarTransitions;
import com.android.systemui.statusbar.phone.PhoneStatusBarView;
import com.android.systemui.statusbar.phone.PhoneStatusBarViewController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface HomeStatusBarComponent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        HomeStatusBarComponent create(PhoneStatusBarView phoneStatusBarView, StatusBarConfigurationController statusBarConfigurationController, StatusBarWindowController statusBarWindowController);
    }

    StatusBarBoundsProvider getBoundsProvider();

    DarkIconDispatcher getDarkIconDispatcher();

    int getDisplayId();

    PhoneStatusBarTransitions getPhoneStatusBarTransitions();

    PhoneStatusBarViewController getPhoneStatusBarViewController();

    Set getStartables();
}
