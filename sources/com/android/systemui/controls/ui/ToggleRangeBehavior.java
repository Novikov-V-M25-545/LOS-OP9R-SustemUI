package com.android.systemui.controls.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.RangeTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ToggleRangeTemplate;
import android.util.Log;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleRangeBehavior implements Behavior {
    public Drawable clipLayer;
    public int colorOffset;
    public Context context;
    public Control control;
    public ControlViewHolder cvh;
    public boolean isChecked;
    public boolean isToggleable;
    public ValueAnimator rangeAnimator;
    public RangeTemplate rangeTemplate;
    public String templateId;
    public CharSequence currentStatusText = "";
    public String currentRangeValue = "";

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ToggleRangeGestureListener extends GestureDetector.SimpleOnGestureListener {
        public boolean isDragging;
        public final View v;

        public ToggleRangeGestureListener(View view) {
            this.v = view;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            if (this.isDragging) {
                return;
            }
            ControlViewHolder controlViewHolder = ToggleRangeBehavior.this.cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder != null ? controlViewHolder : null).controlActionCoordinator;
            if (controlViewHolder == null) {
                controlViewHolder = null;
            }
            controlActionCoordinatorImpl.longPress(controlViewHolder);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (!this.isDragging) {
                this.v.getParent().requestDisallowInterceptTouchEvent(true);
                ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                ControlViewHolder controlViewHolder = toggleRangeBehavior.cvh;
                (controlViewHolder != null ? controlViewHolder : null).userInteractionInProgress = true;
                if (controlViewHolder == null) {
                    controlViewHolder = null;
                }
                Context context = toggleRangeBehavior.context;
                if (context == null) {
                    context = null;
                }
                controlViewHolder.status.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.control_status_expanded));
                this.isDragging = true;
            }
            int width = (int) (10000 * ((-f) / this.v.getWidth()));
            ToggleRangeBehavior toggleRangeBehavior2 = ToggleRangeBehavior.this;
            Drawable drawable = toggleRangeBehavior2.clipLayer;
            toggleRangeBehavior2.updateRange((drawable != null ? drawable : null).getLevel() + width, true, true);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
            if (!toggleRangeBehavior.isToggleable) {
                return false;
            }
            ControlViewHolder controlViewHolder = toggleRangeBehavior.cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder != null ? controlViewHolder : null).controlActionCoordinator;
            if (controlViewHolder == null) {
                controlViewHolder = null;
            }
            String str = toggleRangeBehavior.templateId;
            controlActionCoordinatorImpl.toggle(controlViewHolder, str != null ? str : null, toggleRangeBehavior.isChecked);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ToggleRangeBehavior$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewOnTouchListenerC06401 implements View.OnTouchListener {
        public /* synthetic */ GestureDetector $gestureDetector;
        public /* synthetic */ ToggleRangeGestureListener $gestureListener;
        public /* synthetic */ ToggleRangeBehavior this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!this.$gestureDetector.onTouchEvent(motionEvent) && motionEvent.getAction() == 1 && this.$gestureListener.isDragging) {
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.$gestureListener.isDragging = false;
                this.this$0.endUpdateRange();
            }
            return false;
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void bind(ControlWithState controlWithState, int i) {
        Control control = controlWithState.control;
        control.getClass();
        this.control = control;
        this.colorOffset = i;
        this.currentStatusText = control.getStatusText();
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder == null) {
            controlViewHolder = null;
        }
        controlViewHolder.layout.setOnLongClickListener(null);
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        this.clipLayer = ((LayerDrawable) controlViewHolder2.layout.getBackground()).findDrawableByLayerId(R.id.clip_layer);
        Control control2 = this.control;
        if (control2 == null) {
            control2 = null;
        }
        ControlTemplate controlTemplate = control2.getControlTemplate();
        if (setupTemplate(controlTemplate)) {
            this.templateId = controlTemplate.getTemplateId();
            RangeTemplate rangeTemplate = this.rangeTemplate;
            if (rangeTemplate == null) {
                rangeTemplate = null;
            }
            float currentValue = rangeTemplate.getCurrentValue();
            RangeTemplate rangeTemplate2 = this.rangeTemplate;
            if (rangeTemplate2 == null) {
                rangeTemplate2 = null;
            }
            float minValue = rangeTemplate2.getMinValue();
            RangeTemplate rangeTemplate3 = this.rangeTemplate;
            if (rangeTemplate3 == null) {
                rangeTemplate3 = null;
            }
            updateRange((int) MathUtils.constrainedMap(0.0f, 10000.0f, minValue, rangeTemplate3.getMaxValue(), currentValue), this.isChecked, false);
            ControlViewHolder controlViewHolder3 = this.cvh;
            if (controlViewHolder3 == null) {
                controlViewHolder3 = null;
            }
            controlViewHolder3.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, this.isChecked, true);
            ControlViewHolder controlViewHolder4 = this.cvh;
            (controlViewHolder4 != null ? controlViewHolder4 : null).layout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.controls.ui.ToggleRangeBehavior.bind.1
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    float fLevelToRangeValue = ToggleRangeBehavior.this.levelToRangeValue(0);
                    ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                    Drawable drawable = toggleRangeBehavior.clipLayer;
                    if (drawable == null) {
                        drawable = null;
                    }
                    float fLevelToRangeValue2 = toggleRangeBehavior.levelToRangeValue(drawable.getLevel());
                    float fLevelToRangeValue3 = ToggleRangeBehavior.this.levelToRangeValue(10000);
                    RangeTemplate rangeTemplate4 = ToggleRangeBehavior.this.rangeTemplate;
                    double stepValue = (rangeTemplate4 != null ? rangeTemplate4 : null).getStepValue();
                    int i2 = (stepValue == Math.floor(stepValue) ? 1 : 0) ^ 1;
                    if (ToggleRangeBehavior.this.isChecked) {
                        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(i2, fLevelToRangeValue, fLevelToRangeValue3, fLevelToRangeValue2));
                    }
                    accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                    return true;
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                    if (i2 == 16) {
                        ToggleRangeBehavior toggleRangeBehavior = ToggleRangeBehavior.this;
                        if (toggleRangeBehavior.isToggleable) {
                            ControlViewHolder controlViewHolder5 = toggleRangeBehavior.cvh;
                            ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder5 != null ? controlViewHolder5 : null).controlActionCoordinator;
                            if (controlViewHolder5 == null) {
                                controlViewHolder5 = null;
                            }
                            String str = toggleRangeBehavior.templateId;
                            controlActionCoordinatorImpl.toggle(controlViewHolder5, str != null ? str : null, toggleRangeBehavior.isChecked);
                            return true;
                        }
                    } else {
                        if (i2 == 32) {
                            ControlViewHolder controlViewHolder6 = ToggleRangeBehavior.this.cvh;
                            (controlViewHolder6 != null ? controlViewHolder6 : null).controlActionCoordinator.longPress(controlViewHolder6 != null ? controlViewHolder6 : null);
                            return true;
                        }
                        if (i2 == AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.getId() && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                            float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
                            ToggleRangeBehavior toggleRangeBehavior2 = ToggleRangeBehavior.this;
                            RangeTemplate rangeTemplate4 = toggleRangeBehavior2.rangeTemplate;
                            if (rangeTemplate4 == null) {
                                rangeTemplate4 = null;
                            }
                            float minValue2 = rangeTemplate4.getMinValue();
                            RangeTemplate rangeTemplate5 = toggleRangeBehavior2.rangeTemplate;
                            int iConstrainedMap = (int) MathUtils.constrainedMap(0.0f, 10000.0f, minValue2, (rangeTemplate5 != null ? rangeTemplate5 : null).getMaxValue(), f);
                            ToggleRangeBehavior toggleRangeBehavior3 = ToggleRangeBehavior.this;
                            toggleRangeBehavior3.updateRange(iConstrainedMap, toggleRangeBehavior3.isChecked, true);
                            ToggleRangeBehavior.this.endUpdateRange();
                            return true;
                        }
                    }
                    return super.performAccessibilityAction(view, i2, bundle);
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void endUpdateRange() {
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder == null) {
            controlViewHolder = null;
        }
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        controlViewHolder.status.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.control_status_normal));
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        CharSequence charSequence = this.currentStatusText;
        controlViewHolder2.setStatusText(((Object) charSequence) + " " + this.currentRangeValue, true);
        ControlViewHolder controlViewHolder3 = this.cvh;
        ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder3 != null ? controlViewHolder3 : null).controlActionCoordinator;
        if (controlViewHolder3 == null) {
            controlViewHolder3 = null;
        }
        RangeTemplate rangeTemplate = this.rangeTemplate;
        if (rangeTemplate == null) {
            rangeTemplate = null;
        }
        String templateId = rangeTemplate.getTemplateId();
        Drawable drawable = this.clipLayer;
        if (drawable == null) {
            drawable = null;
        }
        float fFindNearestStep = findNearestStep(levelToRangeValue(drawable.getLevel()));
        controlActionCoordinatorImpl.controlsMetricsLogger.drag(controlViewHolder3, controlActionCoordinatorImpl.isLocked());
        ControlWithState controlWithState = controlViewHolder3.cws;
        String str = (controlWithState != null ? controlWithState : null).ci.controlId;
        ControlActionCoordinatorImpl$$ExternalSyntheticLambda3 controlActionCoordinatorImpl$$ExternalSyntheticLambda3 = new ControlActionCoordinatorImpl$$ExternalSyntheticLambda3();
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$0 = controlViewHolder3;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$1 = templateId;
        controlActionCoordinatorImpl$$ExternalSyntheticLambda3.f$2 = fFindNearestStep;
        VarHandle.storeStoreFence();
        if (controlWithState == null) {
            controlWithState = null;
        }
        Control control = controlWithState.control;
        controlActionCoordinatorImpl.bouncerOrRun(controlActionCoordinatorImpl.createAction(str, controlActionCoordinatorImpl$$ExternalSyntheticLambda3, false, control != null ? control.isAuthRequired() : true));
        ControlViewHolder controlViewHolder4 = this.cvh;
        (controlViewHolder4 != null ? controlViewHolder4 : null).userInteractionInProgress = false;
    }

    public final float findNearestStep(float f) {
        RangeTemplate rangeTemplate = this.rangeTemplate;
        if (rangeTemplate == null) {
            rangeTemplate = null;
        }
        float minValue = rangeTemplate.getMinValue();
        float f2 = Float.MAX_VALUE;
        while (true) {
            RangeTemplate rangeTemplate2 = this.rangeTemplate;
            if (rangeTemplate2 == null) {
                rangeTemplate2 = null;
            }
            if (minValue > rangeTemplate2.getMaxValue()) {
                RangeTemplate rangeTemplate3 = this.rangeTemplate;
                return (rangeTemplate3 != null ? rangeTemplate3 : null).getMaxValue();
            }
            float fAbs = Math.abs(f - minValue);
            if (fAbs >= f2) {
                RangeTemplate rangeTemplate4 = this.rangeTemplate;
                return minValue - (rangeTemplate4 != null ? rangeTemplate4 : null).getStepValue();
            }
            RangeTemplate rangeTemplate5 = this.rangeTemplate;
            if (rangeTemplate5 == null) {
                rangeTemplate5 = null;
            }
            minValue += rangeTemplate5.getStepValue();
            f2 = fAbs;
        }
    }

    public final String format(String str, String str2, float f) {
        try {
            return String.format(str, Arrays.copyOf(new Object[]{Float.valueOf(findNearestStep(f))}, 1));
        } catch (IllegalFormatException e) {
            Log.w("ControlsUiController", "Illegal format in range template", e);
            return str2.equals("") ? "" : this.format(str2, "", f);
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void initialize(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
        this.context = controlViewHolder.context;
        ToggleRangeGestureListener toggleRangeGestureListener = new ToggleRangeGestureListener(controlViewHolder.layout);
        Context context = this.context;
        if (context == null) {
            context = null;
        }
        GestureDetector gestureDetector = new GestureDetector(context, toggleRangeGestureListener);
        ViewGroup viewGroup = controlViewHolder.layout;
        ViewOnTouchListenerC06401 viewOnTouchListenerC06401 = new ViewOnTouchListenerC06401();
        viewOnTouchListenerC06401.$gestureDetector = gestureDetector;
        viewOnTouchListenerC06401.$gestureListener = toggleRangeGestureListener;
        viewOnTouchListenerC06401.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnTouchListener(viewOnTouchListenerC06401);
    }

    public final float levelToRangeValue(int i) {
        RangeTemplate rangeTemplate = this.rangeTemplate;
        if (rangeTemplate == null) {
            rangeTemplate = null;
        }
        float minValue = rangeTemplate.getMinValue();
        RangeTemplate rangeTemplate2 = this.rangeTemplate;
        return MathUtils.constrainedMap(minValue, (rangeTemplate2 != null ? rangeTemplate2 : null).getMaxValue(), 0.0f, 10000.0f, i);
    }

    public final boolean setupTemplate(ControlTemplate controlTemplate) {
        if (controlTemplate instanceof ToggleRangeTemplate) {
            ToggleRangeTemplate toggleRangeTemplate = (ToggleRangeTemplate) controlTemplate;
            this.rangeTemplate = toggleRangeTemplate.getRange();
            this.isToggleable = true;
            this.isChecked = toggleRangeTemplate.isChecked();
            return true;
        }
        if (!(controlTemplate instanceof RangeTemplate)) {
            if (controlTemplate instanceof TemperatureControlTemplate) {
                return setupTemplate(((TemperatureControlTemplate) controlTemplate).getTemplate());
            }
            Log.e("ControlsUiController", "Unsupported template type: " + controlTemplate);
            return false;
        }
        RangeTemplate rangeTemplate = (RangeTemplate) controlTemplate;
        this.rangeTemplate = rangeTemplate;
        float currentValue = rangeTemplate.getCurrentValue();
        RangeTemplate rangeTemplate2 = this.rangeTemplate;
        if (rangeTemplate2 == null) {
            rangeTemplate2 = null;
        }
        this.isChecked = !(currentValue == rangeTemplate2.getMinValue());
        return true;
    }

    public final void updateRange(int i, boolean z, boolean z2) {
        ControlViewHolder controlViewHolder;
        int iMax = Math.max(0, Math.min(10000, i));
        Drawable drawable = this.clipLayer;
        if (drawable == null) {
            drawable = null;
        }
        if (drawable.getLevel() == 0 && iMax > 0) {
            ControlViewHolder controlViewHolder2 = this.cvh;
            if (controlViewHolder2 == null) {
                controlViewHolder2 = null;
            }
            controlViewHolder2.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(this.colorOffset, z, false);
        }
        ValueAnimator valueAnimator = this.rangeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            boolean z3 = iMax == 0 || iMax == 10000;
            Drawable drawable2 = this.clipLayer;
            if (drawable2 == null) {
                drawable2 = null;
            }
            if (drawable2.getLevel() != iMax) {
                ControlViewHolder controlViewHolder3 = this.cvh;
                ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder3 != null ? controlViewHolder3 : null).controlActionCoordinator;
                if (controlViewHolder3 == null) {
                    controlViewHolder3 = null;
                }
                controlActionCoordinatorImpl.getClass();
                int i2 = z3 ? 26 : 27;
                VibratorHelper vibratorHelper = controlActionCoordinatorImpl.vibrator;
                ViewGroup viewGroup = controlViewHolder3.layout;
                vibratorHelper.getClass();
                viewGroup.performHapticFeedback(i2);
                Drawable drawable3 = this.clipLayer;
                if (drawable3 == null) {
                    drawable3 = null;
                }
                drawable3.setLevel(iMax);
            }
        } else {
            Drawable drawable4 = this.clipLayer;
            if (drawable4 == null) {
                drawable4 = null;
            }
            if (iMax != drawable4.getLevel()) {
                ControlViewHolder controlViewHolder4 = this.cvh;
                if (controlViewHolder4 == null) {
                    controlViewHolder4 = null;
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(controlViewHolder4.clipLayer.getLevel(), iMax);
                ToggleRangeBehavior$updateRange$1$1 toggleRangeBehavior$updateRange$1$1 = new ToggleRangeBehavior$updateRange$1$1();
                toggleRangeBehavior$updateRange$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfInt.addUpdateListener(toggleRangeBehavior$updateRange$1$1);
                valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.controls.ui.ToggleRangeBehavior$updateRange$1$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        this.this$0.rangeAnimator = null;
                    }
                });
                valueAnimatorOfInt.setDuration(700L);
                valueAnimatorOfInt.setInterpolator(Interpolators.CONTROL_STATE);
                valueAnimatorOfInt.start();
                this.rangeAnimator = valueAnimatorOfInt;
            }
        }
        if (!z) {
            ControlViewHolder controlViewHolder5 = this.cvh;
            controlViewHolder = controlViewHolder5 != null ? controlViewHolder5 : null;
            CharSequence charSequence = this.currentStatusText;
            Set set = ControlViewHolder.FORCE_PANEL_DEVICES;
            controlViewHolder.setStatusText(charSequence, false);
            return;
        }
        float fLevelToRangeValue = levelToRangeValue(iMax);
        RangeTemplate rangeTemplate = this.rangeTemplate;
        if (rangeTemplate == null) {
            rangeTemplate = null;
        }
        String str = format(rangeTemplate.getFormatString().toString(), "%.1f", fLevelToRangeValue);
        this.currentRangeValue = str;
        if (z2) {
            ControlViewHolder controlViewHolder6 = this.cvh;
            (controlViewHolder6 != null ? controlViewHolder6 : null).setStatusText(str, true);
            return;
        }
        ControlViewHolder controlViewHolder7 = this.cvh;
        controlViewHolder = controlViewHolder7 != null ? controlViewHolder7 : null;
        String str2 = ((Object) this.currentStatusText) + " " + str;
        Set set2 = ControlViewHolder.FORCE_PANEL_DEVICES;
        controlViewHolder.setStatusText(str2, false);
    }
}
