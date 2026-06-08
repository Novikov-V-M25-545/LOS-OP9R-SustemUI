package com.android.systemui.customization.clocks;

import com.android.systemui.customization.clocks.TypefaceCache;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceCache$checkQueue$$inlined$filterIsInstance$1 implements Function1 {
    public static final TypefaceCache$checkQueue$$inlined$filterIsInstance$1 INSTANCE = new TypefaceCache$checkQueue$$inlined$filterIsInstance$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(obj instanceof TypefaceCache.WeakTypefaceRef);
    }
}
