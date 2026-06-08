package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Dumpable;
import android.util.Log;
import android.util.Size;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.NotificationDrawableConsumer;
import com.android.internal.widget.NotificationIconManager;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.util.Assert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BigPictureIconManager implements NotificationIconManager, Dumpable {
    public CoroutineDispatcher bgDispatcher;
    public Context context;
    public DrawableState displayedState;
    public NotificationDrawableConsumer drawableConsumer;
    public ImageLoader imageLoader;
    public Job lastLoadingJob;
    public CoroutineDispatcher mainDispatcher;
    public int maxHeight;
    public int maxWidth;
    public CoroutineScope scope;
    public BigPictureStatsManager statsManager;
    public boolean viewShown;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DrawableState {
        public final Icon icon;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Empty extends DrawableState {
            public static final Empty INSTANCE = new Empty(null);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            public final int hashCode() {
                return -356686193;
            }

            public final String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class FullImage extends DrawableState {
            public Size drawableSize;
            public Icon icon;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FullImage)) {
                    return false;
                }
                FullImage fullImage = (FullImage) obj;
                return Intrinsics.areEqual(this.icon, fullImage.icon) && Intrinsics.areEqual(this.drawableSize, fullImage.drawableSize);
            }

            @Override // com.android.systemui.statusbar.notification.row.BigPictureIconManager.DrawableState
            public final Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.drawableSize.hashCode() + (this.icon.hashCode() * 31);
            }

            public final String toString() {
                return "FullImage(icon=" + this.icon + ", drawableSize=" + this.drawableSize + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Initial extends DrawableState {
            public static final Initial INSTANCE = new Initial(null);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Initial);
            }

            public final int hashCode() {
                return 99151878;
            }

            public final String toString() {
                return "Initial";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PlaceHolder extends DrawableState {
            public Size drawableSize;
            public Icon icon;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PlaceHolder)) {
                    return false;
                }
                PlaceHolder placeHolder = (PlaceHolder) obj;
                return Intrinsics.areEqual(this.icon, placeHolder.icon) && Intrinsics.areEqual(this.drawableSize, placeHolder.drawableSize);
            }

            @Override // com.android.systemui.statusbar.notification.row.BigPictureIconManager.DrawableState
            public final Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.drawableSize.hashCode() + (this.icon.hashCode() * 31);
            }

            public final String toString() {
                return "PlaceHolder(icon=" + this.icon + ", drawableSize=" + this.drawableSize + ")";
            }
        }

        public DrawableState(Icon icon) {
            this.icon = icon;
        }

        public Icon getIcon() {
            return this.icon;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.BigPictureIconManager$updateIcon$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Pair $drawableAndState;
        public /* synthetic */ BigPictureIconManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            BigPictureIconManager.access$applyDrawableAndState(this.this$0, this.$drawableAndState);
        }
    }

    public static final void access$applyDrawableAndState(BigPictureIconManager bigPictureIconManager, Pair pair) {
        DrawableState drawableState;
        bigPictureIconManager.getClass();
        Assert.isMainThread();
        NotificationDrawableConsumer notificationDrawableConsumer = bigPictureIconManager.drawableConsumer;
        if (notificationDrawableConsumer != null) {
            notificationDrawableConsumer.setImageDrawable(pair != null ? (Drawable) pair.getFirst() : null);
        }
        if (pair == null || (drawableState = (DrawableState) pair.getSecond()) == null) {
            drawableState = DrawableState.Empty.INSTANCE;
        }
        bigPictureIconManager.displayedState = drawableState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$loadImage(com.android.systemui.statusbar.notification.row.BigPictureIconManager r6, android.graphics.drawable.Icon r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1 r0 = (com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1 r0 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r6 = r0.L$1
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r0.L$0
            android.graphics.drawable.Icon r6 = (android.graphics.drawable.Icon) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            java.lang.Object r7 = r0.L$0
            android.graphics.drawable.Icon r7 = (android.graphics.drawable.Icon) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r6.bgDispatcher
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$drawableAndState$1 r2 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$drawableAndState$1
            r2.<init>(r6, r7, r5)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L5b
            goto L70
        L5b:
            kotlin.Pair r8 = (kotlin.Pair) r8
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.mainDispatcher
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$2 r2 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$2
            r2.<init>(r6, r8, r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager.access$loadImage(com.android.systemui.statusbar.notification.row.BigPictureIconManager, android.graphics.drawable.Icon, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static Pair createPlaceHolder(Icon icon, Size size) {
        int width = size.getWidth();
        int height = size.getHeight();
        PlaceHolderDrawable placeHolderDrawable = new PlaceHolderDrawable();
        placeHolderDrawable.width = width;
        placeHolderDrawable.height = height;
        VarHandle.storeStoreFence();
        Size size2 = new Size(placeHolderDrawable.getIntrinsicWidth(), placeHolderDrawable.getIntrinsicHeight());
        DrawableState.PlaceHolder placeHolder = new DrawableState.PlaceHolder(icon);
        placeHolder.icon = icon;
        placeHolder.drawableSize = size2;
        VarHandle.storeStoreFence();
        return new Pair(placeHolderDrawable, placeHolder);
    }

    public static boolean skipLazyLoading(Icon icon) {
        Integer numValueOf = icon != null ? Integer.valueOf(icon.getType()) : null;
        return (numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 5) || ((numValueOf != null && numValueOf.intValue() == 3) || numValueOf == null);
    }

    @Override // android.util.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        DrawableState drawableState = this.displayedState;
        boolean z = this.drawableConsumer != null;
        printWriter.println("BigPictureIconManager ".concat("{ state:" + drawableState + ", hasConsumer:" + z + ", viewShown:" + this.viewShown + "}"));
    }

    public final Pair loadImageSync(Icon icon) {
        ImageLoader imageLoader = this.imageLoader;
        Context context = this.context;
        int i = this.maxWidth;
        int i2 = this.maxHeight;
        imageLoader.getClass();
        Drawable drawableLoadDrawableSync = ImageLoader.loadDrawableSync(icon, context, i, i2, 0);
        if (drawableLoadDrawableSync == null) {
            return null;
        }
        DrawableState drawableState = this.displayedState;
        if (drawableState instanceof DrawableState.PlaceHolder) {
            Size size = ((DrawableState.PlaceHolder) drawableState).drawableSize;
            int width = size.getWidth();
            int height = size.getHeight();
            Size size2 = new Size(drawableLoadDrawableSync.getIntrinsicWidth(), drawableLoadDrawableSync.getIntrinsicHeight());
            int width2 = size2.getWidth();
            int height2 = size2.getHeight();
            if (width != width2 || height != height2) {
                Log.e("BigPicImageLoader", ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(width, height, "Mismatch in dimensions, when replacing PlaceHolder ", " X ", " with Drawable "), width2, " X ", height2, "."));
            }
        }
        Size size3 = new Size(drawableLoadDrawableSync.getIntrinsicWidth(), drawableLoadDrawableSync.getIntrinsicHeight());
        DrawableState.FullImage fullImage = new DrawableState.FullImage(icon);
        fullImage.icon = icon;
        fullImage.drawableSize = size3;
        VarHandle.storeStoreFence();
        return new Pair(drawableLoadDrawableSync, fullImage);
    }

    public final void onViewShown(boolean z) {
        if (this.viewShown != z) {
            this.viewShown = z;
            DrawableState drawableState = this.displayedState;
            Job job = this.lastLoadingJob;
            Job jobLaunchTraced$default = null;
            if (job != null) {
                job.cancel(null);
            }
            if (!skipLazyLoading(drawableState.getIcon())) {
                if ((drawableState instanceof DrawableState.PlaceHolder) && z) {
                    jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new BigPictureIconManager$startLoadingJob$1(this, ((DrawableState.PlaceHolder) drawableState).icon, null), 7);
                } else if ((drawableState instanceof DrawableState.FullImage) && !z) {
                    DrawableState.FullImage fullImage = (DrawableState.FullImage) drawableState;
                    jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new BigPictureIconManager$startFreeImageJob$1(this, fullImage.icon, fullImage.drawableSize, null), 7);
                }
            }
            this.lastLoadingJob = jobLaunchTraced$default;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Runnable updateIcon(com.android.internal.widget.NotificationDrawableConsumer r5, android.graphics.drawable.Icon r6) {
        /*
            r4 = this;
            r4.drawableConsumer = r5
            kotlinx.coroutines.Job r5 = r4.lastLoadingJob
            r0 = 0
            if (r5 == 0) goto La
            r5.cancel(r0)
        La:
            if (r6 != 0) goto Le
            goto Lae
        Le:
            boolean r5 = r4.viewShown
            if (r5 != 0) goto Laa
            boolean r5 = skipLazyLoading(r6)
            if (r5 == 0) goto L1a
            goto Laa
        L1a:
            com.android.systemui.graphics.ImageLoader r5 = r4.imageLoader
            android.content.Context r1 = r4.context
            r5.getClass()
            int r5 = r6.getType()
            r2 = 4
            if (r5 == r2) goto L2d
            r2 = 6
            if (r5 == r2) goto L2d
        L2b:
            r5 = r0
            goto L57
        L2d:
            android.content.ContentResolver r5 = r1.getContentResolver()
            android.net.Uri r1 = r6.getUri()
            android.graphics.ImageDecoder$Source r5 = android.graphics.ImageDecoder.createSource(r5, r1)
            android.graphics.ImageDecoder$ImageInfo r1 = android.graphics.ImageDecoder.decodeHeader(r5)     // Catch: java.lang.Exception -> L42
            android.util.Size r5 = r1.getSize()     // Catch: java.lang.Exception -> L42
            goto L57
        L42:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to load source "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.lang.String r2 = "ImageLoader"
            android.util.Log.w(r2, r5, r1)
            goto L2b
        L57:
            if (r5 == 0) goto La2
            int r0 = r4.maxWidth
            int r1 = r4.maxHeight
            int r2 = r5.getWidth()
            if (r2 > r0) goto L6a
            int r2 = r5.getHeight()
            if (r2 > r1) goto L6a
            goto L9e
        L6a:
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 > 0) goto L70
            r0 = r2
            goto L77
        L70:
            float r0 = (float) r0
            int r3 = r5.getWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
        L77:
            if (r1 > 0) goto L7b
            r1 = r2
            goto L82
        L7b:
            float r1 = (float) r1
            int r3 = r5.getHeight()
            float r3 = (float) r3
            float r1 = r1 / r3
        L82:
            float r0 = java.lang.Math.min(r0, r1)
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L9e
            int r1 = r5.getWidth()
            float r1 = (float) r1
            float r1 = r1 * r0
            int r1 = (int) r1
            int r5 = r5.getHeight()
            float r5 = (float) r5
            float r5 = r5 * r0
            int r5 = (int) r5
            android.util.Size r0 = new android.util.Size
            r0.<init>(r1, r5)
            r5 = r0
        L9e:
            kotlin.Pair r0 = createPlaceHolder(r6, r5)
        La2:
            if (r0 != 0) goto Lae
            kotlin.Pair r5 = r4.loadImageSync(r6)
            r0 = r5
            goto Lae
        Laa:
            kotlin.Pair r0 = r4.loadImageSync(r6)
        Lae:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$updateIcon$1 r5 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$updateIcon$1
            r5.<init>()
            r5.this$0 = r4
            r5.$drawableAndState = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager.updateIcon(com.android.internal.widget.NotificationDrawableConsumer, android.graphics.drawable.Icon):java.lang.Runnable");
    }
}
