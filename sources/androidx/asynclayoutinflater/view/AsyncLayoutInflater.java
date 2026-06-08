package androidx.asynclayoutinflater.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Pools$SynchronizedPool;
import com.android.keyguard.KeyguardSecurityViewFlipperController$$ExternalSyntheticLambda0;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncLayoutInflater {
    public Handler mHandler;
    public AnonymousClass1 mHandlerCallback;
    public InflateThread mInflateThread;
    public BasicInflater mInflater;

    /* JADX INFO: renamed from: androidx.asynclayoutinflater.view.AsyncLayoutInflater$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Handler.Callback {
        public /* synthetic */ AsyncLayoutInflater this$0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0366 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r3v17, types: [com.android.keyguard.KeyguardSecurityViewFlipperController$OnViewInflatedCallback] */
        /* JADX WARN: Type inference failed for: r6v10, types: [com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardPasswordViewController] */
        /* JADX WARN: Type inference failed for: r6v12, types: [com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        @Override // android.os.Handler.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean handleMessage(android.os.Message r30) {
            /*
                Method dump skipped, instruction units count: 1011
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.asynclayoutinflater.view.AsyncLayoutInflater.AnonymousClass1.handleMessage(android.os.Message):boolean");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BasicInflater extends LayoutInflater {
        public static final String[] sClassPrefixList = {"android.widget.", "android.webkit.", "android.app."};

        public BasicInflater(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public final LayoutInflater cloneInContext(Context context) {
            return new BasicInflater(context);
        }

        @Override // android.view.LayoutInflater
        public final View onCreateView(String str, AttributeSet attributeSet) {
            View viewCreateView;
            String[] strArr = sClassPrefixList;
            for (int i = 0; i < 3; i++) {
                try {
                    viewCreateView = createView(str, strArr[i], attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (viewCreateView != null) {
                    return viewCreateView;
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InflateRequest {
        public KeyguardSecurityViewFlipperController$$ExternalSyntheticLambda0 callback;
        public Handler mHandler;
        public BasicInflater mInflater;
        public ViewGroup parent;
        public int resid;
        public View view;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InflateThread extends Thread {
        public static final InflateThread sInstance;
        public ArrayBlockingQueue mQueue;
        public Pools$SynchronizedPool mRequestPool;

        static {
            InflateThread inflateThread = new InflateThread();
            inflateThread.mQueue = new ArrayBlockingQueue(10);
            inflateThread.mRequestPool = new Pools$SynchronizedPool(10);
            sInstance = inflateThread;
            inflateThread.setName("AsyncLayoutInflator");
            inflateThread.start();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    InflateRequest inflateRequest = (InflateRequest) this.mQueue.take();
                    try {
                        inflateRequest.view = inflateRequest.mInflater.inflate(inflateRequest.resid, inflateRequest.parent, false);
                    } catch (RuntimeException e) {
                        Log.w("AsyncLayoutInflater", "Failed to inflate resource in the background! Retrying on the UI thread", e);
                    }
                    View view = inflateRequest.view;
                    Message.obtain(inflateRequest.mHandler, 0, inflateRequest).sendToTarget();
                } catch (InterruptedException e2) {
                    Log.w("AsyncLayoutInflater", e2);
                }
            }
        }
    }
}
