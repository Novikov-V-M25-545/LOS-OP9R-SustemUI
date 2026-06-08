package androidx.compose.foundation.layout;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Arrangement {
    public static final Arrangement$Top$1 Bottom;
    public static final Arrangement$Center$1 Center;
    public static final Arrangement$End$1 End;
    public static final Arrangement$Center$1 SpaceBetween;
    public static final Arrangement$Top$1 Top;
    public static final Arrangement INSTANCE = new Arrangement();
    public static final Arrangement$End$1 Start = new Arrangement$End$1(3);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Absolute {
        public static final Arrangement$End$1 Left = new Arrangement$End$1(1);
        public static final Arrangement$End$1 Right = new Arrangement$End$1(2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Horizontal {
        void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo99getSpacingD9Ej5fM() {
            return Dp.m739constructorimpl(0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface HorizontalOrVertical extends Horizontal, Vertical {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Vertical {
        void arrange(Density density, int i, int[] iArr, int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo99getSpacingD9Ej5fM() {
            return Dp.m739constructorimpl(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.foundation.layout.Arrangement$Top$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.foundation.layout.Arrangement$Top$1] */
    static {
        final int i = 0;
        End = new Arrangement$End$1(i);
        Top = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Top$1
            @Override // androidx.compose.foundation.layout.Arrangement.Vertical
            public final void arrange(Density density, int i2, int[] iArr, int[] iArr2) {
                switch (i) {
                    case 0:
                        Arrangement.INSTANCE.getClass();
                        Arrangement.placeLeftOrTop$foundation_layout(iArr, iArr2, false);
                        break;
                    default:
                        Arrangement.INSTANCE.getClass();
                        Arrangement.placeRightOrBottom$foundation_layout(i2, iArr, iArr2, false);
                        break;
                }
            }

            public final String toString() {
                switch (i) {
                    case 0:
                        return "Arrangement#Top";
                    default:
                        return "Arrangement#Bottom";
                }
            }
        };
        final int i2 = 1;
        Bottom = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Top$1
            @Override // androidx.compose.foundation.layout.Arrangement.Vertical
            public final void arrange(Density density, int i22, int[] iArr, int[] iArr2) {
                switch (i2) {
                    case 0:
                        Arrangement.INSTANCE.getClass();
                        Arrangement.placeLeftOrTop$foundation_layout(iArr, iArr2, false);
                        break;
                    default:
                        Arrangement.INSTANCE.getClass();
                        Arrangement.placeRightOrBottom$foundation_layout(i22, iArr, iArr2, false);
                        break;
                }
            }

            public final String toString() {
                switch (i2) {
                    case 0:
                        return "Arrangement#Top";
                    default:
                        return "Arrangement#Bottom";
                }
            }
        };
        Arrangement$Center$1 arrangement$Center$1 = new Arrangement$Center$1(i);
        float f = 0;
        arrangement$Center$1.spacing = Dp.m739constructorimpl(f);
        VarHandle.storeStoreFence();
        Center = arrangement$Center$1;
        Dp.m739constructorimpl(f);
        Arrangement$Center$1 arrangement$Center$12 = new Arrangement$Center$1(i2);
        arrangement$Center$12.spacing = Dp.m739constructorimpl(f);
        VarHandle.storeStoreFence();
        SpaceBetween = arrangement$Center$12;
        Dp.m739constructorimpl(f);
    }

    public static void placeCenter$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f);
                f += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f);
            f += i7;
        }
    }

    public static void placeLeftOrTop$foundation_layout(int[] iArr, int[] iArr2, boolean z) {
        int i = 0;
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = iArr[i];
                iArr2[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i5 = iArr[length2];
            iArr2[length2] = i;
            i += i5;
        }
    }

    public static void placeRightOrBottom$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i2 < length) {
                int i7 = iArr[i2];
                iArr2[i6] = i5;
                i5 += i7;
                i2++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = i5;
            i5 += i8;
        }
    }

    public static void placeSpaceBetween$foundation_layout(int i, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fMax = (i - i3) / Math.max(iArr.length - 1, 1);
        float f = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                iArr2[length] = Math.round(f);
                f += i5 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        while (i2 < length2) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f);
            f += i7 + fMax;
            i2++;
            i6++;
        }
    }

    /* JADX INFO: renamed from: spacedBy-0680j_4, reason: not valid java name */
    public static SpacedAligned m96spacedBy0680j_4(float f) {
        return new SpacedAligned(f, true, new Arrangement$$ExternalSyntheticLambda1(0));
    }

    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public static SpacedAligned m97spacedByD5KLDUw(float f, Alignment.Horizontal horizontal) {
        Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(1);
        arrangement$$ExternalSyntheticLambda0.f$0 = horizontal;
        VarHandle.storeStoreFence();
        return new SpacedAligned(f, true, arrangement$$ExternalSyntheticLambda0);
    }

    public final Vertical getBottom() {
        return Bottom;
    }

    public final HorizontalOrVertical getCenter() {
        return Center;
    }

    public final Horizontal getEnd() {
        return End;
    }

    public final HorizontalOrVertical getSpaceBetween() {
        return SpaceBetween;
    }

    public final Horizontal getStart() {
        return Start;
    }

    public final Vertical getTop() {
        return Top;
    }

    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public static SpacedAligned m98spacedByD5KLDUw(float f, Alignment.Vertical vertical) {
        Arrangement$$ExternalSyntheticLambda0 arrangement$$ExternalSyntheticLambda0 = new Arrangement$$ExternalSyntheticLambda0(0);
        arrangement$$ExternalSyntheticLambda0.f$0 = vertical;
        VarHandle.storeStoreFence();
        return new SpacedAligned(f, false, arrangement$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SpacedAligned implements HorizontalOrVertical {
        public final Function2 alignment;
        public final boolean rtlMirror;
        public final float space;
        public final float spacing;

        public SpacedAligned(float f, boolean z, Function2 function2) {
            this.space = f;
            this.rtlMirror = z;
            this.alignment = function2;
            this.spacing = f;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void arrange(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            int i2;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iMo52roundToPx0680j_4 = density.mo52roundToPx0680j_4(this.space);
            boolean z = this.rtlMirror && layoutDirection == LayoutDirection.Rtl;
            Arrangement arrangement = Arrangement.INSTANCE;
            if (z) {
                i2 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i3 = iArr[length];
                    int iMin2 = Math.min(i2, i - i3);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iMo52roundToPx0680j_4, (i - iMin2) - i3);
                    i2 = iArr2[length] + i3 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i4 = 0;
                i2 = 0;
                iMin = 0;
                int i5 = 0;
                while (i4 < length2) {
                    int i6 = iArr[i4];
                    int iMin3 = Math.min(i2, i - i6);
                    iArr2[i5] = iMin3;
                    int iMin4 = Math.min(iMo52roundToPx0680j_4, (i - iMin3) - i6);
                    int i7 = iArr2[i5] + i6 + iMin4;
                    i4++;
                    iMin = iMin4;
                    i2 = i7;
                    i5++;
                }
            }
            int i8 = i2 - iMin;
            Function2 function2 = this.alignment;
            if (function2 == null || i8 >= i) {
                return;
            }
            int iIntValue = ((Number) function2.invoke(Integer.valueOf(i - i8), layoutDirection)).intValue();
            int length3 = iArr2.length;
            for (int i9 = 0; i9 < length3; i9++) {
                iArr2[i9] = iArr2[i9] + iIntValue;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpacedAligned)) {
                return false;
            }
            SpacedAligned spacedAligned = (SpacedAligned) obj;
            return Dp.m740equalsimpl0(this.space, spacedAligned.space) && this.rtlMirror == spacedAligned.rtlMirror && Intrinsics.areEqual(this.alignment, spacedAligned.alignment);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public final float mo99getSpacingD9Ej5fM() {
            return this.spacing;
        }

        public final int hashCode() {
            float f = Dp.Hairline;
            int iM = TransitionData$$ExternalSyntheticOutline0.m(Float.hashCode(this.space) * 31, 31, this.rtlMirror);
            Function2 function2 = this.alignment;
            return iM + (function2 == null ? 0 : function2.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.rtlMirror ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            sb.append((Object) Dp.m741toStringimpl(this.space));
            sb.append(", ");
            sb.append(this.alignment);
            sb.append(')');
            return sb.toString();
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void arrange(Density density, int i, int[] iArr, int[] iArr2) {
            arrange(density, i, iArr, LayoutDirection.Ltr, iArr2);
        }
    }
}
