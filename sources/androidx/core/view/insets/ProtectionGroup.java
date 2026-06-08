package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.insets.ProtectionLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProtectionGroup {
    public int mAnimationCount;
    public boolean mDisposed;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;
    public SystemBarStateMonitor mMonitor;
    public ArrayList mProtections;

    public final void addProtections(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ColorProtection colorProtection = (ColorProtection) arrayList.get(i);
            colorProtection.getClass();
            if (true == z) {
                ProtectionGroup protectionGroup = colorProtection.mController;
                if (protectionGroup != null) {
                    throw new IllegalStateException(colorProtection + " (" + (i + 1) + "/" + size + ") is already controlled by " + protectionGroup + " but is still added to " + this);
                }
                colorProtection.mController = this;
                this.mProtections.add(colorProtection);
            }
        }
    }

    public final void onColorHintChanged(int i) {
        for (int size = this.mProtections.size() - 1; size >= 0; size--) {
            ColorProtection colorProtection = (ColorProtection) this.mProtections.get(size);
            if (!colorProtection.mHasColor && colorProtection.mColor != i) {
                colorProtection.mColor = i;
                colorProtection.mDrawable.setColor(i);
                ColorDrawable colorDrawable = colorProtection.mDrawable;
                Protection$Attributes protection$Attributes = colorProtection.mAttributes;
                protection$Attributes.mDrawable = colorDrawable;
                ProtectionLayout.AnonymousClass1 anonymousClass1 = protection$Attributes.mCallback;
                if (anonymousClass1 != null) {
                    anonymousClass1.val$view.setBackground(colorDrawable);
                }
            }
        }
    }

    public final void updateInsets() {
        int i;
        Insets insetsOf;
        Insets insets = Insets.NONE;
        Insets insetsMax = insets;
        for (int size = this.mProtections.size() - 1; size >= 0; size--) {
            ColorProtection colorProtection = (ColorProtection) this.mProtections.get(size);
            Insets insets2 = this.mInsets;
            Insets insets3 = this.mInsetsIgnoringVisibility;
            colorProtection.mInsets = insets2;
            Protection$Attributes protection$Attributes = colorProtection.mAttributes;
            colorProtection.mInsetsIgnoringVisibility = insets3;
            if (!protection$Attributes.mMargin.equals(insetsMax)) {
                protection$Attributes.mMargin = insetsMax;
                ProtectionLayout.AnonymousClass1 anonymousClass1 = protection$Attributes.mCallback;
                if (anonymousClass1 != null) {
                    FrameLayout.LayoutParams layoutParams = anonymousClass1.val$params;
                    layoutParams.leftMargin = insetsMax.left;
                    layoutParams.topMargin = insetsMax.top;
                    layoutParams.rightMargin = insetsMax.right;
                    layoutParams.bottomMargin = insetsMax.bottom;
                    anonymousClass1.val$view.setLayoutParams(layoutParams);
                }
            }
            int i2 = colorProtection.mSide;
            if (i2 == 1) {
                i = colorProtection.mInsets.left;
                int i3 = colorProtection.mInsetsIgnoringVisibility.left;
                if (protection$Attributes.mWidth != i3) {
                    protection$Attributes.mWidth = i3;
                    ProtectionLayout.AnonymousClass1 anonymousClass12 = protection$Attributes.mCallback;
                    if (anonymousClass12 != null) {
                        FrameLayout.LayoutParams layoutParams2 = anonymousClass12.val$params;
                        layoutParams2.width = i3;
                        anonymousClass12.val$view.setLayoutParams(layoutParams2);
                    }
                }
                insetsOf = Insets.of(i, 0, 0, 0);
            } else if (i2 == 2) {
                i = colorProtection.mInsets.top;
                int i4 = colorProtection.mInsetsIgnoringVisibility.top;
                if (protection$Attributes.mHeight != i4) {
                    protection$Attributes.mHeight = i4;
                    ProtectionLayout.AnonymousClass1 anonymousClass13 = protection$Attributes.mCallback;
                    if (anonymousClass13 != null) {
                        FrameLayout.LayoutParams layoutParams3 = anonymousClass13.val$params;
                        layoutParams3.height = i4;
                        anonymousClass13.val$view.setLayoutParams(layoutParams3);
                    }
                }
                insetsOf = Insets.of(0, i, 0, 0);
            } else if (i2 == 4) {
                i = colorProtection.mInsets.right;
                int i5 = colorProtection.mInsetsIgnoringVisibility.right;
                if (protection$Attributes.mWidth != i5) {
                    protection$Attributes.mWidth = i5;
                    ProtectionLayout.AnonymousClass1 anonymousClass14 = protection$Attributes.mCallback;
                    if (anonymousClass14 != null) {
                        FrameLayout.LayoutParams layoutParams4 = anonymousClass14.val$params;
                        layoutParams4.width = i5;
                        anonymousClass14.val$view.setLayoutParams(layoutParams4);
                    }
                }
                insetsOf = Insets.of(0, 0, i, 0);
            } else if (i2 != 8) {
                insetsOf = insets;
                i = 0;
            } else {
                i = colorProtection.mInsets.bottom;
                int i6 = colorProtection.mInsetsIgnoringVisibility.bottom;
                if (protection$Attributes.mHeight != i6) {
                    protection$Attributes.mHeight = i6;
                    ProtectionLayout.AnonymousClass1 anonymousClass15 = protection$Attributes.mCallback;
                    if (anonymousClass15 != null) {
                        FrameLayout.LayoutParams layoutParams5 = anonymousClass15.val$params;
                        layoutParams5.height = i6;
                        anonymousClass15.val$view.setLayoutParams(layoutParams5);
                    }
                }
                insetsOf = Insets.of(0, 0, 0, i);
            }
            boolean z = i > 0;
            if (protection$Attributes.mVisible != z) {
                protection$Attributes.mVisible = z;
                ProtectionLayout.AnonymousClass1 anonymousClass16 = protection$Attributes.mCallback;
                if (anonymousClass16 != null) {
                    anonymousClass16.val$view.setVisibility(z ? 0 : 8);
                }
            }
            float f = 0.0f;
            colorProtection.setSystemAlpha(i > 0 ? 1.0f : 0.0f);
            if (i > 0) {
                f = 1.0f;
            }
            colorProtection.setSystemInsetAmount(f);
            insetsMax = Insets.max(insetsMax, insetsOf);
        }
    }
}
