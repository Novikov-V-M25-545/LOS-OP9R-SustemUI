package com.android.systemui.communal.ui.viewmodel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PopupType {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CtaTile extends PopupType {
        public static final CtaTile INSTANCE = new CtaTile();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CtaTile);
        }

        public final int hashCode() {
            return 1618960433;
        }

        public final String toString() {
            return "CtaTile";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CustomizeWidgetButton extends PopupType {
        public static final CustomizeWidgetButton INSTANCE = new CustomizeWidgetButton();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CustomizeWidgetButton);
        }

        public final int hashCode() {
            return -1708912500;
        }

        public final String toString() {
            return "CustomizeWidgetButton";
        }
    }
}
