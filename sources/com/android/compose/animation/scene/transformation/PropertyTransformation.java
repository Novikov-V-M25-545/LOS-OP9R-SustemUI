package com.android.compose.animation.scene.transformation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PropertyTransformation extends Transformation {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Property {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Alpha extends Property {
            public static final Alpha INSTANCE = new Alpha();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Alpha);
            }

            public final int hashCode() {
                return -907944060;
            }

            public final String toString() {
                return "Alpha";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Offset extends Property {
            public static final Offset INSTANCE = new Offset();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Offset);
            }

            public final int hashCode() {
                return -1981482195;
            }

            public final String toString() {
                return "Offset";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Scale extends Property {
            public static final Scale INSTANCE = new Scale();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Scale);
            }

            public final int hashCode() {
                return -891603088;
            }

            public final String toString() {
                return "Scale";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Size extends Property {
        }
    }

    Property getProperty();
}
