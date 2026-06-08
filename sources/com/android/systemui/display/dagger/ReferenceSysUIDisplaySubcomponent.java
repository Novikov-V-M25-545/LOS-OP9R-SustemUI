package com.android.systemui.display.dagger;

import com.android.systemui.SysUICutoutProvider;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.display.data.repository.DisplayStateRepository;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.StatusBarRootFactory;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import java.util.Set;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ReferenceSysUIDisplaySubcomponent {
    ConfigurationState getConfigurationState();

    DarkIconDispatcher getDarkIconDispatcher();

    CoroutineScope getDisplayCoroutineScope();

    DisplayStateInteractor getDisplayStateInteractor();

    DisplayStateRepository getDisplayStateRepository();

    HomeStatusBarComponent.Factory getHomeStatusBarComponentFactory();

    Set getLifecycleListeners();

    OngoingActivityChipsViewModel getOngoingActivityChipsViewModel();

    Provider getStatusBarFragmentProvider();

    StatusBarIconRefreshInteractor getStatusBarIconRefreshInteractor();

    StatusBarRootFactory getStatusBarRootFactory();

    StatusBarWindowStateController getStatusBarWindowStateController();

    SysUICutoutProvider getSysUICutoutProvider();

    SystemBarUtilsState getSystemBarUtilsState();

    SysuiDarkIconDispatcher getSysuiDarkIconDispatcher();
}
