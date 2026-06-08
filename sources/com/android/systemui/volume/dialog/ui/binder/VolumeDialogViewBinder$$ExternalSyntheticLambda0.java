package com.android.systemui.volume.dialog.ui.binder;

import android.content.Context;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogViewBinder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int dimensionPixelSize;
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_vertical_margin);
                break;
            default:
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.volume_dialog_slider_vertical_margin_with_captions_toggle);
                break;
        }
        return Integer.valueOf(dimensionPixelSize);
    }
}
