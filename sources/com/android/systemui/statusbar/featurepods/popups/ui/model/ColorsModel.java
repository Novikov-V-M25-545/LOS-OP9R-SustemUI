package com.android.systemui.statusbar.featurepods.popups.ui.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ColorsModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AvControlsTheme implements ColorsModel {
        public static final AvControlsTheme INSTANCE = new AvControlsTheme();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AvControlsTheme);
        }

        public final int hashCode() {
            return 2101060635;
        }

        public final String toString() {
            return "AvControlsTheme";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SystemTheme implements ColorsModel {
        public static final SystemTheme INSTANCE = new SystemTheme();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SystemTheme);
        }

        public final int hashCode() {
            return 1409790199;
        }

        public final String toString() {
            return "SystemTheme";
        }
    }
}
