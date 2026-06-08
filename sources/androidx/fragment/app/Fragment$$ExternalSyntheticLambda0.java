package androidx.fragment.app;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Fragment$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Fragment f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment = this.f$0;
        FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.mViewLifecycleOwner;
        fragmentViewLifecycleOwner.mSavedStateRegistryController.performRestore(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }
}
