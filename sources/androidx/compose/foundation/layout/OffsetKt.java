package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OffsetKt {
    public static final Modifier absoluteOffset(Modifier.Companion companion, Function1 function1) {
        OffsetPxElement offsetPxElement = new OffsetPxElement(function1, false);
        companion.getClass();
        return offsetPxElement;
    }

    public static final Modifier offset(Modifier modifier, Function1 function1) {
        return modifier.then(new OffsetPxElement(function1, true));
    }

    /* JADX INFO: renamed from: offset-VpY3zN4, reason: not valid java name */
    public static final Modifier m117offsetVpY3zN4(Modifier modifier, float f, float f2) {
        OffsetElement offsetElement = new OffsetElement();
        offsetElement.x = f;
        offsetElement.y = f2;
        offsetElement.rtlAware = true;
        VarHandle.storeStoreFence();
        return modifier.then(offsetElement);
    }

    /* JADX INFO: renamed from: offset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m118offsetVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        return m117offsetVpY3zN4(modifier, f, f2);
    }
}
