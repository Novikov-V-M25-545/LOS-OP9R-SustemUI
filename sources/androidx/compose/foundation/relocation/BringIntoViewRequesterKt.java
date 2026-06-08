package androidx.compose.foundation.relocation;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: loaded from: classes.dex */
public abstract class BringIntoViewRequesterKt {
    public static final Modifier bringIntoViewRequester(Modifier modifier, BringIntoViewRequester bringIntoViewRequester) {
        BringIntoViewRequesterElement bringIntoViewRequesterElement = new BringIntoViewRequesterElement();
        bringIntoViewRequesterElement.requester = bringIntoViewRequester;
        VarHandle.storeStoreFence();
        return modifier.then(bringIntoViewRequesterElement);
    }
}
