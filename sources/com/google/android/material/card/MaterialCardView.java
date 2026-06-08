package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MaterialCardView extends CardView implements Checkable, Shapeable {
    public static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    public static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    public final MaterialCardViewHelper cardViewHelper;
    public boolean checked;
    public final boolean isParentCardViewDoneInitializing;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.checked;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.cardViewHelper.updateClickable();
        MaterialShapeUtils.setParentAbsoluteElevation(this, this.cardViewHelper.bgDrawable);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null && materialCardViewHelper.checkable) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (this.checked) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.checked);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        accessibilityNodeInfo.setCheckable(materialCardViewHelper != null && materialCardViewHelper.checkable);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.checked);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        MaterialCardView materialCardView = materialCardViewHelper.materialCardView;
        if (materialCardViewHelper.clickableForegroundDrawable != null) {
            if (materialCardView.mCompatPadding) {
                iCeil = (int) Math.ceil(((materialCardView.mCardViewDelegate.mCardBackground.mPadding * 1.5f) + (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground() ? materialCardViewHelper.calculateActualCornerPadding() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardViewHelper.materialCardView.mCardViewDelegate.mCardBackground.mPadding + (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground() ? materialCardViewHelper.calculateActualCornerPadding() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = materialCardViewHelper.checkedIconGravity;
            int i6 = (i5 & 8388613) == 8388613 ? ((measuredWidth - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - iCeil2 : materialCardViewHelper.checkedIconMargin;
            int i7 = (i5 & 80) == 80 ? materialCardViewHelper.checkedIconMargin : ((measuredHeight - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - iCeil;
            int i8 = (i5 & 8388613) == 8388613 ? materialCardViewHelper.checkedIconMargin : ((measuredWidth - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - iCeil2;
            int i9 = (i5 & 80) == 80 ? ((measuredHeight - materialCardViewHelper.checkedIconMargin) - materialCardViewHelper.checkedIconSize) - iCeil : materialCardViewHelper.checkedIconMargin;
            if (materialCardView.getLayoutDirection() == 1) {
                i4 = i8;
                i3 = i6;
            } else {
                i3 = i8;
                i4 = i6;
            }
            materialCardViewHelper.clickableForegroundDrawable.setLayerInset(2, i4, i9, i3, i7);
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            if (!this.cardViewHelper.isBackgroundOverwritten) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.cardViewHelper.isBackgroundOverwritten = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        if (this.checked != z) {
            toggle();
        }
    }

    @Override // android.view.View
    public final void setClickable(boolean z) {
        super.setClickable(z);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null) {
            materialCardViewHelper.updateClickable();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public final void setRadius(float f) {
        super.setRadius(f);
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        ShapeAppearanceModel shapeAppearanceModel = materialCardViewHelper.shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = materialCardViewHelper.bgDrawable;
        MaterialCardView materialCardView = materialCardViewHelper.materialCardView;
        ShapeAppearanceModel.Builder builder = shapeAppearanceModel.toBuilder();
        builder.topLeftCornerSize = new AbsoluteCornerSize(f);
        builder.topRightCornerSize = new AbsoluteCornerSize(f);
        builder.bottomRightCornerSize = new AbsoluteCornerSize(f);
        builder.bottomLeftCornerSize = new AbsoluteCornerSize(f);
        materialCardViewHelper.setShapeAppearanceModel(builder.build());
        materialCardViewHelper.fgDrawable.invalidateSelf();
        if (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground() || (materialCardView.mPreventCornerOverlap && !materialShapeDrawable.isRoundRect())) {
            materialCardViewHelper.updateContentPadding();
        }
        if (materialCardViewHelper.shouldAddCornerPaddingOutsideCardBackground()) {
            if (!materialCardViewHelper.isBackgroundOverwritten) {
                super.setBackgroundDrawable(materialCardViewHelper.insetDrawable(materialShapeDrawable));
            }
            materialCardView.setForeground(materialCardViewHelper.insetDrawable(materialCardViewHelper.fgDrawable));
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        RectF rectF = new RectF();
        rectF.set(this.cardViewHelper.bgDrawable.getBounds());
        setClipToOutline(shapeAppearanceModel.isRoundRect(rectF));
        this.cardViewHelper.setShapeAppearanceModel(shapeAppearanceModel);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        MaterialCardViewHelper materialCardViewHelper = this.cardViewHelper;
        if (materialCardViewHelper != null && materialCardViewHelper.checkable && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            MaterialCardViewHelper materialCardViewHelper2 = this.cardViewHelper;
            Drawable drawable = materialCardViewHelper2.rippleDrawable;
            if (drawable != null) {
                Rect bounds = drawable.getBounds();
                int i = bounds.bottom;
                materialCardViewHelper2.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
                materialCardViewHelper2.rippleDrawable.setBounds(bounds.left, bounds.top, bounds.right, i);
            }
            this.cardViewHelper.setChecked(this.checked, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.android.wm.shell.R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, com.android.wm.shell.R.style.Widget_MaterialComponents_CardView), attributeSet, i);
        this.checked = false;
        this.isParentCardViewDoneInitializing = true;
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(getContext(), attributeSet, R$styleable.MaterialCardView, i, com.android.wm.shell.R.style.Widget_MaterialComponents_CardView, new int[0]);
        MaterialCardViewHelper materialCardViewHelper = new MaterialCardViewHelper();
        Rect rect = new Rect();
        materialCardViewHelper.userContentPadding = rect;
        materialCardViewHelper.isBackgroundOverwritten = false;
        materialCardViewHelper.checkedAnimationProgress = 0.0f;
        materialCardViewHelper.materialCardView = this;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(getContext(), attributeSet, i, com.android.wm.shell.R.style.Widget_MaterialComponents_CardView);
        materialCardViewHelper.bgDrawable = materialShapeDrawable;
        materialShapeDrawable.initializeElevationOverlay(getContext());
        materialShapeDrawable.setShadowColor();
        ShapeAppearanceModel.Builder builder = materialShapeDrawable.drawableState.shapeAppearanceModel.toBuilder();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, androidx.cardview.R$styleable.CardView, i, com.android.wm.shell.R.style.CardView);
        if (typedArrayObtainStyledAttributes2.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes2.getDimension(3, 0.0f);
            builder.topLeftCornerSize = new AbsoluteCornerSize(dimension);
            builder.topRightCornerSize = new AbsoluteCornerSize(dimension);
            builder.bottomRightCornerSize = new AbsoluteCornerSize(dimension);
            builder.bottomLeftCornerSize = new AbsoluteCornerSize(dimension);
        }
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable();
        materialCardViewHelper.foregroundContentDrawable = materialShapeDrawable2;
        materialCardViewHelper.setShapeAppearanceModel(builder.build());
        materialCardViewHelper.iconFadeAnimInterpolator = MotionUtils.resolveThemeInterpolator(getContext(), com.android.wm.shell.R.attr.motionEasingLinearInterpolator, AnimationUtils.LINEAR_INTERPOLATOR);
        materialCardViewHelper.iconFadeInAnimDuration = MotionUtils.resolveThemeDuration(com.android.wm.shell.R.attr.motionDurationShort2, 300, getContext());
        materialCardViewHelper.iconFadeOutAnimDuration = MotionUtils.resolveThemeDuration(com.android.wm.shell.R.attr.motionDurationShort1, 300, getContext());
        typedArrayObtainStyledAttributes2.recycle();
        VarHandle.storeStoreFence();
        this.cardViewHelper = materialCardViewHelper;
        materialShapeDrawable.setFillColor(this.mCardViewDelegate.mCardBackground.mBackground);
        Rect rect2 = this.mContentPadding;
        rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        materialCardViewHelper.updateContentPadding();
        ColorStateList colorStateList = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 11);
        materialCardViewHelper.strokeColor = colorStateList;
        if (colorStateList == null) {
            materialCardViewHelper.strokeColor = ColorStateList.valueOf(-1);
        }
        materialCardViewHelper.strokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        materialCardViewHelper.checkable = z;
        setLongClickable(z);
        materialCardViewHelper.checkedIconTint = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 6);
        Drawable drawable = MaterialResources.getDrawable(getContext(), typedArrayObtainStyledAttributes, 2);
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            materialCardViewHelper.checkedIcon = drawableMutate;
            drawableMutate.setTintList(materialCardViewHelper.checkedIconTint);
            materialCardViewHelper.setChecked(this.checked, false);
        } else {
            materialCardViewHelper.checkedIcon = null;
        }
        LayerDrawable layerDrawable = materialCardViewHelper.clickableForegroundDrawable;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(com.android.wm.shell.R.id.mtrl_card_checked_layer_id, materialCardViewHelper.checkedIcon);
        }
        materialCardViewHelper.checkedIconSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        materialCardViewHelper.checkedIconMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        materialCardViewHelper.checkedIconGravity = typedArrayObtainStyledAttributes.getInteger(3, 8388661);
        ColorStateList colorStateList2 = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 7);
        materialCardViewHelper.rippleColor = colorStateList2;
        if (colorStateList2 == null) {
            materialCardViewHelper.rippleColor = ColorStateList.valueOf(MaterialColors.resolveColor(getContext(), MaterialAttributes.resolveTypedValueOrThrow(this, com.android.wm.shell.R.attr.colorControlHighlight)));
        }
        ColorStateList colorStateList3 = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 1);
        materialShapeDrawable2.setFillColor(colorStateList3 == null ? ColorStateList.valueOf(0) : colorStateList3);
        Drawable drawable2 = materialCardViewHelper.rippleDrawable;
        if (drawable2 != null) {
            ((RippleDrawable) drawable2).setColor(materialCardViewHelper.rippleColor);
        }
        materialShapeDrawable.setElevation(this.mCardViewDelegate.this$0.getElevation());
        float f = materialCardViewHelper.strokeWidth;
        ColorStateList colorStateList4 = materialCardViewHelper.strokeColor;
        materialShapeDrawable2.drawableState.strokeWidth = f;
        materialShapeDrawable2.invalidateSelf();
        materialShapeDrawable2.setStrokeColor(colorStateList4);
        super.setBackgroundDrawable(materialCardViewHelper.insetDrawable(materialShapeDrawable));
        Drawable clickableForeground = materialCardViewHelper.shouldUseClickableForeground() ? materialCardViewHelper.getClickableForeground() : materialShapeDrawable2;
        materialCardViewHelper.fgDrawable = clickableForeground;
        setForeground(materialCardViewHelper.insetDrawable(clickableForeground));
        typedArrayObtainStyledAttributes.recycle();
    }
}
