package com.android.systemui.screenshot.scroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.Image;
import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureController {
    public Executor mBgExecutor;
    public volatile boolean mCancelled;
    public CallbackToFutureAdapter.Completer mCaptureCompleter;
    public ScrollCaptureClient mClient;
    public Context mContext;
    public CallbackToFutureAdapter.SafeFuture mEndFuture;
    public UiEventLogger mEventLogger;
    public boolean mFinishOnBoundary;
    public ImageTileSet mImageTileSet;
    public boolean mScrollingUp;
    public ScrollCaptureClient.SessionWrapper mSession;
    public CallbackToFutureAdapter.SafeFuture mSessionFuture;
    public CallbackToFutureAdapter.SafeFuture mTileFuture;
    public String mWindowOwner;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class LongScreenshot {
        public final ImageTileSet mImageTileSet;
        public final ScrollCaptureClient.SessionWrapper mSession;

        public LongScreenshot(ScrollCaptureClient.SessionWrapper sessionWrapper, ImageTileSet imageTileSet) {
            this.mSession = sessionWrapper;
            this.mImageTileSet = imageTileSet;
        }

        public int getBottom() {
            return this.mImageTileSet.mRegion.getBounds().bottom;
        }

        public Drawable getDrawable() {
            return this.mImageTileSet.getDrawable();
        }

        public int getHeight() {
            return this.mImageTileSet.getHeight();
        }

        public int getLeft() {
            return this.mImageTileSet.mRegion.getBounds().left;
        }

        public int getPageHeight() {
            return this.mSession.mBoundsInWindow.height();
        }

        public int getTop() {
            return this.mImageTileSet.mRegion.getBounds().top;
        }

        public int getWidth() {
            return this.mImageTileSet.mRegion.getBounds().width();
        }

        public void release() {
            this.mImageTileSet.clear();
            this.mSession.mReader.close();
        }

        public Bitmap toBitmap() {
            ImageTileSet imageTileSet = this.mImageTileSet;
            imageTileSet.getClass();
            Rect rect = new Rect(0, 0, imageTileSet.mRegion.getBounds().width(), imageTileSet.getHeight());
            if (imageTileSet.mTiles.isEmpty()) {
                return null;
            }
            RenderNode renderNode = new RenderNode("Bitmap Export");
            renderNode.setPosition(0, 0, rect.width(), rect.height());
            RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
            TiledImageDrawable drawable = imageTileSet.getDrawable();
            drawable.setBounds(rect);
            drawable.draw(recordingCanvasBeginRecording);
            renderNode.endRecording();
            return HardwareRenderer.createHardwareBitmap(renderNode, rect.width(), rect.height());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("LongScreenshot{l=");
            ImageTileSet imageTileSet = this.mImageTileSet;
            sb.append(imageTileSet.mRegion.getBounds().left);
            sb.append(", t=");
            sb.append(imageTileSet.mRegion.getBounds().top);
            sb.append(", r=");
            sb.append(imageTileSet.mRegion.getBounds().right);
            sb.append(", b=");
            sb.append(imageTileSet.mRegion.getBounds().bottom);
            sb.append(", w=");
            sb.append(imageTileSet.mRegion.getBounds().width());
            sb.append(", h=");
            sb.append(imageTileSet.getHeight());
            sb.append("}");
            return sb.toString();
        }
    }

    public final void finishCapture() {
        if (this.mImageTileSet.getHeight() > 0) {
            this.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_COMPLETED, 0, this.mWindowOwner);
        } else {
            this.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, this.mWindowOwner);
        }
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.mSession;
        sessionWrapper.getClass();
        Log.d("Screenshot", "end()");
        ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1(1);
        scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1.f$0 = sessionWrapper;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1);
        this.mEndFuture = future;
        ScrollCaptureController$$ExternalSyntheticLambda0 scrollCaptureController$$ExternalSyntheticLambda0 = new ScrollCaptureController$$ExternalSyntheticLambda0(2);
        scrollCaptureController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        future.delegate.addListener(scrollCaptureController$$ExternalSyntheticLambda0, this.mContext.getMainExecutor());
    }

    public float getTargetTopSizeRatio() {
        return 0.4f;
    }

    public final void onCaptureResult(ScrollCaptureClient.CaptureResult captureResult) {
        int i;
        int i2;
        int i3;
        ImageTileSet imageTileSet = this.mImageTileSet;
        boolean z = captureResult.captured.height() == 0;
        if (!z) {
            int size = ((ArrayList) imageTileSet.mTiles).size() + 1;
            this.mSession.getClass();
            if (size >= 30) {
                finishCapture();
                return;
            } else if (this.mScrollingUp && !this.mFinishOnBoundary) {
                if (captureResult.captured.height() + imageTileSet.getHeight() >= this.mSession.mTargetHeight * 0.4f) {
                    imageTileSet.clear();
                    this.mScrollingUp = false;
                }
            }
        } else if (this.mFinishOnBoundary) {
            finishCapture();
            return;
        } else {
            imageTileSet.clear();
            this.mFinishOnBoundary = true;
            this.mScrollingUp = !this.mScrollingUp;
        }
        if (!z) {
            Image image = captureResult.image;
            Rect rect = captureResult.captured;
            ImageTile imageTile = new ImageTile();
            Objects.requireNonNull(image, "image");
            imageTile.mImage = image;
            Objects.requireNonNull(rect);
            imageTile.mLocation = rect;
            Objects.requireNonNull(image.getHardwareBuffer(), "image must be a hardware image");
            VarHandle.storeStoreFence();
            imageTileSet.addTile(imageTile);
        }
        Region region = new Region();
        region.op(imageTileSet.mRegion.getBounds(), imageTileSet.mRegion, Region.Op.DIFFERENCE);
        Rect bounds = region.getBounds();
        if (!bounds.isEmpty()) {
            requestNextTile(bounds.top);
            return;
        }
        int height = imageTileSet.getHeight();
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.mSession;
        if (height >= sessionWrapper.mTargetHeight) {
            finishCapture();
            return;
        }
        if (z) {
            if (this.mScrollingUp) {
                i2 = captureResult.requested.top;
                i3 = sessionWrapper.mTileHeight;
                i = i2 - i3;
            } else {
                i = captureResult.requested.bottom;
            }
        } else if (this.mScrollingUp) {
            i2 = imageTileSet.mRegion.getBounds().top;
            i3 = this.mSession.mTileHeight;
            i = i2 - i3;
        } else {
            i = imageTileSet.mRegion.getBounds().bottom;
        }
        requestNextTile(i);
    }

    public final void requestNextTile(int i) {
        if (this.mCancelled) {
            Log.d("Screenshot", "requestNextTile: CANCELLED");
            return;
        }
        ScrollCaptureClient.SessionWrapper sessionWrapper = this.mSession;
        sessionWrapper.getClass();
        sessionWrapper.mRequestRect = new Rect(0, i, sessionWrapper.mTileWidth, sessionWrapper.mTileHeight + i);
        ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1(0);
        scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1.f$0 = sessionWrapper;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1);
        this.mTileFuture = future;
        ScrollCaptureController$$ExternalSyntheticLambda0 scrollCaptureController$$ExternalSyntheticLambda0 = new ScrollCaptureController$$ExternalSyntheticLambda0(1);
        scrollCaptureController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        future.delegate.addListener(scrollCaptureController$$ExternalSyntheticLambda0, this.mBgExecutor);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BitmapScreenshot extends LongScreenshot {
        public Bitmap mBitmap;
        public BitmapDrawable mBitmapDrawable;

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getBottom() {
            return this.mBitmap.getHeight();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final Drawable getDrawable() {
            return this.mBitmapDrawable;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getHeight() {
            return this.mBitmap.getHeight();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getLeft() {
            return 0;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getPageHeight() {
            return this.mBitmap.getHeight();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getTop() {
            return 0;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final int getWidth() {
            return this.mBitmap.getWidth();
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final Bitmap toBitmap() {
            return this.mBitmap;
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final String toString() {
            return "BitmapScrenshot{w=" + this.mBitmap.getWidth() + ", h=" + this.mBitmap.getHeight() + "}";
        }

        @Override // com.android.systemui.screenshot.scroll.ScrollCaptureController.LongScreenshot
        public final void release() {
        }
    }
}
