package com.android.systemui.volume.dialog.ringer.ui.binder;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogRingerViewBinder$bind$$inlined$observable$1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogRingerViewBinder$bind$$inlined$observable$1 volumeDialogRingerViewBinder$bind$$inlined$observable$1 = this.f$0;
        Float f = (Float) obj;
        f.floatValue();
        volumeDialogRingerViewBinder$bind$$inlined$observable$1.setValue(null, VolumeDialogRingerViewBinder.$$delegatedProperties[0], f);
        return Unit.INSTANCE;
    }
}
