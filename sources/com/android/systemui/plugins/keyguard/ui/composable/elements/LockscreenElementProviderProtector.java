package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.util.Log;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LockscreenElementProviderProtector implements LockscreenElementProvider, PluginWrapper {
    private static final String CLASS = "LockscreenElementProvider";
    private static final String TAG = "LockscreenElementProviderProtector";
    private boolean mHasError = false;
    private LockscreenElementProvider mInstance;
    private ProtectedPluginListener mListener;

    private LockscreenElementProviderProtector(LockscreenElementProvider lockscreenElementProvider, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = lockscreenElementProvider;
        this.mListener = protectedPluginListener;
    }

    public static LockscreenElementProviderProtector protect(LockscreenElementProvider lockscreenElementProvider, ProtectedPluginListener protectedPluginListener) {
        return lockscreenElementProvider instanceof LockscreenElementProviderProtector ? (LockscreenElementProviderProtector) lockscreenElementProvider : new LockscreenElementProviderProtector(lockscreenElementProvider, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List getElements() {
        if (this.mHasError) {
            return new ArrayList();
        }
        try {
            List elements = this.mInstance.getElements();
            ArrayList arrayList = new ArrayList();
            Iterator it = elements.iterator();
            while (it.hasNext()) {
                arrayList.add(BaseLockscreenElementProtector.protect((BaseLockscreenElement) it.next(), this.mListener));
            }
            return arrayList;
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getElements", e);
            this.mHasError = this.mListener.onFail(CLASS, "getElements", e);
            return new ArrayList();
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getElements", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getElements", e2);
            return new ArrayList();
        }
    }

    public String toString() {
        return String.format("LockscreenElementProviderProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    @Override // com.android.systemui.plugins.PluginWrapper
    public LockscreenElementProvider getPlugin() {
        return this.mInstance;
    }
}
