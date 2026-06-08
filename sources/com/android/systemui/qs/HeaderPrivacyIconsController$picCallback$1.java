package com.android.systemui.qs;

import com.android.systemui.privacy.PrivacyItemController;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeaderPrivacyIconsController$picCallback$1 implements PrivacyItemController.Callback {
    public /* synthetic */ HeaderPrivacyIconsController this$0;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        if (headerPrivacyIconsController.micCameraIndicatorsEnabled != z) {
            headerPrivacyIconsController.micCameraIndicatorsEnabled = z;
            HeaderPrivacyIconsController headerPrivacyIconsController2 = this.this$0;
            headerPrivacyIconsController2.updatePrivacyIconSlots();
            headerPrivacyIconsController2.setChipVisibility(!headerPrivacyIconsController2.privacyChip.privacyList.isEmpty());
        }
    }

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged$1(List list) {
        HeaderPrivacyIconsController headerPrivacyIconsController = this.this$0;
        headerPrivacyIconsController.privacyChip.setPrivacyList(list);
        headerPrivacyIconsController.setChipVisibility(!list.isEmpty());
    }
}
