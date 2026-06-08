package com.android.systemui.communal.posturing.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ConfidenceLevel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Negative implements ConfidenceLevel {
        public final boolean equals(Object obj) {
            return (obj instanceof Negative) && Float.compare(1.0f, 1.0f) == 0;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.ConfidenceLevel
        public final float getConfidence() {
            return 1.0f;
        }

        public final int hashCode() {
            return Float.hashCode(1.0f);
        }

        public final String toString() {
            return "Negative(confidence=1.0)";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Unknown implements ConfidenceLevel {
        public static final Unknown INSTANCE = new Unknown();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.ConfidenceLevel
        public final float getConfidence() {
            return 0.0f;
        }

        public final int hashCode() {
            return -202491888;
        }

        public final String toString() {
            return "Unknown";
        }
    }

    float getConfidence();
}
