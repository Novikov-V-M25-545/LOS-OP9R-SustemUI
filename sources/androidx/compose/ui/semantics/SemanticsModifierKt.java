package androidx.compose.ui.semantics;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SemanticsModifierKt {
    public static final AtomicInteger lastIdentifier = new AtomicInteger(0);

    public static final Modifier clearAndSetSemantics(Modifier modifier, Function1 function1) {
        ClearAndSetSemanticsElement clearAndSetSemanticsElement = new ClearAndSetSemanticsElement();
        clearAndSetSemanticsElement.properties = function1;
        VarHandle.storeStoreFence();
        return modifier.then(clearAndSetSemanticsElement);
    }

    public static final Modifier semantics(Modifier modifier, boolean z, Function1 function1) {
        AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement();
        appendedSemanticsElement.mergeDescendants = z;
        appendedSemanticsElement.properties = function1;
        VarHandle.storeStoreFence();
        return modifier.then(appendedSemanticsElement);
    }
}
