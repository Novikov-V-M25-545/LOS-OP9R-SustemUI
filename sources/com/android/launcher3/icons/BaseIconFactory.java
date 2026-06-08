package com.android.launcher3.icons;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Picture;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.UserHandle;
import android.util.SparseArray;
import com.android.launcher3.icons.mono.MonoIconThemeController;
import com.android.launcher3.util.UserIconInfo;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class BaseIconFactory implements AutoCloseable {
    public static final float LEGACY_ICON_SCALE = (1.0f / ((AdaptiveIconDrawable.getExtraInsetFraction() * 2) + 1)) * (((float) Math.sqrt(0.6510416666666666d)) * 0.7f);
    public static final SparseArray defaultIconShapeCache;
    public final SparseArray cachedUserInfo;
    public final Context context;
    public final Lazy defaultIconShape$delegate;
    public final int fullResIconDpi;
    public final int iconBitmapSize;
    public final Lazy shadowGenerator$delegate;
    public final MonoIconThemeController themeController;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconOptions {
        public Boolean drawFullBleed;
        public Integer extractedColor;
        public boolean useHardware;
        public UserHandle userHandle;
        public UserIconInfo userIconInfo;
        public boolean addShadows = true;
        public float iconScale = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        public boolean wrapNonAdaptiveIcon = true;

        public final void setBitmapGenerationMode(int i) {
            this.useHardware = (i & 2) != 0;
            this.addShadows = (i & 1) != 0;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoopDrawable extends ColorDrawable {
        @Override // android.graphics.drawable.Drawable
        public final int getIntrinsicHeight() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public final int getIntrinsicWidth() {
            return 1;
        }
    }

    static {
        Color.rgb(245, 245, 245);
        defaultIconShapeCache = new SparseArray();
    }

    public BaseIconFactory(int i, int i2, Context context) {
        this(context, i, i2, null, 24);
    }

    public static Bitmap createIconBitmap$default(BaseIconFactory baseIconFactory, Drawable drawable) {
        IconOptions iconOptions = new IconOptions();
        iconOptions.setBitmapGenerationMode(0);
        iconOptions.wrapNonAdaptiveIcon = false;
        iconOptions.drawFullBleed = false;
        iconOptions.iconScale = 1.0f;
        return baseIconFactory.createBadgedIconBitmap(drawable, iconOptions).icon;
    }

    public static Drawable wrapIntoSquareDrawable(Drawable drawable, float f) {
        float f2;
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicHeight <= intrinsicWidth || intrinsicWidth <= 0.0f) {
            f2 = (intrinsicWidth <= intrinsicHeight || intrinsicHeight <= 0.0f) ? f : (intrinsicHeight / intrinsicWidth) * f;
        } else {
            float f3 = (intrinsicWidth / intrinsicHeight) * f;
            f2 = f;
            f = f3;
        }
        float f4 = 1;
        float f5 = 2;
        float f6 = (f4 - f) / f5;
        float f7 = (f4 - f2) / f5;
        return new InsetDrawable(drawable, f6, f7, f6, f7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01de A[EDGE_INSN: B:195:0x01de->B:77:0x01de BREAK  A[LOOP:4: B:61:0x0192->B:76:0x01d7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d7 A[LOOP:4: B:61:0x0192->B:76:0x01d7, LOOP_END] */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r18v2, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.launcher3.util.FlagOp, com.android.launcher3.util.FlagOp$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.android.launcher3.util.FlagOp] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.launcher3.util.FlagOp] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.android.launcher3.util.FlagOp] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.android.launcher3.util.FlagOp] */
    /* JADX WARN: Type inference failed for: r34v0, types: [com.android.launcher3.icons.BaseIconFactory] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [android.graphics.drawable.AdaptiveIconDrawable] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.android.launcher3.icons.BitmapInfo createBadgedIconBitmap(android.graphics.drawable.Drawable r35, com.android.launcher3.icons.BaseIconFactory.IconOptions r36) {
        /*
            Method dump skipped, instruction units count: 1379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.launcher3.icons.BaseIconFactory.createBadgedIconBitmap(android.graphics.drawable.Drawable, com.android.launcher3.icons.BaseIconFactory$IconOptions):com.android.launcher3.icons.BitmapInfo");
    }

    public final Bitmap createBitmap(IconOptions iconOptions, Function2 function2) {
        if (!iconOptions.useHardware) {
            int i = this.iconBitmapSize;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            function2.invoke(new Canvas(bitmapCreateBitmap), bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        int i2 = this.iconBitmapSize;
        GraphicsUtils.noteNewBitmapCreated();
        Picture picture = new Picture();
        Object objBeginRecording = picture.beginRecording(i2, i2);
        objBeginRecording.getClass();
        function2.invoke(objBeginRecording, null);
        picture.endRecording();
        return Bitmap.createBitmap(picture);
    }

    public final Bitmap createScaledBitmap(Drawable drawable) {
        IconOptions iconOptions = new IconOptions();
        iconOptions.setBitmapGenerationMode(0);
        iconOptions.drawFullBleed = Boolean.FALSE;
        return createBadgedIconBitmap(drawable, iconOptions).icon;
    }

    public BaseIconFactory(Context context, int i, int i2, MonoIconThemeController monoIconThemeController, int i3) {
        monoIconThemeController = (i3 & 16) != 0 ? null : monoIconThemeController;
        this.context = context;
        this.fullResIconDpi = i;
        this.iconBitmapSize = i2;
        this.themeController = monoIconThemeController;
        this.cachedUserInfo = new SparseArray();
        BaseIconFactory$$ExternalSyntheticLambda0 baseIconFactory$$ExternalSyntheticLambda0 = new BaseIconFactory$$ExternalSyntheticLambda0(0);
        baseIconFactory$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shadowGenerator$delegate = LazyKt__LazyJVMKt.lazy(baseIconFactory$$ExternalSyntheticLambda0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        BaseIconFactory$$ExternalSyntheticLambda0 baseIconFactory$$ExternalSyntheticLambda02 = new BaseIconFactory$$ExternalSyntheticLambda0(1);
        baseIconFactory$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultIconShape$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, baseIconFactory$$ExternalSyntheticLambda02);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
