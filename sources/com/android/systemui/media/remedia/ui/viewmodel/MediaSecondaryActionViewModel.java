package com.android.systemui.media.remedia.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaSecondaryActionViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Action implements MediaSecondaryActionViewModel {
        public final Icon icon;
        public final Function0 onClick;

        public Action(Icon icon, Function0 function0) {
            this.icon = icon;
            this.onClick = function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return Intrinsics.areEqual(this.icon, action.icon) && Intrinsics.areEqual(this.onClick, action.onClick);
        }

        public final int hashCode() {
            int iHashCode = this.icon.hashCode() * 31;
            Function0 function0 = this.onClick;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public final String toString() {
            return "Action(icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class None implements MediaSecondaryActionViewModel {
        public static final None INSTANCE = new None();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 1277012870;
        }

        public final String toString() {
            return "None";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReserveSpace implements MediaSecondaryActionViewModel {
        public static final ReserveSpace INSTANCE = new ReserveSpace();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReserveSpace);
        }

        public final int hashCode() {
            return -1713350664;
        }

        public final String toString() {
            return "ReserveSpace";
        }
    }
}
