package com.android.systemui.customization.clocks;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.BaseContentScope;
import com.android.compose.animation.scene.Key;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.plugins.keyguard.ui.clocks.AodClockBurnInModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultClockFaceLayout implements ClockFaceLayout {
    public static final Companion Companion = new Companion();
    public final Lazy elements$delegate;
    public final View view;
    public final List views;
    public final DefaultClockFaceLayout$$ExternalSyntheticLambda0 smallClockModifier = new DefaultClockFaceLayout$$ExternalSyntheticLambda0(0);
    public Function1 largeClockModifier = new DefaultClockFaceLayout$$ExternalSyntheticLambda0(1);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void clockView(android.view.View r8, androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11) {
            /*
                r7 = this;
                r0 = 1733828788(0x675820b4, float:1.0206344E24)
                androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
                boolean r10 = r4.changedInstance(r8)
                r0 = 2
                if (r10 == 0) goto L10
                r10 = 4
                goto L11
            L10:
                r10 = r0
            L11:
                r10 = r10 | r11
                boolean r11 = r4.changed(r9)
                if (r11 == 0) goto L1b
                r11 = 32
                goto L1d
            L1b:
                r11 = 16
            L1d:
                r10 = r10 | r11
                r11 = r10 & 19
                r1 = 18
                if (r11 == r1) goto L26
                r11 = 1
                goto L27
            L26:
                r11 = 0
            L27:
                r1 = r10 & 1
                boolean r11 = r4.shouldExecute(r11, r1)
                if (r11 == 0) goto L84
                boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r11 == 0) goto L3a
                java.lang.String r11 = "com.android.systemui.customization.clocks.DefaultClockFaceLayout.Companion.clockView (DefaultClockFaceLayout.kt:94)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r11)
            L3a:
                java.lang.Object r11 = r4.rememberedValue()
                androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r2 = r1.getEmpty()
                if (r11 != r2) goto L4e
                com.android.systemui.customization.clocks.DefaultClockFaceLayout$$ExternalSyntheticLambda0 r11 = new com.android.systemui.customization.clocks.DefaultClockFaceLayout$$ExternalSyntheticLambda0
                r11.<init>(r0)
                r4.updateRememberedValue(r11)
            L4e:
                kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
                boolean r0 = r4.changedInstance(r8)
                java.lang.Object r2 = r4.rememberedValue()
                if (r0 != 0) goto L60
                java.lang.Object r0 = r1.getEmpty()
                if (r2 != r0) goto L6d
            L60:
                com.android.systemui.customization.clocks.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda1 r2 = new com.android.systemui.customization.clocks.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda1
                r2.<init>()
                r2.f$0 = r8
                java.lang.invoke.VarHandle.storeStoreFence()
                r4.updateRememberedValue(r2)
            L6d:
                r3 = r2
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                r10 = r10 & 112(0x70, float:1.57E-43)
                r5 = r10 | 6
                r6 = 0
                r2 = r9
                r1 = r11
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(r1, r2, r3, r4, r5, r6)
                boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r9 == 0) goto L88
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto L88
            L84:
                r2 = r9
                r4.skipToGroupEnd()
            L88:
                androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
                if (r9 == 0) goto L9f
                com.android.systemui.customization.clocks.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda2 r10 = new com.android.systemui.customization.clocks.DefaultClockFaceLayout$Companion$$ExternalSyntheticLambda2
                r10.<init>()
                r10.f$0 = r7
                r10.f$1 = r8
                r10.f$2 = r2
                java.lang.invoke.VarHandle.storeStoreFence()
                r9.updateScope(r10)
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.customization.clocks.DefaultClockFaceLayout.Companion.clockView(android.view.View, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LargeClockElement implements MovableLockscreenElement {
        public Context context;
        public MovableElementKey key;
        public /* synthetic */ DefaultClockFaceLayout this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            DefaultClockFaceLayout defaultClockFaceLayout = this.this$0;
            Composer composerStartRestartGroup = composer.startRestartGroup(1477875146);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = 0;
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.customization.clocks.DefaultClockFaceLayout.LargeClockElement.LockscreenElement (DefaultClockFaceLayout.kt:82)");
                }
                DefaultClockFaceLayout.Companion.clockView(defaultClockFaceLayout.view, SizeKt.wrapContentSize$default(Modifier.Companion, null, false, 3, null).then((Modifier) defaultClockFaceLayout.largeClockModifier.invoke(lockscreenScope.getContentScope())).then(lockscreenScope.getContext().getBurnInModifier()), composerStartRestartGroup, 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 = new DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0(i3);
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$0 = this;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final MovableElementKey getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SmallClockElement implements MovableLockscreenElement {
        public Context context;
        public MovableElementKey key;
        public /* synthetic */ DefaultClockFaceLayout this$0;

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement
        public final void LockscreenElement(LockscreenScope lockscreenScope, Composer composer, int i) {
            int i2;
            DefaultClockFaceLayout defaultClockFaceLayout = this.this$0;
            Composer composerStartRestartGroup = composer.startRestartGroup(-1995882858);
            if ((i & 6) == 0) {
                i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            int i3 = 1;
            if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.customization.clocks.DefaultClockFaceLayout.SmallClockElement.LockscreenElement (DefaultClockFaceLayout.kt:67)");
                }
                View view = defaultClockFaceLayout.view;
                Modifier.Companion companion = Modifier.Companion;
                Modifier modifierM131height3ABfNKs = SizeKt.m131height3ABfNKs(companion, PrimitiveResources_androidKt.dimensionResource(R$dimen.small_clock_height, composerStartRestartGroup, 0));
                DefaultClockFaceLayout$$ExternalSyntheticLambda0 defaultClockFaceLayout$$ExternalSyntheticLambda0 = defaultClockFaceLayout.smallClockModifier;
                BaseContentScope contentScope = lockscreenScope.getContentScope();
                defaultClockFaceLayout$$ExternalSyntheticLambda0.getClass();
                DefaultClockFaceLayout.Companion.clockView(view, modifierM131height3ABfNKs.then(companion).then(lockscreenScope.getContext().getBurnInModifier()), composerStartRestartGroup, 384);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0 = new DefaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0(i3);
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$0 = this;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(defaultClockFaceLayout$LargeClockElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final Key getKey() {
            return this.key;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement, com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public final MovableElementKey getKey() {
            return this.key;
        }
    }

    public DefaultClockFaceLayout(View view) {
        this.view = view;
        this.views = Collections.singletonList(view);
        DefaultClockFaceLayout$$ExternalSyntheticLambda2 defaultClockFaceLayout$$ExternalSyntheticLambda2 = new DefaultClockFaceLayout$$ExternalSyntheticLambda2();
        defaultClockFaceLayout$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(defaultClockFaceLayout$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public final ConstraintSet applyConstraints(ConstraintSet constraintSet) {
        if (this.views.size() == 1) {
            return constraintSet;
        }
        throw new IllegalArgumentException("Should have only one container view when using DefaultClockFaceLayout");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public final ConstraintSet applyExternalDisplayPresentationConstraints(ConstraintSet constraintSet) {
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, 0, 7);
        return constraintSet;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public final ConstraintSet applyPreviewConstraints(ClockPreviewConfig clockPreviewConfig, ConstraintSet constraintSet) {
        Resources resources = this.view.getContext().getResources();
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
        constraintSet.constrainMaxHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 0);
        Context context = this.view.getContext();
        Display displayNoVerify = context.getDisplayNoVerify();
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3, resources.getDimensionPixelSize(R$dimen.enhanced_smartspace_height) + resources.getDimensionPixelSize(R$dimen.keyguard_smartspace_top_offset) + ((displayNoVerify != null ? SystemBarUtils.getStatusBarHeight(context.getResources(), displayNoVerify.getCutout()) : context.getResources().getDimensionPixelSize(R.dimen.text_size_headline_material)) / 2));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, 0, 7);
        Float udfpsTop = clockPreviewConfig.getUdfpsTop();
        if (udfpsTop != null) {
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4, (int) (resources.getDisplayMetrics().heightPixels - udfpsTop.floatValue()));
        } else {
            Integer lockViewId = clockPreviewConfig.getLockViewId();
            if (lockViewId != null) {
                constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, lockViewId.intValue(), 3);
            } else {
                constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, 0, 4, (((int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36)) * 2) + resources.getDimensionPixelSize(R$dimen.lock_icon_margin_bottom));
            }
        }
        constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), -2);
        constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), resources.getDimensionPixelSize(R$dimen.small_clock_height));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 6, 0, 6, clockPreviewConfig.getStatusViewMarginHorizontal() + resources.getDimensionPixelSize(R$dimen.clock_padding_start));
        constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 3, 0, 3, ClockPreviewConfig.getSmallClockTopPadding$default(clockPreviewConfig, 0, 1, null));
        return constraintSet;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public final List getElements() {
        return (List) this.elements$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public final List getViews() {
        return this.views;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout
    public final void applyAodBurnIn(AodClockBurnInModel aodClockBurnInModel) {
    }
}
