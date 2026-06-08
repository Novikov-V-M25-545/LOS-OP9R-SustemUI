package com.android.systemui.keyboard.backlight.ui.view;

import android.R;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardBacklightDialog extends Dialog {
    public static final int[] LEFT_CORNERS_INDICES = {0, 1, 6, 7};
    public static final int[] RIGHT_CORNERS_INDICES = {2, 3, 4, 5};
    public int backgroundColor;
    public int currentLevel;
    public int defaultIconBackgroundColor;
    public int defaultIconColor;
    public int dialogBottomMargin;
    public int dimmedIconBackgroundColor;
    public int dimmedIconColor;
    public int emptyRectangleColor;
    public int filledRectangleColor;
    public BacklightIconProperties iconProperties;
    public String levelContentDescription;
    public int maxLevel;
    public RootProperties rootProperties;
    public LinearLayout rootView;
    public StepViewProperties stepProperties;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BacklightIconProperties {
        public int height;
        public int padding;
        public int width;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BacklightIconProperties)) {
                return false;
            }
            BacklightIconProperties backlightIconProperties = (BacklightIconProperties) obj;
            return this.width == backlightIconProperties.width && this.height == backlightIconProperties.height && this.padding == backlightIconProperties.padding;
        }

        public final int hashCode() {
            return Integer.hashCode(this.padding) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31);
        }

        public final String toString() {
            int i = this.width;
            int i2 = this.height;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "BacklightIconProperties(width=", ", height=", ", padding="), this.padding, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RootProperties {
        public float cornerRadius;
        public int horizontalPadding;
        public int verticalPadding;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RootProperties)) {
                return false;
            }
            RootProperties rootProperties = (RootProperties) obj;
            return Float.compare(this.cornerRadius, rootProperties.cornerRadius) == 0 && this.verticalPadding == rootProperties.verticalPadding && this.horizontalPadding == rootProperties.horizontalPadding;
        }

        public final int hashCode() {
            return Integer.hashCode(this.horizontalPadding) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.verticalPadding, Float.hashCode(this.cornerRadius) * 31, 31);
        }

        public final String toString() {
            float f = this.cornerRadius;
            int i = this.verticalPadding;
            int i2 = this.horizontalPadding;
            StringBuilder sb = new StringBuilder("RootProperties(cornerRadius=");
            sb.append(f);
            sb.append(", verticalPadding=");
            sb.append(i);
            sb.append(", horizontalPadding=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, i2, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StepViewProperties {
        public int height;
        public int horizontalMargin;
        public float largeRadius;
        public float smallRadius;
        public int width;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StepViewProperties)) {
                return false;
            }
            StepViewProperties stepViewProperties = (StepViewProperties) obj;
            return this.width == stepViewProperties.width && this.height == stepViewProperties.height && this.horizontalMargin == stepViewProperties.horizontalMargin && Float.compare(this.smallRadius, stepViewProperties.smallRadius) == 0 && Float.compare(this.largeRadius, stepViewProperties.largeRadius) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.largeRadius) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.horizontalMargin, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31), 31), this.smallRadius, 31);
        }

        public final String toString() {
            int i = this.width;
            int i2 = this.height;
            int i3 = this.horizontalMargin;
            float f = this.smallRadius;
            float f2 = this.largeRadius;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "StepViewProperties(width=", ", height=", ", horizontalMargin=");
            sbM.append(i3);
            sbM.append(", smallRadius=");
            sbM.append(f);
            sbM.append(", largeRadius=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(sbM, f2, ")");
        }
    }

    public static void updateColor(ShapeDrawable shapeDrawable, int i) {
        if (shapeDrawable.getPaint().getColor() != i) {
            shapeDrawable.getPaint().setColor(i);
            shapeDrawable.invalidateSelf();
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setType(2017);
            window.addFlags(655360);
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.getAttributes().setTitle("KeyboardBacklightDialog");
        }
        setCanceledOnTouchOutside(true);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(81);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window2.getAttributes());
            layoutParams.y = this.dialogBottomMargin;
            window2.setAttributes(layoutParams);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setTitle(getContext().getString(com.android.wm.shell.R.string.keyboard_backlight_dialog_title));
        }
        Resources resources = getContext().getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_root_corner_radius);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_root_vertical_padding);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_root_horizontal_padding);
        RootProperties rootProperties = new RootProperties();
        rootProperties.cornerRadius = dimensionPixelSize;
        rootProperties.verticalPadding = dimensionPixelSize2;
        rootProperties.horizontalPadding = dimensionPixelSize3;
        VarHandle.storeStoreFence();
        this.rootProperties = rootProperties;
        int dimensionPixelSize4 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_icon_width);
        int dimensionPixelSize5 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_icon_height);
        int dimensionPixelSize6 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_icon_padding);
        BacklightIconProperties backlightIconProperties = new BacklightIconProperties();
        backlightIconProperties.width = dimensionPixelSize4;
        backlightIconProperties.height = dimensionPixelSize5;
        backlightIconProperties.padding = dimensionPixelSize6;
        VarHandle.storeStoreFence();
        this.iconProperties = backlightIconProperties;
        int dimensionPixelSize7 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_step_width);
        int dimensionPixelSize8 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_step_height);
        int dimensionPixelSize9 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_step_horizontal_margin);
        float dimensionPixelSize10 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_step_small_radius);
        float dimensionPixelSize11 = resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.backlight_indicator_step_large_radius);
        StepViewProperties stepViewProperties = new StepViewProperties();
        stepViewProperties.width = dimensionPixelSize7;
        stepViewProperties.height = dimensionPixelSize8;
        stepViewProperties.horizontalMargin = dimensionPixelSize9;
        stepViewProperties.smallRadius = dimensionPixelSize10;
        stepViewProperties.largeRadius = dimensionPixelSize11;
        VarHandle.storeStoreFence();
        this.stepProperties = stepViewProperties;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(com.android.wm.shell.R.id.keyboard_backlight_dialog_container);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        RootProperties rootProperties2 = this.rootProperties;
        int i = (rootProperties2 == null ? null : rootProperties2).horizontalPadding;
        int i2 = (rootProperties2 == null ? null : rootProperties2).verticalPadding;
        int i3 = (rootProperties2 == null ? null : rootProperties2).horizontalPadding;
        if (rootProperties2 == null) {
            rootProperties2 = null;
        }
        linearLayout.setPadding(i, i2, i3, rootProperties2.verticalPadding);
        float[] fArr = new float[8];
        for (int i4 = 0; i4 < 8; i4++) {
            RootProperties rootProperties3 = this.rootProperties;
            if (rootProperties3 == null) {
                rootProperties3 = null;
            }
            fArr[i4] = rootProperties3.cornerRadius;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(this.backgroundColor);
        linearLayout.setBackground(shapeDrawable);
        this.rootView = linearLayout;
        setContentView(linearLayout);
        super.onCreate(bundle);
        updateState(this.currentLevel, this.maxLevel, true);
    }

    public final void updateState(int i, int i2, boolean z) {
        if (this.maxLevel != i2 || z) {
            this.maxLevel = i2;
            LinearLayout linearLayout = this.rootView;
            if (linearLayout == null) {
                linearLayout = null;
            }
            linearLayout.removeAllViews();
            LinearLayout linearLayout2 = this.rootView;
            if (linearLayout2 == null) {
                linearLayout2 = null;
            }
            StepViewProperties stepViewProperties = this.stepProperties;
            if (stepViewProperties == null) {
                stepViewProperties = null;
            }
            int i3 = stepViewProperties.height;
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            shapeDrawable.setIntrinsicHeight(i3);
            shapeDrawable.setIntrinsicWidth(i3);
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(com.android.wm.shell.R.drawable.ic_keyboard_backlight);
            imageView.setId(com.android.wm.shell.R.id.backlight_icon);
            imageView.setColorFilter(this.defaultIconColor);
            BacklightIconProperties backlightIconProperties = this.iconProperties;
            if (backlightIconProperties == null) {
                backlightIconProperties = null;
            }
            int i4 = backlightIconProperties.padding;
            imageView.setPadding(i4, i4, i4, i4);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i3, i3);
            StepViewProperties stepViewProperties2 = this.stepProperties;
            int i5 = (stepViewProperties2 == null ? null : stepViewProperties2).horizontalMargin;
            if (stepViewProperties2 == null) {
                stepViewProperties2 = null;
            }
            int i6 = 0;
            marginLayoutParams.setMargins(i5, 0, stepViewProperties2.horizontalMargin, 0);
            imageView.setLayoutParams(marginLayoutParams);
            imageView.setBackground(shapeDrawable);
            linearLayout2.addView(imageView);
            IntRange intRange = new IntRange(1, this.maxLevel, 1);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
            Iterator it = intRange.iterator();
            while (((IntProgressionIterator) it).hasNext) {
                int iNextInt = ((IntIterator) it).nextInt();
                FrameLayout frameLayout = new FrameLayout(getContext());
                StepViewProperties stepViewProperties3 = this.stepProperties;
                int i7 = (stepViewProperties3 == null ? null : stepViewProperties3).width;
                if (stepViewProperties3 == null) {
                    stepViewProperties3 = null;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, stepViewProperties3.height);
                StepViewProperties stepViewProperties4 = this.stepProperties;
                int i8 = (stepViewProperties4 == null ? null : stepViewProperties4).horizontalMargin;
                if (stepViewProperties4 == null) {
                    stepViewProperties4 = null;
                }
                layoutParams.setMargins(i8, i6, stepViewProperties4.horizontalMargin, i6);
                frameLayout.setLayoutParams(layoutParams);
                int i9 = this.maxLevel;
                StepViewProperties stepViewProperties5 = this.stepProperties;
                float f = (stepViewProperties5 == null ? null : stepViewProperties5).smallRadius;
                if (stepViewProperties5 == null) {
                    stepViewProperties5 = null;
                }
                float f2 = stepViewProperties5.largeRadius;
                float[] fArr = new float[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    fArr[i10] = f;
                }
                if (iNextInt == 1) {
                    int[] iArr = LEFT_CORNERS_INDICES;
                    for (int i11 = 0; i11 < 4; i11++) {
                        fArr[iArr[i11]] = f2;
                    }
                }
                if (iNextInt == i9) {
                    int[] iArr2 = RIGHT_CORNERS_INDICES;
                    for (int i12 = 0; i12 < 4; i12++) {
                        fArr[iArr2[i12]] = f2;
                    }
                }
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                shapeDrawable2.getPaint().setColor(this.emptyRectangleColor);
                frameLayout.setBackground(shapeDrawable2);
                arrayList.add(frameLayout);
                i6 = 0;
            }
            int size = arrayList.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                LinearLayout linearLayout3 = this.rootView;
                if (linearLayout3 == null) {
                    linearLayout3 = null;
                }
                linearLayout3.addView(frameLayout2);
            }
        }
        this.currentLevel = i;
        LinearLayout linearLayout4 = this.rootView;
        if (linearLayout4 == null) {
            linearLayout4 = null;
        }
        ImageView imageView2 = (ImageView) linearLayout4.requireViewById(com.android.wm.shell.R.id.backlight_icon);
        ShapeDrawable shapeDrawable3 = (ShapeDrawable) imageView2.getBackground();
        if (this.currentLevel == 0) {
            imageView2.setColorFilter(this.dimmedIconColor);
            updateColor(shapeDrawable3, this.dimmedIconBackgroundColor);
        } else {
            imageView2.setColorFilter(this.defaultIconColor);
            updateColor(shapeDrawable3, this.defaultIconBackgroundColor);
        }
        LinearLayout linearLayout5 = this.rootView;
        if (linearLayout5 == null) {
            linearLayout5 = null;
        }
        Iterator it2 = RangesKt.until(1, linearLayout5.getChildCount()).iterator();
        while (((IntProgressionIterator) it2).hasNext) {
            int iNextInt2 = ((IntIterator) it2).nextInt();
            LinearLayout linearLayout6 = this.rootView;
            if (linearLayout6 == null) {
                linearLayout6 = null;
            }
            updateColor((ShapeDrawable) linearLayout6.getChildAt(iNextInt2).getBackground(), iNextInt2 <= this.currentLevel ? this.filledRectangleColor : this.emptyRectangleColor);
        }
        LinearLayout linearLayout7 = this.rootView;
        if (linearLayout7 == null) {
            linearLayout7 = null;
        }
        linearLayout7.setContentDescription(String.format(this.levelContentDescription, Arrays.copyOf(new Object[]{Integer.valueOf(this.currentLevel), Integer.valueOf(this.maxLevel)}, 2)));
        LinearLayout linearLayout8 = this.rootView;
        (linearLayout8 != null ? linearLayout8 : null).sendAccessibilityEvent(4);
    }
}
