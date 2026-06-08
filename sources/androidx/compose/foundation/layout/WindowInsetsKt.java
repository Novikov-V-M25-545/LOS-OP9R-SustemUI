package androidx.compose.foundation.layout;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsetsKt {
    /* JADX INFO: renamed from: WindowInsets-a9UjIt4, reason: not valid java name */
    public static final FixedDpInsets m147WindowInsetsa9UjIt4(float f, float f2, float f3, float f4) {
        FixedDpInsets fixedDpInsets = new FixedDpInsets();
        fixedDpInsets.leftDp = f;
        fixedDpInsets.topDp = f2;
        fixedDpInsets.rightDp = f3;
        fixedDpInsets.bottomDp = f4;
        VarHandle.storeStoreFence();
        return fixedDpInsets;
    }

    public static final ExcludeInsets exclude(WindowInsets windowInsets, WindowInsets windowInsets2) {
        ExcludeInsets excludeInsets = new ExcludeInsets();
        excludeInsets.included = windowInsets;
        excludeInsets.excluded = windowInsets2;
        VarHandle.storeStoreFence();
        return excludeInsets;
    }

    /* JADX INFO: renamed from: only-bOOhFvg, reason: not valid java name */
    public static final LimitInsets m148onlybOOhFvg(WindowInsets windowInsets, int i) {
        LimitInsets limitInsets = new LimitInsets();
        limitInsets.insets = windowInsets;
        limitInsets.sides = i;
        VarHandle.storeStoreFence();
        return limitInsets;
    }

    public static final UnionInsets union(WindowInsets windowInsets, WindowInsets windowInsets2) {
        UnionInsets unionInsets = new UnionInsets();
        unionInsets.first = windowInsets;
        unionInsets.second = windowInsets2;
        VarHandle.storeStoreFence();
        return unionInsets;
    }
}
