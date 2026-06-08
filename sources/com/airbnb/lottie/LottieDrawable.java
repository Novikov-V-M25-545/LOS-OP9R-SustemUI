package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.LottieThreadFactory;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final List ALLOWED_REDUCED_MOTION_MARKERS = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final Executor setProgressExecutor = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new LottieThreadFactory());
    public int alpha;
    public final LottieValueAnimator animator;
    public AsyncUpdates asyncUpdates;
    public Rect canvasClipBounds;
    public RectF canvasClipBoundsRectF;
    public boolean clipTextToBoundingBox;
    public boolean clipToCompositionBounds;
    public LottieComposition composition;
    public CompositionLayer compositionLayer;
    public String defaultFontFileExtension;
    public FontAssetManager fontAssetManager;
    public Map fontMap;
    public boolean ignoreSystemAnimationsDisabled;
    public ImageAssetManager imageAssetManager;
    public String imageAssetsFolder;
    public boolean isApplyingOpacityToLayersEnabled;
    public boolean isDirty;
    public float lastDrawnProgress;
    public final ArrayList lazyCompositionTasks;
    public final LottieFeatureFlags lottieFeatureFlags;
    public boolean maintainOriginalImageBounds;
    public OnVisibleAction onVisibleAction;
    public boolean outlineMasksAndMattes;
    public boolean performanceTrackingEnabled;
    public final LottieDrawable$$ExternalSyntheticLambda5 progressUpdateListener;
    public RenderMode renderMode;
    public final Matrix renderingMatrix;
    public boolean safeMode;
    public final Semaphore setProgressDrawLock;
    public Bitmap softwareRenderingBitmap;
    public Canvas softwareRenderingCanvas;
    public Rect softwareRenderingDstBoundsRect;
    public RectF softwareRenderingDstBoundsRectF;
    public Matrix softwareRenderingOriginalCanvasMatrix;
    public Matrix softwareRenderingOriginalCanvasMatrixInverse;
    public LPaint softwareRenderingPaint;
    public Rect softwareRenderingSrcBoundsRect;
    public RectF softwareRenderingTransformedBounds;
    public final boolean systemAnimationsEnabled;
    public final LottieDrawable$$ExternalSyntheticLambda6 updateProgressRunnable;
    public boolean useSoftwareRendering;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface LazyCompositionTask {
        void run();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class OnVisibleAction {
        public static final /* synthetic */ OnVisibleAction[] $VALUES;
        public static final OnVisibleAction NONE;
        public static final OnVisibleAction PLAY;
        public static final OnVisibleAction RESUME;

        static {
            OnVisibleAction onVisibleAction = new OnVisibleAction("NONE", 0);
            NONE = onVisibleAction;
            OnVisibleAction onVisibleAction2 = new OnVisibleAction("PLAY", 1);
            PLAY = onVisibleAction2;
            OnVisibleAction onVisibleAction3 = new OnVisibleAction("RESUME", 2);
            RESUME = onVisibleAction3;
            $VALUES = new OnVisibleAction[]{onVisibleAction, onVisibleAction2, onVisibleAction3};
        }

        public static OnVisibleAction valueOf(String str) {
            return (OnVisibleAction) Enum.valueOf(OnVisibleAction.class, str);
        }

        public static OnVisibleAction[] values() {
            return (OnVisibleAction[]) $VALUES.clone();
        }
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        lottieValueAnimator.updateListeners = new CopyOnWriteArraySet();
        lottieValueAnimator.listeners = new CopyOnWriteArraySet();
        lottieValueAnimator.pauseListeners = new CopyOnWriteArraySet();
        lottieValueAnimator.speed = 1.0f;
        lottieValueAnimator.speedReversedForRepeatMode = false;
        lottieValueAnimator.lastFrameTimeNs = 0L;
        lottieValueAnimator.frameRaw = 0.0f;
        lottieValueAnimator.frame = 0.0f;
        lottieValueAnimator.repeatCount = 0;
        lottieValueAnimator.minFrame = -2.1474836E9f;
        lottieValueAnimator.maxFrame = 2.1474836E9f;
        lottieValueAnimator.running = false;
        lottieValueAnimator.useCompositionFrameRate = false;
        VarHandle.storeStoreFence();
        this.animator = lottieValueAnimator;
        this.systemAnimationsEnabled = true;
        this.ignoreSystemAnimationsDisabled = false;
        this.safeMode = false;
        this.onVisibleAction = OnVisibleAction.NONE;
        this.lazyCompositionTasks = new ArrayList();
        LottieFeatureFlags lottieFeatureFlags = new LottieFeatureFlags();
        lottieFeatureFlags.enabledFlags = new HashSet();
        VarHandle.storeStoreFence();
        this.lottieFeatureFlags = lottieFeatureFlags;
        this.maintainOriginalImageBounds = false;
        this.clipToCompositionBounds = true;
        this.alpha = 255;
        this.clipTextToBoundingBox = false;
        this.renderMode = RenderMode.AUTOMATIC;
        this.useSoftwareRendering = false;
        this.renderingMatrix = new Matrix();
        this.isDirty = false;
        LottieDrawable$$ExternalSyntheticLambda5 lottieDrawable$$ExternalSyntheticLambda5 = new LottieDrawable$$ExternalSyntheticLambda5();
        lottieDrawable$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.progressUpdateListener = lottieDrawable$$ExternalSyntheticLambda5;
        this.setProgressDrawLock = new Semaphore(1);
        LottieDrawable$$ExternalSyntheticLambda6 lottieDrawable$$ExternalSyntheticLambda6 = new LottieDrawable$$ExternalSyntheticLambda6();
        lottieDrawable$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.updateProgressRunnable = lottieDrawable$$ExternalSyntheticLambda6;
        this.lastDrawnProgress = -3.4028235E38f;
        lottieValueAnimator.addUpdateListener(lottieDrawable$$ExternalSyntheticLambda5);
    }

    public static void convertRect(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public final void addValueCallback(KeyPath keyPath, Object obj, LottieValueCallback lottieValueCallback) {
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda15 lottieDrawable$$ExternalSyntheticLambda15 = new LottieDrawable$$ExternalSyntheticLambda15();
            lottieDrawable$$ExternalSyntheticLambda15.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda15.f$1 = keyPath;
            lottieDrawable$$ExternalSyntheticLambda15.f$2 = obj;
            lottieDrawable$$ExternalSyntheticLambda15.f$3 = lottieValueCallback;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda15);
            return;
        }
        boolean zIsEmpty = true;
        if (keyPath == KeyPath.COMPOSITION) {
            compositionLayer.addValueCallback(lottieValueCallback, obj);
        } else {
            KeyPathElement keyPathElement = keyPath.resolvedElement;
            if (keyPathElement != null) {
                keyPathElement.addValueCallback(lottieValueCallback, obj);
            } else {
                List listResolveKeyPath = resolveKeyPath(keyPath);
                for (int i = 0; i < listResolveKeyPath.size(); i++) {
                    ((KeyPath) listResolveKeyPath.get(i)).resolvedElement.addValueCallback(lottieValueCallback, obj);
                }
                zIsEmpty = true ^ listResolveKeyPath.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == LottieProperty.TIME_REMAP) {
                setProgress(this.animator.getAnimatedValueAbsolute());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean animationsEnabled(android.content.Context r3) {
        /*
            r2 = this;
            boolean r0 = r2.ignoreSystemAnimationsDisabled
            if (r0 == 0) goto L5
            goto L27
        L5:
            boolean r2 = r2.systemAnimationsEnabled
            if (r2 == 0) goto L29
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r2 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.STANDARD_MOTION
            if (r3 == 0) goto L24
            com.airbnb.lottie.utils.Utils$1 r0 = com.airbnb.lottie.utils.Utils.threadLocalPathMeasure
            android.content.ContentResolver r3 = r3.getContentResolver()
            java.lang.String r0 = "animator_duration_scale"
            r1 = 1065353216(0x3f800000, float:1.0)
            float r3 = android.provider.Settings.Global.getFloat(r3, r0, r1)
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto L21
            goto L24
        L21:
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r3 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.REDUCED_MOTION
            goto L25
        L24:
            r3 = r2
        L25:
            if (r3 != r2) goto L29
        L27:
            r2 = 1
            return r2
        L29:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.animationsEnabled(android.content.Context):boolean");
    }

    public final void buildCompositionLayer() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return;
        }
        JsonReader.Options options = LayerParser.NAMES;
        Rect rect = lottieComposition.bounds;
        List list = Collections.EMPTY_LIST;
        CompositionLayer compositionLayer = new CompositionLayer(this, new Layer(list, lottieComposition, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new AnimatableTransform(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null, LBlendMode.NORMAL), lottieComposition.layers, lottieComposition);
        this.compositionLayer = compositionLayer;
        if (this.outlineMasksAndMattes) {
            compositionLayer.setOutlineMasksAndMattes(true);
        }
        this.compositionLayer.clipToCompositionBounds = this.clipToCompositionBounds;
    }

    public final void clearComposition() {
        LottieValueAnimator lottieValueAnimator = this.animator;
        if (lottieValueAnimator.running) {
            lottieValueAnimator.cancel();
            if (!isVisible()) {
                this.onVisibleAction = OnVisibleAction.NONE;
            }
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        this.lastDrawnProgress = -3.4028235E38f;
        LottieValueAnimator lottieValueAnimator2 = this.animator;
        lottieValueAnimator2.composition = null;
        lottieValueAnimator2.minFrame = -2.1474836E9f;
        lottieValueAnimator2.maxFrame = 2.1474836E9f;
        invalidateSelf();
    }

    public final void computeRenderMode() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return;
        }
        RenderMode renderMode = this.renderMode;
        int i = lottieComposition.maskAndMatteCount;
        int iOrdinal = renderMode.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i > 4)) {
            z = true;
        }
        this.useSoftwareRendering = z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        CompositionLayer compositionLayer = this.compositionLayer;
        if (compositionLayer == null) {
            return;
        }
        AsyncUpdates asyncUpdates = this.asyncUpdates;
        if (asyncUpdates == null) {
            asyncUpdates = AsyncUpdates.AUTOMATIC;
        }
        boolean z = asyncUpdates == AsyncUpdates.ENABLED;
        if (z) {
            try {
                this.setProgressDrawLock.acquire();
            } catch (InterruptedException unused) {
                if (L.traceEnabled) {
                    L.endSection("Drawable#draw");
                }
                if (!z) {
                    return;
                }
                this.setProgressDrawLock.release();
                if (compositionLayer.progress == this.animator.getAnimatedValueAbsolute()) {
                    return;
                }
            } catch (Throwable th) {
                if (L.traceEnabled) {
                    L.endSection("Drawable#draw");
                }
                if (z) {
                    this.setProgressDrawLock.release();
                    if (compositionLayer.progress != this.animator.getAnimatedValueAbsolute()) {
                        ((ThreadPoolExecutor) setProgressExecutor).execute(this.updateProgressRunnable);
                    }
                }
                throw th;
            }
        }
        if (L.traceEnabled) {
            L.beginSection("Drawable#draw");
        }
        if (z && shouldSetProgressBeforeDrawing()) {
            setProgress(this.animator.getAnimatedValueAbsolute());
        }
        if (this.safeMode) {
            try {
                if (this.useSoftwareRendering) {
                    renderAndDrawAsBitmap(canvas, compositionLayer);
                } else {
                    drawDirectlyToCanvas(canvas);
                }
            } catch (Throwable unused2) {
                Logger.INSTANCE.getClass();
            }
        } else if (this.useSoftwareRendering) {
            renderAndDrawAsBitmap(canvas, compositionLayer);
        } else {
            drawDirectlyToCanvas(canvas);
        }
        this.isDirty = false;
        if (L.traceEnabled) {
            L.endSection("Drawable#draw");
        }
        if (z) {
            this.setProgressDrawLock.release();
            if (compositionLayer.progress == this.animator.getAnimatedValueAbsolute()) {
                return;
            }
            ((ThreadPoolExecutor) setProgressExecutor).execute(this.updateProgressRunnable);
        }
    }

    public final void drawDirectlyToCanvas(Canvas canvas) {
        CompositionLayer compositionLayer = this.compositionLayer;
        LottieComposition lottieComposition = this.composition;
        if (compositionLayer == null || lottieComposition == null) {
            return;
        }
        this.renderingMatrix.reset();
        if (!getBounds().isEmpty()) {
            this.renderingMatrix.preScale(r2.width() / lottieComposition.bounds.width(), r2.height() / lottieComposition.bounds.height());
            this.renderingMatrix.preTranslate(r2.left, r2.top);
        }
        compositionLayer.draw(canvas, this.renderingMatrix, this.alpha);
    }

    public final void enableFeatureFlag(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        boolean zRemove;
        LottieFeatureFlags lottieFeatureFlags = this.lottieFeatureFlags;
        if (z) {
            lottieFeatureFlags.getClass();
            if (Build.VERSION.SDK_INT < lottieFeatureFlag.minRequiredSdkVersion) {
                Logger.warning(String.format("%s is not supported pre SDK %d", lottieFeatureFlag.name(), Integer.valueOf(lottieFeatureFlag.minRequiredSdkVersion)));
                zRemove = false;
            } else {
                zRemove = lottieFeatureFlags.enabledFlags.add(lottieFeatureFlag);
            }
        } else {
            zRemove = lottieFeatureFlags.enabledFlags.remove(lottieFeatureFlag);
        }
        if (this.composition == null || !zRemove) {
            return;
        }
        buildCompositionLayer();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.alpha;
    }

    public final Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final FontAssetManager getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.fontAssetManager == null) {
            Drawable.Callback callback = getCallback();
            FontAssetManager fontAssetManager = new FontAssetManager();
            fontAssetManager.tempPair = new MutablePair();
            fontAssetManager.fontMap = new HashMap();
            fontAssetManager.fontFamilies = new HashMap();
            fontAssetManager.defaultFontFileExtension = ".ttf";
            if (callback instanceof View) {
                fontAssetManager.assetManager = ((View) callback).getContext().getAssets();
            } else {
                Logger.warning("LottieDrawable must be inside of a view for images to work.");
                fontAssetManager.assetManager = null;
            }
            VarHandle.storeStoreFence();
            this.fontAssetManager = fontAssetManager;
            String str = this.defaultFontFileExtension;
            if (str != null) {
                fontAssetManager.defaultFontFileExtension = str;
            }
        }
        return this.fontAssetManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.airbnb.lottie.manager.ImageAssetManager getImageAssetManager() {
        /*
            r7 = this;
            com.airbnb.lottie.manager.ImageAssetManager r0 = r7.imageAssetManager
            r1 = 0
            if (r0 == 0) goto L21
            android.content.Context r2 = r7.getContext()
            if (r2 != 0) goto L10
            android.content.Context r0 = r0.context
            if (r0 != 0) goto L1f
            goto L21
        L10:
            android.content.Context r3 = r0.context
            boolean r3 = r3 instanceof android.app.Application
            if (r3 == 0) goto L1a
            android.content.Context r2 = r2.getApplicationContext()
        L1a:
            android.content.Context r0 = r0.context
            if (r2 != r0) goto L1f
            goto L21
        L1f:
            r7.imageAssetManager = r1
        L21:
            com.airbnb.lottie.manager.ImageAssetManager r0 = r7.imageAssetManager
            if (r0 != 0) goto L70
            com.airbnb.lottie.manager.ImageAssetManager r0 = new com.airbnb.lottie.manager.ImageAssetManager
            android.graphics.drawable.Drawable$Callback r2 = r7.getCallback()
            java.lang.String r3 = r7.imageAssetsFolder
            com.airbnb.lottie.LottieComposition r4 = r7.composition
            java.util.Map r4 = r4.getImages()
            r0.<init>()
            boolean r5 = android.text.TextUtils.isEmpty(r3)
            if (r5 != 0) goto L53
            int r5 = r3.length()
            int r5 = r5 + (-1)
            char r5 = r3.charAt(r5)
            r6 = 47
            if (r5 == r6) goto L53
            java.lang.String r5 = "/"
            java.lang.String r3 = r3.concat(r5)
            r0.imagesFolder = r3
            goto L55
        L53:
            r0.imagesFolder = r3
        L55:
            r0.imageAssets = r4
            boolean r3 = r2 instanceof android.view.View
            if (r3 != 0) goto L61
            r0.context = r1
        L5d:
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L6e
        L61:
            android.view.View r2 = (android.view.View) r2
            android.content.Context r1 = r2.getContext()
            android.content.Context r1 = r1.getApplicationContext()
            r0.context = r1
            goto L5d
        L6e:
            r7.imageAssetManager = r0
        L70:
            com.airbnb.lottie.manager.ImageAssetManager r7 = r7.imageAssetManager
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.getImageAssetManager():com.airbnb.lottie.manager.ImageAssetManager");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.bounds.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return -1;
        }
        return lottieComposition.bounds.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.isDirty) {
            return;
        }
        this.isDirty = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        LottieValueAnimator lottieValueAnimator = this.animator;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.running;
    }

    public final void pauseAnimation() {
        this.lazyCompositionTasks.clear();
        LottieValueAnimator lottieValueAnimator = this.animator;
        lottieValueAnimator.removeFrameCallback(true);
        Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.pauseListeners).iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(lottieValueAnimator);
        }
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = OnVisibleAction.NONE;
    }

    public final void playAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda1 lottieDrawable$$ExternalSyntheticLambda1 = new LottieDrawable$$ExternalSyntheticLambda1(1);
            lottieDrawable$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda1);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled(getContext());
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || this.animator.getRepeatCount() == 0) {
            if (isVisible()) {
                LottieValueAnimator lottieValueAnimator = this.animator;
                lottieValueAnimator.running = true;
                boolean zIsReversed = lottieValueAnimator.isReversed();
                Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.listeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(lottieValueAnimator, zIsReversed);
                }
                lottieValueAnimator.setFrame((int) (lottieValueAnimator.isReversed() ? lottieValueAnimator.getMaxFrame() : lottieValueAnimator.getMinFrame()));
                lottieValueAnimator.lastFrameTimeNs = 0L;
                lottieValueAnimator.repeatCount = 0;
                if (lottieValueAnimator.running) {
                    lottieValueAnimator.removeFrameCallback(false);
                    Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.PLAY;
            }
        }
        if (animationsEnabled(getContext())) {
            return;
        }
        Iterator it2 = ALLOWED_REDUCED_MOTION_MARKERS.iterator();
        Marker marker = null;
        while (it2.hasNext()) {
            marker = this.composition.getMarker((String) it2.next());
            if (marker != null) {
                break;
            }
        }
        if (marker != null) {
            setFrame((int) marker.startFrame);
        } else {
            LottieValueAnimator lottieValueAnimator2 = this.animator;
            setFrame((int) (lottieValueAnimator2.speed < 0.0f ? lottieValueAnimator2.getMinFrame() : lottieValueAnimator2.getMaxFrame()));
        }
        LottieValueAnimator lottieValueAnimator3 = this.animator;
        lottieValueAnimator3.removeFrameCallback(true);
        lottieValueAnimator3.notifyEnd(lottieValueAnimator3.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = onVisibleAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void renderAndDrawAsBitmap(android.graphics.Canvas r10, com.airbnb.lottie.model.layer.CompositionLayer r11) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieDrawable.renderAndDrawAsBitmap(android.graphics.Canvas, com.airbnb.lottie.model.layer.CompositionLayer):void");
    }

    public final List resolveKeyPath(KeyPath keyPath) {
        if (this.compositionLayer == null) {
            Logger.warning("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.compositionLayer.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    public final void resumeAnimation() {
        if (this.compositionLayer == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda1 lottieDrawable$$ExternalSyntheticLambda1 = new LottieDrawable$$ExternalSyntheticLambda1(0);
            lottieDrawable$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda1);
            return;
        }
        computeRenderMode();
        boolean zAnimationsEnabled = animationsEnabled(getContext());
        OnVisibleAction onVisibleAction = OnVisibleAction.NONE;
        if (zAnimationsEnabled || this.animator.getRepeatCount() == 0) {
            if (isVisible()) {
                LottieValueAnimator lottieValueAnimator = this.animator;
                lottieValueAnimator.running = true;
                lottieValueAnimator.removeFrameCallback(false);
                Choreographer.getInstance().postFrameCallback(lottieValueAnimator);
                lottieValueAnimator.lastFrameTimeNs = 0L;
                if (lottieValueAnimator.isReversed() && lottieValueAnimator.frame == lottieValueAnimator.getMinFrame()) {
                    lottieValueAnimator.setFrame(lottieValueAnimator.getMaxFrame());
                } else if (!lottieValueAnimator.isReversed() && lottieValueAnimator.frame == lottieValueAnimator.getMaxFrame()) {
                    lottieValueAnimator.setFrame(lottieValueAnimator.getMinFrame());
                }
                Iterator it = ((CopyOnWriteArraySet) lottieValueAnimator.pauseListeners).iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(lottieValueAnimator);
                }
                this.onVisibleAction = onVisibleAction;
            } else {
                this.onVisibleAction = OnVisibleAction.RESUME;
            }
        }
        if (animationsEnabled(getContext())) {
            return;
        }
        LottieValueAnimator lottieValueAnimator2 = this.animator;
        setFrame((int) (lottieValueAnimator2.speed < 0.0f ? lottieValueAnimator2.getMinFrame() : lottieValueAnimator2.getMaxFrame()));
        LottieValueAnimator lottieValueAnimator3 = this.animator;
        lottieValueAnimator3.removeFrameCallback(true);
        lottieValueAnimator3.notifyEnd(lottieValueAnimator3.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = onVisibleAction;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.alpha = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Logger.warning("Use addColorFilter instead.");
    }

    public final boolean setComposition(LottieComposition lottieComposition) {
        if (this.composition == lottieComposition) {
            return false;
        }
        this.isDirty = true;
        clearComposition();
        this.composition = lottieComposition;
        buildCompositionLayer();
        LottieValueAnimator lottieValueAnimator = this.animator;
        boolean z = lottieValueAnimator.composition == null;
        lottieValueAnimator.composition = lottieComposition;
        if (z) {
            lottieValueAnimator.setMinAndMaxFrames(Math.max(lottieValueAnimator.minFrame, lottieComposition.startFrame), Math.min(lottieValueAnimator.maxFrame, lottieComposition.endFrame));
        } else {
            lottieValueAnimator.setMinAndMaxFrames((int) lottieComposition.startFrame, (int) lottieComposition.endFrame);
        }
        float f = lottieValueAnimator.frame;
        lottieValueAnimator.frame = 0.0f;
        lottieValueAnimator.frameRaw = 0.0f;
        lottieValueAnimator.setFrame((int) f);
        lottieValueAnimator.notifyUpdate();
        setProgress(this.animator.getAnimatedFraction());
        Iterator it = new ArrayList(this.lazyCompositionTasks).iterator();
        while (it.hasNext()) {
            LazyCompositionTask lazyCompositionTask = (LazyCompositionTask) it.next();
            if (lazyCompositionTask != null) {
                lazyCompositionTask.run();
            }
            it.remove();
        }
        this.lazyCompositionTasks.clear();
        lottieComposition.performanceTracker.enabled = this.performanceTrackingEnabled;
        computeRenderMode();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void setFrame(int i) {
        if (this.composition != null) {
            this.animator.setFrame(i);
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(0);
        lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
    }

    public final void setMaxFrame(int i) {
        if (this.composition != null) {
            LottieValueAnimator lottieValueAnimator = this.animator;
            lottieValueAnimator.setMinAndMaxFrames(lottieValueAnimator.minFrame, i + 0.99f);
        } else {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(1);
            lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
        }
    }

    public final void setMaxProgress(float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            LottieValueAnimator lottieValueAnimator = this.animator;
            lottieValueAnimator.setMinAndMaxFrames(lottieValueAnimator.minFrame, MiscUtils.lerp(lottieComposition.startFrame, lottieComposition.endFrame, f));
        } else {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(1);
            lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
        }
    }

    public final void setMinAndMaxFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            Marker marker = lottieComposition.getMarker(str);
            if (marker == null) {
                throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
            }
            int i = (int) marker.startFrame;
            setMinAndMaxFrame(i, ((int) marker.durationFrames) + i);
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(0);
        lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
    }

    public final void setMinAndMaxProgress(float f, float f2) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            int iLerp = (int) MiscUtils.lerp(lottieComposition.startFrame, lottieComposition.endFrame, f);
            LottieComposition lottieComposition2 = this.composition;
            setMinAndMaxFrame(iLerp, (int) MiscUtils.lerp(lottieComposition2.startFrame, lottieComposition2.endFrame, f2));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda11 lottieDrawable$$ExternalSyntheticLambda11 = new LottieDrawable$$ExternalSyntheticLambda11();
        lottieDrawable$$ExternalSyntheticLambda11.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda11.f$1 = f;
        lottieDrawable$$ExternalSyntheticLambda11.f$2 = f2;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda11);
    }

    public final void setMinFrame(int i) {
        if (this.composition != null) {
            this.animator.setMinAndMaxFrames(i, (int) r3.maxFrame);
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda10 lottieDrawable$$ExternalSyntheticLambda10 = new LottieDrawable$$ExternalSyntheticLambda10(2);
        lottieDrawable$$ExternalSyntheticLambda10.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda10.f$1 = i;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda10);
    }

    public final void setMinProgress(float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            setMinFrame((int) MiscUtils.lerp(lottieComposition.startFrame, lottieComposition.endFrame, f));
            return;
        }
        ArrayList arrayList = this.lazyCompositionTasks;
        LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(0);
        lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
        lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
        VarHandle.storeStoreFence();
        arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
    }

    public final void setProgress(float f) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda8 lottieDrawable$$ExternalSyntheticLambda8 = new LottieDrawable$$ExternalSyntheticLambda8(2);
            lottieDrawable$$ExternalSyntheticLambda8.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda8.f$1 = f;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda8);
            return;
        }
        if (L.traceEnabled) {
            L.beginSection("Drawable#setProgress");
        }
        LottieValueAnimator lottieValueAnimator = this.animator;
        LottieComposition lottieComposition = this.composition;
        lottieValueAnimator.setFrame(MiscUtils.lerp(lottieComposition.startFrame, lottieComposition.endFrame, f));
        if (L.traceEnabled) {
            L.endSection("Drawable#setProgress");
        }
    }

    public final void setRepeatCount(int i) {
        this.animator.setRepeatCount(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        OnVisibleAction onVisibleAction = OnVisibleAction.RESUME;
        if (z) {
            OnVisibleAction onVisibleAction2 = this.onVisibleAction;
            if (onVisibleAction2 == OnVisibleAction.PLAY) {
                playAnimation();
                return visible;
            }
            if (onVisibleAction2 == onVisibleAction) {
                resumeAnimation();
                return visible;
            }
        } else {
            if (this.animator.running) {
                pauseAnimation();
                this.onVisibleAction = onVisibleAction;
                return visible;
            }
            if (zIsVisible) {
                this.onVisibleAction = OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    public final boolean shouldSetProgressBeforeDrawing() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return false;
        }
        float f = this.lastDrawnProgress;
        float animatedValueAbsolute = this.animator.getAnimatedValueAbsolute();
        this.lastDrawnProgress = animatedValueAbsolute;
        return Math.abs(animatedValueAbsolute - f) * lottieComposition.getDuration() >= 50.0f;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        playAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.lazyCompositionTasks.clear();
        LottieValueAnimator lottieValueAnimator = this.animator;
        lottieValueAnimator.removeFrameCallback(true);
        lottieValueAnimator.notifyEnd(lottieValueAnimator.isReversed());
        if (isVisible()) {
            return;
        }
        this.onVisibleAction = OnVisibleAction.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void setMaxFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(1);
            lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
            return;
        }
        Marker marker = lottieComposition.getMarker(str);
        if (marker != null) {
            setMaxFrame((int) (marker.startFrame + marker.durationFrames));
            return;
        }
        throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
    }

    public final void setMinFrame(String str) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda0 lottieDrawable$$ExternalSyntheticLambda0 = new LottieDrawable$$ExternalSyntheticLambda0(2);
            lottieDrawable$$ExternalSyntheticLambda0.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda0);
            return;
        }
        Marker marker = lottieComposition.getMarker(str);
        if (marker != null) {
            setMinFrame((int) marker.startFrame);
            return;
        }
        throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
    }

    public final void setMinAndMaxFrame(String str, String str2, boolean z) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda2 lottieDrawable$$ExternalSyntheticLambda2 = new LottieDrawable$$ExternalSyntheticLambda2();
            lottieDrawable$$ExternalSyntheticLambda2.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda2.f$1 = str;
            lottieDrawable$$ExternalSyntheticLambda2.f$2 = str2;
            lottieDrawable$$ExternalSyntheticLambda2.f$3 = z;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda2);
            return;
        }
        Marker marker = lottieComposition.getMarker(str);
        if (marker != null) {
            int i = (int) marker.startFrame;
            Marker marker2 = this.composition.getMarker(str2);
            if (marker2 != null) {
                setMinAndMaxFrame(i, (int) (marker2.startFrame + (z ? 1.0f : 0.0f)));
                return;
            }
            throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str2, "."));
        }
        throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Cannot find marker with name ", str, "."));
    }

    public final void setMinAndMaxFrame(int i, int i2) {
        if (this.composition == null) {
            ArrayList arrayList = this.lazyCompositionTasks;
            LottieDrawable$$ExternalSyntheticLambda12 lottieDrawable$$ExternalSyntheticLambda12 = new LottieDrawable$$ExternalSyntheticLambda12();
            lottieDrawable$$ExternalSyntheticLambda12.f$0 = this;
            lottieDrawable$$ExternalSyntheticLambda12.f$1 = i;
            lottieDrawable$$ExternalSyntheticLambda12.f$2 = i2;
            VarHandle.storeStoreFence();
            arrayList.add(lottieDrawable$$ExternalSyntheticLambda12);
            return;
        }
        this.animator.setMinAndMaxFrames(i, i2 + 0.99f);
    }
}
