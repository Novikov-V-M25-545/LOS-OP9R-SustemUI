package com.android.systemui.media.controls.ui.view;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import com.android.systemui.monet.ColorScheme;
import com.android.wm.shell.R;
import com.google.ux.material.libmonet.dynamiccolor.ColorSpec2025;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import java.util.Set;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GutsViewHolder {
    public static final Set ids = ArraysKt.toSet(new Integer[]{Integer.valueOf(R.id.remove_text), Integer.valueOf(R.id.cancel), Integer.valueOf(R.id.dismiss), Integer.valueOf(R.id.settings)});
    public View cancel;
    public TextView cancelText;
    public ColorScheme colorScheme;
    public ViewGroup dismiss;
    public TextView dismissText;
    public TextView gutsText;
    public boolean isDismissible;
    public ImageButton settings;
    public Integer textColorFixed;

    public final void setColors(ColorScheme colorScheme) {
        this.colorScheme = colorScheme;
        Integer num = this.textColorFixed;
        if (num != null) {
            setTextColor(num.intValue());
        }
        DynamicScheme dynamicScheme = colorScheme.mMaterialScheme;
        dynamicScheme.getClass();
        ColorSpec2025 colorSpec2025 = MaterialDynamicColors.colorSpec;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorSpec2025.primaryFixed().getArgb(dynamicScheme));
        this.dismissText.setBackgroundTintList(colorStateListValueOf);
        this.cancelText.setBackgroundTintList(colorStateListValueOf);
        DynamicScheme dynamicScheme2 = colorScheme.mMaterialScheme;
        dynamicScheme2.getClass();
        int argb = colorSpec2025.onPrimaryFixed().getArgb(dynamicScheme2);
        this.dismissText.setTextColor(argb);
        if (this.isDismissible) {
            return;
        }
        this.cancelText.setTextColor(argb);
    }

    public final void setTextColor(int i) {
        this.textColorFixed = Integer.valueOf(i);
        this.gutsText.setTextColor(i);
        this.settings.setImageTintList(ColorStateList.valueOf(i));
        if (this.isDismissible) {
            this.cancelText.setTextColor(i);
        }
    }
}
