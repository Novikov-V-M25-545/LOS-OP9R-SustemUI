package androidx.fragment.app;

import androidx.activity.contextaware.OnContextAvailableListener;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentActivity$$ExternalSyntheticLambda3 implements OnContextAvailableListener {
    public /* synthetic */ FragmentActivity f$0;

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable() {
        FragmentActivity.HostCallbacks hostCallbacks = this.f$0.mFragments.mHost;
        hostCallbacks.fragmentManager.attachController(hostCallbacks, hostCallbacks, null);
    }
}
