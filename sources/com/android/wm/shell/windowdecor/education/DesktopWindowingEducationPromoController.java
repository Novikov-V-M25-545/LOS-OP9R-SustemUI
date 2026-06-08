package com.android.wm.shell.windowdecor.education;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopWindowingEducationPromoController implements DisplayChangeController.OnDisplayChangingListener {
    public AdditionalSystemViewContainer.Factory additionalSystemViewContainerFactory;
    public PhysicsAnimator animator;
    public HandlerContext bgDispatcher;
    public Context context;
    public DisplayController displayController;
    public View educationView;
    public EducationPromoKeyguardChangeListener keyguardChangeListener;
    public AdditionalSystemViewContainer popupWindow;
    public ShellController shellController;
    public Lazy springConfig$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EducationColorScheme {
        public int container;
        public int text;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EducationColorScheme)) {
                return false;
            }
            EducationColorScheme educationColorScheme = (EducationColorScheme) obj;
            return this.container == educationColorScheme.container && this.text == educationColorScheme.text;
        }

        public final int hashCode() {
            return Integer.hashCode(this.text) + (Integer.hashCode(this.container) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.container, this.text, "EducationColorScheme(container=", ", text=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EducationPromoKeyguardChangeListener implements KeyguardChangeListener {
        public /* synthetic */ DesktopWindowingEducationPromoController this$0;

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            if (z) {
                this.this$0.hideEducation();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EducationViewConfig {
        public EducationColorScheme educationColorScheme;
        public String educationText;
        public Point viewGlobalCoordinates;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EducationViewConfig)) {
                return false;
            }
            EducationViewConfig educationViewConfig = (EducationViewConfig) obj;
            return this.educationColorScheme.equals(educationViewConfig.educationColorScheme) && this.viewGlobalCoordinates.equals(educationViewConfig.viewGlobalCoordinates) && Intrinsics.areEqual(this.educationText, educationViewConfig.educationText);
        }

        public final int hashCode() {
            return Integer.hashCode(R.dimen.desktop_windowing_education_promo_height) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.dimen.desktop_windowing_education_promo_width, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.raw.app_to_web_education_image, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.viewGlobalCoordinates.hashCode() + ((this.educationColorScheme.hashCode() + (Integer.hashCode(R.layout.desktop_windowing_education_promo) * 31)) * 31)) * 31, this.educationText, 31), 31), 31);
        }

        public final String toString() {
            EducationColorScheme educationColorScheme = this.educationColorScheme;
            Point point = this.viewGlobalCoordinates;
            String str = this.educationText;
            StringBuilder sb = new StringBuilder("EducationViewConfig(viewLayout=");
            sb.append(R.layout.desktop_windowing_education_promo);
            sb.append(", educationColorScheme=");
            sb.append(educationColorScheme);
            sb.append(", viewGlobalCoordinates=");
            sb.append(point);
            sb.append(", educationText=");
            sb.append(str);
            sb.append(", educationImage=");
            ViewPager$$ExternalSyntheticOutline0.m(sb, R.raw.app_to_web_education_image, ", widthId=", R.dimen.desktop_windowing_education_promo_width, ", heightId=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, R.dimen.desktop_windowing_education_promo_height, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$createEducationView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopWindowingEducationPromoController.this.createEducationView(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C08821(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopWindowingEducationPromoController.this.showEducation(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object createEducationView(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig r21, android.app.ActivityManager.RunningTaskInfo r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.createEducationView(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig, android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void hideEducation() {
        PhysicsAnimator physicsAnimator = this.animator;
        if (physicsAnimator != null) {
            physicsAnimator.spring(DynamicAnimation.ALPHA, 0.0f);
            physicsAnimator.spring(DynamicAnimation.SCALE_X, 0.0f);
            physicsAnimator.spring(DynamicAnimation.SCALE_Y, 0.0f);
            physicsAnimator.start();
        }
        this.educationView = null;
        this.animator = null;
        AdditionalSystemViewContainer additionalSystemViewContainer = this.popupWindow;
        if (additionalSystemViewContainer != null) {
            additionalSystemViewContainer.releaseView();
        }
        this.popupWindow = null;
        this.displayController.mChangeController.mDisplayChangeListener.remove(this);
        EducationPromoKeyguardChangeListener educationPromoKeyguardChangeListener = this.keyguardChangeListener;
        if (educationPromoKeyguardChangeListener != null) {
            this.shellController.mKeyguardChangeListeners.remove(educationPromoKeyguardChangeListener);
        }
        this.keyguardChangeListener = null;
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 % 2 == i3 % 2) {
            return;
        }
        hideEducation();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showEducation(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig r6, android.app.ActivityManager.RunningTaskInfo r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.C08821
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1 r0 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.C08821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1 r0 = new com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$showEducation$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$2
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController r6 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController) r6
            java.lang.Object r7 = r0.L$1
            android.app.ActivityManager$RunningTaskInfo r7 = (android.app.ActivityManager.RunningTaskInfo) r7
            java.lang.Object r7 = r0.L$0
            com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig r7 = (com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.EducationViewConfig) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            r5.hideEducation()
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r8 = r5.createEducationView(r6, r7, r0)
            if (r8 != r1) goto L51
            return r1
        L51:
            r6 = r5
        L52:
            android.view.View r8 = (android.view.View) r8
            r6.educationView = r8
            android.view.View r6 = r5.educationView
            if (r6 == 0) goto L68
            com.android.wm.shell.shared.animation.PhysicsAnimator r4 = com.android.wm.shell.shared.animation.PhysicsAnimator.Companion.getInstance(r6)
            kotlin.Lazy r6 = r5.springConfig$delegate
            java.lang.Object r6 = r6.getValue()
            com.android.wm.shell.shared.animation.PhysicsAnimator$SpringConfig r6 = (com.android.wm.shell.shared.animation.PhysicsAnimator.SpringConfig) r6
            r4.defaultSpring = r6
        L68:
            r5.animator = r4
            if (r4 == 0) goto L80
            androidx.dynamicanimation.animation.DynamicAnimation$1 r6 = androidx.dynamicanimation.animation.DynamicAnimation.ALPHA
            r7 = 1065353216(0x3f800000, float:1.0)
            r4.spring(r6, r7)
            androidx.dynamicanimation.animation.DynamicAnimation$1 r6 = androidx.dynamicanimation.animation.DynamicAnimation.SCALE_X
            r4.spring(r6, r7)
            androidx.dynamicanimation.animation.DynamicAnimation$1 r6 = androidx.dynamicanimation.animation.DynamicAnimation.SCALE_Y
            r4.spring(r6, r7)
            r4.start()
        L80:
            com.android.wm.shell.common.DisplayController r6 = r5.displayController
            r6.addDisplayChangingController(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController.showEducation(com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController$EducationViewConfig, android.app.ActivityManager$RunningTaskInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
