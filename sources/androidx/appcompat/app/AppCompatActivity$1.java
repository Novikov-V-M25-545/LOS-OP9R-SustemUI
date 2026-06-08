package androidx.appcompat.app;

import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.slice.compat.SlicePermissionActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatActivity$1 implements SavedStateRegistry.SavedStateProvider {
    public /* synthetic */ SlicePermissionActivity this$0;

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        this.this$0.getDelegate().getClass();
        return bundle;
    }
}
