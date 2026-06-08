package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TestTagKt {
    public static final Modifier testTag(Modifier modifier, String str) {
        TestTagElement testTagElement = new TestTagElement();
        testTagElement.tag = str;
        VarHandle.storeStoreFence();
        return modifier.then(testTagElement);
    }
}
