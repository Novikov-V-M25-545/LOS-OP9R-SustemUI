package com.android.launcher3.icons;

import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseArray;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BaseIconFactory$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseIconFactory f$0;

    public /* synthetic */ BaseIconFactory$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IconShape iconShapeGenerateIconShape;
        int i = this.$r8$classId;
        BaseIconFactory baseIconFactory = this.f$0;
        switch (i) {
            case 0:
                return new ShadowGenerator(baseIconFactory.iconBitmapSize);
            default:
                int i2 = baseIconFactory.iconBitmapSize;
                SparseArray sparseArray = BaseIconFactory.defaultIconShapeCache;
                synchronized (sparseArray) {
                    WeakReference weakReference = (WeakReference) sparseArray.get(i2);
                    iconShapeGenerateIconShape = weakReference != null ? (IconShape) weakReference.get() : null;
                    if (iconShapeGenerateIconShape == null) {
                        AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(new ColorDrawable(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT), null);
                        adaptiveIconDrawable.setBounds(0, 0, i2, i2);
                        iconShapeGenerateIconShape = GraphicsUtils.generateIconShape(i2, adaptiveIconDrawable.getIconMask());
                        sparseArray.set(i2, new WeakReference(iconShapeGenerateIconShape));
                    }
                }
                return iconShapeGenerateIconShape;
        }
    }
}
