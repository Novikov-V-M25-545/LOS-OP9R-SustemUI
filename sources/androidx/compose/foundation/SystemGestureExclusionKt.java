package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemGestureExclusionKt {
    public static final Modifier systemGestureExclusion(Modifier.Companion companion, Function1 function1) {
        ExcludeFromSystemGestureElement excludeFromSystemGestureElement = new ExcludeFromSystemGestureElement();
        excludeFromSystemGestureElement.exclusion = function1;
        VarHandle.storeStoreFence();
        companion.getClass();
        return excludeFromSystemGestureElement;
    }
}
