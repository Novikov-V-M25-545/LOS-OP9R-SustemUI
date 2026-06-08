package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatBackgroundHelper;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.TintInfo;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.customview.view.AbsSavedState;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.google.android.material.shape.StateListSizeChange;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MaterialButton extends AppCompatButton implements Checkable, Shapeable {
    public static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    public static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    public static final AnonymousClass1 WIDTH_INCREASE = new AnonymousClass1();
    public String accessibilityClassName;
    public int allowedWidthDecrease;
    public boolean broadcasting;
    public boolean checked;
    public float displayedWidthDecrease;
    public float displayedWidthIncrease;
    public Drawable icon;
    public final int iconGravity;
    public int iconLeft;
    public final int iconPadding;
    public final int iconSize;
    public ColorStateList iconTint;
    public final PorterDuff.Mode iconTintMode;
    public int iconTop;
    public boolean isInHorizontalButtonGroup;
    public final MaterialButtonHelper materialButtonHelper;
    public final LinkedHashSet onCheckedChangeListeners;
    public MaterialButtonGroup.PressedStateTracker onPressedChangeListenerInternal;
    public final boolean opticalCenterEnabled;
    public int opticalCenterShift;
    public int orientation;
    public LinearLayout.LayoutParams originalLayoutParams;
    public int originalPaddingEnd;
    public int originalPaddingStart;
    public float originalWidth;
    public StateListSizeChange sizeChange;
    public int widthChangeMax;
    public SpringAnimation widthIncreaseSpringAnimation;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatPropertyCompat {
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return ((MaterialButton) obj).displayedWidthIncrease;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            MaterialButton materialButton;
            MaterialButton materialButton2;
            MaterialButton materialButton3 = (MaterialButton) obj;
            if (materialButton3.displayedWidthIncrease != f) {
                materialButton3.displayedWidthIncrease = f;
                materialButton3.updatePaddingsAndSizeForWidthAnimation();
                materialButton3.invalidate();
                if (materialButton3.getParent() instanceof MaterialButtonGroup) {
                    MaterialButtonGroup materialButtonGroup = (MaterialButtonGroup) materialButton3.getParent();
                    int i = (int) materialButton3.displayedWidthIncrease;
                    int iIndexOfChild = materialButtonGroup.indexOfChild(materialButton3);
                    if (iIndexOfChild < 0) {
                        return;
                    }
                    int i2 = iIndexOfChild - 1;
                    while (true) {
                        materialButton = null;
                        if (i2 < 0) {
                            materialButton2 = null;
                            break;
                        } else {
                            if (materialButtonGroup.isChildVisible$1(i2)) {
                                materialButton2 = (MaterialButton) materialButtonGroup.getChildAt(i2);
                                break;
                            }
                            i2--;
                        }
                    }
                    int childCount = materialButtonGroup.getChildCount();
                    while (true) {
                        iIndexOfChild++;
                        if (iIndexOfChild >= childCount) {
                            break;
                        } else if (materialButtonGroup.isChildVisible$1(iIndexOfChild)) {
                            materialButton = (MaterialButton) materialButtonGroup.getChildAt(iIndexOfChild);
                            break;
                        }
                    }
                    if (materialButton2 == null && materialButton == null) {
                        return;
                    }
                    if (materialButton2 == null) {
                        materialButton.setDisplayedWidthDecrease(i);
                    }
                    if (materialButton == null) {
                        materialButton2.setDisplayedWidthDecrease(i);
                    }
                    if (materialButton2 == null || materialButton == null) {
                        return;
                    }
                    materialButton2.setDisplayedWidthDecrease(i / 2);
                    materialButton.setDisplayedWidthDecrease((i + 1) / 2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public boolean checked;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                SavedState.class.getClassLoader();
            }
            this.checked = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.checked ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    public final SpringForce createSpringForce() {
        Context context = getContext();
        TypedValue typedValueResolve = MaterialAttributes.resolve(com.android.wm.shell.R.attr.motionSpringFastSpatial, context);
        int[] iArr = R$styleable.MaterialSpring;
        TypedArray typedArrayObtainStyledAttributes = typedValueResolve == null ? context.obtainStyledAttributes(null, iArr, 0, com.android.wm.shell.R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueResolve.resourceId, iArr);
        SpringForce springForce = new SpringForce();
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            springForce.setStiffness(f);
            springForce.setDampingRatio(f2);
            return springForce;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final ColorStateList getBackgroundTintList() {
        TintInfo tintInfo;
        if (isUsingOriginalBackground()) {
            return this.materialButtonHelper.backgroundTint;
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper == null || (tintInfo = appCompatBackgroundHelper.mBackgroundTint) == null) {
            return null;
        }
        return tintInfo.mTintList;
    }

    @Override // android.view.View
    public final PorterDuff.Mode getBackgroundTintMode() {
        TintInfo tintInfo;
        if (isUsingOriginalBackground()) {
            return this.materialButtonHelper.backgroundTintMode;
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper == null || (tintInfo = appCompatBackgroundHelper.mBackgroundTint) == null) {
            return null;
        }
        return tintInfo.mTintMode;
    }

    public final int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean isCheckable() {
        MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
        return materialButtonHelper != null && materialButtonHelper.checkable;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.checked;
    }

    public final boolean isUsingOriginalBackground() {
        MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
        return (materialButtonHelper == null || materialButtonHelper.backgroundOverwritten) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void maybeAnimateSize(boolean r9) {
        /*
            r8 = this;
            com.google.android.material.shape.StateListSizeChange r0 = r8.sizeChange
            if (r0 != 0) goto L6
            goto L85
        L6:
            androidx.dynamicanimation.animation.SpringAnimation r0 = r8.widthIncreaseSpringAnimation
            if (r0 != 0) goto L19
            androidx.dynamicanimation.animation.SpringAnimation r0 = new androidx.dynamicanimation.animation.SpringAnimation
            com.google.android.material.button.MaterialButton$1 r1 = com.google.android.material.button.MaterialButton.WIDTH_INCREASE
            r0.<init>(r8, r1)
            r8.widthIncreaseSpringAnimation = r0
            androidx.dynamicanimation.animation.SpringForce r1 = r8.createSpringForce()
            r0.mSpring = r1
        L19:
            boolean r0 = r8.isInHorizontalButtonGroup
            if (r0 == 0) goto L85
            int r0 = r8.widthChangeMax
            com.google.android.material.shape.StateListSizeChange r1 = r8.sizeChange
            int[] r2 = r8.getDrawableState()
            int[][] r3 = r1.stateSpecs
            r4 = 0
            r5 = r4
        L29:
            int r6 = r1.stateCount
            r7 = -1
            if (r5 >= r6) goto L3a
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L37
            goto L3b
        L37:
            int r5 = r5 + 1
            goto L29
        L3a:
            r5 = r7
        L3b:
            if (r5 >= 0) goto L54
            int[] r2 = android.util.StateSet.WILD_CARD
            int[][] r3 = r1.stateSpecs
            r5 = r4
        L42:
            int r6 = r1.stateCount
            if (r5 >= r6) goto L53
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L50
            r7 = r5
            goto L53
        L50:
            int r5 = r5 + 1
            goto L42
        L53:
            r5 = r7
        L54:
            if (r5 >= 0) goto L59
            com.google.android.material.shape.StateListSizeChange$SizeChange r1 = r1.defaultSizeChange
            goto L5d
        L59:
            com.google.android.material.shape.StateListSizeChange$SizeChange[] r1 = r1.sizeChanges
            r1 = r1[r5]
        L5d:
            com.google.android.material.shape.StateListSizeChange$SizeChangeAmount r1 = r1.widthChange
            int r2 = r8.getWidth()
            float r3 = r1.amount
            com.google.android.material.shape.StateListSizeChange$SizeChangeType r1 = r1.type
            com.google.android.material.shape.StateListSizeChange$SizeChangeType r5 = com.google.android.material.shape.StateListSizeChange.SizeChangeType.PERCENT
            if (r1 != r5) goto L6f
            float r1 = (float) r2
            float r3 = r3 * r1
        L6d:
            int r4 = (int) r3
            goto L74
        L6f:
            com.google.android.material.shape.StateListSizeChange$SizeChangeType r2 = com.google.android.material.shape.StateListSizeChange.SizeChangeType.PIXELS
            if (r1 != r2) goto L74
            goto L6d
        L74:
            int r0 = java.lang.Math.min(r0, r4)
            androidx.dynamicanimation.animation.SpringAnimation r1 = r8.widthIncreaseSpringAnimation
            float r0 = (float) r0
            r1.animateToFinalPosition(r0)
            if (r9 == 0) goto L85
            androidx.dynamicanimation.animation.SpringAnimation r8 = r8.widthIncreaseSpringAnimation
            r8.skipToEnd()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.maybeAnimateSize(boolean):void");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isUsingOriginalBackground()) {
            MaterialShapeUtils.setParentAbsoluteElevation(this, this.materialButtonHelper.getMaterialShapeDrawable(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isCheckable()) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (this.checked) {
            Button.mergeDrawableStates(iArrOnCreateDrawableState, CHECKED_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        String name;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (TextUtils.isEmpty(this.accessibilityClassName)) {
            name = (isCheckable() ? CompoundButton.class : Button.class).getName();
        } else {
            name = this.accessibilityClassName;
        }
        accessibilityEvent.setClassName(name);
        accessibilityEvent.setChecked(this.checked);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String name;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (TextUtils.isEmpty(this.accessibilityClassName)) {
            name = (isCheckable() ? CompoundButton.class : Button.class).getName();
        } else {
            name = this.accessibilityClassName;
        }
        accessibilityNodeInfo.setClassName(name);
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setChecked(this.checked);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.orientation != i6) {
            this.orientation = i6;
            this.originalWidth = -1.0f;
        }
        if (this.originalWidth == -1.0f) {
            this.originalWidth = getMeasuredWidth();
            if (this.originalLayoutParams == null && (getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).buttonSizeChange != null) {
                this.originalLayoutParams = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.originalLayoutParams);
                layoutParams.width = (int) this.originalWidth;
                setLayoutParams(layoutParams);
            }
        }
        boolean z2 = false;
        if (this.allowedWidthDecrease == -1) {
            Drawable drawable = this.icon;
            if (drawable == null) {
                i5 = 0;
            } else {
                int i7 = this.iconPadding;
                int intrinsicWidth = this.iconSize;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                }
                i5 = i7 + intrinsicWidth;
            }
            this.allowedWidthDecrease = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.originalPaddingStart == -1) {
            this.originalPaddingStart = getPaddingStart();
        }
        if (this.originalPaddingEnd == -1) {
            this.originalPaddingEnd = getPaddingEnd();
        }
        if ((getParent() instanceof MaterialButtonGroup) && ((MaterialButtonGroup) getParent()).getOrientation() == 0) {
            z2 = true;
        }
        this.isInHorizontalButtonGroup = z2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.mSuperState);
        setCheckedInternal$1(savedState.checked);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.checked = this.checked;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.materialButtonHelper.toggleCheckedStateOnClick) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.icon != null) {
            if (this.icon.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public final void resetIconDrawable() {
        int i = this.iconGravity;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.icon, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.icon, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.icon, null, null);
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        if (!isUsingOriginalBackground()) {
            super.setBackgroundColor(i);
            return;
        }
        MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
        if (materialButtonHelper.getMaterialShapeDrawable(false) != null) {
            materialButtonHelper.getMaterialShapeDrawable(false).setTint(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (!isUsingOriginalBackground()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
        materialButtonHelper.backgroundOverwritten = true;
        MaterialButton materialButton = materialButtonHelper.materialButton;
        materialButton.setSupportBackgroundTintList(materialButtonHelper.backgroundTint);
        materialButton.setSupportBackgroundTintMode(materialButtonHelper.backgroundTintMode);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? AppCompatResources.getDrawable(i, getContext()) : null);
    }

    @Override // android.view.View
    public final void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public final void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        setCheckedInternal$1(z);
    }

    public final void setCheckedInternal$1(boolean z) {
        if (!isCheckable() || this.checked == z) {
            return;
        }
        this.checked = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.checked;
            if (!materialButtonToggleGroup.skipCheckedStateTracker) {
                materialButtonToggleGroup.checkInternal(getId(), z2);
            }
        }
        if (this.broadcasting) {
            return;
        }
        this.broadcasting = true;
        Iterator it = this.onCheckedChangeListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        this.broadcasting = false;
    }

    public final void setDisplayedWidthDecrease(int i) {
        this.displayedWidthDecrease = Math.min(i, this.allowedWidthDecrease);
        updatePaddingsAndSizeForWidthAnimation();
        invalidate();
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        if (isUsingOriginalBackground()) {
            this.materialButtonHelper.getMaterialShapeDrawable(false).setElevation(f);
        }
    }

    public final void setIcon(Drawable drawable) {
        if (this.icon != drawable) {
            this.icon = drawable;
            updateIcon(true);
            updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void setPressed(boolean z) {
        MaterialButtonGroup.PressedStateTracker pressedStateTracker = this.onPressedChangeListenerInternal;
        if (pressedStateTracker != null) {
            pressedStateTracker.this$0.invalidate();
        }
        super.setPressed(z);
        maybeAnimateSize(false);
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel) {
        if (!isUsingOriginalBackground()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.materialButtonHelper.setShapeAppearanceModel(shapeAppearanceModel);
    }

    public final void setShouldDrawSurfaceColorStroke(boolean z) {
        if (isUsingOriginalBackground()) {
            MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
            materialButtonHelper.shouldDrawSurfaceColorStroke = z;
            materialButtonHelper.updateStroke();
        }
    }

    public final void setStrokeColor(ColorStateList colorStateList) {
        if (isUsingOriginalBackground()) {
            MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
            if (materialButtonHelper.strokeColor != colorStateList) {
                materialButtonHelper.strokeColor = colorStateList;
                materialButtonHelper.updateStroke();
            }
        }
    }

    public final void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (isUsingOriginalBackground()) {
            MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
            if (materialButtonHelper.backgroundTint != colorStateList) {
                materialButtonHelper.backgroundTint = colorStateList;
                if (materialButtonHelper.getMaterialShapeDrawable(false) != null) {
                    materialButtonHelper.getMaterialShapeDrawable(false).setTintList(materialButtonHelper.backgroundTint);
                    return;
                }
                return;
            }
            return;
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            if (appCompatBackgroundHelper.mBackgroundTint == null) {
                appCompatBackgroundHelper.mBackgroundTint = new TintInfo();
            }
            TintInfo tintInfo = appCompatBackgroundHelper.mBackgroundTint;
            tintInfo.mTintList = colorStateList;
            tintInfo.mHasTintList = true;
            appCompatBackgroundHelper.applySupportBackgroundTint();
        }
    }

    public final void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (isUsingOriginalBackground()) {
            MaterialButtonHelper materialButtonHelper = this.materialButtonHelper;
            if (materialButtonHelper.backgroundTintMode != mode) {
                materialButtonHelper.backgroundTintMode = mode;
                if (materialButtonHelper.getMaterialShapeDrawable(false) == null || materialButtonHelper.backgroundTintMode == null) {
                    return;
                }
                materialButtonHelper.getMaterialShapeDrawable(false).setTintMode(materialButtonHelper.backgroundTintMode);
                return;
            }
            return;
        }
        AppCompatBackgroundHelper appCompatBackgroundHelper = this.mBackgroundTintHelper;
        if (appCompatBackgroundHelper != null) {
            if (appCompatBackgroundHelper.mBackgroundTint == null) {
                appCompatBackgroundHelper.mBackgroundTint = new TintInfo();
            }
            TintInfo tintInfo = appCompatBackgroundHelper.mBackgroundTint;
            tintInfo.mTintMode = mode;
            tintInfo.mHasTintMode = true;
            appCompatBackgroundHelper.applySupportBackgroundTint();
        }
    }

    @Override // android.view.View
    public final void setTextAlignment(int i) {
        super.setTextAlignment(i);
        updateIconPosition(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView
    public final void setWidth(int i) {
        this.originalWidth = -1.0f;
        super.setWidth(i);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setCheckedInternal$1(!this.checked);
    }

    public final void updateIcon(boolean z) {
        Drawable drawable = this.icon;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.icon = drawableMutate;
            drawableMutate.setTintList(this.iconTint);
            PorterDuff.Mode mode = this.iconTintMode;
            if (mode != null) {
                this.icon.setTintMode(mode);
            }
            int intrinsicWidth = this.iconSize;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.icon.getIntrinsicWidth();
            }
            int intrinsicHeight = this.iconSize;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.icon.getIntrinsicHeight();
            }
            Drawable drawable2 = this.icon;
            int i = this.iconLeft;
            int i2 = this.iconTop;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.icon.setVisible(true, z);
        }
        if (z) {
            resetIconDrawable();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.iconGravity;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.icon) || (((i3 == 3 || i3 == 4) && drawable5 != this.icon) || ((i3 == 16 || i3 == 32) && drawable4 != this.icon))) {
            resetIconDrawable();
        }
    }

    public final void updateIconPosition(int i, int i2) {
        Layout.Alignment alignment;
        int iMin;
        if (this.icon == null || getLayout() == null) {
            return;
        }
        int i3 = this.iconGravity;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.iconLeft = 0;
                if (i3 == 16) {
                    this.iconTop = 0;
                    updateIcon(false);
                    return;
                }
                int intrinsicHeight = this.iconSize;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.icon.getIntrinsicHeight();
                }
                if (getLineCount() > 1) {
                    iMin = getLayout().getHeight();
                } else {
                    TextPaint paint = getPaint();
                    String string = getText().toString();
                    if (getTransformationMethod() != null) {
                        string = getTransformationMethod().getTransformation(string, this).toString();
                    }
                    Rect rect = new Rect();
                    paint.getTextBounds(string, 0, string.length(), rect);
                    iMin = Math.min(rect.height(), getLayout().getHeight());
                }
                int iMax = Math.max(0, (((((i2 - iMin) - getPaddingTop()) - intrinsicHeight) - this.iconPadding) - getPaddingBottom()) / 2);
                if (this.iconTop != iMax) {
                    this.iconTop = iMax;
                    updateIcon(false);
                    return;
                }
                return;
            }
            return;
        }
        this.iconTop = 0;
        int textAlignment = getTextAlignment();
        if (textAlignment != 1) {
            alignment = (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
        } else {
            int gravity = getGravity() & 8388615;
            alignment = gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
        }
        int i4 = this.iconGravity;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && alignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && alignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.iconLeft = 0;
            updateIcon(false);
            return;
        }
        int intrinsicWidth = this.iconSize;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.icon.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - this.iconPadding) - getPaddingStart();
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.iconGravity == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.iconLeft != textLayoutWidth) {
            this.iconLeft = textLayoutWidth;
            updateIcon(false);
        }
    }

    public final void updatePaddingsAndSizeForWidthAnimation() {
        int i = (int) (this.displayedWidthIncrease - this.displayedWidthDecrease);
        int i2 = (i / 2) + this.opticalCenterShift;
        getLayoutParams().width = (int) (this.originalWidth + i);
        setPaddingRelative(this.originalPaddingStart + i2, getPaddingTop(), (this.originalPaddingEnd + i) - i2, getPaddingBottom());
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.android.wm.shell.R.attr.materialButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) {
        ShapeAppearanceModel shapeAppearanceModelBuild;
        int i2;
        int i3;
        boolean z;
        super(MaterialThemeOverlay.wrap(i, com.android.wm.shell.R.style.Widget_MaterialComponents_Button, context, attributeSet, new int[]{com.android.wm.shell.R.attr.materialSizeOverlay}), attributeSet, i);
        this.onCheckedChangeListeners = new LinkedHashSet();
        int iResolveColor = 0;
        this.checked = false;
        this.broadcasting = false;
        this.orientation = -1;
        this.originalWidth = -1.0f;
        this.originalPaddingStart = -1;
        this.originalPaddingEnd = -1;
        this.allowedWidthDecrease = -1;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.MaterialButton, i, com.android.wm.shell.R.style.Widget_MaterialComponents_Button, new int[0]);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        this.iconPadding = dimensionPixelSize;
        int i4 = typedArrayObtainStyledAttributes.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.iconTintMode = ViewUtils.parseTintMode(i4);
        this.iconTint = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 15);
        this.icon = MaterialResources.getDrawable(getContext(), typedArrayObtainStyledAttributes, 11);
        this.iconGravity = typedArrayObtainStyledAttributes.getInteger(12, 1);
        this.iconSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        StateListShapeAppearanceModel stateListShapeAppearanceModelCreate = StateListShapeAppearanceModel.create(context2, typedArrayObtainStyledAttributes, 19);
        if (stateListShapeAppearanceModelCreate != null) {
            shapeAppearanceModelBuild = stateListShapeAppearanceModelCreate.getDefaultShape();
        } else {
            shapeAppearanceModelBuild = ShapeAppearanceModel.builder(context2, attributeSet, i, com.android.wm.shell.R.style.Widget_MaterialComponents_Button).build();
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(17, false);
        MaterialButtonHelper materialButtonHelper = new MaterialButtonHelper();
        materialButtonHelper.shouldDrawSurfaceColorStroke = false;
        materialButtonHelper.backgroundOverwritten = false;
        materialButtonHelper.toggleCheckedStateOnClick = true;
        materialButtonHelper.materialButton = this;
        materialButtonHelper.shapeAppearanceModel = shapeAppearanceModelBuild;
        VarHandle.storeStoreFence();
        this.materialButtonHelper = materialButtonHelper;
        materialButtonHelper.insetLeft = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        materialButtonHelper.insetRight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        materialButtonHelper.insetTop = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        materialButtonHelper.insetBottom = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1);
            ShapeAppearanceModel.Builder builder = materialButtonHelper.shapeAppearanceModel.toBuilder();
            builder.topLeftCornerSize = new AbsoluteCornerSize(dimensionPixelSize2);
            builder.topRightCornerSize = new AbsoluteCornerSize(dimensionPixelSize2);
            builder.bottomRightCornerSize = new AbsoluteCornerSize(dimensionPixelSize2);
            builder.bottomLeftCornerSize = new AbsoluteCornerSize(dimensionPixelSize2);
            materialButtonHelper.setShapeAppearanceModel(builder.build());
        }
        materialButtonHelper.strokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, 0);
        materialButtonHelper.backgroundTintMode = ViewUtils.parseTintMode(typedArrayObtainStyledAttributes.getInt(8, -1));
        materialButtonHelper.backgroundTint = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 7);
        materialButtonHelper.strokeColor = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 21);
        materialButtonHelper.rippleColor = MaterialResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes, 18);
        materialButtonHelper.checkable = typedArrayObtainStyledAttributes.getBoolean(6, false);
        materialButtonHelper.elevation = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        materialButtonHelper.toggleCheckedStateOnClick = typedArrayObtainStyledAttributes.getBoolean(23, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            materialButtonHelper.backgroundOverwritten = true;
            setSupportBackgroundTintList(materialButtonHelper.backgroundTint);
            setSupportBackgroundTintMode(materialButtonHelper.backgroundTintMode);
            i2 = 1;
        } else {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialButtonHelper.shapeAppearanceModel);
            StateListShapeAppearanceModel stateListShapeAppearanceModel = materialButtonHelper.stateListShapeAppearanceModel;
            if (stateListShapeAppearanceModel != null) {
                materialShapeDrawable.setStateListShapeAppearanceModel(stateListShapeAppearanceModel);
            }
            SpringForce springForce = materialButtonHelper.cornerSpringForce;
            if (springForce != null) {
                materialShapeDrawable.setCornerSpringForce(springForce);
            }
            MaterialButton$$ExternalSyntheticLambda0 materialButton$$ExternalSyntheticLambda0 = materialButtonHelper.onCornerSizeChangeListener;
            if (materialButton$$ExternalSyntheticLambda0 != null) {
                materialShapeDrawable.onCornerSizeChangeListener = materialButton$$ExternalSyntheticLambda0;
            }
            materialShapeDrawable.initializeElevationOverlay(getContext());
            materialShapeDrawable.setTintList(materialButtonHelper.backgroundTint);
            PorterDuff.Mode mode2 = materialButtonHelper.backgroundTintMode;
            if (mode2 != null) {
                materialShapeDrawable.setTintMode(mode2);
            }
            float f = materialButtonHelper.strokeWidth;
            i2 = 1;
            ColorStateList colorStateList = materialButtonHelper.strokeColor;
            materialShapeDrawable.drawableState.strokeWidth = f;
            materialShapeDrawable.invalidateSelf();
            materialShapeDrawable.setStrokeColor(colorStateList);
            MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialButtonHelper.shapeAppearanceModel);
            StateListShapeAppearanceModel stateListShapeAppearanceModel2 = materialButtonHelper.stateListShapeAppearanceModel;
            if (stateListShapeAppearanceModel2 != null) {
                materialShapeDrawable2.setStateListShapeAppearanceModel(stateListShapeAppearanceModel2);
            }
            SpringForce springForce2 = materialButtonHelper.cornerSpringForce;
            if (springForce2 != null) {
                materialShapeDrawable2.setCornerSpringForce(springForce2);
            }
            materialShapeDrawable2.setTint(0);
            float f2 = materialButtonHelper.strokeWidth;
            if (materialButtonHelper.shouldDrawSurfaceColorStroke) {
                i3 = 0;
                iResolveColor = MaterialColors.resolveColor(getContext(), MaterialAttributes.resolveTypedValueOrThrow(this, com.android.wm.shell.R.attr.colorSurface));
            } else {
                i3 = 0;
            }
            materialShapeDrawable2.drawableState.strokeWidth = f2;
            materialShapeDrawable2.invalidateSelf();
            materialShapeDrawable2.setStrokeColor(ColorStateList.valueOf(iResolveColor));
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialButtonHelper.shapeAppearanceModel);
            materialButtonHelper.maskDrawable = materialShapeDrawable3;
            StateListShapeAppearanceModel stateListShapeAppearanceModel3 = materialButtonHelper.stateListShapeAppearanceModel;
            if (stateListShapeAppearanceModel3 != null) {
                materialShapeDrawable3.setStateListShapeAppearanceModel(stateListShapeAppearanceModel3);
            }
            SpringForce springForce3 = materialButtonHelper.cornerSpringForce;
            if (springForce3 != null) {
                materialButtonHelper.maskDrawable.setCornerSpringForce(springForce3);
            }
            materialButtonHelper.maskDrawable.setTint(-1);
            ColorStateList colorStateListValueOf = materialButtonHelper.rippleColor;
            colorStateListValueOf = colorStateListValueOf == null ? ColorStateList.valueOf(i3) : colorStateListValueOf;
            Drawable[] drawableArr = new Drawable[2];
            drawableArr[i3] = materialShapeDrawable2;
            drawableArr[1] = materialShapeDrawable;
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf, new InsetDrawable((Drawable) new LayerDrawable(drawableArr), materialButtonHelper.insetLeft, materialButtonHelper.insetTop, materialButtonHelper.insetRight, materialButtonHelper.insetBottom), materialButtonHelper.maskDrawable);
            materialButtonHelper.rippleDrawable = rippleDrawable;
            super.setBackgroundDrawable(rippleDrawable);
            MaterialShapeDrawable materialShapeDrawable4 = materialButtonHelper.getMaterialShapeDrawable(i3);
            if (materialShapeDrawable4 != null) {
                materialShapeDrawable4.setElevation(materialButtonHelper.elevation);
                materialShapeDrawable4.setState(getDrawableState());
            }
        }
        setPaddingRelative(paddingStart + materialButtonHelper.insetLeft, paddingTop + materialButtonHelper.insetTop, paddingEnd + materialButtonHelper.insetRight, paddingBottom + materialButtonHelper.insetBottom);
        int i5 = i2;
        setCheckedInternal$1(typedArrayObtainStyledAttributes.getBoolean(i5, false));
        if (stateListShapeAppearanceModelCreate != null) {
            materialButtonHelper.cornerSpringForce = createSpringForce();
            if (materialButtonHelper.stateListShapeAppearanceModel != null) {
                materialButtonHelper.updateButtonShape();
            }
            materialButtonHelper.stateListShapeAppearanceModel = stateListShapeAppearanceModelCreate;
            materialButtonHelper.updateButtonShape();
        }
        if (this.opticalCenterEnabled != z2) {
            this.opticalCenterEnabled = z2;
            if (z2) {
                MaterialButton$$ExternalSyntheticLambda0 materialButton$$ExternalSyntheticLambda02 = new MaterialButton$$ExternalSyntheticLambda0();
                materialButton$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                materialButtonHelper.onCornerSizeChangeListener = materialButton$$ExternalSyntheticLambda02;
                z = false;
                MaterialShapeDrawable materialShapeDrawable5 = materialButtonHelper.getMaterialShapeDrawable(false);
                if (materialShapeDrawable5 != null) {
                    materialShapeDrawable5.onCornerSizeChangeListener = materialButton$$ExternalSyntheticLambda02;
                }
            } else {
                z = false;
                materialButtonHelper.onCornerSizeChangeListener = null;
                MaterialShapeDrawable materialShapeDrawable6 = materialButtonHelper.getMaterialShapeDrawable(false);
                if (materialShapeDrawable6 != null) {
                    materialShapeDrawable6.onCornerSizeChangeListener = null;
                }
            }
            MaterialButton$$ExternalSyntheticLambda1 materialButton$$ExternalSyntheticLambda1 = new MaterialButton$$ExternalSyntheticLambda1();
            materialButton$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            post(materialButton$$ExternalSyntheticLambda1);
        } else {
            z = false;
        }
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(dimensionPixelSize);
        updateIcon(this.icon != null ? i5 : z);
    }
}
