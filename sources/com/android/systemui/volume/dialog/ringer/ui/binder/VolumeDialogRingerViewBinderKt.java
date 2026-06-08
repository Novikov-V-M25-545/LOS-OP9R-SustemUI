package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.widget.ImageButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VolumeDialogRingerViewBinderKt {
    public static final GradientDrawable access$backgroundShape(ImageButton imageButton) {
        return (GradientDrawable) ((InsetDrawable) imageButton.getBackground()).getDrawable();
    }
}
