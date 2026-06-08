package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.ICancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import android.view.IScrollCaptureCallbacks;
import android.view.IScrollCaptureConnection;
import android.view.IWindowManager;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureClient {
    static final int MATCH_ANY_TASK = -1;
    public Executor mBgExecutor;
    public IBinder mHostWindowToken;
    public IWindowManager mWindowManagerService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CaptureResult {
        public Rect captured;
        public Image image;
        public Rect requested;

        public final String toString() {
            return "CaptureResult{requested=" + this.requested + " (" + this.requested.width() + "x" + this.requested.height() + "), captured=" + this.captured + " (" + this.captured.width() + "x" + this.captured.height() + "), image=" + this.image + '}';
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SessionWrapper extends IScrollCaptureCallbacks.Stub implements IBinder.DeathRecipient, ImageReader.OnImageAvailableListener {
        public Rect mBoundsInWindow;
        public ICancellationSignal mCancellationSignal;
        public Rect mCapturedArea;
        public Image mCapturedImage;
        public IScrollCaptureConnection mConnection;
        public CallbackToFutureAdapter.Completer mEndCompleter;
        public Object mLock;
        public ImageReader mReader;
        public Rect mRequestRect;
        public CallbackToFutureAdapter.Completer mStartCompleter;
        public boolean mStarted;
        public int mTargetHeight;
        public int mTileHeight;
        public CallbackToFutureAdapter.Completer mTileRequestCompleter;
        public int mTileWidth;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.d("Screenshot", "binderDied! The target process just crashed :-(");
            this.mConnection = null;
            CallbackToFutureAdapter.Completer completer = this.mStartCompleter;
            if (completer != null) {
                completer.setException(new DeadObjectException("The remote process died"));
            }
            CallbackToFutureAdapter.Completer completer2 = this.mTileRequestCompleter;
            if (completer2 != null) {
                completer2.setException(new DeadObjectException("The remote process died"));
            }
            CallbackToFutureAdapter.Completer completer3 = this.mEndCompleter;
            if (completer3 != null) {
                completer3.setException(new DeadObjectException("The remote process died"));
            }
        }

        public final void completeCaptureRequest() {
            Image image = this.mCapturedImage;
            Rect rect = this.mRequestRect;
            Rect rect2 = this.mCapturedArea;
            CaptureResult captureResult = new CaptureResult();
            captureResult.image = image;
            captureResult.requested = rect;
            captureResult.captured = rect2;
            VarHandle.storeStoreFence();
            this.mCapturedImage = null;
            this.mRequestRect = null;
            this.mCapturedArea = null;
            this.mTileRequestCompleter.set(captureResult);
        }

        public final void onCaptureEnded() {
            try {
                this.mConnection.close();
            } catch (RemoteException unused) {
            }
            this.mConnection = null;
            this.mEndCompleter.set(null);
        }

        public final void onCaptureStarted() {
            Log.d("Screenshot", "onCaptureStarted");
            this.mStartCompleter.set(this);
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            synchronized (this.mLock) {
                try {
                    Image image = this.mCapturedImage;
                    if (image != null) {
                        image.close();
                    }
                    this.mCapturedImage = this.mReader.acquireLatestImage();
                    if (this.mCapturedArea != null) {
                        completeCaptureRequest();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void onImageRequestCompleted(int i, Rect rect) {
            synchronized (this.mLock) {
                try {
                    this.mCapturedArea = rect;
                    if (this.mCapturedImage != null || rect == null || rect.isEmpty()) {
                        completeCaptureRequest();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
