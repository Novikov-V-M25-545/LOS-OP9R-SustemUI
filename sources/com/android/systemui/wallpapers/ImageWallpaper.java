package com.android.systemui.wallpapers;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Trace;
import android.service.wallpaper.WallpaperService;
import android.util.ArraySet;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ImageWallpaper extends WallpaperService {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final DelayableExecutor mLongExecutor;
    public volatile int mPages = 1;
    public boolean mPagesComputed = false;
    public final UserTracker mUserTracker;
    public final WindowManagerProvider mWindowManagerProvider;
    public HandlerThread mWorker;

    public ImageWallpaper(DelayableExecutor delayableExecutor, UserTracker userTracker, WindowManagerProvider windowManagerProvider) {
        this.mLongExecutor = delayableExecutor;
        this.mUserTracker = userTracker;
        this.mWindowManagerProvider = windowManagerProvider;
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("ImageWallpaper");
        this.mWorker = handlerThread;
        handlerThread.start();
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new CanvasEngine();
    }

    public final Looper onProvideEngineLooper() {
        HandlerThread handlerThread = this.mWorker;
        return handlerThread != null ? handlerThread.getLooper() : super.onProvideEngineLooper();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CanvasEngine extends WallpaperService.Engine implements DisplayManager.DisplayListener {
        static final int MIN_SURFACE_HEIGHT = 128;
        static final int MIN_SURFACE_WIDTH = 128;
        public Bitmap mBitmap;
        public int mBitmapUsages;
        public final ImageWallpaperColorExtractor mColorExtractor;
        public boolean mDrawn;
        public final Object mLock;
        public SurfaceHolder mSurfaceHolder;
        public final Object mSurfaceLock;
        public WallpaperManager mWallpaperManager;
        public boolean mWideColorGamut;

        /* JADX INFO: renamed from: com.android.systemui.wallpapers.ImageWallpaper$CanvasEngine$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 {
            public /* synthetic */ CanvasEngine this$1;
        }

        public CanvasEngine() {
            super(ImageWallpaper.this);
            this.mDrawn = false;
            this.mWideColorGamut = false;
            this.mBitmapUsages = 0;
            Object obj = new Object();
            this.mLock = obj;
            this.mSurfaceLock = new Object();
            setFixedSizeAllowed(true);
            setShowForAllUsers(true);
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = new ImageWallpaperColorExtractor();
            imageWallpaperColorExtractor.mDisplayWidth = -1;
            imageWallpaperColorExtractor.mDisplayHeight = -1;
            imageWallpaperColorExtractor.mPages = -1;
            imageWallpaperColorExtractor.mBitmapWidth = -1;
            imageWallpaperColorExtractor.mBitmapHeight = -1;
            imageWallpaperColorExtractor.mPendingRegions = new ArrayList();
            imageWallpaperColorExtractor.mProcessedRegions = new ArraySet();
            imageWallpaperColorExtractor.mWallpaperDimAmount = 0.0f;
            imageWallpaperColorExtractor.mRecomputeColors = false;
            imageWallpaperColorExtractor.mLongExecutor = delayableExecutor;
            imageWallpaperColorExtractor.mLock = obj;
            imageWallpaperColorExtractor.mColorExtractorCallback = anonymousClass1;
            VarHandle.storeStoreFence();
            this.mColorExtractor = imageWallpaperColorExtractor;
            if (ImageWallpaper.this.mPagesComputed) {
                int i = ImageWallpaper.this.mPages;
                ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 imageWallpaperColorExtractor$$ExternalSyntheticLambda7 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda7();
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$0 = imageWallpaperColorExtractor;
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$1 = i;
                VarHandle.storeStoreFence();
                delayableExecutor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda7);
            }
        }

        public final void addLocalColorsAreas(List list) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            imageWallpaperColorExtractor.getClass();
            if (list.size() <= 0) {
                Log.w("ImageWallpaperColorExtractor", "Attempt to add colors with an empty list");
                return;
            }
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(0);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:51:0x011e, code lost:
        
            r7 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
        
            throw r7;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void drawFrameInternal() {
            /*
                Method dump skipped, instruction units count: 331
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.ImageWallpaper.CanvasEngine.drawFrameInternal():void");
        }

        public void drawFrameOnCanvas(Bitmap bitmap) {
            Canvas canvasLockHardwareWideColorGamutCanvas;
            Trace.beginSection("ImageWallpaper.CanvasEngine#drawFrame");
            Surface surface = this.mSurfaceHolder.getSurface();
            try {
                canvasLockHardwareWideColorGamutCanvas = this.mWideColorGamut ? surface.lockHardwareWideColorGamutCanvas() : surface.lockHardwareCanvas();
            } catch (IllegalStateException e) {
                int i = ImageWallpaper.$r8$clinit;
                Log.w("ImageWallpaper", "Unable to lock canvas", e);
                canvasLockHardwareWideColorGamutCanvas = null;
            }
            if (canvasLockHardwareWideColorGamutCanvas != null) {
                try {
                    canvasLockHardwareWideColorGamutCanvas.drawBitmap(bitmap, (Rect) null, this.mSurfaceHolder.getSurfaceFrame(), (Paint) null);
                    this.mDrawn = true;
                } finally {
                    surface.unlockCanvasAndPost(canvasLockHardwareWideColorGamutCanvas);
                }
            }
            Trace.endSection();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            String str2;
            super.dump(str, fileDescriptor, printWriter, strArr);
            printWriter.print(str);
            printWriter.print("Engine=");
            printWriter.println(this);
            printWriter.print(str);
            printWriter.print("valid surface=");
            String str3 = "null";
            printWriter.println((getSurfaceHolder() == null || getSurfaceHolder().getSurface() == null) ? "null" : Boolean.valueOf(getSurfaceHolder().getSurface().isValid()));
            printWriter.print(str);
            printWriter.print("surface frame=");
            printWriter.println(getSurfaceHolder() != null ? getSurfaceHolder().getSurfaceFrame() : "null");
            printWriter.print(str);
            printWriter.print("bitmap=");
            Bitmap bitmap = this.mBitmap;
            if (bitmap == null) {
                str2 = "null";
            } else if (bitmap.isRecycled()) {
                str2 = "recycled";
            } else {
                str2 = this.mBitmap.getWidth() + "x" + this.mBitmap.getHeight();
            }
            printWriter.println(str2);
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            imageWallpaperColorExtractor.getClass();
            printWriter.print(str);
            printWriter.print("display=");
            printWriter.println(imageWallpaperColorExtractor.mDisplayWidth + "x" + imageWallpaperColorExtractor.mDisplayHeight);
            printWriter.print(str);
            printWriter.print("mPages=");
            printWriter.println(imageWallpaperColorExtractor.mPages);
            printWriter.print(str);
            printWriter.print("bitmap dimensions=");
            printWriter.println(imageWallpaperColorExtractor.mBitmapWidth + "x" + imageWallpaperColorExtractor.mBitmapHeight);
            printWriter.print(str);
            printWriter.print("bitmap=");
            Bitmap bitmap2 = imageWallpaperColorExtractor.mMiniBitmap;
            if (bitmap2 != null) {
                if (bitmap2.isRecycled()) {
                    str3 = "recycled";
                } else {
                    str3 = imageWallpaperColorExtractor.mMiniBitmap.getWidth() + "x" + imageWallpaperColorExtractor.mMiniBitmap.getHeight();
                }
            }
            printWriter.println(str3);
            printWriter.print(str);
            printWriter.print("PendingRegions size=");
            printWriter.print(((ArrayList) imageWallpaperColorExtractor.mPendingRegions).size());
            printWriter.print(str);
            printWriter.print("ProcessedRegions size=");
            printWriter.print(((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).size());
        }

        public final void getDisplaySizeAndUpdateColorExtractor() {
            WindowManagerProvider windowManagerProvider = ImageWallpaper.this.mWindowManagerProvider;
            Context displayContext = getDisplayContext();
            ((WindowManagerProviderImpl) windowManagerProvider).getClass();
            Rect bounds = WindowManagerUtils.getWindowManager(displayContext).getCurrentWindowMetrics().getBounds();
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda2 imageWallpaperColorExtractor$$ExternalSyntheticLambda2 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda2();
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$1 = iWidth;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$2 = iHeight;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda2);
        }

        public boolean isBitmapLoaded() {
            Bitmap bitmap = this.mBitmap;
            return (bitmap == null || bitmap.isRecycled()) ? false : true;
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final WallpaperColors onComputeColors() {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 imageWallpaperColorExtractor$$ExternalSyntheticLambda1 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(0);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda1.f$0 = imageWallpaperColorExtractor;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda1);
            return imageWallpaperColorExtractor.mWallpaperColors;
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onCreate(SurfaceHolder surfaceHolder) {
            Trace.beginSection("ImageWallpaper.CanvasEngine#onCreate");
            WallpaperManager wallpaperManager = (WallpaperManager) getDisplayContext().getSystemService(WallpaperManager.class);
            this.mWallpaperManager = wallpaperManager;
            this.mSurfaceHolder = surfaceHolder;
            Rect rectPeekBitmapDimensionsAsUser = wallpaperManager.peekBitmapDimensionsAsUser(getWallpaperFlags() != 2 ? 1 : 2, true, ((UserTrackerImpl) ImageWallpaper.this.mUserTracker).getUserId());
            this.mSurfaceHolder.setFixedSize(Math.max(128, rectPeekBitmapDimensionsAsUser.width()), Math.max(128, rectPeekBitmapDimensionsAsUser.height()));
            ((DisplayManager) getDisplayContext().getSystemService(DisplayManager.class)).registerDisplayListener(this, null);
            getDisplaySizeAndUpdateColorExtractor();
            Trace.endSection();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onDestroy() {
            DisplayManager displayManager;
            Context displayContext = getDisplayContext();
            if (displayContext != null && (displayManager = (DisplayManager) displayContext.getSystemService(DisplayManager.class)) != null) {
                displayManager.unregisterDisplayListener(this);
            }
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 imageWallpaperColorExtractor$$ExternalSyntheticLambda1 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(1);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda1.f$0 = imageWallpaperColorExtractor;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda1);
        }

        public final void onDimAmountChanged(float f) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda4 imageWallpaperColorExtractor$$ExternalSyntheticLambda4 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda4();
            imageWallpaperColorExtractor$$ExternalSyntheticLambda4.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda4.f$1 = f;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda4);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            Trace.beginSection("ImageWallpaper.CanvasEngine#onDisplayChanged");
            try {
                if (i == getDisplayContext().getDisplayId()) {
                    getDisplaySizeAndUpdateColorExtractor();
                }
            } finally {
                Trace.endSection();
            }
        }

        public void onMiniBitmapUpdated() {
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 = new ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(0);
            imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onOffsetsChanged(float f, float f2, float f3, float f4, int i, int i2) {
            int iRound = (f3 <= 0.0f || f3 > 1.0f) ? 1 : Math.round(1.0f / f3) + 1;
            if (iRound == ImageWallpaper.this.mPages && ImageWallpaper.this.mPagesComputed) {
                return;
            }
            ImageWallpaper.this.mPages = iRound;
            ImageWallpaper imageWallpaper = ImageWallpaper.this;
            imageWallpaper.mPagesComputed = true;
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            int i3 = imageWallpaper.mPages;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 imageWallpaperColorExtractor$$ExternalSyntheticLambda7 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda7();
            imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$1 = i3;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda7);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            synchronized (this.mSurfaceLock) {
                this.mSurfaceHolder = null;
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 = new ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(1);
            imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0);
        }

        public void recomputeColorExtractorMiniBitmap() {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Bitmap bitmap = this.mBitmap;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(2);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = bitmap;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        public final void removeLocalColorsAreas(List list) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(1);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        public final boolean shouldWaitForEngineShown() {
            return true;
        }

        public final boolean shouldZoomOutWallpaper() {
            return true;
        }

        public final boolean supportsLocalColorExtraction() {
            return true;
        }

        public final void unloadBitmapIfNotUsedInternal() {
            int i = this.mBitmapUsages - 1;
            this.mBitmapUsages = i;
            if (i <= 0) {
                this.mBitmapUsages = 0;
                Trace.beginSection("ImageWallpaper.CanvasEngine#unloadBitmap");
                Bitmap bitmap = this.mBitmap;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.mBitmap = null;
                synchronized (this.mSurfaceLock) {
                    try {
                        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                        if (surfaceHolder != null) {
                            surfaceHolder.getSurface().hwuiDestroy();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mWallpaperManager.forgetLoadedWallpaper();
                Trace.endSection();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }
    }
}
