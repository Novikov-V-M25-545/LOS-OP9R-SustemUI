package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface EditAction {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AddTile implements EditAction {
        public TileSpec tileSpec;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AddTile) && Intrinsics.areEqual(this.tileSpec, ((AddTile) obj).tileSpec);
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public final String toString() {
            return "AddTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InsertTile implements EditAction {
        public int position;
        public TileSpec tileSpec;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InsertTile)) {
                return false;
            }
            InsertTile insertTile = (InsertTile) obj;
            return Intrinsics.areEqual(this.tileSpec, insertTile.tileSpec) && this.position == insertTile.position;
        }

        public final int hashCode() {
            return Integer.hashCode(this.position) + (this.tileSpec.hashCode() * 31);
        }

        public final String toString() {
            return "InsertTile(tileSpec=" + this.tileSpec + ", position=" + this.position + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveTile implements EditAction {
        public final TileSpec tileSpec;

        public RemoveTile(TileSpec tileSpec) {
            this.tileSpec = tileSpec;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoveTile) && Intrinsics.areEqual(this.tileSpec, ((RemoveTile) obj).tileSpec);
        }

        public final int hashCode() {
            return this.tileSpec.hashCode();
        }

        public final String toString() {
            return "RemoveTile(tileSpec=" + this.tileSpec + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResetGrid implements EditAction {
        public static final ResetGrid INSTANCE = new ResetGrid();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetGrid);
        }

        public final int hashCode() {
            return 795686071;
        }

        public final String toString() {
            return "ResetGrid";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResizeTile implements EditAction {
        public TileSpec tileSpec;
        public boolean toIcon;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResizeTile)) {
                return false;
            }
            ResizeTile resizeTile = (ResizeTile) obj;
            return Intrinsics.areEqual(this.tileSpec, resizeTile.tileSpec) && this.toIcon == resizeTile.toIcon;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.toIcon) + (this.tileSpec.hashCode() * 31);
        }

        public final String toString() {
            return "ResizeTile(tileSpec=" + this.tileSpec + ", toIcon=" + this.toIcon + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SetTiles implements EditAction {
        public final List tileSpecs;

        public SetTiles(List list) {
            this.tileSpecs = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetTiles) && Intrinsics.areEqual(this.tileSpecs, ((SetTiles) obj).tileSpecs);
        }

        public final int hashCode() {
            return this.tileSpecs.hashCode();
        }

        public final String toString() {
            return "SetTiles(tileSpecs=" + this.tileSpecs + ")";
        }
    }
}
