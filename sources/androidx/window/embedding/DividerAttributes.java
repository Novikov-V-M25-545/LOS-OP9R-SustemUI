package androidx.window.embedding;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.DarkIconDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DividerAttributes {
    public static final Companion Companion = null;
    public static final DividerAttributes$Companion$NO_DIVIDER$1 NO_DIVIDER = new DividerAttributes$Companion$NO_DIVIDER$1(-1, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
    public final int color;
    public final int widthDp;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$validateColor(int i) {
            if ((i >>> 24) == 255) {
                return;
            }
            throw new IllegalArgumentException(("Divider color must be opaque. Got: " + Integer.toHexString(i)).toString());
        }

        public static final void access$validateWidth(int i) {
            if (i != -1 && i < 0) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: ").toString());
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DragRange {
        public static final DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1 DRAG_RANGE_SYSTEM_DEFAULT = new DividerAttributes$DragRange$Companion$DRAG_RANGE_SYSTEM_DEFAULT$1();

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class SplitRatioDragRange extends DragRange {
            public float maxRatio;
            public float minRatio;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SplitRatioDragRange)) {
                    return false;
                }
                SplitRatioDragRange splitRatioDragRange = (SplitRatioDragRange) obj;
                return this.minRatio == splitRatioDragRange.minRatio && this.maxRatio == splitRatioDragRange.maxRatio;
            }

            public final int hashCode() {
                return Float.hashCode(this.maxRatio) + (Float.hashCode(this.minRatio) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("SplitRatioDragRange[");
                sb.append(this.minRatio);
                sb.append(", ");
                return AndroidFlingSpline$$ExternalSyntheticOutline0.m(sb, this.maxRatio, ']');
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DraggableDividerAttributes extends DividerAttributes {
        public DragRange dragRange;
        public boolean isDraggingToFullscreenAllowed;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DraggableDividerAttributes)) {
                return false;
            }
            DraggableDividerAttributes draggableDividerAttributes = (DraggableDividerAttributes) obj;
            return this.widthDp == draggableDividerAttributes.widthDp && this.color == draggableDividerAttributes.color && Intrinsics.areEqual(this.dragRange, draggableDividerAttributes.dragRange) && this.isDraggingToFullscreenAllowed == draggableDividerAttributes.isDraggingToFullscreenAllowed;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDraggingToFullscreenAllowed) + ((this.dragRange.hashCode() + (((this.widthDp * 31) + this.color) * 31)) * 31);
        }

        @Override // androidx.window.embedding.DividerAttributes
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(DraggableDividerAttributes.class.getSimpleName());
            sb.append("{width=");
            sb.append(this.widthDp);
            sb.append(", color=");
            sb.append(this.color);
            sb.append(", primaryContainerDragRange=");
            sb.append(this.dragRange);
            sb.append(", isDraggingToFullscreenAllowed=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isDraggingToFullscreenAllowed, '}');
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FixedDividerAttributes extends DividerAttributes {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FixedDividerAttributes)) {
                return false;
            }
            FixedDividerAttributes fixedDividerAttributes = (FixedDividerAttributes) obj;
            return this.widthDp == fixedDividerAttributes.widthDp && this.color == fixedDividerAttributes.color;
        }

        public final int hashCode() {
            return (this.widthDp * 31) + this.color;
        }
    }

    public DividerAttributes(int i, int i2) {
        this.widthDp = i;
        this.color = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DividerAttributes{width=");
        sb.append(this.widthDp);
        sb.append(", color=");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.color, '}');
    }
}
