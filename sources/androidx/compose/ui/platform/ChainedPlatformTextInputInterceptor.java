package androidx.compose.ui.platform;

import androidx.compose.ui.node.Owner;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ChainedPlatformTextInputInterceptor {
    public abstract void textInputSession(Owner owner, Function2 function2, ContinuationImpl continuationImpl);
}
