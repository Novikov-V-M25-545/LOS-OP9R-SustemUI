package com.android.systemui.plugins.keyguard.ui.composable.elements;

import android.content.Context;
import android.util.Log;
import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MovableLockscreenElementProtector implements MovableLockscreenElement, PluginWrapper {
    private static final String CLASS = "MovableLockscreenElement";
    private static final String TAG = "MovableLockscreenElementProtector";
    private boolean mHasError = false;
    private MovableLockscreenElement mInstance;
    private ProtectedPluginListener mListener;

    private MovableLockscreenElementProtector(MovableLockscreenElement movableLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        this.mInstance = movableLockscreenElement;
        this.mListener = protectedPluginListener;
    }

    public static MovableLockscreenElementProtector protect(MovableLockscreenElement movableLockscreenElement, ProtectedPluginListener protectedPluginListener) {
        return movableLockscreenElement instanceof MovableLockscreenElementProtector ? (MovableLockscreenElementProtector) movableLockscreenElement : new MovableLockscreenElementProtector(movableLockscreenElement, protectedPluginListener);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
    public void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) throws Exception {
        if (this.mHasError) {
            return;
        }
        try {
            this.mInstance.LockscreenElement(lockscreenScope, composer, i);
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e);
            this.mHasError = this.mListener.onFail(CLASS, "LockscreenElement", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: LockscreenElement", e2);
            this.mHasError = this.mListener.onFail(CLASS, "LockscreenElement", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    public Context getContext() throws Exception {
        try {
            return this.mInstance.getContext();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getContext", e);
            this.mHasError = this.mListener.onFail(CLASS, "getContext", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getContext", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getContext", e2);
            throw e2;
        }
    }

    public String toString() {
        return String.format("MovableLockscreenElementProtector[%s]@%h", this.mInstance, Integer.valueOf(hashCode()));
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
    public MovableElementKey getKey() throws Exception {
        try {
            return this.mInstance.getKey();
        } catch (Exception e) {
            Log.wtf(CLASS, "Failed to execute: getKey", e);
            this.mHasError = this.mListener.onFail(CLASS, "getKey", e);
            throw e;
        } catch (LinkageError e2) {
            Log.wtf(CLASS, "Failed to execute: getKey", e2);
            this.mHasError = this.mListener.onFail(CLASS, "getKey", e2);
            throw e2;
        }
    }

    @Override // com.android.systemui.plugins.PluginWrapper
    public MovableLockscreenElement getPlugin() {
        return this.mInstance;
    }
}
