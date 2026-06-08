package com.android.systemui.media.controls.ui.controller;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.media.controls.ui.view.GutsViewHolder;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.animation.MeasurementInput;
import com.android.systemui.util.animation.MeasurementOutput;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.animation.TransitionLayoutController;
import com.android.systemui.util.animation.TransitionViewState;
import com.android.systemui.util.animation.WidgetState;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewController {
    public boolean animateNextStateChange;
    public long animationDelay;
    public long animationDuration;
    public ConstraintSet collapsedLayout;
    public ConfigurationController configurationController;
    public MediaViewController$configurationListener$1 configurationListener;
    public Context context;
    public int currentEndLocation;
    public int currentHeight;
    public int currentStartLocation;
    public float currentTransitionProgress;
    public int currentWidth;
    public ConstraintSet expandedLayout;
    public boolean firstRefresh;
    public boolean isFontUpdateAllowed;
    public boolean isGutsVisible;
    public TransitionLayoutController layoutController;
    public MediaViewLogger logger;
    public MeasurementOutput measurement;
    public MediaHostStatesManager mediaHostStatesManager;
    public Function0 sizeChangedListener;
    public MediaViewController$stateCallback$1 stateCallback;
    public CacheKey tmpKey;
    public TransitionViewState tmpState;
    public TransitionViewState tmpState2;
    public TransitionViewState tmpState3;
    public TransitionLayout transitionLayout;
    public Map viewStates;

    public static void calculateWidgetGroupAlphaForSquishiness(Set set, float f, TransitionViewState transitionViewState, float f2) {
        float f3 = transitionViewState.measureHeight;
        Set set2 = set;
        Iterator it = set2.iterator();
        float fMin = f3;
        float fMax = 0.0f;
        while (it.hasNext()) {
            WidgetState widgetState = (WidgetState) transitionViewState.widgetStates.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (widgetState != null) {
                fMin = Float.min(fMin, widgetState.y);
                fMax = Float.max(fMax, widgetState.y + widgetState.height);
            }
        }
        if (fMax == f) {
            fMax = (float) (((double) f) - (((double) (fMax - fMin)) * 0.2d));
        }
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            WidgetState widgetState2 = (WidgetState) transitionViewState.widgetStates.get(Integer.valueOf(((Number) it2.next()).intValue()));
            if (widgetState2 != null && widgetState2.alpha != 0.0f) {
                PathInterpolator pathInterpolator = MediaCarouselController.TRANSFORM_BEZIER;
                float f4 = fMax / f3;
                widgetState2.alpha = MediaCarouselController.TRANSFORM_BEZIER.getInterpolation(MathUtils.constrain((f2 - f4) / ((f / f3) - f4), 0.0f, 1.0f));
            }
        }
    }

    public static TransitionViewState squishViewState$frameworks__base__packages__SystemUI__android_common__SystemUI_core(TransitionViewState transitionViewState, float f) {
        TransitionViewState transitionViewStateCopy = transitionViewState.copy(null);
        int i = (int) (transitionViewStateCopy.measureHeight * f);
        transitionViewStateCopy.height = i;
        Iterator it = MediaViewHolder.backgroundIds.iterator();
        while (it.hasNext()) {
            WidgetState widgetState = (WidgetState) transitionViewStateCopy.widgetStates.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (widgetState != null) {
                widgetState.height = i;
            }
        }
        calculateWidgetGroupAlphaForSquishiness(MediaViewHolder.expandedBottomActionIds, transitionViewStateCopy.measureHeight, transitionViewStateCopy, f);
        calculateWidgetGroupAlphaForSquishiness(MediaViewHolder.detailIds, transitionViewStateCopy.measureHeight, transitionViewStateCopy, f);
        return transitionViewStateCopy;
    }

    public static void updateFontFamily(MediaViewHolder mediaViewHolder, Typeface typeface, Typeface typeface2, Typeface typeface3) {
        mediaViewHolder.gutsViewHolder.gutsText.setTypeface(typeface3);
        GutsViewHolder gutsViewHolder = mediaViewHolder.gutsViewHolder;
        gutsViewHolder.dismissText.setTypeface(typeface3);
        gutsViewHolder.cancelText.setTypeface(typeface3);
        mediaViewHolder.titleText.setTypeface(typeface);
        mediaViewHolder.artistText.setTypeface(typeface2);
        mediaViewHolder.seamlessText.setTypeface(typeface3);
    }

    public AnimatorSet loadAnimator(Context context, int i, Interpolator interpolator, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (View view : viewArr) {
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(context, i);
            animatorSet.getChildAnimations().get(0).setInterpolator(interpolator);
            animatorSet.setTarget(view);
            arrayList.add(animatorSet);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        return animatorSet2;
    }

    public final TransitionViewState obtainViewState(MediaHostState mediaHostState, boolean z) {
        TransitionViewState transitionViewState;
        if (mediaHostState != null && mediaHostState.getMeasurementInput() != null) {
            boolean z2 = this.isGutsVisible;
            CacheKey cacheKey = this.tmpKey;
            MeasurementInput measurementInput = mediaHostState.getMeasurementInput();
            cacheKey.heightMeasureSpec = measurementInput != null ? measurementInput.heightMeasureSpec : 0;
            MeasurementInput measurementInput2 = mediaHostState.getMeasurementInput();
            cacheKey.widthMeasureSpec = measurementInput2 != null ? measurementInput2.widthMeasureSpec : 0;
            cacheKey.expansion = mediaHostState.getExpansion();
            cacheKey.gutsVisible = z2;
            TransitionViewState transitionViewState2 = (TransitionViewState) this.viewStates.get(cacheKey);
            if (transitionViewState2 != null) {
                return (mediaHostState.getSquishFraction() > 1.0f || z) ? transitionViewState2 : squishViewState$frameworks__base__packages__SystemUI__android_common__SystemUI_core(transitionViewState2, mediaHostState.getSquishFraction());
            }
            CacheKey cacheKey2 = new CacheKey(cacheKey.widthMeasureSpec, cacheKey.heightMeasureSpec, cacheKey.expansion, cacheKey.gutsVisible);
            if (this.transitionLayout != null) {
                if (mediaHostState.getExpansion() == 0.0f || mediaHostState.getExpansion() == 1.0f) {
                    if (mediaHostState.getExpansion() == 1.0f) {
                        setBackgroundHeights(mediaHostState.getExpandedMatchesParentHeight() ? 0 : this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_session_height_expanded));
                    }
                    TransitionLayout transitionLayout = this.transitionLayout;
                    transitionLayout.getClass();
                    MeasurementInput measurementInput3 = mediaHostState.getMeasurementInput();
                    measurementInput3.getClass();
                    ConstraintSet constraintSet = mediaHostState.getExpansion() > 0.0f ? this.expandedLayout : this.collapsedLayout;
                    transitionViewState = new TransitionViewState();
                    transitionLayout.calculateViewState(measurementInput3, constraintSet, transitionViewState);
                    Set set = MediaViewHolder.controlsIds;
                    Set set2 = GutsViewHolder.ids;
                    Iterator it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        WidgetState widgetState = (WidgetState) transitionViewState.widgetStates.get(Integer.valueOf(((Number) it.next()).intValue()));
                        if (widgetState != null) {
                            boolean z3 = this.isGutsVisible;
                            widgetState.alpha = z3 ? 0.0f : widgetState.alpha;
                            widgetState.gone = z3 ? true : widgetState.gone;
                        }
                    }
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        WidgetState widgetState2 = (WidgetState) transitionViewState.widgetStates.get(Integer.valueOf(((Number) it2.next()).intValue()));
                        if (widgetState2 != null) {
                            boolean z4 = this.isGutsVisible;
                            widgetState2.alpha = z4 ? widgetState2.alpha : 0.0f;
                            widgetState2.gone = z4 ? widgetState2.gone : true;
                        }
                    }
                    this.viewStates.put(cacheKey2, transitionViewState);
                } else {
                    MediaHost.MediaHostStateHolder mediaHostStateHolderCopy = mediaHostState.copy();
                    mediaHostStateHolderCopy.setExpansion(0.0f);
                    TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostStateHolderCopy, z);
                    MediaHost.MediaHostStateHolder mediaHostStateHolderCopy2 = mediaHostState.copy();
                    mediaHostStateHolderCopy2.setExpansion(1.0f);
                    transitionViewState = this.layoutController.getInterpolatedState(transitionViewStateObtainViewState, obtainViewState(mediaHostStateHolderCopy2, z), mediaHostState.getExpansion(), null);
                }
                return (mediaHostState.getSquishFraction() > 1.0f || z) ? transitionViewState : squishViewState$frameworks__base__packages__SystemUI__android_common__SystemUI_core(transitionViewState, mediaHostState.getSquishFraction());
            }
        }
        return null;
    }

    public final void onLocationPreChange(MediaViewHolder mediaViewHolder, int i, int i2) {
        boolean z = this.isFontUpdateAllowed || 4 == i || 4 == i2;
        this.isFontUpdateAllowed = z;
        if (z) {
            if (i == 4) {
                if (mediaViewHolder != null) {
                    updateFontFamily(mediaViewHolder, MediaViewHolder.headlineSmallTF, MediaViewHolder.titleMediumTF, MediaViewHolder.labelMediumTF);
                }
            } else if (mediaViewHolder != null) {
                updateFontFamily(mediaViewHolder, MediaViewHolder.titleMediumEmphasizedTF, MediaViewHolder.bodyMediumTF, MediaViewHolder.labelMediumTF);
            }
            this.isFontUpdateAllowed = false;
        }
        TransitionViewState transitionViewState = this.tmpState;
        MediaHostState mediaHostState = (MediaHostState) this.mediaHostStatesManager.mediaHostStates.get(Integer.valueOf(i));
        if (mediaHostState == null) {
            transitionViewState = null;
        } else {
            TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostState, false);
            if (transitionViewStateObtainViewState != null) {
                updateViewStateSize(transitionViewStateObtainViewState, i, transitionViewState);
            } else {
                transitionViewState = transitionViewStateObtainViewState;
            }
        }
        if (transitionViewState != null) {
            this.layoutController.setMeasureState(transitionViewState);
        }
    }

    public final void refreshState() {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaViewController#refreshState");
        }
        try {
            this.viewStates.clear();
            if (this.firstRefresh) {
                Iterator it = this.mediaHostStatesManager.mediaHostStates.entrySet().iterator();
                while (it.hasNext()) {
                    obtainViewState((MediaHostState) ((Map.Entry) it.next()).getValue(), false);
                }
                this.firstRefresh = false;
            }
            setCurrentState(this.currentStartLocation, this.currentEndLocation, this.currentTransitionProgress, true, false);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public final void setBackgroundHeights(int i) {
        Set set = MediaViewHolder.controlsIds;
        Iterator it = MediaViewHolder.backgroundIds.iterator();
        while (it.hasNext()) {
            this.expandedLayout.getConstraint(((Number) it.next()).intValue()).layout.mHeight = i;
        }
    }

    public final void setCollapsedLayout(ConstraintSet constraintSet) {
        this.collapsedLayout = constraintSet;
    }

    public final void setCurrentState(int i, int i2, float f, boolean z, boolean z2) {
        long j;
        boolean z3;
        MediaViewLogger mediaViewLogger = this.logger;
        MediaHostStatesManager mediaHostStatesManager = this.mediaHostStatesManager;
        TransitionViewState transitionViewState = this.tmpState;
        TransitionLayoutController transitionLayoutController = this.layoutController;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaViewController#setCurrentState");
        }
        try {
            if (this.currentEndLocation != i2) {
                this.currentEndLocation = i2;
            }
            this.currentStartLocation = i;
            this.currentTransitionProgress = f;
            z3 = this.animateNextStateChange && !z;
            j = 4096;
        } catch (Throwable th) {
            th = th;
            j = 4096;
        }
        try {
            MediaHostState mediaHostState = (MediaHostState) mediaHostStatesManager.mediaHostStates.get(Integer.valueOf(i2));
            if (mediaHostState == null) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            MediaHostState mediaHostState2 = (MediaHostState) mediaHostStatesManager.mediaHostStates.get(Integer.valueOf(i));
            TransitionViewState transitionViewStateObtainViewState = obtainViewState(mediaHostState, z2);
            if (transitionViewStateObtainViewState == null) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            TransitionViewState transitionViewStateUpdateViewStateSize = updateViewStateSize(transitionViewStateObtainViewState, i2, this.tmpState2);
            transitionViewStateUpdateViewStateSize.getClass();
            transitionLayoutController.setMeasureState(transitionViewStateUpdateViewStateSize);
            this.animateNextStateChange = false;
            if (this.transitionLayout == null) {
                mediaViewLogger.logMediaLocation(i, "setCurrentState: view not bound", i2);
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                    return;
                }
                return;
            }
            TransitionViewState transitionViewStateUpdateViewStateSize2 = updateViewStateSize(obtainViewState(mediaHostState2, z2), i, this.tmpState3);
            if (mediaHostState.getVisible()) {
                if (mediaHostState2 != null && !mediaHostState2.getVisible()) {
                    transitionViewStateUpdateViewStateSize = TransitionLayoutController.getGoneState(transitionViewStateUpdateViewStateSize, mediaHostState.getDisappearParameters(), 1.0f - f, transitionViewState);
                } else if (f != 1.0f && transitionViewStateUpdateViewStateSize2 != null) {
                    transitionViewStateUpdateViewStateSize = f == 0.0f ? transitionViewStateUpdateViewStateSize2 : transitionLayoutController.getInterpolatedState(transitionViewStateUpdateViewStateSize2, transitionViewStateUpdateViewStateSize, f, transitionViewState);
                }
            } else if (transitionViewStateUpdateViewStateSize2 != null && mediaHostState2 != null && mediaHostState2.getVisible()) {
                transitionViewStateUpdateViewStateSize = TransitionLayoutController.getGoneState(transitionViewStateUpdateViewStateSize2, mediaHostState2.getDisappearParameters(), f, transitionViewState);
            }
            mediaViewLogger.logMediaSize(transitionViewStateUpdateViewStateSize.width, "setCurrentState " + i + " -> " + i2 + " (progress " + f + ")", transitionViewStateUpdateViewStateSize.height);
            this.layoutController.setState(transitionViewStateUpdateViewStateSize, z, z3, this.animationDuration, this.animationDelay, z2);
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th2) {
            th = th2;
            if (zIsTagEnabled) {
                Trace.traceEnd(j);
            }
            throw th;
        }
    }

    public final void setExpandedLayout(ConstraintSet constraintSet) {
        this.expandedLayout = constraintSet;
    }

    public final TransitionViewState updateViewStateSize(TransitionViewState transitionViewState, int i, TransitionViewState transitionViewState2) {
        MediaHostStatesManager mediaHostStatesManager = this.mediaHostStatesManager;
        if (transitionViewState == null) {
            return null;
        }
        TransitionViewState transitionViewStateCopy = transitionViewState.copy(transitionViewState2);
        MediaHostState mediaHostState = (MediaHostState) mediaHostStatesManager.mediaHostStates.get(Integer.valueOf(i));
        MeasurementOutput measurementOutput = (MeasurementOutput) mediaHostStatesManager.carouselSizes.get(Integer.valueOf(i));
        boolean z = false;
        if (measurementOutput != null) {
            int i2 = transitionViewStateCopy.measureHeight;
            int i3 = measurementOutput.measuredHeight;
            if (i2 != i3 || transitionViewStateCopy.measureWidth != measurementOutput.measuredWidth) {
                transitionViewStateCopy.measureHeight = Math.max(i3, i2);
                transitionViewStateCopy.measureWidth = Math.max(measurementOutput.measuredWidth, transitionViewStateCopy.measureWidth);
                z = true;
            }
            if (z) {
                transitionViewStateCopy.height = transitionViewStateCopy.measureHeight;
                transitionViewStateCopy.width = transitionViewStateCopy.measureWidth;
                Iterator it = MediaViewHolder.backgroundIds.iterator();
                while (it.hasNext()) {
                    WidgetState widgetState = (WidgetState) transitionViewStateCopy.widgetStates.get(Integer.valueOf(((Number) it.next()).intValue()));
                    if (widgetState != null) {
                        widgetState.height = transitionViewStateCopy.height;
                        widgetState.width = transitionViewStateCopy.width;
                    }
                }
            }
        }
        if (z && mediaHostState != null && mediaHostState.getSquishFraction() <= 1.0f) {
            transitionViewStateCopy = squishViewState$frameworks__base__packages__SystemUI__android_common__SystemUI_core(transitionViewStateCopy, mediaHostState.getSquishFraction());
        }
        this.logger.logMediaSize(transitionViewStateCopy.width, "update to carousel (squish " + (mediaHostState != null ? Float.valueOf(mediaHostState.getSquishFraction()) : null), transitionViewStateCopy.height);
        return transitionViewStateCopy;
    }

    private static /* synthetic */ void getTransitionLayout$annotations() {
    }
}
