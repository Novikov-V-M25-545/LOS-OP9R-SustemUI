package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public final int collapsedTitleGravityMode;
    public final CollapsingTextHelper collapsingSubtitleHelper;
    public final boolean collapsingTitleEnabled;
    public final CollapsingTextHelper collapsingTitleHelper;
    public Drawable contentScrim;
    public int currentOffset;
    public boolean drawCollapsingTitle;
    public View dummyView;
    public final int expandedMarginBottom;
    public final int expandedMarginEnd;
    public final int expandedMarginStart;
    public final int expandedMarginTop;
    public final int expandedTitleSpacing;
    public int extraHeightForTitles;
    public final boolean extraMultilineHeightEnabled;
    public int extraMultilineSubtitleHeight;
    public int extraMultilineTitleHeight;
    public final boolean forceApplySystemWindowInsetTop;
    public WindowInsetsCompat lastInsets;
    public OffsetUpdateListener onOffsetChangedListener;
    public boolean refreshToolbar;
    public int screenOrientation;
    public int scrimAlpha;
    public final long scrimAnimationDuration;
    public final TimeInterpolator scrimAnimationFadeInInterpolator;
    public final TimeInterpolator scrimAnimationFadeOutInterpolator;
    public ValueAnimator scrimAnimator;
    public final int scrimVisibleHeightTrigger;
    public boolean scrimsAreShown;
    public final Drawable statusBarScrim;
    public final int titleCollapseMode;
    public final Rect tmpRect;
    public ViewGroup toolbar;
    public View toolbarDirectChild;
    public final int toolbarId;
    public int topInsetApplied;

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OnApplyWindowInsetsListener {
        public /* synthetic */ CollapsingToolbarLayout this$0;

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            CollapsingToolbarLayout collapsingToolbarLayout = this.this$0;
            WindowInsetsCompat windowInsetsCompat2 = collapsingToolbarLayout.getFitsSystemWindows() ? windowInsetsCompat : null;
            if (!Objects.equals(collapsingToolbarLayout.lastInsets, windowInsetsCompat2)) {
                collapsingToolbarLayout.lastInsets = windowInsetsCompat2;
                collapsingToolbarLayout.requestLayout();
            }
            return windowInsetsCompat.mImpl.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ CollapsingToolbarLayout this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup viewGroup;
            CollapsingToolbarLayout collapsingToolbarLayout = this.this$0;
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (iIntValue != collapsingToolbarLayout.scrimAlpha) {
                if (collapsingToolbarLayout.contentScrim != null && (viewGroup = collapsingToolbarLayout.toolbar) != null) {
                    viewGroup.postInvalidateOnAnimation();
                }
                collapsingToolbarLayout.scrimAlpha = iIntValue;
                collapsingToolbarLayout.postInvalidateOnAnimation();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LayoutParams extends FrameLayout.LayoutParams {
        public int collapseMode;
        public float parallaxMult;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OffsetUpdateListener {
        public /* synthetic */ CollapsingToolbarLayout this$0;
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public static ViewOffsetHelper getViewOffsetHelper(View view) {
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(R.id.view_offset_helper);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(R.id.view_offset_helper, viewOffsetHelper2);
        return viewOffsetHelper2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void draw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            super.draw(r7)
            r6.ensureToolbar()
            android.view.ViewGroup r0 = r6.toolbar
            if (r0 != 0) goto L20
            android.graphics.drawable.Drawable r0 = r6.contentScrim
            if (r0 == 0) goto L20
            int r1 = r6.scrimAlpha
            if (r1 <= 0) goto L20
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r1 = r6.scrimAlpha
            r0.setAlpha(r1)
            android.graphics.drawable.Drawable r0 = r6.contentScrim
            r0.draw(r7)
        L20:
            boolean r0 = r6.collapsingTitleEnabled
            if (r0 == 0) goto L6a
            boolean r0 = r6.drawCollapsingTitle
            if (r0 == 0) goto L6a
            android.view.ViewGroup r0 = r6.toolbar
            if (r0 == 0) goto L60
            android.graphics.drawable.Drawable r0 = r6.contentScrim
            if (r0 == 0) goto L60
            int r0 = r6.scrimAlpha
            if (r0 <= 0) goto L60
            int r0 = r6.titleCollapseMode
            r1 = 1
            if (r0 != r1) goto L60
            com.google.android.material.internal.CollapsingTextHelper r0 = r6.collapsingTitleHelper
            float r1 = r0.expandedFraction
            float r0 = r0.fadeModeThresholdFraction
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L60
            int r0 = r7.save()
            android.graphics.drawable.Drawable r1 = r6.contentScrim
            android.graphics.Rect r1 = r1.getBounds()
            android.graphics.Region$Op r2 = android.graphics.Region.Op.DIFFERENCE
            r7.clipRect(r1, r2)
            com.google.android.material.internal.CollapsingTextHelper r1 = r6.collapsingTitleHelper
            r1.draw(r7)
            com.google.android.material.internal.CollapsingTextHelper r1 = r6.collapsingSubtitleHelper
            r1.draw(r7)
            r7.restoreToCount(r0)
            goto L6a
        L60:
            com.google.android.material.internal.CollapsingTextHelper r0 = r6.collapsingTitleHelper
            r0.draw(r7)
            com.google.android.material.internal.CollapsingTextHelper r0 = r6.collapsingSubtitleHelper
            r0.draw(r7)
        L6a:
            android.graphics.drawable.Drawable r0 = r6.statusBarScrim
            if (r0 == 0) goto L9e
            int r0 = r6.scrimAlpha
            if (r0 <= 0) goto L9e
            androidx.core.view.WindowInsetsCompat r0 = r6.lastInsets
            r1 = 0
            if (r0 == 0) goto L7c
            int r0 = r0.getSystemWindowInsetTop()
            goto L7d
        L7c:
            r0 = r1
        L7d:
            if (r0 <= 0) goto L9e
            android.graphics.drawable.Drawable r2 = r6.statusBarScrim
            int r3 = r6.currentOffset
            int r3 = -r3
            int r4 = r6.getWidth()
            int r5 = r6.currentOffset
            int r0 = r0 - r5
            r2.setBounds(r1, r3, r4, r0)
            android.graphics.drawable.Drawable r0 = r6.statusBarScrim
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r1 = r6.scrimAlpha
            r0.setAlpha(r1)
            android.graphics.drawable.Drawable r6 = r6.statusBarScrim
            r6.draw(r7)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.draw(android.graphics.Canvas):void");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.contentScrim;
        if (drawable == null || this.scrimAlpha <= 0 || ((view2 = this.toolbarDirectChild) == null || view2 == this ? view != this.toolbar : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.titleCollapseMode == 1 && view != null && this.collapsingTitleEnabled) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.contentScrim.mutate().setAlpha(this.scrimAlpha);
            this.contentScrim.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.statusBarScrim;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.contentScrim;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper collapsingTextHelper = this.collapsingTitleHelper;
        if (collapsingTextHelper != null) {
            collapsingTextHelper.state = drawableState;
            ColorStateList colorStateList2 = collapsingTextHelper.collapsedTextColor;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = collapsingTextHelper.expandedTextColor) != null && colorStateList.isStateful())) {
                collapsingTextHelper.recalculate(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public final void ensureToolbar() {
        View view;
        if (this.refreshToolbar) {
            ViewGroup viewGroup = null;
            this.toolbar = null;
            this.toolbarDirectChild = null;
            int i = this.toolbarId;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.toolbar = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view2 = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                        parent = parent.getParent();
                        view2 = view2;
                    }
                    this.toolbarDirectChild = view2;
                }
            }
            if (this.toolbar == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.toolbar = viewGroup;
            }
            if (!this.collapsingTitleEnabled && (view = this.dummyView) != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(this.dummyView);
                }
            }
            if (this.collapsingTitleEnabled && this.toolbar != null) {
                if (this.dummyView == null) {
                    this.dummyView = new View(getContext());
                }
                if (this.dummyView.getParent() == null) {
                    this.toolbar.addView(this.dummyView, -1, -1);
                }
            }
            this.refreshToolbar = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.collapseMode = 0;
        layoutParams.parallaxMult = 0.5f;
        return layoutParams;
    }

    public final int getScrimVisibleHeightTrigger() {
        int i = this.scrimVisibleHeightTrigger;
        if (i >= 0) {
            return i + this.topInsetApplied + this.extraMultilineTitleHeight + this.extraMultilineSubtitleHeight + this.extraHeightForTitles;
        }
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight()) : getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.titleCollapseMode == 1) {
                appBarLayout.liftOnScroll = false;
            }
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.onOffsetChangedListener == null) {
                OffsetUpdateListener offsetUpdateListener = new OffsetUpdateListener();
                offsetUpdateListener.this$0 = this;
                VarHandle.storeStoreFence();
                this.onOffsetChangedListener = offsetUpdateListener;
            }
            OffsetUpdateListener offsetUpdateListener2 = this.onOffsetChangedListener;
            if (appBarLayout.listeners == null) {
                appBarLayout.listeners = new ArrayList();
            }
            if (offsetUpdateListener2 != null && !appBarLayout.listeners.contains(offsetUpdateListener2)) {
                appBarLayout.listeners.add(offsetUpdateListener2);
            }
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.collapsingTitleHelper.maybeUpdateFontWeightAdjustment(configuration);
        if (this.screenOrientation != configuration.orientation && this.extraMultilineHeightEnabled && this.collapsingTitleHelper.expandedFraction == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.pendingAction == 0) {
                    appBarLayout.pendingAction = 2;
                }
            }
        }
        this.screenOrientation = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        List list;
        ViewParent parent = getParent();
        OffsetUpdateListener offsetUpdateListener = this.onOffsetChangedListener;
        if (offsetUpdateListener != null && (parent instanceof AppBarLayout) && (list = ((AppBarLayout) parent).listeners) != null && offsetUpdateListener != null) {
            list.remove(offsetUpdateListener);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        if (windowInsetsCompat != null) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < systemWindowInsetTop) {
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    childAt.offsetTopAndBottom(systemWindowInsetTop);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            ViewOffsetHelper viewOffsetHelper = getViewOffsetHelper(getChildAt(i6));
            viewOffsetHelper.layoutTop = viewOffsetHelper.view.getTop();
            viewOffsetHelper.layoutLeft = viewOffsetHelper.view.getLeft();
        }
        updateTextBounds(false, i, i2, i3, i4);
        updateTitleFromToolbarIfNeeded();
        updateScrimVisibility();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            getViewOffsetHelper(getChildAt(i7)).applyOffsets();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        ensureToolbar();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if ((mode == 0 || this.forceApplySystemWindowInsetTop) && systemWindowInsetTop > 0) {
            this.topInsetApplied = systemWindowInsetTop;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, 1073741824));
        }
        updateTitleFromToolbarIfNeeded();
        if (!this.collapsingTitleEnabled || TextUtils.isEmpty(this.collapsingTitleHelper.text)) {
            collapsingToolbarLayout = this;
        } else {
            int measuredHeight3 = getMeasuredHeight();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.updateTextBounds(true, 0, 0, getMeasuredWidth(), measuredHeight3);
            int expandedTextFullSingleLineHeight = (int) (collapsingToolbarLayout.collapsingTitleHelper.getExpandedTextFullSingleLineHeight() + collapsingToolbarLayout.topInsetApplied + collapsingToolbarLayout.expandedMarginTop + (TextUtils.isEmpty(collapsingToolbarLayout.collapsingSubtitleHelper.text) ? 0.0f : collapsingToolbarLayout.expandedTitleSpacing + collapsingToolbarLayout.collapsingSubtitleHelper.getExpandedTextFullSingleLineHeight()) + collapsingToolbarLayout.expandedMarginBottom);
            if (expandedTextFullSingleLineHeight > measuredHeight3) {
                collapsingToolbarLayout.extraHeightForTitles = expandedTextFullSingleLineHeight - measuredHeight3;
            } else {
                collapsingToolbarLayout.extraHeightForTitles = 0;
            }
            if (collapsingToolbarLayout.extraMultilineHeightEnabled) {
                CollapsingTextHelper collapsingTextHelper = collapsingToolbarLayout.collapsingTitleHelper;
                if (collapsingTextHelper.expandedMaxLines > 1) {
                    int i3 = collapsingTextHelper.expandedLineCount;
                    if (i3 > 1) {
                        collapsingToolbarLayout.extraMultilineTitleHeight = (i3 - 1) * Math.round(collapsingTextHelper.getExpandedTextFullSingleLineHeight());
                    } else {
                        collapsingToolbarLayout.extraMultilineTitleHeight = 0;
                    }
                }
                CollapsingTextHelper collapsingTextHelper2 = collapsingToolbarLayout.collapsingSubtitleHelper;
                if (collapsingTextHelper2.expandedMaxLines > 1) {
                    int i4 = collapsingTextHelper2.expandedLineCount;
                    if (i4 > 1) {
                        collapsingToolbarLayout.extraMultilineSubtitleHeight = (i4 - 1) * Math.round(collapsingTextHelper2.getExpandedTextFullSingleLineHeight());
                    } else {
                        collapsingToolbarLayout.extraMultilineSubtitleHeight = 0;
                    }
                }
            }
            int i5 = collapsingToolbarLayout.extraHeightForTitles;
            int i6 = collapsingToolbarLayout.extraMultilineTitleHeight;
            int i7 = collapsingToolbarLayout.extraMultilineSubtitleHeight;
            if (i5 + i6 + i7 > 0) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight3 + i5 + i6 + i7, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.toolbar;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.toolbarDirectChild;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                collapsingToolbarLayout.setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            collapsingToolbarLayout.setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.contentScrim;
        if (drawable != null) {
            ViewGroup viewGroup = this.toolbar;
            if (this.titleCollapseMode == 1 && viewGroup != null && this.collapsingTitleEnabled) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public final void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.contentScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.contentScrim = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.toolbar;
                if (this.titleCollapseMode == 1 && viewGroup != null && this.collapsingTitleEnabled) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.contentScrim.setCallback(this);
                this.contentScrim.setAlpha(this.scrimAlpha);
            }
            postInvalidateOnAnimation();
        }
    }

    public final void setTitle(CharSequence charSequence) {
        CollapsingTextHelper collapsingTextHelper = this.collapsingTitleHelper;
        if (charSequence == null || !TextUtils.equals(collapsingTextHelper.text, charSequence)) {
            collapsingTextHelper.text = charSequence;
            collapsingTextHelper.textToDraw = null;
            collapsingTextHelper.recalculate(false);
        }
        setContentDescription(this.collapsingTitleEnabled ? this.collapsingTitleHelper.text : null);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.statusBarScrim;
        if (drawable != null && drawable.isVisible() != z) {
            this.statusBarScrim.setVisible(z, false);
        }
        Drawable drawable2 = this.contentScrim;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.contentScrim.setVisible(z, false);
    }

    public final void updateScrimVisibility() {
        int i;
        ViewGroup viewGroup;
        if (this.contentScrim == null && this.statusBarScrim == null) {
            return;
        }
        boolean z = getHeight() + this.currentOffset < getScrimVisibleHeightTrigger();
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.scrimsAreShown != z) {
            if (z2) {
                i = z ? 255 : 0;
                ensureToolbar();
                ValueAnimator valueAnimator = this.scrimAnimator;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.scrimAnimator = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.scrimAlpha ? this.scrimAnimationFadeInInterpolator : this.scrimAnimationFadeOutInterpolator);
                    ValueAnimator valueAnimator3 = this.scrimAnimator;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = this;
                    VarHandle.storeStoreFence();
                    valueAnimator3.addUpdateListener(anonymousClass2);
                } else if (valueAnimator.isRunning()) {
                    this.scrimAnimator.cancel();
                }
                this.scrimAnimator.setDuration(this.scrimAnimationDuration);
                this.scrimAnimator.setIntValues(this.scrimAlpha, i);
                this.scrimAnimator.start();
            } else {
                i = z ? 255 : 0;
                if (i != this.scrimAlpha) {
                    if (this.contentScrim != null && (viewGroup = this.toolbar) != null) {
                        viewGroup.postInvalidateOnAnimation();
                    }
                    this.scrimAlpha = i;
                    postInvalidateOnAnimation();
                }
            }
            this.scrimsAreShown = z;
        }
    }

    public final void updateTextBounds(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int titleMarginBottom;
        int titleMarginStart;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.collapsingTitleEnabled || (view = this.dummyView) == null) {
            return;
        }
        boolean z2 = view.isAttachedToWindow() && this.dummyView.getVisibility() == 0;
        this.drawCollapsingTitle = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            View view2 = this.toolbarDirectChild;
            if (view2 == null) {
                view2 = this.toolbar;
            }
            int height = ((getHeight() - getViewOffsetHelper(view2).layoutTop) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view2.getLayoutParams())).bottomMargin;
            View view3 = this.dummyView;
            Rect rect = this.tmpRect;
            ThreadLocal threadLocal = DescendantOffsetUtils.matrix;
            rect.set(0, 0, view3.getWidth(), view3.getHeight());
            DescendantOffsetUtils.offsetDescendantRect(this, view3, rect);
            ViewGroup viewGroup = this.toolbar;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.mTitleMarginStart;
                titleMarginEnd = toolbar.mTitleMarginEnd;
                titleMarginTop = toolbar.mTitleMarginTop;
                titleMarginBottom = toolbar.mTitleMarginBottom;
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginStart = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            Rect rect2 = this.tmpRect;
            int i5 = rect2.left + (z3 ? titleMarginEnd : titleMarginStart);
            int i6 = rect2.right - (z3 ? titleMarginStart : titleMarginEnd);
            int i7 = rect2.top + height + titleMarginTop;
            int i8 = (rect2.bottom + height) - titleMarginBottom;
            int collapsedFullSingleLineHeight = (int) (i8 - this.collapsingSubtitleHelper.getCollapsedFullSingleLineHeight());
            int collapsedFullSingleLineHeight2 = (int) (this.collapsingTitleHelper.getCollapsedFullSingleLineHeight() + i7);
            if (TextUtils.isEmpty(this.collapsingSubtitleHelper.text)) {
                this.collapsingTitleHelper.setCollapsedBounds(i5, i7, i6, i8);
            } else {
                this.collapsingTitleHelper.setCollapsedBounds(i5, i7, i6, collapsedFullSingleLineHeight);
                this.collapsingSubtitleHelper.setCollapsedBounds(i5, collapsedFullSingleLineHeight2, i6, i8);
            }
            if (this.collapsedTitleGravityMode == 0) {
                Rect rect3 = this.tmpRect;
                rect3.set(0, 0, getWidth(), getHeight());
                DescendantOffsetUtils.offsetDescendantRect(this, this, rect3);
                Rect rect4 = this.tmpRect;
                int i9 = rect4.left + (z3 ? titleMarginEnd : titleMarginStart);
                int i10 = rect4.right;
                if (!z3) {
                    titleMarginStart = titleMarginEnd;
                }
                int i11 = i10 - titleMarginStart;
                if (TextUtils.isEmpty(this.collapsingSubtitleHelper.text)) {
                    this.collapsingTitleHelper.setCollapsedBoundsForOffsets(i9, i7, i11, i8);
                } else {
                    this.collapsingTitleHelper.setCollapsedBoundsForOffsets(i9, i7, i11, collapsedFullSingleLineHeight);
                    this.collapsingSubtitleHelper.setCollapsedBoundsForOffsets(i9, collapsedFullSingleLineHeight2, i11, i8);
                }
            }
            int i12 = z3 ? this.expandedMarginEnd : this.expandedMarginStart;
            int i13 = this.tmpRect.top + this.expandedMarginTop;
            int i14 = (i3 - i) - (z3 ? this.expandedMarginStart : this.expandedMarginEnd);
            int i15 = (i4 - i2) - this.expandedMarginBottom;
            if (TextUtils.isEmpty(this.collapsingSubtitleHelper.text)) {
                this.collapsingTitleHelper.setExpandedBounds(true, i12, i13, i14, i15);
                this.collapsingTitleHelper.recalculate(z);
            } else {
                this.collapsingTitleHelper.setExpandedBounds(false, i12, i13, i14, (int) ((i15 - (this.collapsingSubtitleHelper.getExpandedTextFullSingleLineHeight() + this.extraMultilineSubtitleHeight)) - this.expandedTitleSpacing));
                this.collapsingSubtitleHelper.setExpandedBounds(false, i12, (int) (this.collapsingTitleHelper.getExpandedTextFullSingleLineHeight() + this.extraMultilineTitleHeight + i13 + this.expandedTitleSpacing), i14, i15);
                this.collapsingTitleHelper.recalculate(z);
                this.collapsingSubtitleHelper.recalculate(z);
            }
        }
    }

    public final void updateTitleFromToolbarIfNeeded() {
        ViewGroup viewGroup = this.toolbar;
        if (viewGroup == null || !this.collapsingTitleEnabled) {
            return;
        }
        CharSequence title = viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).mTitleText : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        if (TextUtils.isEmpty(this.collapsingTitleHelper.text) && !TextUtils.isEmpty(title)) {
            setTitle(title);
        }
        ViewGroup viewGroup2 = this.toolbar;
        CharSequence subtitle = viewGroup2 instanceof Toolbar ? ((Toolbar) viewGroup2).mSubtitleText : viewGroup2 instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup2).getSubtitle() : null;
        if (!TextUtils.isEmpty(this.collapsingSubtitleHelper.text) || TextUtils.isEmpty(subtitle)) {
            return;
        }
        CollapsingTextHelper collapsingTextHelper = this.collapsingSubtitleHelper;
        if (subtitle == null || !TextUtils.equals(collapsingTextHelper.text, subtitle)) {
            collapsingTextHelper.text = subtitle;
            collapsingTextHelper.textToDraw = null;
            collapsingTextHelper.recalculate(false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.contentScrim || drawable == this.statusBarScrim;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        LayoutParams layoutParams = new LayoutParams(context, attributeSet);
        layoutParams.collapseMode = 0;
        layoutParams.parallaxMult = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsingToolbarLayout_Layout);
        layoutParams.collapseMode = typedArrayObtainStyledAttributes.getInt(0, 0);
        layoutParams.parallaxMult = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return layoutParams;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int iCompositeOverlayIfNeeded;
        int i3;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        CharSequence text;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        TextUtils.TruncateAt truncateAt;
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_Design_CollapsingToolbar), attributeSet, i);
        this.refreshToolbar = true;
        this.tmpRect = new Rect();
        this.scrimVisibleHeightTrigger = -1;
        this.topInsetApplied = 0;
        this.extraMultilineTitleHeight = 0;
        this.extraMultilineSubtitleHeight = 0;
        this.extraHeightForTitles = 0;
        Context context2 = getContext();
        this.screenOrientation = getResources().getConfiguration().orientation;
        CollapsingTextHelper collapsingTextHelper = new CollapsingTextHelper(this);
        this.collapsingTitleHelper = collapsingTextHelper;
        TimeInterpolator timeInterpolator = AnimationUtils.DECELERATE_INTERPOLATOR;
        collapsingTextHelper.textSizeInterpolator = timeInterpolator;
        collapsingTextHelper.recalculate(false);
        collapsingTextHelper.isRtlTextDirectionHeuristicsEnabled = false;
        ElevationOverlayProvider elevationOverlayProvider = new ElevationOverlayProvider(context2);
        ThemeEnforcement.checkCompatibleTheme(context2, attributeSet, i, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = R$styleable.CollapsingToolbarLayout;
        ThemeEnforcement.checkTextAppearance(context2, attributeSet, iArr, i, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_Design_CollapsingToolbar);
        int i4 = typedArrayObtainStyledAttributes.getInt(9, 8388691);
        int i5 = typedArrayObtainStyledAttributes.getInt(2, 8388627);
        this.collapsedTitleGravityMode = typedArrayObtainStyledAttributes.getInt(3, 1);
        if (collapsingTextHelper.expandedTextGravity != i4) {
            collapsingTextHelper.expandedTextGravity = i4;
            collapsingTextHelper.recalculate(false);
        }
        if (collapsingTextHelper.collapsedTextGravity != i5) {
            collapsingTextHelper.collapsedTextGravity = i5;
            collapsingTextHelper.recalculate(false);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        this.expandedMarginBottom = dimensionPixelSize;
        this.expandedMarginEnd = dimensionPixelSize;
        this.expandedMarginTop = dimensionPixelSize;
        this.expandedMarginStart = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.expandedMarginStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            this.expandedMarginEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.expandedMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.expandedMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            this.expandedTitleSpacing = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0);
        }
        this.collapsingTitleEnabled = typedArrayObtainStyledAttributes.getBoolean(28, true);
        setTitle(typedArrayObtainStyledAttributes.getText(26));
        collapsingTextHelper.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        collapsingTextHelper.setCollapsedTextAppearance(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            collapsingTextHelper.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(16, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            collapsingTextHelper.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(4, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(31)) {
            int i6 = typedArrayObtainStyledAttributes.getInt(31, -1);
            if (i6 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i6 == 1) {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            } else if (i6 != 3) {
                truncateAt = TextUtils.TruncateAt.END;
            } else {
                truncateAt = TextUtils.TruncateAt.MARQUEE;
            }
            collapsingTextHelper.titleTextEllipsize = truncateAt;
            collapsingTextHelper.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17) && collapsingTextHelper.expandedTextColor != (colorStateList4 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 17))) {
            collapsingTextHelper.expandedTextColor = colorStateList4;
            collapsingTextHelper.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(5) && collapsingTextHelper.collapsedTextColor != (colorStateList3 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 5))) {
            collapsingTextHelper.collapsedTextColor = colorStateList3;
            collapsingTextHelper.recalculate(false);
        }
        this.scrimVisibleHeightTrigger = typedArrayObtainStyledAttributes.getDimensionPixelSize(22, -1);
        if (typedArrayObtainStyledAttributes.hasValue(29)) {
            int i7 = typedArrayObtainStyledAttributes.getInt(29, 1);
            if (i7 != collapsingTextHelper.expandedMaxLines) {
                collapsingTextHelper.expandedMaxLines = i7;
                collapsingTextHelper.recalculate(false);
            }
        } else if (typedArrayObtainStyledAttributes.hasValue(20) && (i2 = typedArrayObtainStyledAttributes.getInt(20, 1)) != collapsingTextHelper.expandedMaxLines) {
            collapsingTextHelper.expandedMaxLines = i2;
            collapsingTextHelper.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            collapsingTextHelper.positionInterpolator = android.view.animation.AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(30, 0));
            collapsingTextHelper.recalculate(false);
        }
        CollapsingTextHelper collapsingTextHelper2 = new CollapsingTextHelper(this);
        this.collapsingSubtitleHelper = collapsingTextHelper2;
        collapsingTextHelper2.textSizeInterpolator = timeInterpolator;
        collapsingTextHelper2.recalculate(false);
        collapsingTextHelper2.isRtlTextDirectionHeuristicsEnabled = false;
        ColorStateList colorStateListValueOf = null;
        if (typedArrayObtainStyledAttributes.hasValue(24) && ((text = typedArrayObtainStyledAttributes.getText(24)) == null || !TextUtils.equals(collapsingTextHelper2.text, text))) {
            collapsingTextHelper2.text = text;
            collapsingTextHelper2.textToDraw = null;
            collapsingTextHelper2.recalculate(false);
        }
        if (collapsingTextHelper2.expandedTextGravity != i4) {
            collapsingTextHelper2.expandedTextGravity = i4;
            collapsingTextHelper2.recalculate(false);
        }
        if (collapsingTextHelper2.collapsedTextGravity != i5) {
            collapsingTextHelper2.collapsedTextGravity = i5;
            collapsingTextHelper2.recalculate(false);
        }
        collapsingTextHelper2.setExpandedTextAppearance(R.style.TextAppearance_AppCompat_Headline);
        collapsingTextHelper2.setCollapsedTextAppearance(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            collapsingTextHelper2.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(7, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            collapsingTextHelper2.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(8) && collapsingTextHelper2.expandedTextColor != (colorStateList2 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 8))) {
            collapsingTextHelper2.expandedTextColor = colorStateList2;
            collapsingTextHelper2.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1) && collapsingTextHelper2.collapsedTextColor != (colorStateList = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 1))) {
            collapsingTextHelper2.collapsedTextColor = colorStateList;
            collapsingTextHelper2.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(25) && (i3 = typedArrayObtainStyledAttributes.getInt(25, 1)) != collapsingTextHelper2.expandedMaxLines) {
            collapsingTextHelper2.expandedMaxLines = i3;
            collapsingTextHelper2.recalculate(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(30)) {
            collapsingTextHelper2.positionInterpolator = android.view.animation.AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(30, 0));
            collapsingTextHelper2.recalculate(false);
        }
        this.scrimAnimationDuration = typedArrayObtainStyledAttributes.getInt(21, 600);
        this.scrimAnimationFadeInInterpolator = MotionUtils.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR);
        this.scrimAnimationFadeOutInterpolator = MotionUtils.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(6));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(23);
        Drawable drawable2 = this.statusBarScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.statusBarScrim = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.statusBarScrim.setState(getDrawableState());
                }
                this.statusBarScrim.setLayoutDirection(getLayoutDirection());
                this.statusBarScrim.setVisible(getVisibility() == 0, false);
                this.statusBarScrim.setCallback(this);
                this.statusBarScrim.setAlpha(this.scrimAlpha);
            }
            postInvalidateOnAnimation();
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(27, 0);
        this.titleCollapseMode = i8;
        boolean z = i8 == 1;
        collapsingTextHelper.fadeModeEnabled = z;
        collapsingTextHelper2.fadeModeEnabled = z;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.titleCollapseMode == 1) {
                appBarLayout.liftOnScroll = false;
            }
        }
        if (z && this.contentScrim == null) {
            Context context3 = getContext();
            TypedValue typedValueResolve = MaterialAttributes.resolve(R.attr.colorSurfaceContainer, context3);
            if (typedValueResolve != null) {
                int i9 = typedValueResolve.resourceId;
                if (i9 != 0) {
                    colorStateListValueOf = ActivityCompat.getColorStateList(i9, context3);
                } else {
                    int i10 = typedValueResolve.data;
                    if (i10 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i10);
                    }
                }
            }
            if (colorStateListValueOf != null) {
                iCompositeOverlayIfNeeded = colorStateListValueOf.getDefaultColor();
            } else {
                iCompositeOverlayIfNeeded = elevationOverlayProvider.compositeOverlayIfNeeded(getResources().getDimension(R.dimen.design_appbar_elevation), elevationOverlayProvider.colorSurface);
            }
            setContentScrim(new ColorDrawable(iCompositeOverlayIfNeeded));
        }
        this.toolbarId = typedArrayObtainStyledAttributes.getResourceId(32, -1);
        this.forceApplySystemWindowInsetTop = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.extraMultilineHeightEnabled = typedArrayObtainStyledAttributes.getBoolean(18, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, anonymousClass1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.collapseMode = 0;
        layoutParams.parallaxMult = 0.5f;
        return layoutParams;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutParams layoutParams2 = new LayoutParams(layoutParams);
        layoutParams2.collapseMode = 0;
        layoutParams2.parallaxMult = 0.5f;
        return layoutParams2;
    }
}
