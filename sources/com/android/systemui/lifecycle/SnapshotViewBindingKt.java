package com.android.systemui.lifecycle;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotViewBindingKt {
    public static final SnapshotViewBindingRoot access$getBindingRoot(View view) {
        Looper looper;
        Object tag = view.getTag(R.id.snapshot_view_binding_root);
        SnapshotViewBindingRoot snapshotViewBindingRoot = tag instanceof SnapshotViewBindingRoot ? (SnapshotViewBindingRoot) tag : null;
        if (snapshotViewBindingRoot != null) {
            return snapshotViewBindingRoot;
        }
        Handler handler = view.getHandler();
        if (handler == null || (looper = handler.getLooper()) == null) {
            throw new IllegalStateException((view + " is not attached to a window").toString());
        }
        Handler handlerCreateAsync = Handler.createAsync(looper);
        Choreographer choreographer = Choreographer.getInstance();
        SnapshotViewBindingRoot snapshotViewBindingRoot2 = new SnapshotViewBindingRoot();
        snapshotViewBindingRoot2.handler = handlerCreateAsync;
        snapshotViewBindingRoot2.choreographer = choreographer;
        SnapshotViewBindingRoot$$ExternalSyntheticLambda0 snapshotViewBindingRoot$$ExternalSyntheticLambda0 = new SnapshotViewBindingRoot$$ExternalSyntheticLambda0(0);
        snapshotViewBindingRoot$$ExternalSyntheticLambda0.f$0 = snapshotViewBindingRoot2;
        VarHandle.storeStoreFence();
        SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(snapshotViewBindingRoot$$ExternalSyntheticLambda0);
        snapshotViewBindingRoot2.observer = snapshotStateObserver;
        snapshotViewBindingRoot2.invalidatedBindings = new MutableScatterSet();
        SnapshotViewBindingRoot$$ExternalSyntheticLambda0 snapshotViewBindingRoot$$ExternalSyntheticLambda02 = new SnapshotViewBindingRoot$$ExternalSyntheticLambda0(1);
        snapshotViewBindingRoot$$ExternalSyntheticLambda02.f$0 = snapshotViewBindingRoot2;
        VarHandle.storeStoreFence();
        snapshotViewBindingRoot2.onBindingChanged = snapshotViewBindingRoot$$ExternalSyntheticLambda02;
        SnapshotViewBindingRoot$frameCallback$1 snapshotViewBindingRoot$frameCallback$1 = new SnapshotViewBindingRoot$frameCallback$1();
        snapshotViewBindingRoot$frameCallback$1.this$0 = snapshotViewBindingRoot2;
        VarHandle.storeStoreFence();
        snapshotViewBindingRoot2.frameCallback = snapshotViewBindingRoot$frameCallback$1;
        VarHandle.storeStoreFence();
        view.setTag(R.id.snapshot_view_binding_root, snapshotViewBindingRoot2);
        SnapshotViewBindingKt$bindingRoot$1 snapshotViewBindingKt$bindingRoot$1 = new SnapshotViewBindingKt$bindingRoot$1();
        snapshotViewBindingKt$bindingRoot$1.$newRoot = snapshotViewBindingRoot2;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(snapshotViewBindingKt$bindingRoot$1);
        if (view.isAttachedToWindow()) {
            snapshotStateObserver.start();
        }
        return snapshotViewBindingRoot2;
    }

    public static void setSnapshotBinding$default(View view, Function0 function0) {
        SnapshotViewBindingKt$$ExternalSyntheticLambda0 snapshotViewBindingKt$$ExternalSyntheticLambda0 = new SnapshotViewBindingKt$$ExternalSyntheticLambda0();
        Object tag = view.getTag(R.id.snapshot_view_binding);
        View.OnAttachStateChangeListener onAttachStateChangeListener = tag instanceof SnapshotViewBinding ? (SnapshotViewBinding) tag : null;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            if (view.isAttachedToWindow()) {
                onAttachStateChangeListener.onViewDetachedFromWindow(view);
            }
        }
        SnapshotViewBinding snapshotViewBinding = new SnapshotViewBinding();
        snapshotViewBinding.performBind = function0;
        snapshotViewBinding.onError = snapshotViewBindingKt$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        view.setTag(R.id.snapshot_view_binding, snapshotViewBinding);
        view.addOnAttachStateChangeListener(snapshotViewBinding);
        if (view.isAttachedToWindow()) {
            snapshotViewBinding.onViewAttachedToWindow(view);
        }
    }
}
