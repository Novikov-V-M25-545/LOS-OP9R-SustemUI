package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PaddingKt {
    /* JADX INFO: renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static PaddingValuesImpl m122PaddingValuesYgX7TsA$default(float f, int i) {
        if ((i & 1) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        float fM739constructorimpl = Dp.m739constructorimpl(0);
        return new PaddingValuesImpl(f, fM739constructorimpl, f, fM739constructorimpl);
    }

    /* JADX INFO: renamed from: PaddingValues-a9UjIt4, reason: not valid java name */
    public static final PaddingValuesImpl m123PaddingValuesa9UjIt4(float f, float f2, float f3, float f4) {
        return new PaddingValuesImpl(f, f2, f3, f4);
    }

    public static final float calculateEndPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo114calculateRightPaddingu2uoSUM(layoutDirection) : paddingValues.mo113calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    public static final float calculateStartPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo113calculateLeftPaddingu2uoSUM(layoutDirection) : paddingValues.mo114calculateRightPaddingu2uoSUM(layoutDirection);
    }

    public static final Modifier padding(Modifier modifier, PaddingValues paddingValues) {
        PaddingValuesElement paddingValuesElement = new PaddingValuesElement();
        paddingValuesElement.paddingValues = paddingValues;
        VarHandle.storeStoreFence();
        return modifier.then(paddingValuesElement);
    }

    private static final Unit padding$lambda$3(PaddingValues paddingValues, InspectorInfo inspectorInfo) {
        throw null;
    }

    /* JADX INFO: renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final Modifier m124padding3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new PaddingElement(f, f, f, f));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final Modifier m125paddingVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new PaddingElement(f, f2, f, f2));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m126paddingVpY3zN4$default(Modifier modifier, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        return m125paddingVpY3zN4(modifier, f, f2);
    }

    /* JADX INFO: renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final Modifier m127paddingqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        return modifier.then(new PaddingElement(f, f2, f3, f4));
    }

    /* JADX INFO: renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m128paddingqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = Dp.m739constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = Dp.m739constructorimpl(0);
        }
        return m127paddingqDBjuR0(modifier, f, f2, f3, f4);
    }

    private static final Unit padding_3ABfNKs$lambda$2(float f, InspectorInfo inspectorInfo) {
        throw null;
    }

    private static final Unit padding_VpY3zN4$lambda$1(float f, float f2, InspectorInfo inspectorInfo) {
        throw null;
    }

    private static final Unit padding_qDBjuR0$lambda$0(float f, float f2, float f3, float f4, InspectorInfo inspectorInfo) {
        throw null;
    }
}
