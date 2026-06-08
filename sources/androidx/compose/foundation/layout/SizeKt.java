package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SizeKt {
    public static final WrapContentElement WrapContentHeightCenter;
    public static final WrapContentElement WrapContentHeightTop;
    public static final WrapContentElement WrapContentSizeCenter;
    public static final WrapContentElement WrapContentSizeTopStart;
    public static final WrapContentElement WrapContentWidthCenter;
    public static final WrapContentElement WrapContentWidthStart;
    public static final FillElement FillWholeMaxWidth = new FillElement(Direction.Horizontal, 1.0f);
    public static final FillElement FillWholeMaxHeight = new FillElement(Direction.Vertical, 1.0f);
    public static final FillElement FillWholeMaxSize = new FillElement(Direction.Both, 1.0f);

    static {
        int i = WrapContentElement.$r8$clinit;
        Alignment.Companion companion = Alignment.Companion;
        WrapContentWidthCenter = WrapContentElement.Companion.width(companion.getCenterHorizontally(), false);
        WrapContentWidthStart = WrapContentElement.Companion.width(companion.getStart(), false);
        WrapContentHeightCenter = WrapContentElement.Companion.height(Alignment.Companion.CenterVertically, false);
        WrapContentHeightTop = WrapContentElement.Companion.height(companion.getTop(), false);
        WrapContentSizeCenter = WrapContentElement.Companion.size(Alignment.Companion.Center, false);
        WrapContentSizeTopStart = WrapContentElement.Companion.size(Alignment.Companion.TopStart, false);
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m129defaultMinSizeVpY3zN4(Modifier modifier, float f, float f2) {
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = new UnspecifiedConstraintsElement();
        unspecifiedConstraintsElement.minWidth = f;
        unspecifiedConstraintsElement.minHeight = f2;
        VarHandle.storeStoreFence();
        return modifier.then(unspecifiedConstraintsElement);
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4$default, reason: not valid java name */
    public static Modifier m130defaultMinSizeVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.Unspecified;
        }
        if ((i & 2) != 0) {
            f2 = Dp.Unspecified;
        }
        return m129defaultMinSizeVpY3zN4(modifier, f, f2);
    }

    public static final Modifier fillMaxHeight(Modifier modifier, float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxHeight : new FillElement(Direction.Vertical, f));
    }

    public static /* synthetic */ Modifier fillMaxHeight$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxHeight(modifier, f);
    }

    public static final Modifier fillMaxSize(Modifier modifier, float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxSize : new FillElement(Direction.Both, f));
    }

    public static /* synthetic */ Modifier fillMaxSize$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxSize(modifier, f);
    }

    public static final Modifier fillMaxWidth(Modifier modifier, float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxWidth : new FillElement(Direction.Horizontal, f));
    }

    public static /* synthetic */ Modifier fillMaxWidth$default(Modifier modifier, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxWidth(modifier, f);
    }

    /* JADX INFO: renamed from: height-3ABfNKs, reason: not valid java name */
    public static final Modifier m131height3ABfNKs(Modifier modifier, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f, true, 5));
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m132heightInVpY3zN4(Modifier modifier, float f, float f2) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f2, true, 5));
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4$default, reason: not valid java name */
    public static Modifier m133heightInVpY3zN4$default(Modifier modifier, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            float f3 = Dp.Hairline;
            f = Dp.Unspecified;
        }
        if ((i & 2) != 0) {
            float f4 = Dp.Hairline;
            f2 = Dp.Unspecified;
        }
        return m132heightInVpY3zN4(modifier, f, f2);
    }

    /* JADX INFO: renamed from: requiredHeight-3ABfNKs, reason: not valid java name */
    public static final Modifier m134requiredHeight3ABfNKs(Modifier modifier, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f, false, 5));
    }

    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4$default, reason: not valid java name */
    public static Modifier m135requiredHeightInVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.Unspecified;
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = Dp.Unspecified;
        }
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(0.0f, f3, 0.0f, f2, false, 5));
    }

    /* JADX INFO: renamed from: requiredSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m136requiredSizeVpY3zN4(Modifier modifier, float f, float f2) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, f2, f, f2, false));
    }

    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0$default, reason: not valid java name */
    public static Modifier m137requiredSizeInqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 2) != 0) {
            f2 = Dp.Unspecified;
        }
        float f5 = f2;
        if ((i & 4) != 0) {
            f3 = Dp.Unspecified;
        }
        float f6 = f3;
        if ((i & 8) != 0) {
            f4 = Dp.Unspecified;
        }
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, f5, f6, f4, false));
    }

    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4$default, reason: not valid java name */
    public static Modifier m138requiredWidthInVpY3zN4$default(Modifier modifier, float f) {
        float f2 = Dp.Unspecified;
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, 0.0f, f2, 0.0f, false, 10));
    }

    /* JADX INFO: renamed from: size-3ABfNKs, reason: not valid java name */
    public static final Modifier m139size3ABfNKs(Modifier modifier, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, f, f, f, true));
    }

    /* JADX INFO: renamed from: size-6HolHcs, reason: not valid java name */
    public static final Modifier m140size6HolHcs(Modifier modifier, long j) {
        return m141sizeVpY3zN4(modifier, DpSize.m746getWidthD9Ej5fM(j), DpSize.m745getHeightD9Ej5fM(j));
    }

    /* JADX INFO: renamed from: size-VpY3zN4, reason: not valid java name */
    public static final Modifier m141sizeVpY3zN4(Modifier modifier, float f, float f2) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, f2, f, f2, true));
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m142sizeInqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, f2, f3, f4, true));
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0$default, reason: not valid java name */
    public static Modifier m143sizeInqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = Dp.Unspecified;
        }
        if ((i & 2) != 0) {
            f2 = Dp.Unspecified;
        }
        if ((i & 4) != 0) {
            f3 = Dp.Unspecified;
        }
        if ((i & 8) != 0) {
            f4 = Dp.Unspecified;
        }
        return m142sizeInqDBjuR0(modifier, f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: width-3ABfNKs, reason: not valid java name */
    public static final Modifier m144width3ABfNKs(Modifier modifier, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f, 0.0f, f, 0.0f, true, 10));
    }

    /* JADX INFO: renamed from: widthIn-VpY3zN4$default, reason: not valid java name */
    public static Modifier m145widthInVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.Unspecified;
        }
        float f3 = f;
        if ((i & 2) != 0) {
            f2 = Dp.Unspecified;
        }
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeElement(f3, 0.0f, f2, 0.0f, true, 10));
    }

    public static final Modifier wrapContentHeight(Modifier modifier, Alignment.Vertical vertical, boolean z) {
        WrapContentElement wrapContentElementHeight;
        Alignment.Companion companion = Alignment.Companion;
        companion.getClass();
        if (Intrinsics.areEqual(vertical, Alignment.Companion.CenterVertically) && !z) {
            wrapContentElementHeight = WrapContentHeightCenter;
        } else if (!Intrinsics.areEqual(vertical, companion.getTop()) || z) {
            int i = WrapContentElement.$r8$clinit;
            wrapContentElementHeight = WrapContentElement.Companion.height(vertical, z);
        } else {
            wrapContentElementHeight = WrapContentHeightTop;
        }
        return modifier.then(wrapContentElementHeight);
    }

    public static /* synthetic */ Modifier wrapContentHeight$default(Modifier modifier, Alignment.Vertical vertical, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            Alignment.Companion.getClass();
            vertical = Alignment.Companion.CenterVertically;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return wrapContentHeight(modifier, vertical, z);
    }

    public static Modifier wrapContentSize$default(Modifier modifier, Alignment alignment, boolean z, int i, Object obj) {
        WrapContentElement size;
        int i2 = i & 1;
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        if (i2 != 0) {
            Alignment.Companion.getClass();
            alignment = biasAlignment;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Alignment.Companion.getClass();
        if (Intrinsics.areEqual(alignment, biasAlignment) && !z) {
            size = WrapContentSizeCenter;
        } else if (!Intrinsics.areEqual(alignment, Alignment.Companion.TopStart) || z) {
            int i3 = WrapContentElement.$r8$clinit;
            size = WrapContentElement.Companion.size(alignment, z);
        } else {
            size = WrapContentSizeTopStart;
        }
        return modifier.then(size);
    }

    public static Modifier wrapContentWidth$default(Modifier modifier, Alignment.Horizontal horizontal, boolean z, int i, Object obj) {
        WrapContentElement wrapContentElementWidth;
        if ((i & 1) != 0) {
            horizontal = Alignment.Companion.getCenterHorizontally();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Alignment.Companion companion = Alignment.Companion;
        if (Intrinsics.areEqual(horizontal, companion.getCenterHorizontally()) && !z) {
            wrapContentElementWidth = WrapContentWidthCenter;
        } else if (!Intrinsics.areEqual(horizontal, companion.getStart()) || z) {
            int i2 = WrapContentElement.$r8$clinit;
            wrapContentElementWidth = WrapContentElement.Companion.width(horizontal, z);
        } else {
            wrapContentElementWidth = WrapContentWidthStart;
        }
        return modifier.then(wrapContentElementWidth);
    }
}
