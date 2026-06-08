package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewFactoryHolder extends AndroidViewHolder {
    public Function1 releaseBlock;
    public Function1 resetBlock;
    public SaveableStateRegistryImpl.AnonymousClass3 savableRegistryEntry;
    public View typedView;
    public Function1 updateBlock;
}
