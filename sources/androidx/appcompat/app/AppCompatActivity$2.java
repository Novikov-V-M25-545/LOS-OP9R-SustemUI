package androidx.appcompat.app;

import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.slice.compat.SlicePermissionActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppCompatActivity$2 implements OnContextAvailableListener {
    public /* synthetic */ SlicePermissionActivity this$0;

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable() {
        SlicePermissionActivity slicePermissionActivity = this.this$0;
        AppCompatDelegate delegate = slicePermissionActivity.getDelegate();
        delegate.installViewFactory();
        slicePermissionActivity.savedStateRegistryController.savedStateRegistry.consumeRestoredStateForKey("androidx:appcompat");
        delegate.onCreate();
    }
}
