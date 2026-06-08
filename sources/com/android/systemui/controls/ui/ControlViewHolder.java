package com.android.systemui.controls.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.service.controls.Control;
import android.service.controls.actions.ControlAction;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.RangeTemplate;
import android.service.controls.templates.StatelessTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ThumbnailTemplate;
import android.service.controls.templates.ToggleRangeTemplate;
import android.service.controls.templates.ToggleTemplate;
import android.util.Log;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.controls.ControlsMetricsLoggerImpl;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.ControlsControllerImpl;
import com.android.systemui.controls.controller.ControlsProviderLifecycleManager;
import com.android.systemui.controls.ui.ControlActionCoordinatorImpl;
import com.android.systemui.controls.ui.RenderInfo;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.utils.SafeIconLoader;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlViewHolder {
    public GradientDrawable baseLayer;
    public Behavior behavior;
    public DelayableExecutor bgExecutor;
    public CanUseIconPredicate canUseIconPredicate;
    public ImageView chevronIcon;
    public ClipDrawable clipLayer;
    public Context context;
    public ControlActionCoordinatorImpl controlActionCoordinator;
    public ControlsController controlsController;
    public ControlsMetricsLoggerImpl controlsMetricsLogger;
    public int currentUserId;
    public ControlWithState cws;
    public ImageView icon;
    public boolean isLoading;
    public ControlAction lastAction;
    public Dialog lastChallengeDialog;
    public ViewGroup layout;
    public CharSequence nextStatusText;
    public ControlViewHolder$$ExternalSyntheticLambda0 onDialogCancel;
    public SafeIconLoader safeIconLoader;
    public ValueAnimator stateAnimator;
    public TextView status;
    public Animator statusAnimator;
    public TextView subtitle;
    public TextView title;
    public float toggleBackgroundIntensity;
    public DelayableExecutor uiExecutor;
    public int uid;
    public boolean userInteractionInProgress;
    public Dialog visibleDialog;
    public static final Set FORCE_PANEL_DEVICES = ArraysKt.toSet(new Integer[]{49, 50});
    public static final int[] ATTR_ENABLED = {R.attr.state_enabled};
    public static final int[] ATTR_DISABLED = {-16842910};

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Supplier {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new StatusBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 implements Supplier {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new DefaultBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Supplier {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new TouchBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Supplier {
        public /* synthetic */ ControlViewHolder this$0;

        @Override // java.util.function.Supplier
        public final Object get() {
            ControlViewHolder controlViewHolder = this.this$0;
            int i = controlViewHolder.currentUserId;
            SafeIconLoader safeIconLoader = controlViewHolder.safeIconLoader;
            ThumbnailBehavior thumbnailBehavior = new ThumbnailBehavior();
            thumbnailBehavior.safeIconLoader = safeIconLoader;
            thumbnailBehavior.canUseIconPredicate = new CanUseIconPredicate(i);
            VarHandle.storeStoreFence();
            return thumbnailBehavior;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Supplier {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new TouchBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Supplier {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new ToggleBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements Supplier {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new TouchBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements Supplier {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new ToggleRangeBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements Supplier {
        public static final AnonymousClass8 INSTANCE = new AnonymousClass8();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new ToggleRangeBehavior();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlViewHolder$findBehaviorClass$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 implements Supplier {
        public static final AnonymousClass9 INSTANCE = new AnonymousClass9();

        @Override // java.util.function.Supplier
        public final Object get() {
            return new TemperatureControlBehavior();
        }
    }

    public final void action(ControlAction controlAction) {
        this.lastAction = controlAction;
        ControlsController controlsController = this.controlsController;
        ControlWithState controlWithState = this.cws;
        ComponentName componentName = (controlWithState != null ? controlWithState : null).componentName;
        if (controlWithState == null) {
            controlWithState = null;
        }
        ControlInfo controlInfo = controlWithState.ci;
        ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) controlsController;
        if (controlsControllerImpl.confirmAvailability()) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = controlsControllerImpl.bindingController;
            if (controlsBindingControllerImpl.statefulControlSubscriber == null) {
                Log.w("ControlsBindingControllerImpl", "No actions can occur outside of an active subscription. Ignoring.");
                return;
            }
            ControlsProviderLifecycleManager controlsProviderLifecycleManagerRetrieveLifecycleManager = controlsBindingControllerImpl.retrieveLifecycleManager(componentName);
            String str = controlInfo.controlId;
            controlsProviderLifecycleManagerRetrieveLifecycleManager.getClass();
            controlsProviderLifecycleManagerRetrieveLifecycleManager.invokeOrQueue(new ControlsProviderLifecycleManager.Action(controlsProviderLifecycleManagerRetrieveLifecycleManager, str, controlAction, 0));
        }
    }

    public final void animateStatusChange(boolean z, Function0 function0) {
        Animator animator = this.statusAnimator;
        if (animator != null) {
            animator.cancel();
        }
        if (!z) {
            function0.invoke();
            return;
        }
        if (this.isLoading) {
            function0.invoke();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.status, "alpha", 0.45f);
            objectAnimatorOfFloat.setRepeatMode(2);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setDuration(500L);
            objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
            objectAnimatorOfFloat.setStartDelay(900L);
            objectAnimatorOfFloat.start();
            this.statusAnimator = objectAnimatorOfFloat;
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.status, "alpha", 0.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        Interpolator interpolator = Interpolators.LINEAR;
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.addListener(new ControlViewHolder$animateStatusChange$2$1(2, function0));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.status, "alpha", 1.0f);
        objectAnimatorOfFloat3.setDuration(200L);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.addListener(new ControlViewHolder$animateStatusChange$2$1(0, this));
        animatorSet.start();
        this.statusAnimator = animatorSet;
    }

    public final void applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(int i, boolean z, boolean z2) {
        List listAsList;
        ColorStateList color;
        ColorStateList customColor;
        int deviceType = (getControlStatus() == 1 || getControlStatus() == 0) ? getDeviceType() : -1000;
        RenderInfo.Companion companion = RenderInfo.Companion;
        Context context = this.context;
        ControlWithState controlWithState = this.cws;
        if (controlWithState == null) {
            controlWithState = null;
        }
        RenderInfo renderInfoLookup = RenderInfo.Companion.lookup(context, controlWithState.componentName, deviceType, i);
        ColorStateList colorStateList = this.context.getResources().getColorStateList(renderInfoLookup.foreground, this.context.getTheme());
        CharSequence charSequence = this.nextStatusText;
        ControlWithState controlWithState2 = this.cws;
        if (controlWithState2 == null) {
            controlWithState2 = null;
        }
        Control control = controlWithState2.control;
        if (Intrinsics.areEqual(charSequence, this.status.getText())) {
            z2 = false;
        }
        ControlViewHolder$$ExternalSyntheticLambda2 controlViewHolder$$ExternalSyntheticLambda2 = new ControlViewHolder$$ExternalSyntheticLambda2();
        controlViewHolder$$ExternalSyntheticLambda2.f$0 = this;
        controlViewHolder$$ExternalSyntheticLambda2.f$1 = z;
        controlViewHolder$$ExternalSyntheticLambda2.f$2 = charSequence;
        controlViewHolder$$ExternalSyntheticLambda2.f$3 = renderInfoLookup;
        controlViewHolder$$ExternalSyntheticLambda2.f$4 = colorStateList;
        controlViewHolder$$ExternalSyntheticLambda2.f$5 = control;
        VarHandle.storeStoreFence();
        animateStatusChange(z2, controlViewHolder$$ExternalSyntheticLambda2);
        int i2 = renderInfoLookup.enabledBackground;
        int color2 = this.context.getResources().getColor(com.android.wm.shell.R.color.control_default_background, this.context.getTheme());
        if (z) {
            ControlWithState controlWithState3 = this.cws;
            Control control2 = (controlWithState3 != null ? controlWithState3 : null).control;
            listAsList = Arrays.asList(Integer.valueOf((control2 == null || (customColor = control2.getCustomColor()) == null) ? this.context.getResources().getColor(i2, this.context.getTheme()) : customColor.getColorForState(new int[]{R.attr.state_enabled}, customColor.getDefaultColor())), 255);
        } else {
            listAsList = Arrays.asList(Integer.valueOf(this.context.getResources().getColor(com.android.wm.shell.R.color.control_default_background, this.context.getTheme())), 0);
        }
        int iIntValue = ((Number) listAsList.get(0)).intValue();
        int iIntValue2 = ((Number) listAsList.get(1)).intValue();
        if (this.behavior instanceof ToggleRangeBehavior) {
            color2 = ColorUtils.blendARGB(color2, iIntValue, this.toggleBackgroundIntensity);
        }
        Drawable drawable = this.clipLayer.getDrawable();
        if (drawable != null) {
            this.clipLayer.setAlpha(0);
            ValueAnimator valueAnimator = this.stateAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!z2) {
                drawable.setAlpha(iIntValue2);
                if (drawable instanceof GradientDrawable) {
                    ((GradientDrawable) drawable).setColor(iIntValue);
                }
                this.baseLayer.setColor(color2);
                this.layout.setAlpha(1.0f);
                return;
            }
            int defaultColor = (!(drawable instanceof GradientDrawable) || (color = ((GradientDrawable) drawable).getColor()) == null) ? iIntValue : color.getDefaultColor();
            ColorStateList color3 = this.baseLayer.getColor();
            int defaultColor2 = color3 != null ? color3.getDefaultColor() : color2;
            float alpha = this.layout.getAlpha();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.clipLayer.getAlpha(), iIntValue2);
            ControlViewHolder$startBackgroundAnimation$1$1 controlViewHolder$startBackgroundAnimation$1$1 = new ControlViewHolder$startBackgroundAnimation$1$1();
            controlViewHolder$startBackgroundAnimation$1$1.$oldClipColor = defaultColor;
            controlViewHolder$startBackgroundAnimation$1$1.$newClipColor = iIntValue;
            controlViewHolder$startBackgroundAnimation$1$1.$oldBaseColor = defaultColor2;
            controlViewHolder$startBackgroundAnimation$1$1.$newBaseColor = color2;
            controlViewHolder$startBackgroundAnimation$1$1.$oldAlpha = alpha;
            controlViewHolder$startBackgroundAnimation$1$1.this$0 = this;
            controlViewHolder$startBackgroundAnimation$1$1.$clipDrawable = drawable;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(controlViewHolder$startBackgroundAnimation$1$1);
            valueAnimatorOfInt.addListener(new ControlViewHolder$animateStatusChange$2$1(1, this));
            valueAnimatorOfInt.setDuration(700L);
            valueAnimatorOfInt.setInterpolator(Interpolators.CONTROL_STATE);
            valueAnimatorOfInt.start();
            this.stateAnimator = valueAnimatorOfInt;
        }
    }

    public final Behavior bindBehavior(Behavior behavior, Supplier supplier, int i) {
        Behavior behavior2 = (Behavior) supplier.get();
        if (behavior == null || behavior.getClass() != behavior2.getClass()) {
            behavior2.initialize(this);
            this.layout.setAccessibilityDelegate(null);
            behavior = behavior2;
        }
        ControlWithState controlWithState = this.cws;
        behavior.bind(controlWithState != null ? controlWithState : null, i);
        return behavior;
    }

    public final void bindData(ControlWithState controlWithState, boolean z) {
        ControlTemplate controlTemplate;
        ControlInfo controlInfo = controlWithState.ci;
        if (this.userInteractionInProgress) {
            return;
        }
        this.cws = controlWithState;
        if (getControlStatus() == 0 || getControlStatus() == 2) {
            this.title.setText(controlInfo.controlTitle);
            this.subtitle.setText(controlInfo.controlSubtitle);
        } else {
            Control control = controlWithState.control;
            if (control != null) {
                this.title.setText(control.getTitle());
                this.subtitle.setText(control.getSubtitle());
                this.chevronIcon.setVisibility(usePanel() ? 0 : 4);
            }
        }
        if (controlWithState.control != null) {
            this.layout.setClickable(true);
            ViewGroup viewGroup = this.layout;
            ControlViewHolder$bindData$2$1 controlViewHolder$bindData$2$1 = new ControlViewHolder$bindData$2$1();
            controlViewHolder$bindData$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            viewGroup.setOnLongClickListener(controlViewHolder$bindData$2$1);
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.controlActionCoordinator;
            String str = controlInfo.controlId;
            if (!controlActionCoordinatorImpl.isLocked()) {
                ControlActionCoordinatorImpl.Action action = controlActionCoordinatorImpl.pendingAction;
                if (Intrinsics.areEqual(action != null ? action.controlId : null, str)) {
                    ControlActionCoordinatorImpl.Action action2 = controlActionCoordinatorImpl.pendingAction;
                    if (action2 != null) {
                        action2.invoke();
                    }
                    controlActionCoordinatorImpl.pendingAction = null;
                }
            }
        }
        boolean z2 = this.isLoading;
        this.isLoading = false;
        Behavior behavior = this.behavior;
        int controlStatus = getControlStatus();
        ControlWithState controlWithState2 = this.cws;
        Control control2 = (controlWithState2 != null ? controlWithState2 : null).control;
        if (control2 == null || (controlTemplate = control2.getControlTemplate()) == null) {
            controlTemplate = ControlTemplate.NO_TEMPLATE;
        }
        this.behavior = bindBehavior(behavior, findBehaviorClass(controlStatus, controlTemplate, getDeviceType()), 0);
        updateContentDescription();
        if (!z2 || this.isLoading) {
            return;
        }
        this.controlsMetricsLogger.refreshEnd(this, z);
    }

    public final Supplier findBehaviorClass(int i, ControlTemplate controlTemplate, int i2) {
        if (i != 1) {
            return AnonymousClass1.INSTANCE;
        }
        if (Intrinsics.areEqual(controlTemplate, ControlTemplate.NO_TEMPLATE)) {
            return AnonymousClass2.INSTANCE;
        }
        if (!(controlTemplate instanceof ThumbnailTemplate)) {
            return i2 == 50 ? AnonymousClass4.INSTANCE : controlTemplate instanceof ToggleTemplate ? AnonymousClass5.INSTANCE : controlTemplate instanceof StatelessTemplate ? AnonymousClass6.INSTANCE : controlTemplate instanceof ToggleRangeTemplate ? AnonymousClass7.INSTANCE : controlTemplate instanceof RangeTemplate ? AnonymousClass8.INSTANCE : controlTemplate instanceof TemperatureControlTemplate ? AnonymousClass9.INSTANCE : AnonymousClass10.INSTANCE;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }

    public final int getControlStatus() {
        ControlWithState controlWithState = this.cws;
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control = controlWithState.control;
        if (control != null) {
            return control.getStatus();
        }
        return 0;
    }

    public final int getDeviceType() {
        ControlWithState controlWithState = this.cws;
        Control control = (controlWithState != null ? controlWithState : null).control;
        if (control != null) {
            return control.getDeviceType();
        }
        if (controlWithState == null) {
            controlWithState = null;
        }
        return controlWithState.ci.deviceType;
    }

    public final void setErrorStatus() {
        String string = this.context.getResources().getString(com.android.wm.shell.R.string.controls_error_failed);
        ControlViewHolder$$ExternalSyntheticLambda1 controlViewHolder$$ExternalSyntheticLambda1 = new ControlViewHolder$$ExternalSyntheticLambda1();
        controlViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        controlViewHolder$$ExternalSyntheticLambda1.f$1 = string;
        VarHandle.storeStoreFence();
        animateStatusChange(true, controlViewHolder$$ExternalSyntheticLambda1);
    }

    public final void setStatusText(CharSequence charSequence, boolean z) {
        if (z) {
            this.status.setAlpha(1.0f);
            this.status.setText(charSequence);
            updateContentDescription();
        }
        this.nextStatusText = charSequence;
    }

    public final void updateContentDescription() {
        this.layout.setContentDescription(((Object) this.title.getText()) + " " + ((Object) this.subtitle.getText()) + " " + ((Object) this.status.getText()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateStatusRow$frameworks__base__packages__SystemUI__android_common__SystemUI_core(boolean r4, java.lang.CharSequence r5, android.graphics.drawable.Drawable r6, android.content.res.ColorStateList r7, android.service.controls.Control r8) {
        /*
            r3 = this;
            android.widget.TextView r0 = r3.status
            r0.setEnabled(r4)
            android.widget.ImageView r0 = r3.icon
            r0.setEnabled(r4)
            android.widget.ImageView r0 = r3.chevronIcon
            r0.setEnabled(r4)
            android.widget.TextView r0 = r3.status
            r0.setText(r5)
            r3.updateContentDescription()
            android.widget.TextView r5 = r3.status
            r5.setTextColor(r7)
            if (r8 == 0) goto L54
            android.graphics.drawable.Icon r5 = r8.getCustomIcon()
            if (r5 == 0) goto L54
            com.android.systemui.controls.ui.CanUseIconPredicate r8 = r3.canUseIconPredicate
            java.lang.Object r8 = r8.invoke(r5)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L33
            goto L34
        L33:
            r5 = 0
        L34:
            if (r5 == 0) goto L54
            com.android.systemui.utils.SafeIconLoader r8 = r3.safeIconLoader
            android.content.Context r0 = r8.serviceContext
            android.app.IUriGrantsManager r1 = r8.iUriGrantsManager
            int r2 = r8.serviceUid
            java.lang.String r8 = r8.packageName
            android.graphics.drawable.Drawable r8 = r5.loadDrawableCheckingUriGrant(r0, r1, r2, r8)
            android.widget.ImageView r0 = r3.icon
            r0.setImageDrawable(r8)
            android.widget.ImageView r0 = r3.icon
            android.content.res.ColorStateList r5 = r5.getTintList()
            r0.setImageTintList(r5)
            if (r8 != 0) goto L8f
        L54:
            boolean r5 = r6 instanceof android.graphics.drawable.StateListDrawable
            if (r5 == 0) goto L7d
            android.widget.ImageView r5 = r3.icon
            android.graphics.drawable.Drawable r5 = r5.getDrawable()
            if (r5 == 0) goto L6a
            android.widget.ImageView r5 = r3.icon
            android.graphics.drawable.Drawable r5 = r5.getDrawable()
            boolean r5 = r5 instanceof android.graphics.drawable.StateListDrawable
            if (r5 != 0) goto L6f
        L6a:
            android.widget.ImageView r5 = r3.icon
            r5.setImageDrawable(r6)
        L6f:
            if (r4 == 0) goto L74
            int[] r4 = com.android.systemui.controls.ui.ControlViewHolder.ATTR_ENABLED
            goto L76
        L74:
            int[] r4 = com.android.systemui.controls.ui.ControlViewHolder.ATTR_DISABLED
        L76:
            android.widget.ImageView r5 = r3.icon
            r6 = 1
            r5.setImageState(r4, r6)
            goto L82
        L7d:
            android.widget.ImageView r4 = r3.icon
            r4.setImageDrawable(r6)
        L82:
            int r4 = r3.getDeviceType()
            r5 = 52
            if (r4 == r5) goto L8f
            android.widget.ImageView r4 = r3.icon
            r4.setImageTintList(r7)
        L8f:
            android.widget.ImageView r4 = r3.chevronIcon
            android.widget.ImageView r3 = r3.icon
            android.content.res.ColorStateList r3 = r3.getImageTintList()
            r4.setImageTintList(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.ui.ControlViewHolder.updateStatusRow$frameworks__base__packages__SystemUI__android_common__SystemUI_core(boolean, java.lang.CharSequence, android.graphics.drawable.Drawable, android.content.res.ColorStateList, android.service.controls.Control):void");
    }

    public final boolean usePanel() {
        ControlTemplate controlTemplate;
        if (FORCE_PANEL_DEVICES.contains(Integer.valueOf(getDeviceType()))) {
            return true;
        }
        ControlWithState controlWithState = this.cws;
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control = controlWithState.control;
        if (control == null || (controlTemplate = control.getControlTemplate()) == null) {
            controlTemplate = ControlTemplate.NO_TEMPLATE;
        }
        return Intrinsics.areEqual(controlTemplate, ControlTemplate.NO_TEMPLATE);
    }
}
