package androidx.fragment.app;

import android.util.Log;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarDelegate;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarDelegate$1$$ExternalSyntheticLambda0;
import com.android.settingslib.widget.SettingsThemeHelper;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentLifecycleCallbacksDispatcher {
    public FragmentManagerImpl fragmentManager;
    public CopyOnWriteArrayList lifecycleCallbacks;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FragmentLifecycleCallbacksHolder {
        public CollapsingToolbarDelegate.AnonymousClass1 callback;
    }

    public final void dispatchOnFragmentActivityCreated(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentActivityCreated(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = this.fragmentManager;
        FragmentActivity fragmentActivity = fragmentManagerImpl.mHost.context;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentAttached(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentCreated(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentCreated(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentDestroyed(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDestroyed(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentDetached(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDetached(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentPaused(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPaused(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentPreAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = this.fragmentManager;
        FragmentActivity fragmentActivity = fragmentManagerImpl.mHost.context;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreAttached(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentPreCreated(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreCreated(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentResumed(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentResumed(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentSaveInstanceState(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentSaveInstanceState(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentStarted(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStarted(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentStopped(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStopped(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }

    public final void dispatchOnFragmentViewCreated(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = this.fragmentManager;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewCreated(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
                if (SettingsThemeHelper.isExpressiveTheme(anonymousClass1.val$activity) && fragmentManagerImpl.getBackStackEntryCount() > 0) {
                    AppBarLayout appBarLayout = anonymousClass1.this$0.mAppBarLayout;
                    if (appBarLayout != null) {
                        CollapsingToolbarDelegate$1$$ExternalSyntheticLambda0 collapsingToolbarDelegate$1$$ExternalSyntheticLambda0 = new CollapsingToolbarDelegate$1$$ExternalSyntheticLambda0();
                        collapsingToolbarDelegate$1$$ExternalSyntheticLambda0.f$0 = appBarLayout;
                        VarHandle.storeStoreFence();
                        appBarLayout.post(collapsingToolbarDelegate$1$$ExternalSyntheticLambda0);
                    } else {
                        Log.e("CTBdelegate", "AppBarLayout is null, can't collapse toolbar.");
                    }
                }
            }
        }
    }

    public final void dispatchOnFragmentViewDestroyed(boolean z) {
        Fragment fragment = this.fragmentManager.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewDestroyed(true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.lifecycleCallbacks) {
            if (z) {
                fragmentLifecycleCallbacksHolder.getClass();
            } else {
                CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = fragmentLifecycleCallbacksHolder.callback;
            }
        }
    }
}
