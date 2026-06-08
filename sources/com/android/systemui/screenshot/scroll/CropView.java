package com.android.systemui.screenshot.scroll;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.MathUtils;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.res.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CropView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActivePointerId;
    public final Paint mContainerBackgroundPaint;
    public RectF mCrop;
    public MagnifierView mCropInteractionListener;
    public final float mCropTouchMargin;
    public CropBoundary mCurrentDraggingBoundary;
    public float mEntranceInterpolation;
    public final AccessibilityHelper mExploreByTouchHelper;
    public int mExtraBottomPadding;
    public int mExtraTopPadding;
    public final Paint mHandlePaint;
    public int mImageWidth;
    public float mMovementStartValueX;
    public float mMovementStartValueY;
    public final Paint mShadePaint;
    public float mStartingX;
    public float mStartingY;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AccessibilityHelper extends ExploreByTouchHelper {
        public AccessibilityHelper() {
            super(CropView.this);
        }

        public static CropBoundary viewIdToBoundary(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? CropBoundary.NONE : CropBoundary.RIGHT : CropBoundary.LEFT : CropBoundary.BOTTOM : CropBoundary.TOP;
        }

        public final CharSequence getBoundaryContentDescription(CropBoundary cropBoundary) {
            int i;
            int iOrdinal = cropBoundary.ordinal();
            if (iOrdinal == 1) {
                i = R.string.screenshot_top_boundary_pct;
            } else if (iOrdinal == 2) {
                i = R.string.screenshot_bottom_boundary_pct;
            } else if (iOrdinal == 3) {
                i = R.string.screenshot_left_boundary_pct;
            } else {
                if (iOrdinal != 4) {
                    return "";
                }
                i = R.string.screenshot_right_boundary_pct;
            }
            CropView cropView = CropView.this;
            Resources resources = cropView.getResources();
            int i2 = CropView.$r8$clinit;
            return resources.getString(i, Integer.valueOf(Math.round(cropView.getBoundaryPosition(cropBoundary) * 100.0f)));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            CropView cropView = CropView.this;
            if (Math.abs(f2 - cropView.fractionToVerticalPixels(cropView.mCrop.top)) < cropView.mCropTouchMargin) {
                return 1;
            }
            if (Math.abs(f2 - cropView.fractionToVerticalPixels(cropView.mCrop.bottom)) < cropView.mCropTouchMargin) {
                return 2;
            }
            if (f2 <= cropView.fractionToVerticalPixels(cropView.mCrop.top) || f2 >= cropView.fractionToVerticalPixels(cropView.mCrop.bottom)) {
                return -1;
            }
            if (Math.abs(f - cropView.fractionToHorizontalPixels(cropView.mCrop.left)) < cropView.mCropTouchMargin) {
                return 3;
            }
            return Math.abs(f - ((float) cropView.fractionToHorizontalPixels(cropView.mCrop.right))) < cropView.mCropTouchMargin ? 4 : -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            list.add(1);
            list.add(3);
            list.add(4);
            list.add(2);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            if (i2 != 4096 && i2 != 8192) {
                return false;
            }
            CropBoundary cropBoundaryViewIdToBoundary = viewIdToBoundary(i);
            CropView cropView = CropView.this;
            float fPixelDistanceToFraction = cropView.pixelDistanceToFraction(cropView.mCropTouchMargin, cropBoundaryViewIdToBoundary);
            if (i2 == 4096) {
                fPixelDistanceToFraction = -fPixelDistanceToFraction;
            }
            cropView.setBoundaryPosition(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary) + fPixelDistanceToFraction, cropBoundaryViewIdToBoundary);
            invalidateVirtualView(i);
            sendEventForVirtualView(i, 4);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setContentDescription(getBoundaryContentDescription(viewIdToBoundary(i)));
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            Rect rect;
            CropBoundary cropBoundaryViewIdToBoundary = viewIdToBoundary(i);
            accessibilityNodeInfoCompat.mInfo.setContentDescription(getBoundaryContentDescription(cropBoundaryViewIdToBoundary));
            int i2 = CropView.$r8$clinit;
            CropBoundary cropBoundary = CropBoundary.TOP;
            CropView cropView = CropView.this;
            if (cropBoundaryViewIdToBoundary == cropBoundary || cropBoundaryViewIdToBoundary == CropBoundary.BOTTOM) {
                float fFractionToVerticalPixels = cropView.fractionToVerticalPixels(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary));
                rect = new Rect(0, (int) (fFractionToVerticalPixels - cropView.mCropTouchMargin), cropView.getWidth(), (int) (fFractionToVerticalPixels + cropView.mCropTouchMargin));
                int i3 = rect.top;
                if (i3 < 0) {
                    rect.offset(0, -i3);
                }
            } else {
                float fFractionToHorizontalPixels = cropView.fractionToHorizontalPixels(cropView.getBoundaryPosition(cropBoundaryViewIdToBoundary));
                int i4 = (int) (fFractionToHorizontalPixels - cropView.mCropTouchMargin);
                float fFractionToVerticalPixels2 = cropView.fractionToVerticalPixels(cropView.mCrop.top);
                float f = cropView.mCropTouchMargin;
                rect = new Rect(i4, (int) (fFractionToVerticalPixels2 + f), (int) (fFractionToHorizontalPixels + f), (int) (cropView.fractionToVerticalPixels(cropView.mCrop.bottom) - cropView.mCropTouchMargin));
            }
            accessibilityNodeInfoCompat.mInfo.setBoundsInParent(rect);
            int[] iArr = new int[2];
            cropView.getLocationOnScreen(iArr);
            rect.offset(iArr[0], iArr[1]);
            accessibilityNodeInfoCompat.setBoundsInScreen(rect);
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            accessibilityNodeInfoCompat.addAction(LineageHardwareManager.FEATURE_AUTO_CONTRAST);
            accessibilityNodeInfoCompat.addAction(LineageHardwareManager.FEATURE_DISPLAY_MODES);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CropBoundary {
        public static final /* synthetic */ CropBoundary[] $VALUES;
        public static final CropBoundary BOTTOM;
        public static final CropBoundary BOTTOM_LEFT;
        public static final CropBoundary BOTTOM_RIGHT;
        public static final CropBoundary LEFT;
        public static final CropBoundary MIDDLE;
        public static final CropBoundary NONE;
        public static final CropBoundary RIGHT;
        public static final CropBoundary TOP;
        public static final CropBoundary TOP_LEFT;
        public static final CropBoundary TOP_RIGHT;

        static {
            CropBoundary cropBoundary = new CropBoundary("NONE", 0);
            NONE = cropBoundary;
            CropBoundary cropBoundary2 = new CropBoundary("TOP", 1);
            TOP = cropBoundary2;
            CropBoundary cropBoundary3 = new CropBoundary("BOTTOM", 2);
            BOTTOM = cropBoundary3;
            CropBoundary cropBoundary4 = new CropBoundary("LEFT", 3);
            LEFT = cropBoundary4;
            CropBoundary cropBoundary5 = new CropBoundary("RIGHT", 4);
            RIGHT = cropBoundary5;
            CropBoundary cropBoundary6 = new CropBoundary("TOP_LEFT", 5);
            TOP_LEFT = cropBoundary6;
            CropBoundary cropBoundary7 = new CropBoundary("TOP_RIGHT", 6);
            TOP_RIGHT = cropBoundary7;
            CropBoundary cropBoundary8 = new CropBoundary("BOTTOM_LEFT", 7);
            BOTTOM_LEFT = cropBoundary8;
            CropBoundary cropBoundary9 = new CropBoundary("BOTTOM_RIGHT", 8);
            BOTTOM_RIGHT = cropBoundary9;
            CropBoundary cropBoundary10 = new CropBoundary("MIDDLE", 9);
            MIDDLE = cropBoundary10;
            $VALUES = new CropBoundary[]{cropBoundary, cropBoundary2, cropBoundary3, cropBoundary4, cropBoundary5, cropBoundary6, cropBoundary7, cropBoundary8, cropBoundary9, cropBoundary10};
        }

        public static CropBoundary valueOf(String str) {
            return (CropBoundary) Enum.valueOf(CropBoundary.class, str);
        }

        public static CropBoundary[] values() {
            return (CropBoundary[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public RectF mCrop;

        /* JADX INFO: renamed from: com.android.systemui.screenshot.scroll.CropView$SavedState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.mCrop = (RectF) parcel.readParcelable(ClassLoader.getSystemClassLoader());
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.mCrop, 0);
        }
    }

    public CropView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static CropBoundary getVerticalBoundary(CropBoundary cropBoundary) {
        int iOrdinal = cropBoundary.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                switch (iOrdinal) {
                    case 5:
                    case 6:
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        break;
                    case 7:
                    case 8:
                        break;
                    default:
                        return CropBoundary.NONE;
                }
            }
            return CropBoundary.BOTTOM;
        }
        return CropBoundary.TOP;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.mExploreByTouchHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            com.android.systemui.screenshot.scroll.CropView$AccessibilityHelper r0 = r9.mExploreByTouchHelper
            r0.getClass()
            int r1 = r10.getAction()
            r2 = 0
            r3 = 1
            if (r1 == r3) goto L70
            int r1 = r10.getKeyCode()
            r4 = 61
            r5 = 0
            if (r1 == r4) goto L59
            r4 = 66
            if (r1 == r4) goto L4b
            switch(r1) {
                case 19: goto L1e;
                case 20: goto L1e;
                case 21: goto L1e;
                case 22: goto L1e;
                case 23: goto L4b;
                default: goto L1d;
            }
        L1d:
            goto L70
        L1e:
            boolean r6 = r10.hasNoModifiers()
            if (r6 == 0) goto L70
            r6 = 19
            if (r1 == r6) goto L36
            r6 = 21
            if (r1 == r6) goto L33
            r6 = 22
            if (r1 == r6) goto L38
            r4 = 130(0x82, float:1.82E-43)
            goto L38
        L33:
            r4 = 17
            goto L38
        L36:
            r4 = 33
        L38:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r6 = r2
            r7 = r6
        L3f:
            if (r6 >= r1) goto L71
            boolean r8 = r0.moveFocus(r4, r5)
            if (r8 == 0) goto L71
            int r6 = r6 + 1
            r7 = r3
            goto L3f
        L4b:
            boolean r0 = r10.hasNoModifiers()
            if (r0 == 0) goto L70
            int r0 = r10.getRepeatCount()
            if (r0 != 0) goto L70
            r7 = r3
            goto L71
        L59:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L65
            r1 = 2
            boolean r7 = r0.moveFocus(r1, r5)
            goto L71
        L65:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L70
            boolean r7 = r0.moveFocus(r3, r5)
            goto L71
        L70:
            r7 = r2
        L71:
            if (r7 != 0) goto L7b
            boolean r9 = super.dispatchKeyEvent(r10)
            if (r9 == 0) goto L7a
            goto L7b
        L7a:
            return r2
        L7b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.scroll.CropView.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final void drawHorizontalHandle(Canvas canvas, float f, boolean z) {
        float fFractionToVerticalPixels = fractionToVerticalPixels(f);
        canvas.drawLine(fractionToHorizontalPixels(this.mCrop.left), fFractionToVerticalPixels, fractionToHorizontalPixels(this.mCrop.right), fFractionToVerticalPixels, this.mHandlePaint);
        float f2 = getResources().getDisplayMetrics().density * 8.0f;
        float fFractionToHorizontalPixels = (fractionToHorizontalPixels(this.mCrop.right) + fractionToHorizontalPixels(this.mCrop.left)) / 2;
        canvas.drawArc(fFractionToHorizontalPixels - f2, fFractionToVerticalPixels - f2, fFractionToHorizontalPixels + f2, fFractionToVerticalPixels + f2, z ? 180.0f : 0.0f, 180.0f, true, this.mHandlePaint);
    }

    public final void drawShade(Canvas canvas, float f, float f2, float f3, float f4) {
        canvas.drawRect(fractionToHorizontalPixels(f), fractionToVerticalPixels(f2), fractionToHorizontalPixels(f3), fractionToVerticalPixels(f4), this.mShadePaint);
    }

    public final void drawVerticalHandle(Canvas canvas, float f, boolean z) {
        float fFractionToHorizontalPixels = fractionToHorizontalPixels(f);
        canvas.drawLine(fFractionToHorizontalPixels, fractionToVerticalPixels(this.mCrop.top), fFractionToHorizontalPixels, fractionToVerticalPixels(this.mCrop.bottom), this.mHandlePaint);
        float f2 = getResources().getDisplayMetrics().density * 8.0f;
        float f3 = fFractionToHorizontalPixels - f2;
        float fFractionToVerticalPixels = (fractionToVerticalPixels(getBoundaryPosition(CropBoundary.BOTTOM)) + fractionToVerticalPixels(getBoundaryPosition(CropBoundary.TOP))) / 2;
        canvas.drawArc(f3, fFractionToVerticalPixels - f2, fFractionToHorizontalPixels + f2, fFractionToVerticalPixels + f2, z ? 90.0f : 270.0f, 180.0f, true, this.mHandlePaint);
    }

    public final int fractionToHorizontalPixels(float f) {
        int width = getWidth();
        return (int) ((f * this.mImageWidth) + ((width - r1) / 2));
    }

    public final int fractionToVerticalPixels(float f) {
        return (int) ((f * ((getHeight() - this.mExtraTopPadding) - this.mExtraBottomPadding)) + this.mExtraTopPadding);
    }

    public final float getBoundaryPosition(CropBoundary cropBoundary) {
        int iOrdinal = cropBoundary.ordinal();
        if (iOrdinal == 1) {
            return this.mCrop.top;
        }
        if (iOrdinal == 2) {
            return this.mCrop.bottom;
        }
        if (iOrdinal == 3) {
            return this.mCrop.left;
        }
        if (iOrdinal != 4) {
            return 0.0f;
        }
        return this.mCrop.right;
    }

    public final Rect getCropBoundaries(int i, int i2) {
        RectF rectF = this.mCrop;
        float f = i;
        float f2 = i2;
        return new Rect((int) (rectF.left * f), (int) (rectF.top * f2), (int) (rectF.right * f), (int) (rectF.bottom * f2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fLerp = MathUtils.lerp(this.mCrop.top, 0.0f, this.mEntranceInterpolation);
        float fLerp2 = MathUtils.lerp(this.mCrop.bottom, 1.0f, this.mEntranceInterpolation);
        drawShade(canvas, 0.0f, fLerp, 1.0f, this.mCrop.top);
        drawShade(canvas, 0.0f, this.mCrop.bottom, 1.0f, fLerp2);
        RectF rectF = this.mCrop;
        drawShade(canvas, 0.0f, rectF.top, rectF.left, rectF.bottom);
        RectF rectF2 = this.mCrop;
        drawShade(canvas, rectF2.right, rectF2.top, 1.0f, rectF2.bottom);
        canvas.drawRect(fractionToHorizontalPixels(0.0f), fractionToVerticalPixels(0.0f), fractionToHorizontalPixels(1.0f), fractionToVerticalPixels(fLerp), this.mContainerBackgroundPaint);
        canvas.drawRect(fractionToHorizontalPixels(0.0f), fractionToVerticalPixels(fLerp2), fractionToHorizontalPixels(1.0f), fractionToVerticalPixels(1.0f), this.mContainerBackgroundPaint);
        this.mHandlePaint.setAlpha((int) (this.mEntranceInterpolation * 255.0f));
        drawHorizontalHandle(canvas, this.mCrop.top, true);
        drawHorizontalHandle(canvas, this.mCrop.bottom, false);
        drawVerticalHandle(canvas, this.mCrop.left, true);
        drawVerticalHandle(canvas, this.mCrop.right, false);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        AccessibilityHelper accessibilityHelper = this.mExploreByTouchHelper;
        int i2 = accessibilityHelper.mKeyboardFocusedVirtualViewId;
        if (i2 != Integer.MIN_VALUE) {
            accessibilityHelper.clearKeyboardFocusForVirtualView(i2);
        }
        if (z) {
            accessibilityHelper.moveFocus(i, rect);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Log.d("CropView", "onRestoreInstanceState");
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        Log.d("CropView", "restoring mCrop=" + savedState.mCrop + " (was " + this.mCrop + ")");
        this.mCrop = savedState.mCrop;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Log.d("CropView", "onSaveInstanceState");
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mCrop = this.mCrop;
        Log.d("CropView", "saving mCrop=" + this.mCrop);
        return savedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.scroll.CropView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final float pixelDistanceToFraction(float f, CropBoundary cropBoundary) {
        return f / ((cropBoundary == CropBoundary.TOP || cropBoundary == CropBoundary.BOTTOM) ? (getHeight() - this.mExtraTopPadding) - this.mExtraBottomPadding : this.mImageWidth);
    }

    public final void setBoundaryPosition(float f, CropBoundary cropBoundary) {
        float f2;
        float fPixelDistanceToFraction;
        float f3;
        float f4;
        float f5;
        float fPixelDistanceToFraction2;
        if (cropBoundary == CropBoundary.NONE) {
            return;
        }
        Log.i("CropView", "setBoundaryPosition: " + cropBoundary + ", position=" + f);
        int iOrdinal = cropBoundary.ordinal();
        CropBoundary cropBoundary2 = CropBoundary.MIDDLE;
        float fMin = 0.0f;
        float f6 = 1.0f;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                f5 = this.mCrop.top;
                fPixelDistanceToFraction2 = pixelDistanceToFraction(this.mCropTouchMargin, CropBoundary.TOP);
            } else if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    f6 = 0.0f;
                    fMin = 1.0f;
                } else {
                    f5 = this.mCrop.left;
                    fPixelDistanceToFraction2 = pixelDistanceToFraction(this.mCropTouchMargin, CropBoundary.LEFT);
                }
            } else if (this.mCurrentDraggingBoundary == cropBoundary2) {
                RectF rectF = this.mCrop;
                f3 = rectF.right;
                f4 = rectF.left;
                f6 = 1.0f - (f3 - f4);
            } else {
                f2 = this.mCrop.right;
                fPixelDistanceToFraction = pixelDistanceToFraction(this.mCropTouchMargin, CropBoundary.RIGHT);
                f6 = f2 - fPixelDistanceToFraction;
            }
            fMin = fPixelDistanceToFraction2 + f5;
        } else if (this.mCurrentDraggingBoundary == cropBoundary2) {
            RectF rectF2 = this.mCrop;
            f3 = rectF2.bottom;
            f4 = rectF2.top;
            f6 = 1.0f - (f3 - f4);
        } else {
            f2 = this.mCrop.bottom;
            fPixelDistanceToFraction = pixelDistanceToFraction(this.mCropTouchMargin, CropBoundary.BOTTOM);
            f6 = f2 - fPixelDistanceToFraction;
        }
        if (fMin >= f6) {
            Log.wtf("CropView", AppCompatTextHelper$$ExternalSyntheticOutline0.m("getAllowedValues computed an invalid range [", fMin, ", ", f6, "]"));
            fMin = Math.min(fMin, f6);
            f6 = fMin;
        }
        float fFloatValue = ((Float) new Range(Float.valueOf(fMin), Float.valueOf(f6)).clamp(Float.valueOf(f))).floatValue();
        int iOrdinal2 = cropBoundary.ordinal();
        if (iOrdinal2 == 0) {
            Log.w("CropView", "No boundary selected");
        } else if (iOrdinal2 == 1) {
            if (this.mCurrentDraggingBoundary == cropBoundary2) {
                RectF rectF3 = this.mCrop;
                rectF3.bottom = (rectF3.bottom - rectF3.top) + fFloatValue;
            }
            this.mCrop.top = fFloatValue;
        } else if (iOrdinal2 == 2) {
            this.mCrop.bottom = fFloatValue;
        } else if (iOrdinal2 == 3) {
            if (this.mCurrentDraggingBoundary == cropBoundary2) {
                RectF rectF4 = this.mCrop;
                rectF4.right = (rectF4.right - rectF4.left) + fFloatValue;
            }
            this.mCrop.left = fFloatValue;
        } else if (iOrdinal2 == 4) {
            this.mCrop.right = fFloatValue;
        }
        Log.i("CropView", "Updated mCrop: " + this.mCrop);
        invalidate();
    }

    public final void updateListener(float f, int i) {
        CropBoundary verticalBoundary = getVerticalBoundary(this.mCurrentDraggingBoundary);
        if (this.mCropInteractionListener == null || verticalBoundary == CropBoundary.NONE) {
            return;
        }
        float boundaryPosition = getBoundaryPosition(verticalBoundary);
        if (i == 0) {
            MagnifierView magnifierView = this.mCropInteractionListener;
            int iFractionToVerticalPixels = fractionToVerticalPixels(boundaryPosition);
            RectF rectF = this.mCrop;
            float f2 = (rectF.left + rectF.right) / 2.0f;
            magnifierView.mCropBoundary = verticalBoundary;
            magnifierView.mLastCenter = f2;
            float parentWidth = f > ((float) (magnifierView.getParentWidth() / 2)) ? 0.0f : magnifierView.getParentWidth() - magnifierView.getWidth();
            magnifierView.mLastCropPosition = boundaryPosition;
            magnifierView.setTranslationY(iFractionToVerticalPixels - (magnifierView.getHeight() / 2));
            magnifierView.setPivotX(magnifierView.getWidth() / 2);
            magnifierView.setPivotY(magnifierView.getHeight() / 2);
            magnifierView.setScaleX(0.2f);
            magnifierView.setScaleY(0.2f);
            magnifierView.setAlpha(0.0f);
            magnifierView.setTranslationX((magnifierView.getParentWidth() - magnifierView.getWidth()) / 2);
            magnifierView.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorScaleY = magnifierView.animate().alpha(1.0f).translationX(parentWidth).scaleX(1.0f).scaleY(1.0f);
            magnifierView.mTranslationAnimator = viewPropertyAnimatorScaleY;
            viewPropertyAnimatorScaleY.setListener(magnifierView.mTranslationAnimatorListener);
            magnifierView.mTranslationAnimator.start();
            return;
        }
        if (i == 1) {
            MagnifierView magnifierView2 = this.mCropInteractionListener;
            ViewPropertyAnimator viewPropertyAnimatorScaleY2 = magnifierView2.animate().alpha(0.0f).translationX((magnifierView2.getParentWidth() - magnifierView2.getWidth()) / 2).scaleX(0.2f).scaleY(0.2f);
            MagnifierView$$ExternalSyntheticLambda0 magnifierView$$ExternalSyntheticLambda0 = new MagnifierView$$ExternalSyntheticLambda0();
            magnifierView$$ExternalSyntheticLambda0.f$0 = magnifierView2;
            VarHandle.storeStoreFence();
            viewPropertyAnimatorScaleY2.withEndAction(magnifierView$$ExternalSyntheticLambda0).start();
            return;
        }
        if (i != 2) {
            return;
        }
        MagnifierView magnifierView3 = this.mCropInteractionListener;
        int iFractionToVerticalPixels2 = fractionToVerticalPixels(boundaryPosition);
        float f3 = this.mCrop.left;
        boolean z = f > ((float) (magnifierView3.getParentWidth() / 2));
        float parentWidth2 = z ? 0.0f : magnifierView3.getParentWidth() - magnifierView3.getWidth();
        boolean z2 = Math.abs(f - ((float) (magnifierView3.getParentWidth() / 2))) < ((float) magnifierView3.getParentWidth()) / 10.0f;
        boolean z3 = magnifierView3.getTranslationX() < ((float) ((magnifierView3.getParentWidth() - magnifierView3.getWidth()) / 2));
        if (!z2 && z3 != z && magnifierView3.mTranslationAnimator == null) {
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = magnifierView3.animate().translationX(parentWidth2);
            magnifierView3.mTranslationAnimator = viewPropertyAnimatorTranslationX;
            viewPropertyAnimatorTranslationX.setListener(magnifierView3.mTranslationAnimatorListener);
            magnifierView3.mTranslationAnimator.start();
        }
        magnifierView3.mLastCropPosition = boundaryPosition;
        magnifierView3.setTranslationY(iFractionToVerticalPixels2 - (magnifierView3.getHeight() / 2));
        magnifierView3.invalidate();
    }

    public CropView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mCrop = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.mCurrentDraggingBoundary = CropBoundary.NONE;
        this.mEntranceInterpolation = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.CropView, 0, 0);
        Paint paint = new Paint();
        this.mShadePaint = paint;
        paint.setColor(ColorUtils.setAlphaComponent(typedArrayObtainStyledAttributes.getColor(4, 0), typedArrayObtainStyledAttributes.getInteger(3, 255)));
        Paint paint2 = new Paint();
        this.mContainerBackgroundPaint = paint2;
        paint2.setColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        Paint paint3 = new Paint();
        this.mHandlePaint = paint3;
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(1, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 20));
        typedArrayObtainStyledAttributes.recycle();
        this.mCropTouchMargin = getResources().getDisplayMetrics().density * 24.0f;
        AccessibilityHelper accessibilityHelper = new AccessibilityHelper();
        this.mExploreByTouchHelper = accessibilityHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityHelper);
    }
}
