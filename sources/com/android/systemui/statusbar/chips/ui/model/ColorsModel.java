package com.android.systemui.statusbar.chips.ui.model;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ColorsModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AccentThemed implements ColorsModel {
        public static final AccentThemed INSTANCE = new AccentThemed();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.materialColorShadow));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AccentThemed);
        }

        public final int hashCode() {
            return 204961030;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return null;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final int text(Context context) {
            return context.getColor(R.color.materialColorOnSecondaryFixed);
        }

        public final String toString() {
            return "AccentThemed";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Red implements ColorsModel {
        public static final Red INSTANCE = new Red();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(com.android.wm.shell.R.color.GM2_red_700));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Red);
        }

        public final int hashCode() {
            return 1272928144;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final /* bridge */ /* synthetic */ Integer outline(Context context) {
            return null;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final int text(Context context) {
            return context.getColor(R.color.white);
        }

        public final String toString() {
            return "Red";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SystemThemed implements ColorsModel {
        public static final SystemThemed INSTANCE = new SystemThemed();

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final ColorStateList background(Context context) {
            return ColorStateList.valueOf(context.getColor(R.color.materialColorTextPrimaryInverse));
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SystemThemed);
        }

        public final int hashCode() {
            return 1035981483;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final Integer outline(Context context) {
            return Integer.valueOf(context.getColor(R.color.materialColorPaletteKeyColorSecondary));
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.ColorsModel
        public final int text(Context context) {
            return context.getColor(R.color.materialColorOnTertiaryFixed);
        }

        public final String toString() {
            return "SystemThemed";
        }
    }

    ColorStateList background(Context context);

    Integer outline(Context context);

    int text(Context context);
}
