package com.android.systemui.accessibility.hearingaid;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda3 implements BiConsumer {
    public /* synthetic */ AmbientVolumeLayout f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        AmbientVolumeSlider ambientVolumeSlider = (AmbientVolumeSlider) obj2;
        int i = AmbientVolumeLayout.$r8$clinit;
        ambientVolumeLayout.getClass();
        if (((Integer) obj).intValue() == 999) {
            ambientVolumeSlider.setVisibility(ambientVolumeLayout.mExpanded ? 8 : 0);
        } else {
            ambientVolumeSlider.setVisibility(ambientVolumeLayout.mExpanded ? 0 : 8);
        }
    }
}
