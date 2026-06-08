package com.android.systemui.media.remedia.domain.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaActionModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Action implements MediaActionModel {
        public Icon.Loaded icon;
        public MediaInteractorImpl$$ExternalSyntheticLambda1 onClick;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Action)) {
                return false;
            }
            Action action = (Action) obj;
            return this.icon.equals(action.icon) && this.onClick.equals(action.onClick);
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.icon.hashCode() * 31);
        }

        public final String toString() {
            return "Action(icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class None implements MediaActionModel {
        public static final None INSTANCE = new None();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 305419758;
        }

        public final String toString() {
            return "None";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ReserveSpace implements MediaActionModel {
        public static final ReserveSpace INSTANCE = new ReserveSpace();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReserveSpace);
        }

        public final int hashCode() {
            return -1753605536;
        }

        public final String toString() {
            return "ReserveSpace";
        }
    }
}
