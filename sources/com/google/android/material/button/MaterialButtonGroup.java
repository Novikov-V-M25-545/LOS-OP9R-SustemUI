package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.StateListCornerSize;
import com.google.android.material.shape.StateListShapeAppearanceModel;
import com.google.android.material.shape.StateListSizeChange;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MaterialButtonGroup extends LinearLayout {
    public static final Object OVERFLOW_BUTTON_TAG = null;
    public StateListSizeChange buttonSizeChange;
    public Map buttonToMenuItemMapping;
    public Integer[] childOrder;
    public MaterialButtonGroup$$ExternalSyntheticLambda0 childOrderComparator;
    public boolean childShapesDirty;
    public StateListShapeAppearanceModel groupStateListShapeAppearance;
    public StateListCornerSize innerCornerSize;
    public List originalChildShapeAppearanceModels;
    public List originalChildStateListShapeAppearanceModels;
    public List overflowButtonsList;
    public int overflowMode;
    public Map popupMenuItemToButtonMapping;
    public PressedStateTracker pressedStateTracker;
    public int spacing;
    public List tempOverflowButtonsList;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutParams extends LinearLayout.LayoutParams {
        public Drawable overflowIcon;
        public CharSequence overflowText;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.overflowIcon = null;
            this.overflowText = null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PressedStateTracker {
        public /* synthetic */ MaterialButtonToggleGroup this$0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        recoverAllChildrenLayoutParams();
        this.childShapesDirty = true;
        int iIndexOfChild = indexOfChild(null);
        if (iIndexOfChild < 0 || i != -1) {
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, iIndexOfChild, layoutParams);
        }
        MaterialButton materialButton = (MaterialButton) view;
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
        materialButton.onPressedChangeListenerInternal = this.pressedStateTracker;
        List list = this.originalChildShapeAppearanceModels;
        if (!materialButton.isUsingOriginalBackground()) {
            throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        }
        list.add(materialButton.materialButtonHelper.shapeAppearanceModel);
        List list2 = this.originalChildStateListShapeAppearanceModels;
        if (!materialButton.isUsingOriginalBackground()) {
            throw new IllegalStateException("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        }
        list2.add(materialButton.materialButtonHelper.stateListShapeAppearanceModel);
        materialButton.setEnabled(isEnabled());
    }

    public final void adjustChildMarginsAndUpdateLayout() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            MaterialButton materialButton2 = (MaterialButton) getChildAt(i - 1);
            if (this.spacing <= 0) {
                iMin = Math.min(materialButton.isUsingOriginalBackground() ? materialButton.materialButtonHelper.strokeWidth : 0, materialButton2.isUsingOriginalBackground() ? materialButton2.materialButtonHelper.strokeWidth : 0);
                materialButton.setShouldDrawSurfaceColorStroke(true);
                materialButton2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButton.setShouldDrawSurfaceColorStroke(false);
                materialButton2.setShouldDrawSurfaceColorStroke(false);
                iMin = 0;
            }
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(this.spacing - iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = this.spacing - iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : new LayoutParams(layoutParams3.width, layoutParams3.height);
        if (getOrientation() == 1) {
            layoutParams4.topMargin = 0;
            layoutParams4.bottomMargin = 0;
        } else {
            layoutParams4.setMarginEnd(0);
            layoutParams4.setMarginStart(0);
            layoutParams4.leftMargin = 0;
            layoutParams4.rightMargin = 0;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.childOrderComparator);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.childOrder = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.childOrder;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public final int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (isChildVisible$1(i)) {
                return i;
            }
        }
        return -1;
    }

    public final boolean isChildVisible$1(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        float fMax;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            recoverAllChildrenLayoutParams();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int childCount = getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    childCount = -1;
                    break;
                } else if (isChildVisible$1(childCount)) {
                    break;
                } else {
                    childCount--;
                }
            }
            if (firstVisibleChildIndex == -1 || this.buttonSizeChange == null || getChildCount() == 0) {
                return;
            }
            int iMin = Integer.MAX_VALUE;
            for (int i5 = firstVisibleChildIndex; i5 <= childCount; i5++) {
                if (isChildVisible$1(i5)) {
                    if (isChildVisible$1(i5) && this.buttonSizeChange != null) {
                        MaterialButton materialButton3 = (MaterialButton) getChildAt(i5);
                        StateListSizeChange stateListSizeChange = this.buttonSizeChange;
                        int width = materialButton3.getWidth();
                        int i6 = -width;
                        for (int i7 = 0; i7 < stateListSizeChange.stateCount; i7++) {
                            StateListSizeChange.SizeChangeAmount sizeChangeAmount = stateListSizeChange.sizeChanges[i7].widthChange;
                            StateListSizeChange.SizeChangeType sizeChangeType = sizeChangeAmount.type;
                            float f = sizeChangeAmount.amount;
                            if (sizeChangeType == StateListSizeChange.SizeChangeType.PIXELS) {
                                fMax = Math.max(i6, f);
                            } else if (sizeChangeType == StateListSizeChange.SizeChangeType.PERCENT) {
                                fMax = Math.max(i6, width * f);
                            }
                            i6 = (int) fMax;
                        }
                        int iMax = Math.max(0, i6);
                        int i8 = i5 - 1;
                        while (true) {
                            materialButton = null;
                            if (i8 < 0) {
                                materialButton2 = null;
                                break;
                            } else {
                                if (isChildVisible$1(i8)) {
                                    materialButton2 = (MaterialButton) getChildAt(i8);
                                    break;
                                }
                                i8--;
                            }
                        }
                        int i9 = materialButton2 == null ? 0 : materialButton2.allowedWidthDecrease;
                        int childCount2 = getChildCount();
                        int i10 = i5 + 1;
                        while (true) {
                            if (i10 >= childCount2) {
                                break;
                            }
                            if (isChildVisible$1(i10)) {
                                materialButton = (MaterialButton) getChildAt(i10);
                                break;
                            }
                            i10++;
                        }
                        iMin = Math.min(iMax, i9 + (materialButton != null ? materialButton.allowedWidthDecrease : 0));
                    }
                    if (i5 != firstVisibleChildIndex && i5 != childCount) {
                        iMin /= 2;
                    }
                    iMin = Math.min(iMin, iMin);
                }
            }
            int i11 = firstVisibleChildIndex;
            while (i11 <= childCount) {
                if (isChildVisible$1(i11)) {
                    MaterialButton materialButton4 = (MaterialButton) getChildAt(i11);
                    StateListSizeChange stateListSizeChange2 = this.buttonSizeChange;
                    if (materialButton4.sizeChange != stateListSizeChange2) {
                        materialButton4.sizeChange = stateListSizeChange2;
                        materialButton4.maybeAnimateSize(true);
                    }
                    MaterialButton materialButton5 = (MaterialButton) getChildAt(i11);
                    int i12 = (i11 == firstVisibleChildIndex || i11 == childCount) ? iMin : iMin * 2;
                    if (materialButton5.widthChangeMax != i12) {
                        materialButton5.widthChangeMax = i12;
                        materialButton5.maybeAnimateSize(true);
                    }
                }
                i11++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        adjustChildMarginsAndUpdateLayout();
        updateChildShapes();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).onPressedChangeListenerInternal = null;
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.originalChildShapeAppearanceModels.remove(iIndexOfChild);
            this.originalChildStateListShapeAppearanceModels.remove(iIndexOfChild);
        }
        this.childShapesDirty = true;
        updateChildShapes();
        recoverAllChildrenLayoutParams();
        adjustChildMarginsAndUpdateLayout();
    }

    public final void recoverAllChildrenLayoutParams() {
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            LinearLayout.LayoutParams layoutParams = materialButton.originalLayoutParams;
            if (layoutParams != null) {
                materialButton.setLayoutParams(layoutParams);
                materialButton.originalLayoutParams = null;
                materialButton.originalWidth = -1.0f;
            }
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z);
        }
    }

    @Override // android.widget.LinearLayout
    public final void setOrientation(int i) {
        if (getOrientation() != i) {
            this.childShapesDirty = true;
        }
        super.setOrientation(i);
    }

    public void updateChildShapes() {
        StateListShapeAppearanceModel.Builder builder;
        boolean z;
        int i;
        if (!(this.innerCornerSize == null && this.groupStateListShapeAppearance == null) && this.childShapesDirty) {
            this.childShapesDirty = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            boolean z2 = true;
            int childCount2 = getChildCount() - 1;
            while (true) {
                if (childCount2 < 0) {
                    childCount2 = -1;
                    break;
                } else if (isChildVisible$1(childCount2)) {
                    break;
                } else {
                    childCount2--;
                }
            }
            int i2 = 0;
            while (i2 < childCount) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                if (materialButton.getVisibility() == 8) {
                    z = z2;
                } else {
                    boolean z3 = i2 == firstVisibleChildIndex ? z2 : false;
                    boolean z4 = i2 == childCount2 ? z2 : false;
                    StateListShapeAppearanceModel stateListShapeAppearanceModel = this.groupStateListShapeAppearance;
                    if (stateListShapeAppearanceModel == null || (!z3 && !z4)) {
                        stateListShapeAppearanceModel = (StateListShapeAppearanceModel) ((ArrayList) this.originalChildStateListShapeAppearanceModels).get(i2);
                    }
                    if (stateListShapeAppearanceModel == null) {
                        builder = new StateListShapeAppearanceModel.Builder((ShapeAppearanceModel) ((ArrayList) this.originalChildShapeAppearanceModels).get(i2));
                    } else {
                        StateListShapeAppearanceModel.Builder builder2 = new StateListShapeAppearanceModel.Builder();
                        int i3 = stateListShapeAppearanceModel.stateCount;
                        builder2.stateCount = i3;
                        builder2.defaultShape = stateListShapeAppearanceModel.defaultShape;
                        int[][] iArr = stateListShapeAppearanceModel.stateSpecs;
                        int[][] iArr2 = new int[iArr.length][];
                        builder2.stateSpecs = iArr2;
                        ShapeAppearanceModel[] shapeAppearanceModelArr = stateListShapeAppearanceModel.shapeAppearanceModels;
                        builder2.shapeAppearanceModels = new ShapeAppearanceModel[shapeAppearanceModelArr.length];
                        System.arraycopy(iArr, 0, iArr2, 0, i3);
                        System.arraycopy(shapeAppearanceModelArr, 0, builder2.shapeAppearanceModels, 0, builder2.stateCount);
                        builder2.topLeftCornerSizeOverride = stateListShapeAppearanceModel.topLeftCornerSizeOverride;
                        builder2.topRightCornerSizeOverride = stateListShapeAppearanceModel.topRightCornerSizeOverride;
                        builder2.bottomLeftCornerSizeOverride = stateListShapeAppearanceModel.bottomLeftCornerSizeOverride;
                        builder2.bottomRightCornerSizeOverride = stateListShapeAppearanceModel.bottomRightCornerSizeOverride;
                        builder = builder2;
                    }
                    boolean z5 = getOrientation() == 0;
                    boolean z6 = getLayoutDirection() == 1;
                    if (z5) {
                        i = z3 ? 5 : 0;
                        if (z4) {
                            i |= 10;
                        }
                        if (z6) {
                            z = true;
                            i = ((i & 10) >> 1) | ((i & 5) << 1);
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                        i = z3 ? 3 : 0;
                        if (z4) {
                            i |= 12;
                        }
                    }
                    int i4 = ~i;
                    StateListCornerSize stateListCornerSize = this.innerCornerSize;
                    if ((i4 | 1) == i4) {
                        builder.topLeftCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 2) == i4) {
                        builder.topRightCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 4) == i4) {
                        builder.bottomLeftCornerSizeOverride = stateListCornerSize;
                    }
                    if ((i4 | 8) == i4) {
                        builder.bottomRightCornerSizeOverride = stateListCornerSize;
                    }
                    StateListShapeAppearanceModel stateListShapeAppearanceModelBuild = builder.build();
                    if (!stateListShapeAppearanceModelBuild.isStateful()) {
                        materialButton.setShapeAppearanceModel(stateListShapeAppearanceModelBuild.getDefaultShape());
                    } else {
                        if (!materialButton.isUsingOriginalBackground()) {
                            throw new IllegalStateException("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
                        }
                        if (materialButton.materialButtonHelper.cornerSpringForce == null && stateListShapeAppearanceModelBuild.isStateful()) {
                            MaterialButtonHelper materialButtonHelper = materialButton.materialButtonHelper;
                            materialButtonHelper.cornerSpringForce = materialButton.createSpringForce();
                            if (materialButtonHelper.stateListShapeAppearanceModel != null) {
                                materialButtonHelper.updateButtonShape();
                            }
                        }
                        MaterialButtonHelper materialButtonHelper2 = materialButton.materialButtonHelper;
                        materialButtonHelper2.stateListShapeAppearanceModel = stateListShapeAppearanceModelBuild;
                        materialButtonHelper2.updateButtonShape();
                    }
                }
                i2++;
                z2 = z;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateLayoutParams(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateLayoutParams(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.overflowIcon = null;
        layoutParams.overflowText = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialButtonGroup_Layout);
        layoutParams.overflowIcon = typedArrayObtainStyledAttributes.getDrawable(0);
        layoutParams.overflowText = typedArrayObtainStyledAttributes.getText(1);
        typedArrayObtainStyledAttributes.recycle();
        return layoutParams;
    }

    public static LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LayoutParams layoutParams2 = new LayoutParams((LinearLayout.LayoutParams) layoutParams);
            layoutParams2.overflowIcon = null;
            layoutParams2.overflowText = null;
            return layoutParams2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams3 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams3.overflowIcon = null;
            layoutParams3.overflowText = null;
            return layoutParams3;
        }
        LayoutParams layoutParams4 = new LayoutParams(layoutParams);
        layoutParams4.overflowIcon = null;
        layoutParams4.overflowText = null;
        return layoutParams4;
    }
}
