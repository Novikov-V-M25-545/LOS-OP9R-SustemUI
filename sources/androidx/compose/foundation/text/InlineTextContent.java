package androidx.compose.foundation.text;

import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.ui.text.Placeholder;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InlineTextContent {
    public final Function3 children;
    public final Placeholder placeholder;

    public InlineTextContent(Placeholder placeholder, ComposableLambda composableLambda) {
        this.placeholder = placeholder;
        this.children = composableLambda;
    }
}
