package androidx.window.embedding;

import android.graphics.Color;
import android.os.Binder;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.window.WindowSdkExtensions$Companion;
import androidx.window.WindowSdkExtensions$Companion$getInstance$1;
import androidx.window.core.PredicateAdapter;
import androidx.window.embedding.DividerAttributes;
import androidx.window.embedding.EmbeddingAnimationBackground;
import androidx.window.embedding.EmbeddingAnimationParams;
import androidx.window.embedding.SplitAttributes;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.SplitAttributes;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EmbeddingAdapter {
    public static final String TAG = Reflection.getOrCreateKotlinClass(EmbeddingAdapter.class).getSimpleName();
    public final VendorApiLevel1Impl api1Impl = new VendorApiLevel1Impl();
    public final VendorApiLevel2Impl api2Impl;
    public final VendorApiLevel2Impl api3Impl;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VendorApiLevel1Impl {
        public static ActivityStack translateCompat(androidx.window.extensions.embedding.ActivityStack activityStack) {
            return new ActivityStack(activityStack.getActivities(), activityStack.isEmpty(), null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VendorApiLevel2Impl {
        public /* synthetic */ EmbeddingAdapter this$0;
    }

    static {
        new Binder();
    }

    public EmbeddingAdapter(PredicateAdapter predicateAdapter) {
        VendorApiLevel2Impl vendorApiLevel2Impl = new VendorApiLevel2Impl();
        vendorApiLevel2Impl.this$0 = this;
        VarHandle.storeStoreFence();
        this.api2Impl = vendorApiLevel2Impl;
        VendorApiLevel2Impl vendorApiLevel2Impl2 = new VendorApiLevel2Impl();
        vendorApiLevel2Impl2.this$0 = this;
        VarHandle.storeStoreFence();
        this.api3Impl = vendorApiLevel2Impl2;
    }

    public static EmbeddingAnimationBackground translateToJetpackAnimationBackground(AnimationBackground animationBackground) {
        WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(5);
        if (!(animationBackground instanceof AnimationBackground.ColorBackground)) {
            return EmbeddingAnimationBackground.DEFAULT;
        }
        int color = ((AnimationBackground.ColorBackground) animationBackground).getColor();
        EmbeddingAnimationBackground.ColorBackground colorBackground = new EmbeddingAnimationBackground.ColorBackground();
        colorBackground.color = color;
        if (Color.alpha(color) != 255) {
            throw new IllegalArgumentException("Background color must be opaque");
        }
        VarHandle.storeStoreFence();
        return colorBackground;
    }

    public static EmbeddingAnimationParams.AnimationSpec translateToJetpackAnimationSpec(int i) {
        WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(7);
        return i == 0 ? EmbeddingAnimationParams.AnimationSpec.JUMP_CUT : EmbeddingAnimationParams.AnimationSpec.DEFAULT;
    }

    public final List translate(List list) {
        SplitInfo splitInfo;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.window.extensions.embedding.SplitInfo splitInfo2 = (androidx.window.extensions.embedding.SplitInfo) it.next();
            int i = WindowSdkExtensions$Companion.getInstance().extensionVersion;
            if (i == 1) {
                ActivityStack activityStackTranslateCompat = VendorApiLevel1Impl.translateCompat(splitInfo2.getPrimaryActivityStack());
                ActivityStack activityStackTranslateCompat2 = VendorApiLevel1Impl.translateCompat(splitInfo2.getSecondaryActivityStack());
                SplitAttributes.Builder builder = new SplitAttributes.Builder();
                SplitAttributes.SplitType splitType = SplitAttributes.SplitType.SPLIT_TYPE_EXPAND;
                float splitRatio = splitInfo2.getSplitRatio();
                SplitAttributes.SplitType splitTypeRatio = SplitAttributes.SplitType.SPLIT_TYPE_EXPAND;
                if (splitRatio != 0.0f) {
                    splitTypeRatio = SplitAttributes.SplitType.Companion.ratio(splitRatio);
                }
                builder.splitType = splitTypeRatio;
                SplitAttributes.LayoutDirection layoutDirection = SplitAttributes.LayoutDirection.LOCALE;
                builder.layoutDirection = layoutDirection;
                EmbeddingAnimationParams embeddingAnimationParams = builder.animationParams;
                DividerAttributes dividerAttributes = builder.dividerAttributes;
                SplitAttributes splitAttributes = new SplitAttributes();
                splitAttributes.splitType = splitTypeRatio;
                splitAttributes.layoutDirection = layoutDirection;
                splitAttributes.animationParams = embeddingAnimationParams;
                splitAttributes.dividerAttributes = dividerAttributes;
                VarHandle.storeStoreFence();
                splitInfo = new SplitInfo(activityStackTranslateCompat, activityStackTranslateCompat2, splitAttributes);
            } else if (i == 2) {
                splitInfo = new SplitInfo(VendorApiLevel1Impl.translateCompat(splitInfo2.getPrimaryActivityStack()), VendorApiLevel1Impl.translateCompat(splitInfo2.getSecondaryActivityStack()), translate$window_release(splitInfo2.getSplitAttributes()));
            } else if (3 > i || i >= 5) {
                splitInfo = new SplitInfo(translate$window_release(splitInfo2.getPrimaryActivityStack()), translate$window_release(splitInfo2.getSecondaryActivityStack()), translate$window_release(splitInfo2.getSplitAttributes()), null, splitInfo2.getSplitInfoToken());
            } else {
                SplitInfo splitInfo3 = new SplitInfo(VendorApiLevel1Impl.translateCompat(splitInfo2.getPrimaryActivityStack()), VendorApiLevel1Impl.translateCompat(splitInfo2.getSecondaryActivityStack()), translate$window_release(splitInfo2.getSplitAttributes()), splitInfo2.getToken(), null);
                WindowSdkExtensions$Companion$getInstance$1 windowSdkExtensions$Companion = WindowSdkExtensions$Companion.getInstance();
                IntRange intRange = new IntRange(3, 4, 1);
                int i2 = intRange.last;
                int i3 = windowSdkExtensions$Companion.extensionVersion;
                if (3 > i3 || i3 > i2) {
                    throw new UnsupportedOperationException("This API requires extension version " + intRange + ", but the device is on " + i3);
                }
                splitInfo = splitInfo3;
            }
            arrayList.add(splitInfo);
        }
        return arrayList;
    }

    public final ActivityStack translate$window_release(androidx.window.extensions.embedding.ActivityStack activityStack) {
        int i = WindowSdkExtensions$Companion.getInstance().extensionVersion;
        return (1 > i || i >= 5) ? new ActivityStack(activityStack.getActivities(), activityStack.isEmpty(), activityStack.getActivityStackToken()) : VendorApiLevel1Impl.translateCompat(activityStack);
    }

    public static SplitAttributes translate$window_release(androidx.window.extensions.embedding.SplitAttributes splitAttributes) {
        SplitAttributes.SplitType splitTypeRatio;
        SplitAttributes.LayoutDirection layoutDirection;
        DividerAttributes.FixedDividerAttributes fixedDividerAttributes;
        DividerAttributes dividerAttributes;
        DividerAttributes.DragRange dragRange;
        SplitAttributes.Builder builder = new SplitAttributes.Builder();
        SplitAttributes.SplitType.RatioSplitType splitType = splitAttributes.getSplitType();
        if (splitType instanceof SplitAttributes.SplitType.HingeSplitType) {
            splitTypeRatio = SplitAttributes.SplitType.SPLIT_TYPE_HINGE;
        } else if (splitType instanceof SplitAttributes.SplitType.ExpandContainersSplitType) {
            splitTypeRatio = SplitAttributes.SplitType.SPLIT_TYPE_EXPAND;
        } else {
            if (!(splitType instanceof SplitAttributes.SplitType.RatioSplitType)) {
                throw new IllegalArgumentException("Unknown split type: " + splitType);
            }
            SplitAttributes.SplitType splitType2 = SplitAttributes.SplitType.SPLIT_TYPE_EXPAND;
            splitTypeRatio = SplitAttributes.SplitType.Companion.ratio(splitType.getRatio());
        }
        builder.splitType = splitTypeRatio;
        int layoutDirection2 = splitAttributes.getLayoutDirection();
        if (layoutDirection2 == 0) {
            layoutDirection = SplitAttributes.LayoutDirection.LEFT_TO_RIGHT;
        } else if (layoutDirection2 == 1) {
            layoutDirection = SplitAttributes.LayoutDirection.RIGHT_TO_LEFT;
        } else if (layoutDirection2 == 3) {
            layoutDirection = SplitAttributes.LayoutDirection.LOCALE;
        } else if (layoutDirection2 == 4) {
            layoutDirection = SplitAttributes.LayoutDirection.TOP_TO_BOTTOM;
        } else if (layoutDirection2 == 5) {
            layoutDirection = SplitAttributes.LayoutDirection.BOTTOM_TO_TOP;
        } else {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(layoutDirection2, "Unknown layout direction: "));
        }
        builder.layoutDirection = layoutDirection;
        int i = WindowSdkExtensions$Companion.getInstance().extensionVersion;
        if (5 <= i && i < 7) {
            EmbeddingAnimationBackground embeddingAnimationBackgroundTranslateToJetpackAnimationBackground = translateToJetpackAnimationBackground(splitAttributes.getAnimationBackground());
            EmbeddingAnimationParams embeddingAnimationParams = new EmbeddingAnimationParams();
            embeddingAnimationParams.animationBackground = embeddingAnimationBackgroundTranslateToJetpackAnimationBackground;
            EmbeddingAnimationParams.AnimationSpec animationSpec = EmbeddingAnimationParams.AnimationSpec.DEFAULT;
            embeddingAnimationParams.openAnimation = animationSpec;
            embeddingAnimationParams.closeAnimation = animationSpec;
            embeddingAnimationParams.changeAnimation = animationSpec;
            VarHandle.storeStoreFence();
            builder.animationParams = embeddingAnimationParams;
        }
        if (WindowSdkExtensions$Companion.getInstance().extensionVersion >= 7) {
            EmbeddingAnimationBackground embeddingAnimationBackgroundTranslateToJetpackAnimationBackground2 = translateToJetpackAnimationBackground(splitAttributes.getAnimationParams().getAnimationBackground());
            EmbeddingAnimationParams.AnimationSpec animationSpecTranslateToJetpackAnimationSpec = translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getOpenAnimationResId());
            EmbeddingAnimationParams.AnimationSpec animationSpecTranslateToJetpackAnimationSpec2 = translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getCloseAnimationResId());
            EmbeddingAnimationParams.AnimationSpec animationSpecTranslateToJetpackAnimationSpec3 = translateToJetpackAnimationSpec(splitAttributes.getAnimationParams().getChangeAnimationResId());
            EmbeddingAnimationParams embeddingAnimationParams2 = new EmbeddingAnimationParams();
            embeddingAnimationParams2.animationBackground = embeddingAnimationBackgroundTranslateToJetpackAnimationBackground2;
            embeddingAnimationParams2.openAnimation = animationSpecTranslateToJetpackAnimationSpec;
            embeddingAnimationParams2.closeAnimation = animationSpecTranslateToJetpackAnimationSpec2;
            embeddingAnimationParams2.changeAnimation = animationSpecTranslateToJetpackAnimationSpec3;
            VarHandle.storeStoreFence();
            builder.animationParams = embeddingAnimationParams2;
        }
        if (WindowSdkExtensions$Companion.getInstance().extensionVersion >= 6) {
            androidx.window.extensions.embedding.DividerAttributes dividerAttributes2 = splitAttributes.getDividerAttributes();
            WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(6);
            if (dividerAttributes2 == null) {
                dividerAttributes = DividerAttributes.NO_DIVIDER;
            } else {
                int dividerType = dividerAttributes2.getDividerType();
                if (dividerType == 1) {
                    int widthDp = dividerAttributes2.getWidthDp();
                    DividerAttributes.Companion.access$validateWidth(widthDp);
                    int dividerColor = dividerAttributes2.getDividerColor();
                    DividerAttributes.Companion.access$validateColor(dividerColor);
                    fixedDividerAttributes = new DividerAttributes.FixedDividerAttributes(widthDp, dividerColor);
                } else if (dividerType != 2) {
                    Log.w(TAG, "Unknown divider type " + dividerAttributes2 + ".dividerType, default to fixed divider type");
                    int widthDp2 = dividerAttributes2.getWidthDp();
                    DividerAttributes.Companion.access$validateWidth(widthDp2);
                    int dividerColor2 = dividerAttributes2.getDividerColor();
                    DividerAttributes.Companion.access$validateColor(dividerColor2);
                    fixedDividerAttributes = new DividerAttributes.FixedDividerAttributes(widthDp2, dividerColor2);
                } else {
                    int widthDp3 = dividerAttributes2.getWidthDp();
                    DividerAttributes.Companion.access$validateWidth(widthDp3);
                    int dividerColor3 = dividerAttributes2.getDividerColor();
                    DividerAttributes.Companion.access$validateColor(dividerColor3);
                    if (dividerAttributes2.getPrimaryMinRatio() == -1.0f && dividerAttributes2.getPrimaryMaxRatio() == -1.0f) {
                        dragRange = DividerAttributes.DragRange.DRAG_RANGE_SYSTEM_DEFAULT;
                    } else {
                        float primaryMinRatio = dividerAttributes2.getPrimaryMinRatio();
                        float primaryMaxRatio = dividerAttributes2.getPrimaryMaxRatio();
                        DividerAttributes.DragRange.SplitRatioDragRange splitRatioDragRange = new DividerAttributes.DragRange.SplitRatioDragRange();
                        splitRatioDragRange.minRatio = primaryMinRatio;
                        splitRatioDragRange.maxRatio = primaryMaxRatio;
                        double d = primaryMinRatio;
                        if (d <= 0.0d || d >= 1.0d) {
                            throw new IllegalArgumentException("minRatio must be in the interval (0.0, 1.0)");
                        }
                        double d2 = primaryMaxRatio;
                        if (d2 <= 0.0d || d2 >= 1.0d) {
                            throw new IllegalArgumentException("maxRatio must be in the interval (0.0, 1.0)");
                        }
                        if (primaryMinRatio <= primaryMaxRatio) {
                            VarHandle.storeStoreFence();
                            dragRange = splitRatioDragRange;
                        } else {
                            throw new IllegalArgumentException("minRatio must be less than or equal to maxRatio");
                        }
                    }
                    boolean z = WindowSdkExtensions$Companion.getInstance().extensionVersion >= 7 && dividerAttributes2.isDraggingToFullscreenAllowed();
                    DividerAttributes.DraggableDividerAttributes draggableDividerAttributes = new DividerAttributes.DraggableDividerAttributes(widthDp3, dividerColor3);
                    draggableDividerAttributes.dragRange = dragRange;
                    draggableDividerAttributes.isDraggingToFullscreenAllowed = z;
                    VarHandle.storeStoreFence();
                    dividerAttributes = draggableDividerAttributes;
                }
                dividerAttributes = fixedDividerAttributes;
            }
            builder.dividerAttributes = dividerAttributes;
        }
        SplitAttributes.SplitType splitType3 = builder.splitType;
        SplitAttributes.LayoutDirection layoutDirection3 = builder.layoutDirection;
        EmbeddingAnimationParams embeddingAnimationParams3 = builder.animationParams;
        DividerAttributes dividerAttributes3 = builder.dividerAttributes;
        SplitAttributes splitAttributes2 = new SplitAttributes();
        splitAttributes2.splitType = splitType3;
        splitAttributes2.layoutDirection = layoutDirection3;
        splitAttributes2.animationParams = embeddingAnimationParams3;
        splitAttributes2.dividerAttributes = dividerAttributes3;
        VarHandle.storeStoreFence();
        return splitAttributes2;
    }
}
