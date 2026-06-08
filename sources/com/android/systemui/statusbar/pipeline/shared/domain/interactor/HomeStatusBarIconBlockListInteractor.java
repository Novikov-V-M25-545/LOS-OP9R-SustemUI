package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarIconBlockListInteractor {
    public final String[] defaultBlockedIcons;
    public final HomeStatusBarIconBlockListInteractor$special$$inlined$map$1 iconBlockList;
    public final String vibrateIconSlot;

    public HomeStatusBarIconBlockListInteractor(Resources resources, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository) {
        this.defaultBlockedIcons = resources.getStringArray(R.array.config_collapsed_statusbar_icon_blocklist);
        this.vibrateIconSlot = resources.getString(android.R.string.time_picker_decrement_minute_button);
        Flow flowBoolSetting = userAwareSecureSettingsRepository.boolSetting("status_bar_show_vibrate_icon", false);
        HomeStatusBarIconBlockListInteractor$special$$inlined$map$1 homeStatusBarIconBlockListInteractor$special$$inlined$map$1 = new HomeStatusBarIconBlockListInteractor$special$$inlined$map$1();
        homeStatusBarIconBlockListInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBoolSetting;
        homeStatusBarIconBlockListInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconBlockList = homeStatusBarIconBlockListInteractor$special$$inlined$map$1;
    }
}
