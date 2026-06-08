package com.android.systemui.volume.dialog.ringer.ui.binder;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$bind$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ReadWriteProperty f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ReadWriteProperty readWriteProperty = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        if (((Boolean) obj2).booleanValue()) {
            fFloatValue = 1.0f - fFloatValue;
        }
        readWriteProperty.setValue(null, VolumeDialogRingerViewBinder.$$delegatedProperties[0], Float.valueOf(fFloatValue));
        return Unit.INSTANCE;
    }
}
