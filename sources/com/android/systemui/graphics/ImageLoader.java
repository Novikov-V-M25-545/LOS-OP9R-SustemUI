package com.android.systemui.graphics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImageLoader {
    public static final Companion Companion = null;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Context defaultContext;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$configureDecoderForMaximumSize(ImageDecoder imageDecoder, Size size, int i, int i2) {
            if (i == 0 && i2 == 0) {
                return;
            }
            if (size.getWidth() > i || size.getHeight() > i2) {
                float fMin = Math.min(i <= 0 ? 1.0f : i / size.getWidth(), i2 <= 0 ? 1.0f : i2 / size.getHeight());
                if (fMin < 1.0f) {
                    int width = (int) (size.getWidth() * fMin);
                    int height = (int) (size.getHeight() * fMin);
                    if (Log.isLoggable("ImageLoader", 3)) {
                        Log.d("ImageLoader", "Configured image size to " + width + " x " + height);
                    }
                    imageDecoder.setTargetSize(width, height);
                }
            }
        }

        public static final Resources access$resolveResourcesForIcon(Context context, Icon icon) {
            if (icon.getType() != 2) {
                return null;
            }
            Resources resources = icon.getResources();
            if (resources != null) {
                return resources;
            }
            String resPackage = icon.getResPackage();
            if (resPackage.length() == 0 || context.getPackageName().equals(resPackage)) {
                return context.getResources();
            }
            if ("android".equals(resPackage)) {
                return Resources.getSystem();
            }
            PackageManager packageManager = context.getPackageManager();
            try {
                return packageManager.getResourcesForApplication(packageManager.getApplicationInfo(resPackage, 9216));
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("ImageLoader", "Failed to resolve resource package", e);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Res implements Source {
        public final Context context;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Source {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Uri implements Source {
        public final android.net.Uri uri;

        public Uri(android.net.Uri uri) {
            this.uri = uri;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Uri) && Intrinsics.areEqual(this.uri, ((Uri) obj).uri);
        }

        public final int hashCode() {
            return this.uri.hashCode();
        }

        public final String toString() {
            return "Uri(uri=" + this.uri + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.graphics.ImageLoader$loadBitmap$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $allocator;
        final /* synthetic */ int $maxHeight;
        final /* synthetic */ int $maxWidth;
        final /* synthetic */ Source $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Source source, int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$source = source;
            this.$maxWidth = i;
            this.$maxHeight = i2;
            this.$allocator = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ImageLoader.this.new AnonymousClass2(this.$source, this.$maxWidth, this.$maxHeight, this.$allocator, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ImageDecoder.Source sourceCreateSource;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ImageLoader imageLoader = ImageLoader.this;
            Source source = this.$source;
            int i = this.$maxWidth;
            int i2 = this.$maxHeight;
            int i3 = this.$allocator;
            imageLoader.getClass();
            try {
                Context context = imageLoader.defaultContext;
                if (source instanceof Res) {
                    ((Res) source).getClass();
                    sourceCreateSource = ImageDecoder.createSource(context.getResources(), 0);
                } else {
                    if (!(source instanceof Uri)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    sourceCreateSource = ImageDecoder.createSource(context.getContentResolver(), ((Uri) source).uri);
                }
                sourceCreateSource.getClass();
                return ImageLoader.loadBitmapSync(sourceCreateSource, i, i2, i3);
            } catch (Resources.NotFoundException e) {
                Log.w("ImageLoader", "Couldn't load resource " + source, e);
                return null;
            }
        }
    }

    public ImageLoader(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.defaultContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public static Bitmap loadBitmapSync(ImageDecoder.Source source, int i, int i2, int i3) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "ImageLoader#loadBitmap");
        }
        try {
            try {
                ImageLoader$loadBitmapSync$1$1 imageLoader$loadBitmapSync$1$1 = new ImageLoader$loadBitmapSync$1$1(0);
                imageLoader$loadBitmapSync$1$1.$maxWidth = i;
                imageLoader$loadBitmapSync$1$1.$maxHeight = i2;
                imageLoader$loadBitmapSync$1$1.$allocator = i3;
                VarHandle.storeStoreFence();
                Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, imageLoader$loadBitmapSync$1$1);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                return bitmapDecodeBitmap;
            } catch (Exception e) {
                Log.w("ImageLoader", "Failed to load source " + source, e);
                if (!zIsTagEnabled) {
                    return null;
                }
                Trace.traceEnd(4096L);
                return null;
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public static Drawable loadDrawableSync(ImageDecoder.Source source, int i, int i2, int i3) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "ImageLoader#loadDrawable");
        }
        try {
            try {
                ImageLoader$loadBitmapSync$1$1 imageLoader$loadBitmapSync$1$1 = new ImageLoader$loadBitmapSync$1$1(1);
                imageLoader$loadBitmapSync$1$1.$maxWidth = i;
                imageLoader$loadBitmapSync$1$1.$maxHeight = i2;
                imageLoader$loadBitmapSync$1$1.$allocator = i3;
                VarHandle.storeStoreFence();
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, imageLoader$loadBitmapSync$1$1);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                return drawableDecodeDrawable;
            } catch (Exception e) {
                Log.w("ImageLoader", "Failed to load source " + source, e);
                if (!zIsTagEnabled) {
                    return null;
                }
                Trace.traceEnd(4096L);
                return null;
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final Object loadBitmap(Uri uri, int i, int i2, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(uri, i, i2, 1, null), continuationImpl);
    }

    public static Drawable loadDrawableSync(Icon icon, Context context, int i, int i2, int i3) {
        Drawable bitmapDrawable;
        Drawable drawableLoadDrawable;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "ImageLoader#loadDrawable");
        }
        try {
            Drawable drawable = null;
            switch (icon.getType()) {
                case 1:
                    bitmapDrawable = new BitmapDrawable(context.getResources(), icon.getBitmap());
                    drawableLoadDrawable = bitmapDrawable;
                    break;
                case 2:
                    Resources resourcesAccess$resolveResourcesForIcon = Companion.access$resolveResourcesForIcon(context, icon);
                    if (resourcesAccess$resolveResourcesForIcon == null || (bitmapDrawable = loadDrawableSync(ImageDecoder.createSource(resourcesAccess$resolveResourcesForIcon, icon.getResId()), i, i2, i3)) == null) {
                        drawableLoadDrawable = icon.loadDrawable(context);
                        if (drawableLoadDrawable == null) {
                            Log.w("ImageLoader", "Failed to load drawable for " + icon);
                            drawableLoadDrawable = null;
                        }
                    } else {
                        drawableLoadDrawable = bitmapDrawable;
                    }
                    break;
                case 3:
                    drawableLoadDrawable = loadDrawableSync(ImageDecoder.createSource(icon.getDataBytes(), icon.getDataOffset(), icon.getDataLength()), i, i2, i3);
                    break;
                case 4:
                case 6:
                    drawableLoadDrawable = loadDrawableSync(ImageDecoder.createSource(context.getContentResolver(), icon.getUri()), i, i2, i3);
                    break;
                case 5:
                    bitmapDrawable = new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), icon.getBitmap()));
                    drawableLoadDrawable = bitmapDrawable;
                    break;
                default:
                    drawableLoadDrawable = icon.loadDrawable(context);
                    if (drawableLoadDrawable == null) {
                        Log.w("ImageLoader", "Failed to load drawable for " + icon);
                        drawableLoadDrawable = null;
                    }
                    break;
            }
            if (drawableLoadDrawable != null) {
                if (icon.hasTint()) {
                    drawableLoadDrawable.mutate();
                    drawableLoadDrawable.setTintList(icon.getTintList());
                    drawableLoadDrawable.setTintBlendMode(icon.getTintBlendMode());
                }
                drawable = drawableLoadDrawable;
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return drawable;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
