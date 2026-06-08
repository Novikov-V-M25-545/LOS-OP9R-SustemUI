package com.android.systemui.qs.panels.data.model;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TextFeedbackRequestModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FeedbackForTile implements TextFeedbackRequestModel {
        public TileSpec tile;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FeedbackForTile) && Intrinsics.areEqual(this.tile, ((FeedbackForTile) obj).tile);
        }

        public final int hashCode() {
            return this.tile.hashCode();
        }

        public final String toString() {
            return "FeedbackForTile(tile=" + this.tile + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoFeedback implements TextFeedbackRequestModel {
        public static final NoFeedback INSTANCE = new NoFeedback();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoFeedback);
        }

        public final int hashCode() {
            return 242819057;
        }

        public final String toString() {
            return "NoFeedback";
        }
    }
}
