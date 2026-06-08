package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.disableflags.domain.interactor.DisableFlagsInteractor;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisabledContentInteractor {
    public DisableFlagsInteractor disableFlagsInteractor;

    public static boolean isDisabled$default(DisabledContentInteractor disabledContentInteractor, ContentKey contentKey) {
        DisableFlagsModel disableFlagsModel = (DisableFlagsModel) disabledContentInteractor.disableFlagsInteractor.disableFlags.$$delegate_0.getValue();
        if (Intrinsics.areEqual(contentKey, Scenes.Shade) || Intrinsics.areEqual(contentKey, Overlays.NotificationsShade)) {
            if ((disableFlagsModel.disable2 & 4) != 0) {
                return true;
            }
        } else if ((Intrinsics.areEqual(contentKey, Scenes.QuickSettings) || Intrinsics.areEqual(contentKey, Overlays.QuickSettingsShade)) && !disableFlagsModel.isQuickSettingsEnabled()) {
            return true;
        }
        return false;
    }
}
