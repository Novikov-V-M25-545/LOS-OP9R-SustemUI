package com.android.systemui.keyboard.shortcut.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperCustomizationModeRepository;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperCustomizationModeInteractor {
    public final ShortcutHelperCustomizationModeRepository customizationModeRepository;
    public final ReadonlyStateFlow isCustomizationModeEnabled;

    public ShortcutHelperCustomizationModeInteractor(ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository) {
        this.customizationModeRepository = shortcutHelperCustomizationModeRepository;
        this.isCustomizationModeEnabled = shortcutHelperCustomizationModeRepository.isCustomizationModeEnabled;
    }

    public final void toggleCustomizationMode(boolean z) {
        ShortcutHelperCustomizationModeRepository shortcutHelperCustomizationModeRepository = this.customizationModeRepository;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, shortcutHelperCustomizationModeRepository._isCustomizationModeRequested, null);
        if (((Boolean) shortcutHelperCustomizationModeRepository.isCustomizationModeEnabled.$$delegate_0.getValue()).booleanValue()) {
            return;
        }
        shortcutHelperCustomizationModeRepository.appShortcutsPreCustomizationStates.clear();
    }
}
