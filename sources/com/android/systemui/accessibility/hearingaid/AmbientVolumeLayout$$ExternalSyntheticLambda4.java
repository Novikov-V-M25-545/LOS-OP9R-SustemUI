package com.android.systemui.accessibility.hearingaid;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientVolumeLayout$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ AmbientVolumeLayout f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AmbientVolumeLayout ambientVolumeLayout = this.f$0;
        int i = this.f$1;
        Integer num = (Integer) obj;
        int i2 = AmbientVolumeLayout.$r8$clinit;
        ambientVolumeLayout.getClass();
        if (num.intValue() != 999) {
            ambientVolumeLayout.setSliderMuteState(num.intValue(), i);
        }
    }
}
