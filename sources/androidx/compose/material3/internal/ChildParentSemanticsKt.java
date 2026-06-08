package androidx.compose.material3.internal;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ChildParentSemanticsKt {
    public static Modifier childSemantics$default(Modifier modifier) {
        ChildParentSemanticsKt$$ExternalSyntheticLambda0 childParentSemanticsKt$$ExternalSyntheticLambda0 = new ChildParentSemanticsKt$$ExternalSyntheticLambda0();
        ChildSemanticsNodeElement childSemanticsNodeElement = new ChildSemanticsNodeElement();
        childSemanticsNodeElement.properties = childParentSemanticsKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return modifier.then(childSemanticsNodeElement);
    }
}
