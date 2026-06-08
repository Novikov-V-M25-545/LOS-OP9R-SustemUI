package com.android.systemui.assist.ui;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.assist.ui.PerimeterPathGuide;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class InvocationLightsView extends View implements NavigationBarTransitions.DarkIntensityListener {
    public final ArrayList mAssistInvocationLights;
    public final int mDarkColor;
    public final PerimeterPathGuide mGuide;
    public final int mLightColor;
    public NavigationBarControllerImpl mNavigationBarController;
    public final Paint mPaint;
    public final Path mPath;
    public boolean mRegistered;
    public final int[] mScreenLocation;
    public final boolean mUseNavBarColor;
    public final int mViewHeight;

    public InvocationLightsView(Context context) {
        this(context, null);
    }

    @Override // com.android.systemui.navigationbar.views.NavigationBarTransitions.DarkIntensityListener
    public final void onDarkIntensity(float f) {
        updateDarkness(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        getLocationOnScreen(this.mScreenLocation);
        int[] iArr = this.mScreenLocation;
        int i = 0;
        canvas.translate(-iArr[0], -iArr[1]);
        if (this.mUseNavBarColor) {
            ArrayList arrayList = this.mAssistInvocationLights;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                renderLight((EdgeLight) obj, canvas);
            }
            return;
        }
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(0), canvas);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(3), canvas);
        this.mPaint.setStrokeCap(Paint.Cap.BUTT);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(1), canvas);
        renderLight((EdgeLight) this.mAssistInvocationLights.get(2), canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        getLayoutParams().height = this.mViewHeight;
        requestLayout();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int rotation = getContext().getDisplay().getRotation();
        PerimeterPathGuide perimeterPathGuide = this.mGuide;
        if (rotation != perimeterPathGuide.mRotation) {
            if (rotation != 0 && rotation != 1 && rotation != 2 && rotation != 3) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(rotation, "Invalid rotation provided: ", "PerimeterPathGuide");
            } else {
                perimeterPathGuide.mRotation = rotation;
                perimeterPathGuide.computeRegions();
            }
        }
    }

    public final void renderLight(EdgeLight edgeLight, Canvas canvas) {
        float f = edgeLight.mLength;
        float f2 = 0.0f;
        if (f > 0.0f) {
            PerimeterPathGuide perimeterPathGuide = this.mGuide;
            Path path = this.mPath;
            float f3 = edgeLight.mStart;
            float f4 = f + f3;
            perimeterPathGuide.getClass();
            path.reset();
            float f5 = ((f3 % 1.0f) + 1.0f) % 1.0f;
            float f6 = ((f4 % 1.0f) + 1.0f) % 1.0f;
            if (f5 > f6) {
                perimeterPathGuide.strokeSegmentInternal(path, f5, 1.0f);
            } else {
                f2 = f5;
            }
            perimeterPathGuide.strokeSegmentInternal(path, f2, f6);
            this.mPaint.setColor(edgeLight.mColor);
            canvas.drawPath(this.mPath, this.mPaint);
        }
    }

    public final void setLight(int i, float f, float f2) {
        if (i < 0 || i >= 4) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "invalid invocation light index: ", "InvocationLightsView");
        }
        ((EdgeLight) this.mAssistInvocationLights.get(i)).setEndpoints(f, f2);
    }

    public final void updateDarkness(float f) {
        if (this.mUseNavBarColor) {
            int iIntValue = ((Integer) ArgbEvaluator.getInstance().evaluate(f, Integer.valueOf(this.mLightColor), Integer.valueOf(this.mDarkColor))).intValue();
            ArrayList arrayList = this.mAssistInvocationLights;
            int size = arrayList.size();
            int i = 0;
            boolean z = true;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                EdgeLight edgeLight = (EdgeLight) obj;
                boolean z2 = edgeLight.mColor != iIntValue;
                edgeLight.mColor = iIntValue;
                z &= z2;
            }
            if (z) {
                invalidate();
            }
        }
    }

    public InvocationLightsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InvocationLightsView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public InvocationLightsView(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        super(context, attributeSet, i, i2);
        this.mAssistInvocationLights = new ArrayList();
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mPath = new Path();
        this.mScreenLocation = new int[2];
        this.mRegistered = false;
        this.mUseNavBarColor = true;
        context.getDisplay().getRealMetrics(new DisplayMetrics());
        int iCeil = (int) Math.ceil(r2.density * 3.0f);
        paint.setStrokeWidth(iCeil);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setAntiAlias(true);
        Display display = context.getDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getRealMetrics(displayMetrics);
        int rotation = display.getRotation();
        if (rotation != 0 && rotation != 2) {
            i3 = displayMetrics.heightPixels;
        } else {
            i3 = displayMetrics.widthPixels;
        }
        Display display2 = context.getDisplay();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        display2.getRealMetrics(displayMetrics2);
        int rotation2 = display2.getRotation();
        if (rotation2 != 0 && rotation2 != 2) {
            i4 = displayMetrics2.widthPixels;
        } else {
            i4 = displayMetrics2.heightPixels;
        }
        CircularCornerPathRenderer circularCornerPathRenderer = new CircularCornerPathRenderer();
        circularCornerPathRenderer.mPath = new Path();
        circularCornerPathRenderer.mCornerRadiusBottom = DisplayUtils.getCornerRadiusBottom(context);
        circularCornerPathRenderer.mCornerRadiusTop = DisplayUtils.getCornerRadiusTop(context);
        Display display3 = context.getDisplay();
        DisplayMetrics displayMetrics3 = new DisplayMetrics();
        display3.getRealMetrics(displayMetrics3);
        int rotation3 = display3.getRotation();
        if (rotation3 != 0 && rotation3 != 2) {
            i5 = displayMetrics3.widthPixels;
        } else {
            i5 = displayMetrics3.heightPixels;
        }
        circularCornerPathRenderer.mHeight = i5;
        Display display4 = context.getDisplay();
        DisplayMetrics displayMetrics4 = new DisplayMetrics();
        display4.getRealMetrics(displayMetrics4);
        int rotation4 = display4.getRotation();
        if (rotation4 != 0 && rotation4 != 2) {
            i6 = displayMetrics4.heightPixels;
        } else {
            i6 = displayMetrics4.widthPixels;
        }
        circularCornerPathRenderer.mWidth = i6;
        VarHandle.storeStoreFence();
        PerimeterPathGuide perimeterPathGuide = new PerimeterPathGuide();
        perimeterPathGuide.mScratchPathMeasure = new PathMeasure(new Path(), false);
        perimeterPathGuide.mRotation = 0;
        perimeterPathGuide.mCornerPathRenderer = circularCornerPathRenderer;
        perimeterPathGuide.mDeviceWidthPx = i3;
        perimeterPathGuide.mDeviceHeightPx = i4;
        perimeterPathGuide.mTopCornerRadiusPx = DisplayUtils.getCornerRadiusTop(context);
        perimeterPathGuide.mBottomCornerRadiusPx = DisplayUtils.getCornerRadiusBottom(context);
        perimeterPathGuide.mEdgeInset = iCeil / 2;
        perimeterPathGuide.mRegions = new PerimeterPathGuide.RegionAttributes[8];
        int i7 = 0;
        while (true) {
            PerimeterPathGuide.RegionAttributes[] regionAttributesArr = perimeterPathGuide.mRegions;
            if (i7 >= regionAttributesArr.length) {
                break;
            }
            regionAttributesArr[i7] = new PerimeterPathGuide.RegionAttributes();
            i7++;
        }
        perimeterPathGuide.computeRegions();
        VarHandle.storeStoreFence();
        this.mGuide = perimeterPathGuide;
        int iMax = Math.max(DisplayUtils.getCornerRadiusBottom(context), DisplayUtils.getCornerRadiusTop(context));
        context.getDisplay().getRealMetrics(new DisplayMetrics());
        this.mViewHeight = Math.max(iMax, (int) Math.ceil(3.0f * r10.density));
        int themeAttr = Utils.getThemeAttr(R.attr.darkIconTheme, ((View) this).mContext);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(((View) this).mContext, Utils.getThemeAttr(R.attr.lightIconTheme, ((View) this).mContext));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(((View) this).mContext, themeAttr);
        this.mLightColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper);
        this.mDarkColor = Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper2);
        for (int i8 = 0; i8 < 4; i8++) {
            ArrayList arrayList = this.mAssistInvocationLights;
            EdgeLight edgeLight = new EdgeLight();
            edgeLight.mColor = 0;
            edgeLight.mStart = 0.0f;
            edgeLight.mLength = 0.0f;
            arrayList.add(edgeLight);
        }
    }
}
