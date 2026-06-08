package com.google.android.material.floatingtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class FloatingToolbarLayout extends FrameLayout {
    public int bottomMarginWindowInset;
    public int leftMarginWindowInset;
    public final boolean marginBottomSystemWindowInsets;
    public final boolean marginLeftSystemWindowInsets;
    public final boolean marginRightSystemWindowInsets;
    public final boolean marginTopSystemWindowInsets;
    public Rect originalMargins;
    public int rightMarginWindowInset;
    public int topMarginWindowInset;

    /* JADX INFO: renamed from: com.google.android.material.floatingtoolbar.FloatingToolbarLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OnApplyWindowInsetsListener {
        public /* synthetic */ FloatingToolbarLayout this$0;

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            FloatingToolbarLayout floatingToolbarLayout = this.this$0;
            if (!floatingToolbarLayout.marginLeftSystemWindowInsets && !floatingToolbarLayout.marginRightSystemWindowInsets && !floatingToolbarLayout.marginTopSystemWindowInsets && !floatingToolbarLayout.marginBottomSystemWindowInsets) {
                return windowInsetsCompat;
            }
            Insets insets = windowInsetsCompat.mImpl.getInsets(655);
            floatingToolbarLayout.bottomMarginWindowInset = insets.bottom;
            floatingToolbarLayout.topMarginWindowInset = insets.top;
            floatingToolbarLayout.rightMarginWindowInset = insets.right;
            floatingToolbarLayout.leftMarginWindowInset = insets.left;
            floatingToolbarLayout.updateMargins();
            return windowInsetsCompat;
        }
    }

    public FloatingToolbarLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            this.originalMargins = null;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.originalMargins = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        updateMargins();
    }

    public final void updateMargins() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Rect rect = this.originalMargins;
        if (rect == null) {
            Log.w("FloatingToolbarLayout", "Unable to update margins because original view margins are not set");
            return;
        }
        int i = rect.left + (this.marginLeftSystemWindowInsets ? this.leftMarginWindowInset : 0);
        int i2 = rect.right + (this.marginRightSystemWindowInsets ? this.rightMarginWindowInset : 0);
        int i3 = rect.top + (this.marginTopSystemWindowInsets ? this.topMarginWindowInset : 0);
        int i4 = rect.bottom + (this.marginBottomSystemWindowInsets ? this.bottomMarginWindowInset : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin == i4 && marginLayoutParams.leftMargin == i && marginLayoutParams.rightMargin == i2 && marginLayoutParams.topMargin == i3) {
            return;
        }
        marginLayoutParams.bottomMargin = i4;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.rightMargin = i2;
        marginLayoutParams.topMargin = i3;
        requestLayout();
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingToolbarStyle);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.Widget_Material3_FloatingToolbar);
    }

    public FloatingToolbarLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        ThemeEnforcement.checkCompatibleTheme(context2, attributeSet, i, i2);
        int[] iArr = R$styleable.FloatingToolbar;
        ThemeEnforcement.checkTextAppearance(context2, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, i2);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.builder(context2, attributeSet, i, i2).build());
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(color));
            setBackground(materialShapeDrawable);
        }
        this.marginLeftSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.marginTopSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.marginRightSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.marginBottomSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(1, true);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(this, anonymousClass1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
