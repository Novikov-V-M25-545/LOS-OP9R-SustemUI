package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentActivity$$ExternalSyntheticLambda0 implements SavedStateRegistry.SavedStateProvider {
    public /* synthetic */ FragmentActivity f$0;

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle saveState() {
        FragmentManagerImpl supportFragmentManager;
        FragmentActivity fragmentActivity = this.f$0;
        do {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Lifecycle.State state = Lifecycle.State.DESTROYED;
        } while (FragmentActivity.markState(supportFragmentManager));
        fragmentActivity.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }
}
