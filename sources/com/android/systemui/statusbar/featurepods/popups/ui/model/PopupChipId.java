package com.android.systemui.statusbar.featurepods.popups.ui.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PopupChipId {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AvControlsIndicator extends PopupChipId {
        public static final AvControlsIndicator INSTANCE = new AvControlsIndicator();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AvControlsIndicator);
        }

        public final int hashCode() {
            return 998540571;
        }

        public final String toString() {
            return "AvControlsIndicator";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaControl extends PopupChipId {
        public static final MediaControl INSTANCE = new MediaControl();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MediaControl);
        }

        public final int hashCode() {
            return -391701534;
        }

        public final String toString() {
            return "MediaControl";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShareScreenPrivacyIndicator extends PopupChipId {
        public static final ShareScreenPrivacyIndicator INSTANCE = new ShareScreenPrivacyIndicator();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShareScreenPrivacyIndicator);
        }

        public final int hashCode() {
            return 1956352137;
        }

        public final String toString() {
            return "ShareScreenPrivacyIndicator";
        }
    }
}
