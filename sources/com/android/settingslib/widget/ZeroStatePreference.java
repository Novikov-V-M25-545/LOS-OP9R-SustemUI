package com.android.settingslib.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ZeroStatePreference extends Preference implements GroupSectionDividerMixin {
    public final int layoutHeight;
    public final Drawable tintedIcon;

    public ZeroStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        int color = context.getColor(R.color.settingslib_materialColorOnSurface);
        this.layoutHeight = -2;
        setSelectable(false);
        this.mLayoutResId = R.layout.settingslib_expressive_preference_zerostate;
        Drawable icon = getIcon();
        if (icon != null) {
            Drawable drawableMutate = icon.mutate();
            drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            this.tintedIcon = drawableMutate;
        }
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.itemView.setFocusable(false);
        preferenceViewHolder.itemView.setClickable(false);
        preferenceViewHolder.itemView.getLayoutParams().height = this.layoutHeight;
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.icon);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            Drawable icon = this.tintedIcon;
            if (icon == null) {
                icon = getIcon();
            }
            imageView.setImageDrawable(icon);
        }
    }
}
