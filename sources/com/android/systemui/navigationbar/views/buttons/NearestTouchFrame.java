package com.android.systemui.navigationbar.views.buttons;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NearestTouchFrame extends FrameLayout {
    public final List mAttachedChildren;
    public final NearestTouchFrame$$ExternalSyntheticLambda0 mChildRegionComparator;
    public final List mClickableChildren;
    public final boolean mIsActive;
    public boolean mIsVertical;
    public final int[] mOffset;
    public final int[] mTmpInt;
    public final Map mTouchableRegions;
    public View mTouchingChild;

    public NearestTouchFrame(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, context.getResources().getConfiguration());
    }

    public final void addClickableChildren(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.isClickable()) {
                this.mClickableChildren.add(childAt);
            } else if (childAt instanceof ViewGroup) {
                addClickableChildren((ViewGroup) childAt);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mClickableChildren.clear();
        this.mAttachedChildren.clear();
        this.mTouchableRegions.clear();
        addClickableChildren(this);
        getLocationInWindow(this.mOffset);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        ((ArrayList) this.mClickableChildren).sort(this.mChildRegionComparator);
        Stream streamFilter = this.mClickableChildren.stream().filter(new NearestTouchFrame$$ExternalSyntheticLambda1());
        List list = this.mAttachedChildren;
        Objects.requireNonNull(list);
        NearestTouchFrame$$ExternalSyntheticLambda3 nearestTouchFrame$$ExternalSyntheticLambda3 = new NearestTouchFrame$$ExternalSyntheticLambda3();
        nearestTouchFrame$$ExternalSyntheticLambda3.f$0 = list;
        VarHandle.storeStoreFence();
        streamFilter.forEachOrdered(nearestTouchFrame$$ExternalSyntheticLambda3);
        for (int i5 = 0; i5 < ((ArrayList) this.mAttachedChildren).size(); i5++) {
            View view = (View) ((ArrayList) this.mAttachedChildren).get(i5);
            if (view.isAttachedToWindow()) {
                view.getLocationInWindow(this.mTmpInt);
                int[] iArr = this.mTmpInt;
                int i6 = iArr[0];
                int[] iArr2 = this.mOffset;
                int i7 = i6 - iArr2[0];
                int i8 = iArr[1] - iArr2[1];
                Rect rect = new Rect(i7, i8, view.getWidth() + i7, view.getHeight() + i8);
                if (i5 == 0) {
                    if (this.mIsVertical) {
                        rect.top = 0;
                    } else {
                        rect.left = 0;
                    }
                    this.mTouchableRegions.put(view, rect);
                } else {
                    Rect rect2 = (Rect) this.mTouchableRegions.get((View) ((ArrayList) this.mAttachedChildren).get(i5 - 1));
                    if (this.mIsVertical) {
                        int i9 = rect.top;
                        int i10 = rect2.bottom;
                        int i11 = i9 - i10;
                        int i12 = i11 / 2;
                        rect.top = i9 - i12;
                        rect2.bottom = (i12 - (i11 % 2 == 0 ? 1 : 0)) + i10;
                    } else {
                        int i13 = rect.left;
                        int i14 = rect2.right;
                        int i15 = i13 - i14;
                        int i16 = i15 / 2;
                        rect.left = i13 - i16;
                        rect2.right = (i16 - (i15 % 2 == 0 ? 1 : 0)) + i14;
                    }
                    if (i5 == ((ArrayList) this.mClickableChildren).size() - 1) {
                        if (this.mIsVertical) {
                            rect.bottom = getHeight();
                        } else {
                            rect.right = getWidth();
                        }
                    }
                    this.mTouchableRegions.put(view, rect);
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mIsActive) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (motionEvent.getAction() == 0) {
                Stream streamFilter = this.mClickableChildren.stream().filter(new NearestTouchFrame$$ExternalSyntheticLambda1());
                NearestTouchFrame$$ExternalSyntheticLambda2 nearestTouchFrame$$ExternalSyntheticLambda2 = new NearestTouchFrame$$ExternalSyntheticLambda2();
                nearestTouchFrame$$ExternalSyntheticLambda2.f$0 = this;
                nearestTouchFrame$$ExternalSyntheticLambda2.f$1 = x;
                nearestTouchFrame$$ExternalSyntheticLambda2.f$2 = y;
                VarHandle.storeStoreFence();
                this.mTouchingChild = (View) streamFilter.filter(nearestTouchFrame$$ExternalSyntheticLambda2).findFirst().orElse(null);
            }
            if (this.mTouchingChild != null) {
                motionEvent.offsetLocation((r2.getWidth() / 2) - x, (this.mTouchingChild.getHeight() / 2) - y);
                return this.mTouchingChild.getVisibility() == 0 && this.mTouchingChild.dispatchTouchEvent(motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIsVertical(boolean z) {
        this.mIsVertical = z;
    }

    public NearestTouchFrame(Context context, AttributeSet attributeSet, Configuration configuration) {
        super(context, attributeSet);
        this.mClickableChildren = new ArrayList();
        this.mAttachedChildren = new ArrayList();
        this.mTmpInt = new int[2];
        this.mOffset = new int[2];
        this.mTouchableRegions = new HashMap();
        NearestTouchFrame$$ExternalSyntheticLambda0 nearestTouchFrame$$ExternalSyntheticLambda0 = new NearestTouchFrame$$ExternalSyntheticLambda0();
        nearestTouchFrame$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mChildRegionComparator = nearestTouchFrame$$ExternalSyntheticLambda0;
        this.mIsActive = configuration.smallestScreenWidthDp < 600;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.isVertical});
        this.mIsVertical = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
