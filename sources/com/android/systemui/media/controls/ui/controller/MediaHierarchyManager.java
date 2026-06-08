package com.android.systemui.media.controls.ui.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.provider.Settings;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager implements Dumpable {
    public boolean allowMediaPlayerOnLockScreen = true;
    public float animationCrossFadeProgress;
    public boolean animationPending;
    public float animationStartAlpha;
    public final Rect animationStartBounds;
    public final Rect animationStartClipping;
    public float animationStartCrossFadeProgress;
    public final ValueAnimator animator;
    public final KeyguardBypassController bypassController;
    public float carouselAlpha;
    public boolean collapsingShadeFromQS;
    public final CommunalTransitionViewModel communalTransitionViewModel;
    public final Context context;
    public int crossFadeAnimationEndLocation;
    public int crossFadeAnimationStartLocation;
    public int currentAttachmentLocation;
    public final Rect currentBounds;
    public Rect currentClipping;
    public int desiredLocation;
    public int distanceForFullShadeTransition;
    public boolean dozeAnimationRunning;
    public boolean dreamOverlayActive;
    public final DreamOverlayStateController dreamOverlayStateController;
    public float fullShadeTransitionProgress;
    public boolean fullyAwake;
    public boolean goingToSleep;
    public boolean inSplitShade;
    public boolean isAnyShadeFullyExpanded;
    public boolean isCommunalShowing;
    public boolean isCrossFadeAnimatorRunning;
    public boolean isOnLockscreen;
    public boolean isPrimaryBouncerShowing;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final Uri lockScreenMediaPlayerUri;
    public final MediaViewLogger logger;
    public final MediaCarouselController mediaCarouselController;
    public final MediaHost[] mediaHosts;
    public final MediaDataManager mediaManager;
    public boolean onCommunalDreamingAndShadeExpanding;
    public boolean onCommunalNotDreaming;
    public boolean previousCarouselVisible;
    public int previousLocation;
    public boolean qsExpanded;
    public float qsExpansion;
    public ViewGroupOverlay rootOverlay;
    public View rootView;
    public final SecureSettings secureSettings;
    public float shadeExpandedFraction;
    public final ShadeInteractor shadeInteractor;
    public boolean skipQqsOnExpansion;
    public final SplitShadeStateControllerImpl splitShadeStateController;
    public final MediaHierarchyManager$startAnimation$1 startAnimation;
    public final StatusBarStateControllerImpl statusBarStateController;
    public int statusbarState;
    public Rect targetBounds;
    public Rect targetClipping;

    public MediaHierarchyManager(Context context, StatusBarStateControllerImpl statusBarStateControllerImpl, KeyguardStateController keyguardStateController, KeyguardBypassController keyguardBypassController, MediaCarouselController mediaCarouselController, MediaDataManager mediaDataManager, DreamOverlayStateController dreamOverlayStateController, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalTransitionViewModel communalTransitionViewModel, ConfigurationController configurationController, WakefulnessLifecycle wakefulnessLifecycle, ShadeInteractor shadeInteractor, SecureSettings secureSettings, final Handler handler, CoroutineScope coroutineScope, SplitShadeStateControllerImpl splitShadeStateControllerImpl, MediaViewLogger mediaViewLogger, DumpManager dumpManager) {
        this.context = context;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.keyguardStateController = keyguardStateController;
        this.bypassController = keyguardBypassController;
        this.mediaCarouselController = mediaCarouselController;
        this.mediaManager = mediaDataManager;
        this.dreamOverlayStateController = dreamOverlayStateController;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.communalTransitionViewModel = communalTransitionViewModel;
        this.shadeInteractor = shadeInteractor;
        this.secureSettings = secureSettings;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.logger = mediaViewLogger;
        ((SecureSettingsImpl) secureSettings).getClass();
        this.lockScreenMediaPlayerUri = Settings.Secure.getUriFor("media_controls_lock_screen");
        this.currentBounds = new Rect();
        this.animationStartBounds = new Rect();
        this.animationStartClipping = new Rect();
        this.currentClipping = new Rect();
        this.targetClipping = new Rect();
        this.crossFadeAnimationStartLocation = -1;
        this.crossFadeAnimationEndLocation = -1;
        this.targetBounds = new Rect();
        this.statusbarState = statusBarStateControllerImpl.mState;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        MediaHierarchyManager$animator$1$1 mediaHierarchyManager$animator$1$1 = new MediaHierarchyManager$animator$1$1();
        mediaHierarchyManager$animator$1$1.this$0 = this;
        mediaHierarchyManager$animator$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(mediaHierarchyManager$animator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$animator$1$2
            public boolean cancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.cancelled = true;
                MediaHierarchyManager mediaHierarchyManager = this.this$0;
                mediaHierarchyManager.animationPending = false;
                View view = mediaHierarchyManager.rootView;
                if (view != null) {
                    view.removeCallbacks(mediaHierarchyManager.startAnimation);
                }
                this.this$0.isCrossFadeAnimatorRunning = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                MediaHierarchyManager mediaHierarchyManager = this.this$0;
                mediaHierarchyManager.isCrossFadeAnimatorRunning = false;
                if (this.cancelled) {
                    return;
                }
                mediaHierarchyManager.applyTargetStateIfNotAnimating();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.cancelled = false;
                this.this$0.animationPending = false;
            }
        });
        this.animator = valueAnimatorOfFloat;
        this.mediaHosts = new MediaHost[6];
        this.previousLocation = -1;
        this.desiredLocation = -1;
        this.currentAttachmentLocation = -1;
        MediaHierarchyManager$startAnimation$1 mediaHierarchyManager$startAnimation$1 = new MediaHierarchyManager$startAnimation$1();
        mediaHierarchyManager$startAnimation$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startAnimation = mediaHierarchyManager$startAnimation$1;
        this.animationCrossFadeProgress = 1.0f;
        this.carouselAlpha = 1.0f;
        Rect rect = MediaHierarchyManagerKt.EMPTY_RECT;
        dumpManager.registerNormalDumpable("MediaHierarchyManager", this);
        this.distanceForFullShadeTransition = context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_media_transition_distance);
        this.inSplitShade = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(context.getResources());
        MediaHierarchyManager$setUpListenersAndCallbacks$1 mediaHierarchyManager$setUpListenersAndCallbacks$1 = new MediaHierarchyManager$setUpListenersAndCallbacks$1();
        mediaHierarchyManager$setUpListenersAndCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(mediaHierarchyManager$setUpListenersAndCallbacks$1);
        MediaHierarchyManager$setUpListenersAndCallbacks$2 mediaHierarchyManager$setUpListenersAndCallbacks$2 = new MediaHierarchyManager$setUpListenersAndCallbacks$2();
        mediaHierarchyManager$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) mediaHierarchyManager$setUpListenersAndCallbacks$2);
        MediaHierarchyManager$setUpListenersAndCallbacks$3 mediaHierarchyManager$setUpListenersAndCallbacks$3 = new MediaHierarchyManager$setUpListenersAndCallbacks$3();
        mediaHierarchyManager$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        dreamOverlayStateController.addCallback((DreamOverlayStateController.Callback) mediaHierarchyManager$setUpListenersAndCallbacks$3);
        MediaHierarchyManager$setUpListenersAndCallbacks$4 mediaHierarchyManager$setUpListenersAndCallbacks$4 = new MediaHierarchyManager$setUpListenersAndCallbacks$4();
        mediaHierarchyManager$setUpListenersAndCallbacks$4.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(mediaHierarchyManager$setUpListenersAndCallbacks$4);
        mediaCarouselController.updateUserVisibility = new MediaHierarchyManager$setUpListenersAndCallbacks$5(0, this, MediaHierarchyManager.class, "updateUserVisibility", "updateUserVisibility()V", 0);
        MediaHierarchyManager$$ExternalSyntheticLambda0 mediaHierarchyManager$$ExternalSyntheticLambda0 = new MediaHierarchyManager$$ExternalSyntheticLambda0();
        mediaHierarchyManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        mediaCarouselController.updateHostVisibility = mediaHierarchyManager$$ExternalSyntheticLambda0;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$7(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$8(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$9(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$10(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$11(this, null), 7);
        secureSettings.registerContentObserverForUserAsync("media_controls_lock_screen", new ContentObserver(handler) { // from class: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager$setUpListenersAndCallbacks$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                if (Intrinsics.areEqual(uri, this.this$0.lockScreenMediaPlayerUri)) {
                    MediaHierarchyManager mediaHierarchyManager = this.this$0;
                    mediaHierarchyManager.allowMediaPlayerOnLockScreen = mediaHierarchyManager.secureSettings.getBoolForUser(-2, "media_controls_lock_screen", true);
                }
            }
        });
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaHierarchyManager$setUpListenersAndCallbacks$12(this, null), 7);
    }

    public static final void access$setGoingToSleep(MediaHierarchyManager mediaHierarchyManager, boolean z) {
        if (mediaHierarchyManager.goingToSleep != z) {
            mediaHierarchyManager.goingToSleep = z;
            if (z) {
                return;
            }
            updateDesiredLocation$default(mediaHierarchyManager, false, 3);
        }
    }

    public static void applyState$default(MediaHierarchyManager mediaHierarchyManager, Rect rect, float f, Rect rect2, int i) {
        MediaCarouselController mediaCarouselController = mediaHierarchyManager.mediaCarouselController;
        boolean z = true;
        boolean z2 = (i & 4) == 0;
        if ((i & 8) != 0) {
            rect2 = MediaHierarchyManagerKt.EMPTY_RECT;
        }
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaHierarchyManager#applyState");
        }
        try {
            mediaHierarchyManager.currentBounds.set(rect);
            mediaHierarchyManager.currentClipping = rect2;
            float transformationProgress = 1.0f;
            if (!mediaHierarchyManager.isCurrentlyFading()) {
                f = 1.0f;
            }
            if (mediaHierarchyManager.carouselAlpha != f) {
                mediaHierarchyManager.carouselAlpha = f;
                CrossFadeHelper.fadeIn(mediaCarouselController.mediaFrame, f, false);
            }
            if (mediaHierarchyManager.isCurrentlyInGuidedTransformation() && !mediaHierarchyManager.isCurrentlyFading()) {
                z = false;
            }
            int i2 = z ? -1 : mediaHierarchyManager.previousLocation;
            if (!z) {
                transformationProgress = mediaHierarchyManager.getTransformationProgress();
            }
            mediaCarouselController.setCurrentState(i2, mediaHierarchyManager.isCrossFadeAnimatorRunning ? (((double) mediaHierarchyManager.animationCrossFadeProgress) > 0.5d || mediaHierarchyManager.previousLocation == -1) ? mediaHierarchyManager.crossFadeAnimationEndLocation : mediaHierarchyManager.crossFadeAnimationStartLocation : mediaHierarchyManager.desiredLocation, transformationProgress, z2);
            mediaHierarchyManager.updateHostAttachment();
            if (mediaHierarchyManager.currentAttachmentLocation == -1000) {
                if (!mediaHierarchyManager.currentClipping.isEmpty()) {
                    mediaHierarchyManager.currentBounds.intersect(mediaHierarchyManager.currentClipping);
                }
                ViewGroup viewGroup = mediaCarouselController.mediaFrame;
                Rect rect3 = mediaHierarchyManager.currentBounds;
                viewGroup.setLeftTopRightBottom(rect3.left, rect3.top, rect3.right, rect3.bottom);
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public static Rect interpolateBounds(Rect rect, Rect rect2, float f, Rect rect3) {
        int iLerp = (int) MathUtils.lerp(rect.left, rect2.left, f);
        int iLerp2 = (int) MathUtils.lerp(rect.top, rect2.top, f);
        int iLerp3 = (int) MathUtils.lerp(rect.right, rect2.right, f);
        int iLerp4 = (int) MathUtils.lerp(rect.bottom, rect2.bottom, f);
        if (rect3 == null) {
            rect3 = new Rect();
        }
        rect3.set(iLerp, iLerp2, iLerp3, iLerp4);
        return rect3;
    }

    public static /* synthetic */ void updateDesiredLocation$default(MediaHierarchyManager mediaHierarchyManager, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        mediaHierarchyManager.updateDesiredLocation(z, false);
    }

    public final void applyTargetStateIfNotAnimating() {
        if (this.animator.isRunning()) {
            return;
        }
        applyState$default(this, this.targetBounds, this.carouselAlpha, this.targetClipping, 4);
    }

    public final boolean areGuidedTransitionHostsVisible() {
        MediaHost host;
        MediaHost host2 = getHost(this.previousLocation);
        return host2 != null && host2.state.visible && (host = getHost(this.desiredLocation)) != null && host.state.visible;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int calculateLocation() {
        /*
            r7 = this;
            boolean r0 = r7.goingToSleep
            if (r0 != 0) goto Lb3
            boolean r0 = r7.dozeAnimationRunning
            if (r0 == 0) goto La
            goto Lb3
        La:
            com.android.systemui.statusbar.phone.KeyguardBypassController r0 = r7.bypassController
            boolean r0 = r0.getBypassEnabled()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L1a
            int r0 = r7.statusbarState
            if (r0 != r1) goto L1a
            r0 = r1
            goto L1b
        L1a:
            r0 = r2
        L1b:
            boolean r3 = r7.onCommunalNotDreaming
            r4 = 0
            if (r3 == 0) goto L27
            float r3 = r7.qsExpansion
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L27
            goto L2b
        L27:
            boolean r3 = r7.onCommunalDreamingAndShadeExpanding
            if (r3 == 0) goto L2d
        L2b:
            r3 = r1
            goto L2e
        L2d:
            r3 = r2
        L2e:
            r5 = 4
            r6 = 2
            if (r3 == 0) goto L33
            goto L7c
        L33:
            float r3 = r7.qsExpansion
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 > 0) goto L3d
            boolean r4 = r7.inSplitShade
            if (r4 == 0) goto L41
        L3d:
            if (r0 != 0) goto L41
        L3f:
            r5 = r2
            goto L7c
        L41:
            r4 = 1053609165(0x3ecccccd, float:0.4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L4b
            if (r0 == 0) goto L4b
            goto L3f
        L4b:
            if (r0 == 0) goto L58
            boolean r3 = r7.inSplitShade
            if (r3 == 0) goto L58
            boolean r3 = r7.isTransitioningToFullShade()
            if (r3 == 0) goto L58
            goto L3f
        L58:
            if (r0 == 0) goto L70
            boolean r3 = r7.isTransitioningToFullShade()
            if (r3 != 0) goto L61
            goto L70
        L61:
            boolean r3 = r7.inSplitShade
            if (r3 == 0) goto L66
            goto L70
        L66:
            float r3 = r7.fullShadeTransitionProgress
            r4 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L70
        L6e:
            r5 = r1
            goto L7c
        L70:
            boolean r3 = r7.isCommunalShowing
            if (r3 == 0) goto L75
            goto L7c
        L75:
            if (r0 == 0) goto L6e
            boolean r0 = r7.allowMediaPlayerOnLockScreen
            if (r0 == 0) goto L6e
            r5 = r6
        L7c:
            if (r5 != r6) goto L92
            com.android.systemui.media.controls.ui.view.MediaHost r0 = r7.getHost(r5)
            if (r0 == 0) goto L8b
            com.android.systemui.media.controls.ui.view.MediaHost$MediaHostStateHolder r0 = r0.state
            boolean r0 = r0.visible
            if (r0 != r1) goto L8b
            goto L92
        L8b:
            com.android.systemui.statusbar.StatusBarStateControllerImpl r0 = r7.statusBarStateController
            boolean r0 = r0.mIsDozing
            if (r0 != 0) goto L92
            goto Lb1
        L92:
            if (r5 != r6) goto L9d
            int r0 = r7.desiredLocation
            if (r0 != 0) goto L9d
            boolean r0 = r7.collapsingShadeFromQS
            if (r0 == 0) goto L9d
            goto Lb1
        L9d:
            if (r5 == r6) goto La8
            int r0 = r7.desiredLocation
            if (r0 != r6) goto La8
            boolean r0 = r7.fullyAwake
            if (r0 != 0) goto La8
            return r6
        La8:
            boolean r0 = r7.isCommunalShowing
            if (r0 == 0) goto Lad
            goto Lb2
        Lad:
            boolean r7 = r7.skipQqsOnExpansion
            if (r7 == 0) goto Lb2
        Lb1:
            return r2
        Lb2:
            return r5
        Lb3:
            int r7 = r7.desiredLocation
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.calculateLocation():int");
    }

    public final int calculateTransformationType() {
        if (isHubTransition()) {
            return 1;
        }
        if (isTransitioningToFullShade()) {
            return (this.inSplitShade && areGuidedTransitionHostsVisible()) ? 0 : 1;
        }
        int i = this.previousLocation;
        if ((i == 2 && this.desiredLocation == 0) || (i == 0 && this.desiredLocation == 2)) {
            return 1;
        }
        return (i == 2 && this.desiredLocation == 1) ? 1 : 0;
    }

    public final void cancelAnimationAndApplyDesiredState() {
        this.animator.cancel();
        MediaHost host = getHost(this.desiredLocation);
        if (host != null) {
            applyState$default(this, host.getCurrentBounds(), 1.0f, null, 8);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        int i = this.currentAttachmentLocation;
        int i2 = this.desiredLocation;
        MediaHost host = getHost(i2);
        Boolean boolValueOf = host != null ? Boolean.valueOf(host.state.visible) : null;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "current attachment: ", ", desired location: ", ", visible ");
        sbM.append(boolValueOf);
        printWriter.println(sbM.toString());
        printWriter.println("previous location: " + this.previousLocation);
        printWriter.println("bounds: " + this.currentBounds + ", target " + this.targetBounds);
        printWriter.println("clipping: " + this.currentClipping + ", target " + this.targetClipping);
        float f = this.qsExpansion;
        StringBuilder sb = new StringBuilder("qsExpansion: ");
        sb.append(f);
        printWriter.println(sb.toString());
        printWriter.println("Host bounds:");
        MediaHost[] mediaHostArr = this.mediaHosts;
        int length = mediaHostArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            MediaHost mediaHost = mediaHostArr[i3];
            int i5 = i4 + 1;
            printWriter.println("\t" + i4 + ": bounds " + (mediaHost != null ? mediaHost.getCurrentBounds() : null) + ", clipping " + (mediaHost != null ? mediaHost.currentClipping : null));
            i3++;
            i4 = i5;
        }
    }

    public final Pair getAnimationParams(int i, int i2) {
        long j;
        long j2 = 0;
        if (i == 2 && i2 == 1) {
            if (this.statusbarState == 0) {
                KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
                if (keyguardStateControllerImpl.mKeyguardFadingAway) {
                    j2 = keyguardStateControllerImpl.mKeyguardFadingAwayDelay;
                }
            }
            j = 224;
        } else {
            j = (i == 1 && i2 == 2) ? 464L : 200L;
        }
        return new Pair(Long.valueOf(j), Long.valueOf(j2));
    }

    public final MediaHost getHost(int i) {
        if (i < 0) {
            return null;
        }
        return this.mediaHosts[i];
    }

    public final float getQSTransformationProgress() {
        MediaHost host = getHost(this.desiredLocation);
        MediaHost host2 = getHost(this.previousLocation);
        if (host == null || host.location != 0 || this.inSplitShade || host2 == null || host2.location != 1) {
            return -1.0f;
        }
        if (host2.state.visible || this.statusbarState != 1) {
            return this.qsExpansion;
        }
        return -1.0f;
    }

    public final float getTransformationProgress() {
        if (!this.skipQqsOnExpansion && !isHubTransition()) {
            float qSTransformationProgress = getQSTransformationProgress();
            if (this.statusbarState != 1 && qSTransformationProgress >= 0.0f) {
                return qSTransformationProgress;
            }
            if (isTransitioningToFullShade()) {
                return this.fullShadeTransitionProgress;
            }
        }
        return -1.0f;
    }

    public final boolean isCurrentlyFading() {
        if (this.inSplitShade && isTransitioningToFullShade()) {
            return false;
        }
        if (isTransitioningToFullShade()) {
            return true;
        }
        return this.isCrossFadeAnimatorRunning;
    }

    public final boolean isCurrentlyInGuidedTransformation() {
        if (this.previousLocation == -1 || this.desiredLocation == -1 || getTransformationProgress() < 0.0f) {
            return false;
        }
        return areGuidedTransitionHostsVisible() || !this.mediaManager.hasActiveMedia();
    }

    public final boolean isHubTransition() {
        int i = this.desiredLocation;
        if (i != 4) {
            return this.previousLocation == 4 && i == 0;
        }
        return true;
    }

    public final boolean isTransitioningToFullShade() {
        return (this.fullShadeTransitionProgress == 0.0f || this.bypassController.getBypassEnabled() || this.statusbarState != 1) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:5:0x000d, B:9:0x0015, B:13:0x0027, B:15:0x0030, B:19:0x003a, B:21:0x0049, B:25:0x004f, B:28:0x0056, B:30:0x0075, B:34:0x007f, B:36:0x0085, B:39:0x008d, B:48:0x00a8, B:50:0x00da, B:52:0x00de, B:41:0x0091, B:43:0x0097, B:46:0x009e, B:29:0x0067, B:53:0x00e6, B:57:0x00ef, B:61:0x00f8), top: B:68:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:5:0x000d, B:9:0x0015, B:13:0x0027, B:15:0x0030, B:19:0x003a, B:21:0x0049, B:25:0x004f, B:28:0x0056, B:30:0x0075, B:34:0x007f, B:36:0x0085, B:39:0x008d, B:48:0x00a8, B:50:0x00da, B:52:0x00de, B:41:0x0091, B:43:0x0097, B:46:0x009e, B:29:0x0067, B:53:0x00e6, B:57:0x00ef, B:61:0x00f8), top: B:68:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void performTransitionToNewLocation(boolean r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.performTransitionToNewLocation(boolean, boolean):void");
    }

    public final void setQsExpanded(boolean z) {
        if (this.qsExpanded != z) {
            this.qsExpanded = z;
            this.mediaCarouselController.mediaCarouselScrollHandler.getClass();
        }
        updateUserVisibility();
    }

    public final void setTransitionToFullShadeAmount(float f) {
        float fSaturate = MathUtils.saturate(f / this.distanceForFullShadeTransition);
        if (this.fullShadeTransitionProgress == fSaturate) {
            return;
        }
        this.fullShadeTransitionProgress = fSaturate;
        if (this.bypassController.getBypassEnabled() || this.statusbarState != 1) {
            return;
        }
        updateDesiredLocation$default(this, isCurrentlyFading(), 2);
        if (fSaturate >= 0.0f) {
            updateTargetState();
            float f2 = this.fullShadeTransitionProgress;
            float f3 = f2 <= 0.5f ? 1.0f - (f2 / 0.5f) : (f2 - 0.5f) / 0.5f;
            if (this.carouselAlpha != f3) {
                this.carouselAlpha = f3;
                CrossFadeHelper.fadeIn(this.mediaCarouselController.mediaFrame, f3, false);
            }
            applyTargetStateIfNotAnimating();
        }
    }

    public final boolean shouldAnimateTransition(int i, int i2) {
        Object parent;
        if (isCurrentlyInGuidedTransformation() || this.skipQqsOnExpansion) {
            return false;
        }
        if ((this.desiredLocation == 1 && i2 == 0 && this.shadeExpandedFraction == 0.0f) || isHubTransition()) {
            return false;
        }
        if (i2 == 2 && this.desiredLocation == 1 && this.statusbarState == 0) {
            return false;
        }
        if (i != 1 || i2 != 2 || (!this.statusBarStateController.mLeaveOpenOnKeyguardHide && this.statusbarState != 2)) {
            if (this.desiredLocation == 0 && i2 == 2 && this.statusbarState == 0) {
                return false;
            }
            if (this.statusbarState == 1 && (i == 2 || i2 == 2)) {
                return false;
            }
            View view = this.mediaCarouselController.mediaFrame;
            Rect rect = MediaHierarchyManagerKt.EMPTY_RECT;
            while (view.getVisibility() == 0 && view.getAlpha() != 0.0f && (parent = view.getParent()) != null) {
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            }
            if (this.animator.isRunning() || this.animationPending) {
                break;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDesiredLocation(boolean r13, boolean r14) {
        /*
            r12 = this;
            r1 = 4096(0x1000, double:2.0237E-320)
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto Ld
            java.lang.String r0 = "MediaHierarchyManager#updateDesiredLocation"
            android.os.Trace.traceBegin(r1, r0)
        Ld:
            int r5 = r12.calculateLocation()     // Catch: java.lang.Throwable -> L2e
            int r0 = r12.desiredLocation     // Catch: java.lang.Throwable -> L2e
            r4 = 0
            r6 = 1
            if (r5 != r0) goto L27
            if (r14 == 0) goto La3
            boolean r7 = r12.goingToSleep     // Catch: java.lang.Throwable -> L2e
            if (r7 != 0) goto L24
            boolean r7 = r12.dozeAnimationRunning     // Catch: java.lang.Throwable -> L2e
            if (r7 == 0) goto L22
            goto L24
        L22:
            r7 = r4
            goto L25
        L24:
            r7 = r6
        L25:
            if (r7 != 0) goto La3
        L27:
            if (r0 < 0) goto L32
            if (r5 == r0) goto L32
            r12.previousLocation = r0     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r0 = move-exception
            r12 = r0
            goto La9
        L32:
            if (r14 == 0) goto L4e
            com.android.systemui.statusbar.phone.KeyguardBypassController r14 = r12.bypassController     // Catch: java.lang.Throwable -> L2e
            boolean r14 = r14.getBypassEnabled()     // Catch: java.lang.Throwable -> L2e
            if (r14 != 0) goto L42
            int r14 = r12.statusbarState     // Catch: java.lang.Throwable -> L2e
            if (r14 != r6) goto L42
            r14 = r6
            goto L43
        L42:
            r14 = r4
        L43:
            if (r5 != 0) goto L4e
            int r0 = r12.previousLocation     // Catch: java.lang.Throwable -> L2e
            r7 = 2
            if (r0 != r7) goto L4e
            if (r14 != 0) goto L4e
            r12.previousLocation = r6     // Catch: java.lang.Throwable -> L2e
        L4e:
            int r14 = r12.desiredLocation     // Catch: java.lang.Throwable -> L2e
            r0 = -1
            if (r14 != r0) goto L55
            r14 = r6
            goto L56
        L55:
            r14 = r4
        L56:
            r12.desiredLocation = r5     // Catch: java.lang.Throwable -> L2e
            if (r13 != 0) goto L64
            int r13 = r12.previousLocation     // Catch: java.lang.Throwable -> L2e
            boolean r13 = r12.shouldAnimateTransition(r5, r13)     // Catch: java.lang.Throwable -> L2e
            if (r13 == 0) goto L64
            r7 = r6
            goto L65
        L64:
            r7 = r4
        L65:
            int r13 = r12.previousLocation     // Catch: java.lang.Throwable -> L2e
            kotlin.Pair r13 = r12.getAnimationParams(r13, r5)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = r13.component1()     // Catch: java.lang.Throwable -> L2e
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L2e
            long r8 = r0.longValue()     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r13 = r13.component2()     // Catch: java.lang.Throwable -> L2e
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Throwable -> L2e
            long r10 = r13.longValue()     // Catch: java.lang.Throwable -> L2e
            r13 = r6
            com.android.systemui.media.controls.ui.view.MediaHost r6 = r12.getHost(r5)     // Catch: java.lang.Throwable -> L2e
            int r0 = r12.calculateTransformationType()     // Catch: java.lang.Throwable -> L2e
            if (r0 != r13) goto L92
            boolean r13 = r12.isCurrentlyInGuidedTransformation()     // Catch: java.lang.Throwable -> L2e
            if (r13 != 0) goto L92
            if (r7 != 0) goto La0
        L92:
            com.android.systemui.media.controls.ui.controller.MediaViewLogger r13 = r12.logger     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = "no fade"
            int r4 = r12.currentAttachmentLocation     // Catch: java.lang.Throwable -> L2e
            r13.logMediaLocation(r4, r0, r5)     // Catch: java.lang.Throwable -> L2e
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r4 = r12.mediaCarouselController     // Catch: java.lang.Throwable -> L2e
            r4.onDesiredLocationChanged(r5, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L2e
        La0:
            r12.performTransitionToNewLocation(r14, r7)     // Catch: java.lang.Throwable -> L2e
        La3:
            if (r3 == 0) goto La8
            android.os.Trace.traceEnd(r1)
        La8:
            return
        La9:
            if (r3 == 0) goto Lae
            android.os.Trace.traceEnd(r1)
        Lae:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.updateDesiredLocation(boolean, boolean):void");
    }

    public final void updateHostAttachment() {
        MediaHost host;
        MediaHost host2;
        MediaViewLogger mediaViewLogger = this.logger;
        MediaCarouselController mediaCarouselController = this.mediaCarouselController;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaHierarchyManager#updateHostAttachment");
        }
        try {
            int i = this.isCrossFadeAnimatorRunning ? (((double) this.animationCrossFadeProgress) > 0.5d || this.previousLocation == -1) ? this.crossFadeAnimationEndLocation : this.crossFadeAnimationStartLocation : this.desiredLocation;
            boolean z = false;
            boolean z2 = !isCurrentlyFading() && this.mediaManager.hasActiveMedia();
            if (this.isCrossFadeAnimatorRunning && (host = getHost(i)) != null && host.state.visible && (host2 = getHost(i)) != null) {
                UniqueObjectHostView uniqueObjectHostView = host2.hostView;
                if (uniqueObjectHostView == null) {
                    uniqueObjectHostView = null;
                }
                if (uniqueObjectHostView != null && !uniqueObjectHostView.isShown() && i != this.desiredLocation) {
                    z2 = true;
                }
            }
            if (((isCurrentlyInGuidedTransformation() && getTransformationProgress() != 1.0f) || this.animator.isRunning() || this.animationPending) && this.rootOverlay != null && z2) {
                z = true;
            }
            if (z) {
                i = -1000;
            }
            int i2 = i;
            if (this.currentAttachmentLocation != i2) {
                this.currentAttachmentLocation = i2;
                ViewGroup viewGroup = (ViewGroup) mediaCarouselController.mediaFrame.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(mediaCarouselController.mediaFrame);
                }
                if (z) {
                    ViewGroupOverlay viewGroupOverlay = this.rootOverlay;
                    viewGroupOverlay.getClass();
                    viewGroupOverlay.add(mediaCarouselController.mediaFrame);
                } else {
                    MediaHost host3 = getHost(i2);
                    host3.getClass();
                    UniqueObjectHostView uniqueObjectHostView2 = host3.hostView;
                    if (uniqueObjectHostView2 == null) {
                        uniqueObjectHostView2 = null;
                    }
                    uniqueObjectHostView2.addView(mediaCarouselController.mediaFrame);
                }
                MediaHost host4 = getHost(this.currentAttachmentLocation);
                int i3 = this.currentAttachmentLocation;
                Boolean boolValueOf = host4 != null ? Boolean.valueOf(host4.state.visible) : null;
                LogBuffer logBuffer = mediaViewLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("MediaView", LogLevel.DEBUG, new MediaViewLogger$$ExternalSyntheticLambda0(1), null);
                ((LogMessageImpl) logMessageObtain).int1 = i3;
                ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(boolValueOf);
                logBuffer.commit(logMessageObtain);
                if (this.isCrossFadeAnimatorRunning) {
                    mediaViewLogger.logMediaLocation(this.currentAttachmentLocation, "crossfade", i2);
                    this.mediaCarouselController.onDesiredLocationChanged(i2, getHost(i2), false, 200L, 0L);
                }
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void updateTargetState() {
        MediaHost host = getHost(this.previousLocation);
        MediaHost host2 = getHost(this.desiredLocation);
        if (!isCurrentlyInGuidedTransformation() || isCurrentlyFading() || host == null || host2 == null) {
            if (host2 != null) {
                this.targetBounds.set(host2.getCurrentBounds());
                this.targetClipping = host2.currentClipping;
                return;
            }
            return;
        }
        float transformationProgress = getTransformationProgress();
        if (!host2.state.visible) {
            host2 = host;
        } else if (host.state.visible) {
            host2 = host;
            host = host2;
        } else {
            host = host2;
        }
        this.targetBounds = interpolateBounds(host2.getCurrentBounds(), host.getCurrentBounds(), transformationProgress, null);
        this.targetClipping = host.currentClipping;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateUserVisibility() {
        /*
            r9 = this;
            boolean r0 = r9.isOnLockscreen
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r9.allowMediaPlayerOnLockScreen
            if (r0 == 0) goto Lb
            goto L26
        Lb:
            com.android.systemui.statusbar.StatusBarStateControllerImpl r0 = r9.statusBarStateController
            boolean r3 = r0.mIsDozing
            if (r3 != 0) goto L1a
            int r3 = r0.mState
            if (r3 != 0) goto L1a
            boolean r0 = r0.mIsExpanded
            if (r0 == 0) goto L1a
            goto L26
        L1a:
            boolean r0 = r9.isCommunalShowing
            if (r0 == 0) goto L28
            boolean r0 = r9.isPrimaryBouncerShowing
            if (r0 != 0) goto L28
            boolean r0 = r9.isAnyShadeFullyExpanded
            if (r0 != 0) goto L28
        L26:
            r0 = r1
            goto L29
        L28:
            r0 = r2
        L29:
            boolean r3 = r9.qsExpanded
            if (r3 != 0) goto L38
            com.android.systemui.media.controls.domain.pipeline.MediaDataManager r3 = r9.mediaManager
            boolean r3 = r3.hasActiveMedia()
            if (r3 == 0) goto L36
            goto L38
        L36:
            r3 = r2
            goto L39
        L38:
            r3 = r1
        L39:
            com.android.systemui.media.controls.ui.controller.MediaViewLogger r4 = r9.logger
            com.android.systemui.log.LogBuffer r4 = r4.buffer
            com.android.systemui.log.core.LogLevel r5 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.media.controls.ui.controller.MediaViewLogger$$ExternalSyntheticLambda0 r6 = new com.android.systemui.media.controls.ui.controller.MediaViewLogger$$ExternalSyntheticLambda0
            r7 = 3
            r6.<init>(r7)
            r7 = 0
            java.lang.String r8 = "MediaView"
            com.android.systemui.log.core.LogMessage r5 = r4.obtain(r8, r5, r6, r7)
            r6 = r5
            com.android.systemui.log.LogMessageImpl r6 = (com.android.systemui.log.LogMessageImpl) r6
            r6.bool1 = r0
            r6.bool2 = r3
            r4.commit(r5)
            if (r0 == 0) goto L5b
            if (r3 == 0) goto L5b
            goto L5c
        L5b:
            r1 = r2
        L5c:
            com.android.systemui.media.controls.ui.controller.MediaCarouselController r0 = r9.mediaCarouselController
            com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler r2 = r0.mediaCarouselScrollHandler
            boolean r3 = r2.visibleToUser
            if (r3 == r1) goto L7a
            r2.visibleToUser = r1
            kotlin.jvm.functions.Function1 r3 = r2.seekBarUpdateListener
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            r3.invoke(r4)
            com.android.app.tracing.TraceStateLogger r3 = r2.visibleStateLogger
            boolean r2 = r2.visibleToUser
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r3.log(r2)
        L7a:
            if (r1 == 0) goto L83
            boolean r2 = r9.previousCarouselVisible
            if (r2 != 0) goto L83
            r0.onCardVisibilityChanged()
        L83:
            r9.previousCarouselVisible = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaHierarchyManager.updateUserVisibility():void");
    }
}
