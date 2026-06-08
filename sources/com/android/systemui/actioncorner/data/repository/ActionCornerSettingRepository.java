package com.android.systemui.actioncorner.data.repository;

import com.android.systemui.actioncorner.data.model.ActionType;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActionCornerSettingRepository {
    public final CoroutineDispatcher backgroundDispatcher;
    public final CoroutineScope backgroundScope;
    public final ReadonlyStateFlow bottomLeftCornerAction;
    public final ReadonlyStateFlow bottomRightCornerAction;
    public final Flow isAnyActionConfigured;
    public final UserAwareSecureSettingsRepository settingsRepository;
    public final ReadonlyStateFlow topLeftCornerAction;
    public final ReadonlyStateFlow topRightCornerAction;

    public ActionCornerSettingRepository(UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.settingsRepository = userAwareSecureSettingsRepository;
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        ReadonlyStateFlow cornerActionFlow = getCornerActionFlow("action_corner_top_left_action");
        this.topLeftCornerAction = cornerActionFlow;
        ReadonlyStateFlow cornerActionFlow2 = getCornerActionFlow("action_corner_top_right_action");
        this.topRightCornerAction = cornerActionFlow2;
        ReadonlyStateFlow cornerActionFlow3 = getCornerActionFlow("action_corner_bottom_left_action");
        this.bottomLeftCornerAction = cornerActionFlow3;
        ReadonlyStateFlow cornerActionFlow4 = getCornerActionFlow("action_corner_bottom_right_action");
        this.bottomRightCornerAction = cornerActionFlow4;
        this.isAnyActionConfigured = FlowKt.distinctUntilChanged(FlowKt.combine(cornerActionFlow, cornerActionFlow2, cornerActionFlow3, cornerActionFlow4, new ActionCornerSettingRepository$isAnyActionConfigured$1(5, null)));
    }

    public final ReadonlyStateFlow getCornerActionFlow(String str) {
        Flow flowIntSetting = this.settingsRepository.intSetting(0, str);
        ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1 actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1 = new ActionCornerSettingRepository$getCornerActionFlow$$inlined$map$1();
        actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
        actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1.receiver$inlined = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.flowOn(actionCornerSettingRepository$getCornerActionFlow$$inlined$map$1, this.backgroundDispatcher), this.backgroundScope, SharingStarted.Companion.Eagerly, ActionType.NONE);
    }
}
