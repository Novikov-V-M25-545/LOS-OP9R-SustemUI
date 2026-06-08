package com.android.systemui.accessibility.floatingmenu;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuViewModel {
    public MutableLiveData mDockTooltipData;
    public MutableLiveData mFadeEffectInfoData;
    public MutableLiveData mHearingDeviceStatusData;
    public MediatorLiveData mHearingDeviceTargetIndex;
    public MenuInfoRepository mInfoRepository;
    public MutableLiveData mMigrationTooltipData;
    public MutableLiveData mMoveToTuckedData;
    public MutableLiveData mPercentagePositionData;
    public MutableLiveData mSizeTypeData;
    public MutableLiveData mTargetFeaturesData;

    public final MutableLiveData getMigrationTooltipVisibilityData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mMigrationTooltipData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(Boolean.valueOf(menuInfoRepository.mSecureSettings.getIntForUser(0, "accessibility_floating_menu_migration_tooltip_prompt", -2) == 1));
        return mutableLiveData;
    }
}
