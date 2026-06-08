package com.android.systemui.plugins.keyguard.ui.composable.elements;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenElementContext {
    public static final int $stable = 0;
    private final Modifier burnInModifier;
    private final Function2 onElementPositioned;

    public LockscreenElementContext(Modifier modifier, Function2 function2) {
        this.burnInModifier = modifier;
        this.onElementPositioned = function2;
    }

    public static /* synthetic */ LockscreenElementContext copy$default(LockscreenElementContext lockscreenElementContext, Modifier modifier, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            modifier = lockscreenElementContext.burnInModifier;
        }
        if ((i & 2) != 0) {
            function2 = lockscreenElementContext.onElementPositioned;
        }
        return lockscreenElementContext.copy(modifier, function2);
    }

    public final Modifier component1() {
        return this.burnInModifier;
    }

    public final Function2 component2() {
        return this.onElementPositioned;
    }

    public final LockscreenElementContext copy(Modifier modifier, Function2 function2) {
        return new LockscreenElementContext(modifier, function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LockscreenElementContext)) {
            return false;
        }
        LockscreenElementContext lockscreenElementContext = (LockscreenElementContext) obj;
        return Intrinsics.areEqual(this.burnInModifier, lockscreenElementContext.burnInModifier) && Intrinsics.areEqual(this.onElementPositioned, lockscreenElementContext.onElementPositioned);
    }

    public final Modifier getBurnInModifier() {
        return this.burnInModifier;
    }

    public final Function2 getOnElementPositioned() {
        return this.onElementPositioned;
    }

    public int hashCode() {
        return this.onElementPositioned.hashCode() + (this.burnInModifier.hashCode() * 31);
    }

    public String toString() {
        return "LockscreenElementContext(burnInModifier=" + this.burnInModifier + ", onElementPositioned=" + this.onElementPositioned + ")";
    }
}
