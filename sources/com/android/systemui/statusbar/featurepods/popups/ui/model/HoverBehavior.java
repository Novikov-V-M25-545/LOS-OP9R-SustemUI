package com.android.systemui.statusbar.featurepods.popups.ui.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface HoverBehavior {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Buttons implements HoverBehavior {
        public List icons;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Buttons) && Intrinsics.areEqual(this.icons, ((Buttons) obj).icons);
        }

        public final int hashCode() {
            return this.icons.hashCode();
        }

        public final String toString() {
            return "Buttons(icons=" + this.icons + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class None implements HoverBehavior {
        public static final None INSTANCE = new None();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 328453958;
        }

        public final String toString() {
            return "None";
        }
    }
}
