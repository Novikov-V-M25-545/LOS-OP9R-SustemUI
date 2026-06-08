package com.android.mechanics.spec;

import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Mapping {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final Fixed Zero = new Fixed(0.0f);

        static {
            if (Math.abs(1.0f) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (Math.abs(2.0f) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public static Linear Linear(float f, float f2, float f3, float f4) {
            if (f != f3) {
                float f5 = (f4 - f2) / (f3 - f);
                return new Linear(f5, f2 - (f * f5));
            }
            throw new IllegalArgumentException(("Cannot define a linear function with both inputs being the same (" + f + ").").toString());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Fixed implements Mapping {
        public final float value;

        public Fixed(float f) {
            this.value = f;
            if (Math.abs(f) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Fixed) && Float.compare(this.value, ((Fixed) obj).value) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.value);
        }

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return this.value;
        }

        public final String toString() {
            return "Fixed(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Linear implements Mapping {
        public final float factor;
        public final float offset;

        public Linear(float f, float f2) {
            this.factor = f;
            this.offset = f2;
            if (Math.abs(f) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (Math.abs(f2) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Linear)) {
                return false;
            }
            Linear linear = (Linear) obj;
            return Float.compare(this.factor, linear.factor) == 0 && Float.compare(this.offset, linear.offset) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.offset) + (Float.hashCode(this.factor) * 31);
        }

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return (f * this.factor) + this.offset;
        }

        public final String toString() {
            return AppCompatTextHelper$$ExternalSyntheticOutline0.m("Linear(factor=", this.factor, ", offset=", this.offset, ")");
        }
    }

    float map(float f);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Identity implements Mapping {
        public static final Identity INSTANCE = new Identity();

        public final String toString() {
            return "Identity";
        }

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return f;
        }
    }
}
