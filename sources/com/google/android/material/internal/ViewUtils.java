package com.google.android.material.internal;

import android.R;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.OnApplyWindowInsetsListener;
import com.android.app.viewcapture.data.ViewNode;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewUtils {

    /* JADX INFO: renamed from: com.google.android.material.internal.ViewUtils$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OnApplyWindowInsetsListener {
        public /* synthetic */ RelativePadding val$initialPadding;
        public /* synthetic */ BottomSheetBehavior.AnonymousClass4 val$listener;

        /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View r18, androidx.core.view.WindowInsetsCompat r19) {
            /*
                r17 = this;
                r0 = r17
                r1 = r18
                r2 = r19
                com.google.android.material.bottomsheet.BottomSheetBehavior$4 r3 = r0.val$listener
                com.google.android.material.internal.ViewUtils$RelativePadding r0 = r0.val$initialPadding
                int r4 = r0.start
                int r5 = r0.end
                int r0 = r0.bottom
                androidx.core.view.WindowInsetsCompat$Impl r6 = r2.mImpl
                r7 = 519(0x207, float:7.27E-43)
                androidx.core.graphics.Insets r7 = r6.getInsets(r7)
                r8 = 32
                androidx.core.graphics.Insets r6 = r6.getInsets(r8)
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = r3.this$0
                int r9 = r7.top
                int r10 = r7.right
                int r11 = r7.left
                r8.insetTop = r9
                int r9 = r1.getLayoutDirection()
                r13 = 1
                if (r9 != r13) goto L31
                r9 = r13
                goto L32
            L31:
                r9 = 0
            L32:
                int r14 = r1.getPaddingBottom()
                int r15 = r1.getPaddingLeft()
                int r16 = r1.getPaddingRight()
                boolean r12 = r8.paddingBottomSystemWindowInsets
                if (r12 == 0) goto L49
                int r14 = r2.getSystemWindowInsetBottom()
                r8.insetBottom = r14
                int r14 = r14 + r0
            L49:
                boolean r0 = r8.paddingLeftSystemWindowInsets
                if (r0 == 0) goto L54
                if (r9 == 0) goto L51
                r0 = r5
                goto L52
            L51:
                r0 = r4
            L52:
                int r15 = r0 + r11
            L54:
                boolean r0 = r8.paddingRightSystemWindowInsets
                if (r0 == 0) goto L5e
                if (r9 == 0) goto L5b
                goto L5c
            L5b:
                r4 = r5
            L5c:
                int r16 = r4 + r10
            L5e:
                r0 = r16
                android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
                boolean r5 = r8.marginLeftSystemWindowInsets
                if (r5 == 0) goto L72
                int r5 = r4.leftMargin
                if (r5 == r11) goto L72
                r4.leftMargin = r11
                r5 = r13
                goto L73
            L72:
                r5 = 0
            L73:
                boolean r9 = r8.marginRightSystemWindowInsets
                if (r9 == 0) goto L7e
                int r9 = r4.rightMargin
                if (r9 == r10) goto L7e
                r4.rightMargin = r10
                r5 = r13
            L7e:
                boolean r9 = r8.marginTopSystemWindowInsets
                if (r9 == 0) goto L8b
                int r9 = r4.topMargin
                int r7 = r7.top
                if (r9 == r7) goto L8b
                r4.topMargin = r7
                goto L8c
            L8b:
                r13 = r5
            L8c:
                if (r13 == 0) goto L91
                r1.setLayoutParams(r4)
            L91:
                int r4 = r1.getPaddingTop()
                r1.setPadding(r15, r4, r0, r14)
                boolean r0 = r3.val$shouldHandleGestureInsets
                if (r0 == 0) goto La0
                int r1 = r6.bottom
                r8.gestureInsetBottom = r1
            La0:
                if (r12 != 0) goto La6
                if (r0 == 0) goto La5
                goto La6
            La5:
                return r2
            La6:
                r8.updatePeekHeight()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.ViewUtils.AnonymousClass2.onApplyWindowInsets(android.view.View, androidx.core.view.WindowInsetsCompat):androidx.core.view.WindowInsetsCompat");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RelativePadding {
        public int bottom;
        public int end;
        public int start;
    }

    public static ViewGroup getContentView(View view) {
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static PorterDuff.Mode parseTintMode(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i != 5) {
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            switch (i) {
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    return PorterDuff.Mode.MULTIPLY;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    return PorterDuff.Mode.SCREEN;
                case 16:
                    return PorterDuff.Mode.ADD;
            }
        }
        return mode;
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.ViewUtils$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
