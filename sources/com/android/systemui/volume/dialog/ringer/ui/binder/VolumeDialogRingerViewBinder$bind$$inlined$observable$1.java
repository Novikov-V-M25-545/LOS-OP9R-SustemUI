package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogRingerViewBinder$bind$$inlined$observable$1 implements ReadWriteProperty {
    public final /* synthetic */ View $ringerBackgroundView$inlined;
    public final /* synthetic */ int $volumeDialogBgFullRadius$inlined;
    public final /* synthetic */ int $volumeDialogBgSmallRadius$inlined;
    public final /* synthetic */ VolumeDialogRingerViewBinder this$0;
    public Object value;

    public VolumeDialogRingerViewBinder$bind$$inlined$observable$1(VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, View view, int i, int i2) {
        Float fValueOf = Float.valueOf(0.0f);
        this.this$0 = volumeDialogRingerViewBinder;
        this.$ringerBackgroundView$inlined = view;
        this.$volumeDialogBgFullRadius$inlined = i;
        this.$volumeDialogBgSmallRadius$inlined = i2;
        this.value = fValueOf;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty kProperty, Object obj2) {
        Object obj3 = this.value;
        this.value = obj2;
        float fFloatValue = ((Number) obj2).floatValue();
        ((Number) obj3).floatValue();
        View view = this.$ringerBackgroundView$inlined;
        int i = this.$volumeDialogBgSmallRadius$inlined;
        ((GradientDrawable) view.getBackground()).setCornerRadius(this.$volumeDialogBgFullRadius$inlined - (fFloatValue * (r0 - i)));
        view.getBackground().invalidateSelf();
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
