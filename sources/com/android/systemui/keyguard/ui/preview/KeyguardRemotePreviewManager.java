package com.android.systemui.keyguard.ui.preview;

import android.os.Handler;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRemotePreviewManager {
    public ArrayMap activePreviews;
    public CoroutineScope applicationScope;
    public Handler backgroundHandler;
    public CoroutineDispatcher mainDispatcher;
    public KeyguardPreviewFactory previewFactory;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager$preview$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardRemotePreviewManager) this.receiver).destroyObserver((PreviewLifecycleObserver) obj);
            return Unit.INSTANCE;
        }
    }

    public final void destroyObserver(PreviewLifecycleObserver previewLifecycleObserver) {
        Pair pair = null;
        if (!previewLifecycleObserver.isDestroyedOrDestroying) {
            if (Log.isLoggable("KeyguardRemotePreviewManager", 3)) {
                Log.d("KeyguardRemotePreviewManager", "Destroying " + previewLifecycleObserver);
            }
            previewLifecycleObserver.isDestroyedOrDestroying = true;
            KeyguardPreviewRenderer keyguardPreviewRenderer = previewLifecycleObserver.renderer;
            if (keyguardPreviewRenderer != null) {
                previewLifecycleObserver.renderer = null;
                previewLifecycleObserver.onDestroy = null;
                IBinder iBinder = previewLifecycleObserver.repository.hostToken;
                if (iBinder != null) {
                    iBinder.unlinkToDeath(previewLifecycleObserver, 0);
                }
                CoroutineTracingKt.launchTraced$default(previewLifecycleObserver.scope, null, previewLifecycleObserver.mainDispatcher, null, new PreviewLifecycleObserver$onDestroy$2$1(keyguardPreviewRenderer, null), 5);
                pair = previewLifecycleObserver.preview.id;
            }
        }
        if (pair == null || this.activePreviews.get(pair) != previewLifecycleObserver) {
            return;
        }
        this.activePreviews.remove(pair);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle preview(android.os.Bundle r14) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.preview.KeyguardRemotePreviewManager.preview(android.os.Bundle):android.os.Bundle");
    }
}
