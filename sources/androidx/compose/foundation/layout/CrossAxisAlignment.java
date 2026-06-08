package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CrossAxisAlignment {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HorizontalCrossAxisAlignment extends CrossAxisAlignment {
        public Alignment.Horizontal horizontal;

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int align$foundation_layout(int i, LayoutDirection layoutDirection) {
            return this.horizontal.align(0, i, layoutDirection);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HorizontalCrossAxisAlignment) && Intrinsics.areEqual(this.horizontal, ((HorizontalCrossAxisAlignment) obj).horizontal);
        }

        public final int hashCode() {
            return this.horizontal.hashCode();
        }

        public final String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.horizontal + ')';
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VerticalCrossAxisAlignment extends CrossAxisAlignment {
        public Alignment.Vertical vertical;

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public final int align$foundation_layout(int i, LayoutDirection layoutDirection) {
            return ((BiasAlignment.Vertical) this.vertical).align(0, i);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof VerticalCrossAxisAlignment) && Intrinsics.areEqual(this.vertical, ((VerticalCrossAxisAlignment) obj).vertical);
        }

        public final int hashCode() {
            return Float.hashCode(((BiasAlignment.Vertical) this.vertical).bias);
        }

        public final String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.vertical + ')';
        }
    }

    public abstract int align$foundation_layout(int i, LayoutDirection layoutDirection);
}
