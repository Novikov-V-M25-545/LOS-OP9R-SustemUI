package androidx.window.embedding;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.window.core.Bounds;
import androidx.window.layout.FoldingFeature$State;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmbeddingBounds {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Alignment alignment;
    public final Dimension height;
    public final Dimension width;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Alignment {
        public final int value;
        public static final Alignment ALIGN_LEFT = new Alignment(0);
        public static final Alignment ALIGN_TOP = new Alignment(1);
        public static final Alignment ALIGN_RIGHT = new Alignment(2);
        public static final Alignment ALIGN_BOTTOM = new Alignment(3);

        public Alignment(int i) {
            this.value = i;
            if (i < 0 || i >= 4) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Alignment) {
                return this.value == ((Alignment) obj).value;
            }
            return false;
        }

        public final int hashCode() {
            return this.value;
        }

        public final String toString() {
            int i = this.value;
            if (i == 0) {
                return "left";
            }
            if (i == 1) {
                return "top";
            }
            if (i == 2) {
                return "right";
            }
            if (i == 3) {
                return "bottom";
            }
            return "unknown position:" + i;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static Bounds offset(Bounds bounds, int i, int i2) {
            return new Bounds(bounds.left + i, bounds.top + i2, bounds.right + i, bounds.bottom + i2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Dimension {
        public static final Ratio DIMENSION_EXPANDED = new Ratio(1.0f);
        public static final EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1 DIMENSION_HINGE = new EmbeddingBounds$Dimension$Companion$DIMENSION_HINGE$1("hinge");
        public final String description;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Pixel extends Dimension {
            public int value;
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Ratio extends Dimension {
            public final float value;

            public Ratio(float f) {
                super("dimension in ratio:" + f);
                this.value = f;
                double d = (double) f;
                if (d <= 0.0d || d > 1.0d) {
                    throw new IllegalArgumentException("Ratio must be in range (0.0, 1.0]");
                }
            }
        }

        public Dimension(String str) {
            this.description = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Dimension)) {
                return false;
            }
            return Intrinsics.areEqual(this.description, ((Dimension) obj).description);
        }

        public final int hashCode() {
            return this.description.hashCode();
        }

        public final String toString() {
            return this.description;
        }
    }

    static {
        Alignment alignment = Alignment.ALIGN_LEFT;
        Dimension.Ratio ratio = Dimension.DIMENSION_EXPANDED;
    }

    public EmbeddingBounds(Alignment alignment, Dimension dimension, Dimension dimension2) {
        this.alignment = alignment;
        this.width = dimension;
        this.height = dimension2;
    }

    public static HardwareFoldingFeature getOnlyFoldingFeatureOrNull(WindowLayoutInfo windowLayoutInfo) {
        List list = windowLayoutInfo.displayFeatures;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof HardwareFoldingFeature) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (HardwareFoldingFeature) arrayList.get(0);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddingBounds)) {
            return false;
        }
        EmbeddingBounds embeddingBounds = (EmbeddingBounds) obj;
        return Intrinsics.areEqual(this.alignment, embeddingBounds.alignment) && Intrinsics.areEqual(this.width, embeddingBounds.width) && Intrinsics.areEqual(this.height, embeddingBounds.height);
    }

    public final int hashCode() {
        return this.height.description.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.alignment.value * 31, this.width.description, 31);
    }

    public final boolean shouldUseFallbackDimensionForHeight$window_release(WindowLayoutInfo windowLayoutInfo) {
        if (Intrinsics.areEqual(this.height, Dimension.DIMENSION_HINGE)) {
            HardwareFoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            if (!(onlyFoldingFeatureOrNull == null ? false : onlyFoldingFeatureOrNull.getOrientation().equals(FoldingFeature$State.HORIZONTAL)) || Arrays.asList(Alignment.ALIGN_LEFT, Alignment.ALIGN_RIGHT).contains(this.alignment)) {
                return true;
            }
        }
        return false;
    }

    public final boolean shouldUseFallbackDimensionForWidth$window_release(WindowLayoutInfo windowLayoutInfo) {
        if (Intrinsics.areEqual(this.width, Dimension.DIMENSION_HINGE)) {
            HardwareFoldingFeature onlyFoldingFeatureOrNull = getOnlyFoldingFeatureOrNull(windowLayoutInfo);
            if (!(onlyFoldingFeatureOrNull == null ? false : onlyFoldingFeatureOrNull.getOrientation().equals(FoldingFeature$State.VERTICAL)) || Arrays.asList(Alignment.ALIGN_TOP, Alignment.ALIGN_BOTTOM).contains(this.alignment)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "Bounds:{alignment=" + this.alignment + ", width=" + this.width + ", height=" + this.height + '}';
    }
}
