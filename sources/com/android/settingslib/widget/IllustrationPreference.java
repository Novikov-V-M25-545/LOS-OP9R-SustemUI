package com.android.settingslib.widget;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.preference.Preference;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class IllustrationPreference extends Preference implements GroupSectionDividerMixin {
    public final AnonymousClass1 mAnimationCallback;
    public final AnonymousClass2 mAnimationCallbackCompat;
    public final boolean mCacheComposition;
    public final int mImageResId;
    public boolean mIsAnimatable;
    public boolean mIsAnimationPaused;
    public final boolean mIsTablet;
    public final boolean mLottieDynamicColor;
    public final int mMaxHeight;

    /* JADX INFO: renamed from: com.android.settingslib.widget.IllustrationPreference$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends Animatable2.AnimationCallback {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ((Animatable) drawable).start();
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.widget.IllustrationPreference$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends Animatable2Compat.AnimationCallback {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ((Animatable) drawable).start();
        }
    }

    /* JADX INFO: renamed from: com.android.settingslib.widget.IllustrationPreference$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends View.AccessibilityDelegate {
        public AnonymousClass3() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            IllustrationPreference illustrationPreference = IllustrationPreference.this;
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, illustrationPreference.mIsAnimationPaused ? illustrationPreference.mContext.getString(R.string.settingslib_action_label_resume) : illustrationPreference.mContext.getString(R.string.settingslib_action_label_pause)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public IllustrationPreference(android.content.Context r8, android.util.AttributeSet r9) {
        /*
            r7 = this;
            r7.<init>(r8, r9)
            r0 = -1
            r7.mMaxHeight = r0
            r0 = 1
            r7.mCacheComposition = r0
            com.android.settingslib.widget.IllustrationPreference$1 r1 = new com.android.settingslib.widget.IllustrationPreference$1
            r1.<init>()
            r7.mAnimationCallback = r1
            com.android.settingslib.widget.IllustrationPreference$2 r1 = new com.android.settingslib.widget.IllustrationPreference$2
            r1.<init>()
            r7.mAnimationCallbackCompat = r1
            r1 = 2131558632(0x7f0d00e8, float:1.8742585E38)
            r7.mLayoutResId = r1
            r1 = 2
            r2 = 0
            if (r9 == 0) goto L43
            int[] r3 = com.airbnb.lottie.R$styleable.LottieAnimationView
            android.content.res.TypedArray r3 = r8.obtainStyledAttributes(r9, r3, r2, r2)
            r4 = 14
            int r4 = r3.getResourceId(r4, r2)
            r7.mImageResId = r4
            boolean r3 = r3.getBoolean(r1, r0)
            r7.mCacheComposition = r3
            int[] r3 = com.android.settingslib.widget.preference.illustration.R$styleable.IllustrationPreference
            android.content.res.TypedArray r9 = r8.obtainStyledAttributes(r9, r3, r2, r2)
            boolean r3 = r9.getBoolean(r2, r2)
            r7.mLottieDynamicColor = r3
            r9.recycle()
        L43:
            boolean r9 = com.android.settingslib.widget.SettingsThemeHelper.isExpressiveTheme(r8)
            if (r9 == 0) goto L8e
            java.lang.String r9 = "ro.build.characteristics"
            java.lang.String r3 = ""
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.ClassLoader r5 = r8.getClassLoader()     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.String r6 = "android.os.SystemProperties"
            java.lang.Class r5 = r5.loadClass(r6)     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            r6[r2] = r4     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            r6[r0] = r4     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.String r4 = "get"
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r6, r1)     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.Class[] r1 = (java.lang.Class[]) r1     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.reflect.Method r1 = r5.getMethod(r4, r1)     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r3}     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.Object r9 = r1.invoke(r5, r9)     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L77 java.lang.IllegalArgumentException -> L8c
            r3 = r9
        L77:
            char[] r9 = new char[r0]
            r1 = 44
            r9[r2] = r1
            r1 = 6
            java.util.List r9 = kotlin.text.StringsKt.split$default(r3, r9, r1)
            java.lang.String r1 = "tablet"
            boolean r9 = r9.contains(r1)
            if (r9 == 0) goto L8e
            goto L8f
        L8c:
            r7 = move-exception
            throw r7
        L8e:
            r0 = r2
        L8f:
            r7.mIsTablet = r0
            if (r0 == 0) goto La7
            android.content.res.Resources r8 = r8.getResources()
            r9 = 2131168058(0x7f070b3a, float:1.7950407E38)
            int r8 = r8.getDimensionPixelSize(r9)
            int r9 = r7.mMaxHeight
            if (r8 == r9) goto La7
            r7.mMaxHeight = r8
            r7.notifyChanged()
        La7:
            r7.mPersistent = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.IllustrationPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.preference.PreferenceViewHolder r12) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.IllustrationPreference.onBindViewHolder(androidx.preference.PreferenceViewHolder):void");
    }
}
