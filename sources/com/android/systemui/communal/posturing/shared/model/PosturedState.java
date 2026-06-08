package com.android.systemui.communal.posturing.shared.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PosturedState extends Diffable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MayBePostured implements PosturedState {
        public boolean inOrientation;
        public boolean isStationary;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MayBePostured)) {
                return false;
            }
            MayBePostured mayBePostured = (MayBePostured) obj;
            return this.isStationary == mayBePostured.isStationary && this.inOrientation == mayBePostured.inOrientation;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean getInOrientation() {
            return this.inOrientation;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.inOrientation) + (Boolean.hashCode(this.isStationary) * 31);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return this.isStationary;
        }

        public final String toString() {
            return "MayBePostured(isStationary=" + this.isStationary + ", inOrientation=" + this.inOrientation + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotPostured implements PosturedState {
        public final boolean inOrientation;
        public final boolean isStationary;

        public NotPostured(boolean z, boolean z2) {
            this.isStationary = z;
            this.inOrientation = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotPostured)) {
                return false;
            }
            NotPostured notPostured = (NotPostured) obj;
            return this.isStationary == notPostured.isStationary && this.inOrientation == notPostured.inOrientation;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean getInOrientation() {
            return this.inOrientation;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.inOrientation) + (Boolean.hashCode(this.isStationary) * 31);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return this.isStationary;
        }

        public final String toString() {
            return "NotPostured(isStationary=" + this.isStationary + ", inOrientation=" + this.inOrientation + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Postured implements PosturedState {
        public static final Postured INSTANCE = new Postured();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Postured);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean getInOrientation() {
            return true;
        }

        public final int hashCode() {
            return -1679620293;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return true;
        }

        public final String toString() {
            return "Postured";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unknown implements PosturedState {
        public static final Unknown INSTANCE = new Unknown();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean getInOrientation() {
            return false;
        }

        public final int hashCode() {
            return 52168139;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.PosturedState
        public final boolean isStationary() {
            return false;
        }

        public final String toString() {
            return "Unknown";
        }
    }

    boolean getInOrientation();

    boolean isStationary();

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual((PosturedState) diffable, this)) {
            return;
        }
        tableRowLogger.logChange("posturedState", toString());
    }
}
