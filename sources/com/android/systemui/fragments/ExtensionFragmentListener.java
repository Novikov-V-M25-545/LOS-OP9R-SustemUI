package com.android.systemui.fragments;

import android.app.Fragment;
import android.content.Context;
import android.util.Log;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.plugins.FragmentBase;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtensionFragmentListener implements Consumer {
    public ExtensionControllerImpl.ExtensionImpl mExtension;
    public FragmentHostManager mFragmentHostManager;
    public String mOldClass;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FragmentBase fragmentBase = (FragmentBase) obj;
        if (Fragment.class.isInstance(fragmentBase)) {
            FragmentHostManager.ExtensionFragmentManager extensionFragmentManager = this.mFragmentHostManager.mPlugins;
            String str = this.mOldClass;
            String name = fragmentBase.getClass().getName();
            ExtensionControllerImpl.ExtensionImpl extensionImpl = this.mExtension;
            Context context = extensionImpl.mPluginContext;
            if (context == null) {
                context = extensionImpl.this$0.mDefaultContext;
            }
            FragmentHostManager fragmentHostManager = extensionFragmentManager.this$0;
            if (str != null) {
                extensionFragmentManager.mExtensionLookup.remove(str);
            }
            extensionFragmentManager.mExtensionLookup.put(name, context);
            fragmentHostManager.mFragments.getFragmentManager().beginTransaction().replace(R.id.qs_frame, extensionFragmentManager.instantiate(context, name, null), QS.TAG).commit();
            fragmentHostManager.reloadFragments();
            this.mOldClass = fragmentBase.getClass().getName();
        } else {
            Log.e("ExtensionFragmentListener", fragmentBase.getClass().getName().concat(" must be a Fragment"));
        }
        ExtensionControllerImpl.ExtensionImpl extensionImpl2 = this.mExtension;
        Object obj2 = extensionImpl2.mItem;
        if (obj2 != null) {
            extensionImpl2.this$0.mLeakDetector.trackGarbage(obj2);
        }
        extensionImpl2.mItem = null;
    }
}
