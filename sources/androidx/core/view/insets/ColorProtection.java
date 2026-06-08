package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.view.animation.PathInterpolator;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.core.graphics.Insets;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ColorProtection {
    public final Protection$Attributes mAttributes;
    public int mColor;
    public ProtectionGroup mController;
    public final ColorDrawable mDrawable;
    public final boolean mHasColor;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;
    public final int mSide;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public ColorProtection(int i, int i2) {
        Protection$Attributes protection$Attributes = new Protection$Attributes();
        protection$Attributes.mWidth = -1;
        protection$Attributes.mHeight = -1;
        Insets insets = Insets.NONE;
        protection$Attributes.mMargin = insets;
        protection$Attributes.mVisible = false;
        protection$Attributes.mDrawable = null;
        protection$Attributes.mTranslationX = 0.0f;
        protection$Attributes.mTranslationY = 0.0f;
        protection$Attributes.mAlpha = 1.0f;
        this.mAttributes = protection$Attributes;
        this.mInsets = insets;
        this.mInsetsIgnoringVisibility = insets;
        this.mController = null;
        if (i != 1 && i != 2 && i != 4 && i != 8) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unexpected side: "));
        }
        this.mSide = i;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.mDrawable = colorDrawable;
        this.mColor = 0;
        this.mHasColor = true;
        if (i2 != 0) {
            this.mColor = i2;
            colorDrawable.setColor(i2);
            protection$Attributes.mDrawable = colorDrawable;
            ProtectionLayout.AnonymousClass1 anonymousClass1 = protection$Attributes.mCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.val$view.setBackground(colorDrawable);
            }
        }
    }

    public final void setSystemAlpha(float f) {
        float f2 = f * 1.0f;
        Protection$Attributes protection$Attributes = this.mAttributes;
        if (protection$Attributes.mAlpha != f2) {
            protection$Attributes.mAlpha = f2;
            ProtectionLayout.AnonymousClass1 anonymousClass1 = protection$Attributes.mCallback;
            if (anonymousClass1 != null) {
                anonymousClass1.val$view.setAlpha(f2);
            }
        }
    }

    public final void setSystemInsetAmount(float f) {
        float f2 = f * 1.0f;
        Protection$Attributes protection$Attributes = this.mAttributes;
        int i = this.mSide;
        if (i == 1) {
            float f3 = (-(1.0f - f2)) * protection$Attributes.mWidth;
            if (protection$Attributes.mTranslationX != f3) {
                protection$Attributes.mTranslationX = f3;
                ProtectionLayout.AnonymousClass1 anonymousClass1 = protection$Attributes.mCallback;
                if (anonymousClass1 != null) {
                    anonymousClass1.val$view.setTranslationX(f3);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            float f4 = (-(1.0f - f2)) * protection$Attributes.mHeight;
            if (protection$Attributes.mTranslationY != f4) {
                protection$Attributes.mTranslationY = f4;
                ProtectionLayout.AnonymousClass1 anonymousClass12 = protection$Attributes.mCallback;
                if (anonymousClass12 != null) {
                    anonymousClass12.val$view.setTranslationY(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            float f5 = (1.0f - f2) * protection$Attributes.mWidth;
            if (protection$Attributes.mTranslationX != f5) {
                protection$Attributes.mTranslationX = f5;
                ProtectionLayout.AnonymousClass1 anonymousClass13 = protection$Attributes.mCallback;
                if (anonymousClass13 != null) {
                    anonymousClass13.val$view.setTranslationX(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 8) {
            return;
        }
        float f6 = (1.0f - f2) * protection$Attributes.mHeight;
        if (protection$Attributes.mTranslationY != f6) {
            protection$Attributes.mTranslationY = f6;
            ProtectionLayout.AnonymousClass1 anonymousClass14 = protection$Attributes.mCallback;
            if (anonymousClass14 != null) {
                anonymousClass14.val$view.setTranslationY(f6);
            }
        }
    }
}
