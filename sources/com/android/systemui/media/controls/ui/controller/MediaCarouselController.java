package com.android.systemui.media.controls.ui.controller;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Trace;
import android.util.Log;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.appcompat.widget.MenuPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$Entry$stop$1;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaPlayerData;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler$scrollChangedListener$1;
import com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler$touchListener$1;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import com.android.systemui.media.controls.ui.view.MediaScrollView;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$listening$1;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.PageIndicator;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.featurepods.media.domain.interactor.MediaControlChipInteractor;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.animation.MeasurementInput;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaCarouselController implements Dumpable {
    public static final PathInterpolator TRANSFORM_BEZIER = new PathInterpolator(0.68f, 0.0f, 0.0f, 1.0f);
    public final ActivityStarter activityStarter;
    public boolean allowMediaPlayerOnLockScreen;
    public final MediaCarouselController$animationScaleObserver$1 animationScaleObserver;
    public final CoroutineDispatcher backgroundDispatcher;
    public final Executor bgExecutor;
    public Locale carouselLocale;
    public int carouselMeasureHeight;
    public int carouselMeasureWidth;
    public final Context context;
    public int currentCarouselHeight;
    public int currentCarouselWidth;
    public boolean currentlyDisableScrolling;
    public boolean currentlyShowingOnlyActive;
    public final MediaCarouselControllerLogger debugLogger;
    public MediaHostState desiredHostState;
    public final GlobalSettings globalSettings;
    public final ReadonlyStateFlow isGoingToDozing;
    public final ReadonlyStateFlow isOnGone;
    public boolean isRtl;
    public boolean isUserInitiatedRemovalQueued;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final MediaCarouselController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    public String lastFullyVisiblePlayerKey;
    public final MediaUiEventLogger logger;
    public final MediaScrollView mediaCarousel;
    public final MediaCarouselScrollHandler mediaCarouselScrollHandler;
    public final ViewGroup mediaContent;
    public final MediaControlChipInteractor mediaControlChipInteractor;
    public final Provider mediaControlPanelFactory;
    public final ViewGroup mediaFrame;
    public int mediaFrameHeight;
    public int mediaFrameWidth;
    public final MediaHostStatesManager mediaHostStatesManager;
    public final MediaDataManager mediaManager;
    public boolean needsReordering;
    public final PageIndicator pageIndicator;
    public boolean playersVisible;
    public final Lazy secureLockDeviceInteractor;
    public final SecureSettings secureSettings;
    public View settingsButton;
    public final SystemClock systemClock;
    public final DelayableExecutor uiExecutor;
    public Function0 updateHostVisibility;
    public Function0 updateUserVisibility;
    public final VisualStabilityProvider visualStabilityProvider;
    public int desiredLocation = -1;
    public int currentEndLocation = -1;
    public int currentStartLocation = -1;
    public float currentTransitionProgress = 1.0f;
    public final Set keysNeedRemoval = new LinkedHashSet();
    public boolean currentlyExpanded = true;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((MediaCarouselController) this.receiver).onSwipeToDismiss();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((MediaCarouselController) this.receiver).updatePageIndicatorLocation();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((MediaCarouselController) this.receiver).updateSeekbarListening(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ((MediaCarouselController) this.receiver).getClass();
            MediaCarouselController.closeGuts(zBooleanValue);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object orNull;
            MediaCarouselController mediaCarouselController = (MediaCarouselController) this.receiver;
            mediaCarouselController.getClass();
            MediaPlayerData.INSTANCE.getClass();
            Collection collectionValues = MediaPlayerData.visibleMediaPlayers.values();
            int i = mediaCarouselController.mediaCarouselScrollHandler.visibleMediaIndex;
            if (collectionValues instanceof List) {
                orNull = CollectionsKt.getOrNull(i, (List) collectionValues);
            } else if (i < 0) {
                orNull = null;
            } else {
                int i2 = 0;
                for (Object obj : collectionValues) {
                    int i3 = i2 + 1;
                    if (i == i2) {
                        orNull = obj;
                        break;
                    }
                    i2 = i3;
                }
                orNull = null;
            }
            MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) orNull;
            String str = mediaSortKey != null ? mediaSortKey.key : null;
            if (!Intrinsics.areEqual(str, mediaCarouselController.lastFullyVisiblePlayerKey)) {
                mediaCarouselController.lastFullyVisiblePlayerKey = str;
                if (str != null) {
                    mediaCarouselController.onCardVisibilityChanged();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$inflateSettingsButton$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewOnClickListenerC07101 implements View.OnClickListener {
        public /* synthetic */ MediaCarouselController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.logger.logger.log(MediaUiEvent.OPEN_SETTINGS_CAROUSEL);
            this.this$0.activityStarter.startActivity(MediaCarouselControllerKt.settingsIntent, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    public MediaCarouselController(CoroutineScope coroutineScope, Context context, dagger.internal.Provider provider, VisualStabilityProvider visualStabilityProvider, MediaHostStatesManager mediaHostStatesManager, ActivityStarter activityStarter, SystemClock systemClock, DelayableExecutor delayableExecutor, Executor executor, CoroutineDispatcher coroutineDispatcher, MediaDataManager mediaDataManager, ConfigurationController configurationController, FalsingManager falsingManager, DumpManager dumpManager, MediaUiEventLogger mediaUiEventLogger, MediaCarouselControllerLogger mediaCarouselControllerLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardTransitionInteractor keyguardTransitionInteractor, GlobalSettings globalSettings, SecureSettings secureSettings, MediaControlChipInteractor mediaControlChipInteractor, Lazy lazy) {
        ViewGroup viewGroup;
        int width;
        this.context = context;
        this.mediaControlPanelFactory = provider;
        this.visualStabilityProvider = visualStabilityProvider;
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.activityStarter = activityStarter;
        this.systemClock = systemClock;
        this.uiExecutor = delayableExecutor;
        this.bgExecutor = executor;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mediaManager = mediaDataManager;
        this.logger = mediaUiEventLogger;
        this.debugLogger = mediaCarouselControllerLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.globalSettings = globalSettings;
        this.secureSettings = secureSettings;
        this.mediaControlChipInteractor = mediaControlChipInteractor;
        this.secureLockDeviceInteractor = lazy;
        this.animationScaleObserver = new MediaCarouselController$animationScaleObserver$1(delayableExecutor, 0);
        MediaCarouselController$configListener$1 mediaCarouselController$configListener$1 = new MediaCarouselController$configListener$1();
        mediaCarouselController$configListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        MediaCarouselController$keyguardUpdateMonitorCallback$1 mediaCarouselController$keyguardUpdateMonitorCallback$1 = new MediaCarouselController$keyguardUpdateMonitorCallback$1();
        mediaCarouselController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = mediaCarouselController$keyguardUpdateMonitorCallback$1;
        this.updateHostVisibility = new MediaCarouselController$$ExternalSyntheticLambda0();
        SceneKey sceneKey = Scenes.Communal;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE));
        Boolean bool = Boolean.TRUE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isOnGone = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, startedEagerly, bool);
        Edge.Companion companion = Edge.Companion;
        this.isGoingToDozing = FlowKt.stateIn(keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(null, KeyguardState.DOZING, 1), null), coroutineScope, startedEagerly, bool);
        dumpManager.registerNormalDumpable("MediaCarouselController", this);
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.media_carousel, (ViewGroup) new UniqueObjectHostView(context), false);
        viewGroup2.setLayoutDirection(3);
        this.mediaFrame = viewGroup2;
        MediaScrollView mediaScrollView = (MediaScrollView) viewGroup2.requireViewById(R.id.media_carousel_scroller);
        this.mediaCarousel = mediaScrollView;
        PageIndicator pageIndicator = (PageIndicator) viewGroup2.requireViewById(R.id.media_page_indicator);
        this.pageIndicator = pageIndicator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0, this, MediaCarouselController.class, "onSwipeToDismiss", "onSwipeToDismiss()V", 0);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0, this, MediaCarouselController.class, "updatePageIndicatorLocation", "updatePageIndicatorLocation()V", 0);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(1, this, MediaCarouselController.class, "updateSeekbarListening", "updateSeekbarListening(Z)V", 0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(1, this, MediaCarouselController.class, "closeGuts", "closeGuts(Z)V", 0);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(0, this, MediaCarouselController.class, "onVisibleCardChanged", "onVisibleCardChanged()V", 0);
        final MediaCarouselScrollHandler mediaCarouselScrollHandler = new MediaCarouselScrollHandler();
        mediaCarouselScrollHandler.scrollView = mediaScrollView;
        mediaCarouselScrollHandler.pageIndicator = pageIndicator;
        mediaCarouselScrollHandler.mainExecutor = delayableExecutor;
        mediaCarouselScrollHandler.dismissCallback = anonymousClass1;
        mediaCarouselScrollHandler.translationChangedListener = anonymousClass2;
        mediaCarouselScrollHandler.seekBarUpdateListener = anonymousClass3;
        mediaCarouselScrollHandler.closeGuts = anonymousClass4;
        mediaCarouselScrollHandler.falsingManager = falsingManager;
        mediaCarouselScrollHandler.onVisibleCardChanged = anonymousClass5;
        mediaCarouselScrollHandler.logger = mediaUiEventLogger;
        mediaCarouselScrollHandler.visibleStateLogger = new TraceStateLogger(14, "MediaCarouselScrollHandler#visibleToUser", false);
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler$gestureListener$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                MediaCarouselScrollHandler mediaCarouselScrollHandler2 = mediaCarouselScrollHandler;
                DelayableExecutor delayableExecutor2 = mediaCarouselScrollHandler2.mainExecutor;
                MediaScrollView mediaScrollView2 = mediaCarouselScrollHandler2.scrollView;
                if (!mediaCarouselScrollHandler2.scrollingDisabled) {
                    float f3 = f * f;
                    double d = f2;
                    if (f3 >= 0.5d * d * d && f3 >= 1000000.0f) {
                        float contentTranslation = mediaScrollView2.getContentTranslation();
                        float maxTranslation = 0.0f;
                        if (contentTranslation != 0.0f) {
                            if (Math.signum(f) == Math.signum(contentTranslation) && (!mediaCarouselScrollHandler2.falsingProtectionNeeded || !mediaCarouselScrollHandler2.falsingManager.isFalseTouch(21))) {
                                maxTranslation = mediaCarouselScrollHandler2.getMaxTranslation() * Math.signum(contentTranslation);
                                if (!mediaCarouselScrollHandler2.showsSettingsButton) {
                                    MediaCarouselScrollHandler$onFling$1 mediaCarouselScrollHandler$onFling$1 = new MediaCarouselScrollHandler$onFling$1(0);
                                    mediaCarouselScrollHandler$onFling$1.this$0 = mediaCarouselScrollHandler2;
                                    VarHandle.storeStoreFence();
                                    delayableExecutor2.executeDelayed(mediaCarouselScrollHandler$onFling$1, 100L);
                                }
                            }
                            PhysicsAnimator companion2 = PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler2);
                            companion2.spring(MediaCarouselScrollHandler.CONTENT_TRANSLATION, maxTranslation, f, MediaCarouselScrollHandlerKt.translationConfig);
                            companion2.start();
                            mediaScrollView2.animationTargetX = maxTranslation;
                            return true;
                        }
                        int scrollX = mediaScrollView2.getScrollX();
                        if (mediaScrollView2.isLayoutRtl()) {
                            ViewGroup viewGroup3 = mediaScrollView2.contentContainer;
                            if (viewGroup3 == null) {
                                viewGroup3 = null;
                            }
                            scrollX = (viewGroup3.getWidth() - mediaScrollView2.getWidth()) - scrollX;
                        }
                        int i = mediaCarouselScrollHandler2.playerWidthPlusPadding;
                        int i2 = i > 0 ? scrollX / i : 0;
                        if (!mediaScrollView2.isLayoutRtl() ? f < 0.0f : f > 0.0f) {
                            i2++;
                        }
                        View childAt = mediaCarouselScrollHandler2.mediaContent.getChildAt(Math.min(mediaCarouselScrollHandler2.mediaContent.getChildCount() - 1, Math.max(0, i2)));
                        MediaCarouselScrollHandler$onFling$2 mediaCarouselScrollHandler$onFling$2 = new MediaCarouselScrollHandler$onFling$2(0);
                        mediaCarouselScrollHandler$onFling$2.this$0 = mediaCarouselScrollHandler2;
                        mediaCarouselScrollHandler$onFling$2.$view = childAt;
                        VarHandle.storeStoreFence();
                        ((ExecutorImpl) delayableExecutor2).execute(mediaCarouselScrollHandler$onFling$2);
                        return true;
                    }
                }
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                MediaCarouselScrollHandler mediaCarouselScrollHandler2 = mediaCarouselScrollHandler;
                motionEvent.getClass();
                MediaScrollView mediaScrollView2 = mediaCarouselScrollHandler2.scrollView;
                if (mediaCarouselScrollHandler2.scrollingDisabled) {
                    return false;
                }
                float x = motionEvent2.getX() - motionEvent.getX();
                float contentTranslation = mediaScrollView2.getContentTranslation();
                if (contentTranslation == 0.0f && mediaScrollView2.canScrollHorizontally((int) (-x))) {
                    return false;
                }
                float fSignum = contentTranslation - f;
                float fAbs = Math.abs(fSignum);
                if (fAbs > mediaCarouselScrollHandler2.getMaxTranslation() && Math.signum(f) != Math.signum(contentTranslation)) {
                    if (Math.abs(contentTranslation) > mediaCarouselScrollHandler2.getMaxTranslation()) {
                        fSignum = contentTranslation - (f * 0.2f);
                    } else {
                        fSignum = Math.signum(fSignum) * (((fAbs - mediaCarouselScrollHandler2.getMaxTranslation()) * 0.2f) + mediaCarouselScrollHandler2.getMaxTranslation());
                    }
                }
                if (Math.signum(fSignum) != Math.signum(contentTranslation) && contentTranslation != 0.0f && mediaScrollView2.canScrollHorizontally(-((int) fSignum))) {
                    fSignum = 0.0f;
                }
                PhysicsAnimator companion2 = PhysicsAnimator.Companion.getInstance(mediaCarouselScrollHandler2);
                if (companion2.isRunning()) {
                    companion2.spring(MediaCarouselScrollHandler.CONTENT_TRANSLATION, fSignum, 0.0f, MediaCarouselScrollHandlerKt.translationConfig);
                    companion2.start();
                } else {
                    mediaCarouselScrollHandler2.setContentTranslation(fSignum);
                }
                mediaScrollView2.animationTargetX = fSignum;
                return true;
            }
        };
        MediaCarouselScrollHandler$touchListener$1 mediaCarouselScrollHandler$touchListener$1 = new MediaCarouselScrollHandler$touchListener$1();
        mediaCarouselScrollHandler$touchListener$1.this$0 = mediaCarouselScrollHandler;
        VarHandle.storeStoreFence();
        mediaCarouselScrollHandler.touchListener = mediaCarouselScrollHandler$touchListener$1;
        MediaCarouselScrollHandler$scrollChangedListener$1 mediaCarouselScrollHandler$scrollChangedListener$1 = new MediaCarouselScrollHandler$scrollChangedListener$1();
        mediaCarouselScrollHandler$scrollChangedListener$1.this$0 = mediaCarouselScrollHandler;
        VarHandle.storeStoreFence();
        mediaCarouselScrollHandler.scrollChangedListener = mediaCarouselScrollHandler$scrollChangedListener$1;
        mediaCarouselScrollHandler.gestureDetector = new GestureDetector(mediaScrollView.getContext(), simpleOnGestureListener);
        ViewGroup viewGroup3 = mediaScrollView.contentContainer;
        mediaCarouselScrollHandler.mediaContent = viewGroup3 == null ? null : viewGroup3;
        mediaScrollView.touchListener = mediaCarouselScrollHandler$touchListener$1;
        mediaScrollView.setOverScrollMode(2);
        mediaScrollView.setOnScrollChangeListener(mediaCarouselScrollHandler$scrollChangedListener$1);
        mediaScrollView.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (outline != null) {
                    MediaCarouselScrollHandler mediaCarouselScrollHandler2 = MediaCarouselScrollHandler.this;
                    outline.setRoundRect(0, 0, mediaCarouselScrollHandler2.carouselWidth, mediaCarouselScrollHandler2.carouselHeight, mediaCarouselScrollHandler2.cornerRadius);
                }
            }
        });
        VarHandle.storeStoreFence();
        this.mediaCarouselScrollHandler = mediaCarouselScrollHandler;
        this.carouselLocale = context.getResources().getConfiguration().getLocales().get(0);
        ?? r3 = MenuPopupWindow$$ExternalSyntheticOutline0.m(context) == 1 ? 1 : 0;
        if (r3 != this.isRtl) {
            this.isRtl = r3;
            ViewGroup viewGroup4 = viewGroup2;
            viewGroup4.setLayoutDirection(r3);
            if (mediaScrollView.isLayoutRtl()) {
                ViewGroup viewGroup5 = mediaScrollView.contentContainer;
                width = (viewGroup5 == null ? null : viewGroup5).getWidth() - mediaScrollView.getWidth();
            } else {
                width = 0;
            }
            mediaScrollView.setScrollX(width);
            viewGroup = viewGroup4;
        } else {
            viewGroup = viewGroup2;
        }
        inflateSettingsButton();
        this.mediaContent = (ViewGroup) mediaScrollView.requireViewById(R.id.media_carousel);
        configurationController.addCallback(mediaCarouselController$configListener$1);
        MediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1 mediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1 = new MediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1();
        mediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        visualStabilityProvider.temporaryListeners.remove(mediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1);
        visualStabilityProvider.allListeners.addIfAbsent(mediaCarouselController$setUpListenersAndCallbacks$visualStabilityCallback$1);
        MediaCarouselController$setUpListenersAndCallbacks$1 mediaCarouselController$setUpListenersAndCallbacks$1 = new MediaCarouselController$setUpListenersAndCallbacks$1();
        mediaCarouselController$setUpListenersAndCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        mediaDataManager.addListener(mediaCarouselController$setUpListenersAndCallbacks$1);
        MediaCarouselController$setUpListenersAndCallbacks$2 mediaCarouselController$setUpListenersAndCallbacks$2 = new MediaCarouselController$setUpListenersAndCallbacks$2();
        mediaCarouselController$setUpListenersAndCallbacks$2.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.addOnLayoutChangeListener(mediaCarouselController$setUpListenersAndCallbacks$2);
        MediaCarouselController$setUpListenersAndCallbacks$3 mediaCarouselController$setUpListenersAndCallbacks$3 = new MediaCarouselController$setUpListenersAndCallbacks$3();
        mediaCarouselController$setUpListenersAndCallbacks$3.this$0 = this;
        VarHandle.storeStoreFence();
        mediaHostStatesManager.callbacks.add(mediaCarouselController$setUpListenersAndCallbacks$3);
        keyguardUpdateMonitor.registerCallback(mediaCarouselController$keyguardUpdateMonitorCallback$1);
        RepeatWhenAttachedKt.repeatWhenAttached$default(mediaScrollView, null, new MediaCarouselController$setUpListenersAndCallbacks$4(this, null), 3);
        listenForAnyStateToGoneKeyguardTransition$frameworks__base__packages__SystemUI__android_common__SystemUI_core(coroutineScope);
        listenForLockscreenSettingChanges$frameworks__base__packages__SystemUI__android_common__SystemUI_core(coroutineScope);
        MediaCarouselController$setUpListenersAndCallbacks$5 mediaCarouselController$setUpListenersAndCallbacks$5 = new MediaCarouselController$setUpListenersAndCallbacks$5(0);
        mediaCarouselController$setUpListenersAndCallbacks$5.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(mediaCarouselController$setUpListenersAndCallbacks$5);
    }

    public static final void access$updatePlayers(MediaCarouselController mediaCarouselController, boolean z) {
        PageIndicator pageIndicator = mediaCarouselController.pageIndicator;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(mediaCarouselController.context.getColor(R.color.media_paging_indicator));
        if (!colorStateListValueOf.equals(pageIndicator.mTint)) {
            pageIndicator.mTint = colorStateListValueOf;
            int childCount = pageIndicator.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = pageIndicator.getChildAt(i);
                if (childAt instanceof ImageView) {
                    ((ImageView) childAt).setImageTintList(pageIndicator.mTint);
                }
            }
        }
        MediaCarouselController$updatePlayers$onUiExecutionEnd$1 mediaCarouselController$updatePlayers$onUiExecutionEnd$1 = new MediaCarouselController$updatePlayers$onUiExecutionEnd$1();
        mediaCarouselController$updatePlayers$onUiExecutionEnd$1.$recreateMedia = z;
        mediaCarouselController$updatePlayers$onUiExecutionEnd$1.this$0 = mediaCarouselController;
        VarHandle.storeStoreFence();
        MediaPlayerData.INSTANCE.getClass();
        Set<Map.Entry> setEntrySet = MediaPlayerData.mediaData.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(entry.getKey(), ((MediaPlayerData.MediaSortKey) entry.getValue()).data));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            MediaData mediaData = (MediaData) pair.component2();
            if (z) {
                removePlayer$default(mediaCarouselController, str, false, 4);
            }
            mediaCarouselController.addOrUpdatePlayer(str, null, mediaData, mediaCarouselController$updatePlayers$onUiExecutionEnd$1);
        }
    }

    public static void closeGuts(boolean z) {
        MediaPlayerData.INSTANCE.getClass();
        Iterator it = MediaPlayerData.mediaPlayers.values().iterator();
        while (it.hasNext()) {
            ((MediaControlPanel) it.next()).closeGuts(z);
        }
    }

    public static /* synthetic */ void removePlayer$default(MediaCarouselController mediaCarouselController, String str, boolean z, int i) {
        boolean z2 = (i & 2) != 0;
        if ((i & 4) != 0) {
            z = false;
        }
        mediaCarouselController.removePlayer(z2, str, z);
    }

    public final boolean addOrUpdatePlayer(String str, String str2, MediaData mediaData, Runnable runnable) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaCarouselController#addOrUpdatePlayer");
        }
        try {
            MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
            MediaPlayerData.moveIfExists$default(mediaPlayerData, str2, str);
            MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) MediaPlayerData.mediaData.get(str);
            MediaControlPanel mediaControlPanel = mediaSortKey != null ? (MediaControlPanel) MediaPlayerData.mediaPlayers.get(mediaSortKey) : null;
            if (mediaControlPanel == null) {
                Executor executor = this.bgExecutor;
                MediaCarouselController$addOrUpdatePlayer$1$1 mediaCarouselController$addOrUpdatePlayer$1$1 = new MediaCarouselController$addOrUpdatePlayer$1$1();
                mediaCarouselController$addOrUpdatePlayer$1$1.this$0 = this;
                mediaCarouselController$addOrUpdatePlayer$1$1.$key = str;
                mediaCarouselController$addOrUpdatePlayer$1$1.$data = mediaData;
                mediaCarouselController$addOrUpdatePlayer$1$1.$onUiExecutionEnd = runnable;
                VarHandle.storeStoreFence();
                executor.execute(mediaCarouselController$addOrUpdatePlayer$1$1);
            } else {
                mediaControlPanel.bindPlayer(mediaData, str);
                mediaPlayerData.addMediaPlayer(str, mediaData, mediaControlPanel, this.systemClock, this.debugLogger);
                if (this.visualStabilityProvider.isReorderingAllowed && !isOnLockscreen()) {
                    reorderAllPlayers();
                } else {
                    this.needsReordering = true;
                }
                updatePageIndicator$1();
                this.mediaCarouselScrollHandler.onPlayersChanged();
                this.mediaControlChipInteractor.updateMediaControlChipModelLegacy(MediaPlayerData.getFirstActiveMediaData());
                this.mediaFrame.setTag(R.id.requires_remeasuring, Boolean.TRUE);
                runnable.run();
            }
            boolean z = mediaControlPanel == null;
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return z;
        } finally {
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("keysNeedRemoval: " + this.keysNeedRemoval);
        MediaPlayerData mediaPlayerData = MediaPlayerData.INSTANCE;
        mediaPlayerData.getClass();
        printWriter.println("dataKeys: " + MediaPlayerData.mediaData.keySet());
        mediaPlayerData.getClass();
        printWriter.println("orderedPlayerSortKeys: " + MediaPlayerData.mediaPlayers.keySet());
        mediaPlayerData.getClass();
        printWriter.println("visiblePlayerSortKeys: " + MediaPlayerData.visibleMediaPlayers.values());
        printWriter.println("current size: " + this.currentCarouselWidth + " x " + this.currentCarouselHeight);
        int i = this.desiredLocation;
        StringBuilder sb = new StringBuilder("location: ");
        sb.append(i);
        printWriter.println(sb.toString());
        MediaHostState mediaHostState = this.desiredHostState;
        Float fValueOf = mediaHostState != null ? Float.valueOf(mediaHostState.getExpansion()) : null;
        MediaHostState mediaHostState2 = this.desiredHostState;
        Boolean boolValueOf = mediaHostState2 != null ? Boolean.valueOf(mediaHostState2.getShowsOnlyActiveMedia()) : null;
        MediaHostState mediaHostState3 = this.desiredHostState;
        printWriter.println("state: " + fValueOf + ", only active " + boolValueOf + ", visible " + (mediaHostState3 != null ? Boolean.valueOf(mediaHostState3.getVisible()) : null));
        mediaPlayerData.getClass();
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isSwipedAway: ", MediaPlayerData.isSwipedAway);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "allowMediaPlayerOnLockScreen: ", this.allowMediaPlayerOnLockScreen);
    }

    public final void inflateSettingsButton() {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(R.layout.media_carousel_settings_button, this.mediaFrame, false);
        View view = this.settingsButton;
        if (view != null) {
            ViewGroup viewGroup2 = this.mediaFrame;
            if (view == null) {
                view = null;
            }
            viewGroup2.removeView(view);
        }
        this.settingsButton = viewGroup;
        this.mediaFrame.addView(viewGroup != null ? viewGroup : null);
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        mediaCarouselScrollHandler.settingsButton = viewGroup;
        if (viewGroup == null) {
            viewGroup = null;
        }
        Resources resources = viewGroup.getResources();
        View view2 = mediaCarouselScrollHandler.settingsButton;
        if (view2 == null) {
            view2 = null;
        }
        mediaCarouselScrollHandler.cornerRadius = resources.getDimensionPixelSize(Utils.getThemeAttr(android.R.attr.dialogCornerRadius, view2.getContext()));
        mediaCarouselScrollHandler.updateSettingsPresentation();
        mediaCarouselScrollHandler.scrollView.invalidateOutline();
        View view3 = this.settingsButton;
        View view4 = view3 != null ? view3 : null;
        ViewOnClickListenerC07101 viewOnClickListenerC07101 = new ViewOnClickListenerC07101();
        viewOnClickListenerC07101.this$0 = this;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(viewOnClickListenerC07101);
    }

    public final boolean isOnLockscreen() {
        return !((Boolean) this.isOnGone.$$delegate_0.getValue()).booleanValue() || ((Boolean) this.isGoingToDozing.$$delegate_0.getValue()).booleanValue();
    }

    public final Job listenForAnyStateToDozingTransition$frameworks__base__packages__SystemUI__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaCarouselController$listenForAnyStateToDozingTransition$1(this, null), 7);
    }

    public final Job listenForAnyStateToGoneKeyguardTransition$frameworks__base__packages__SystemUI__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaCarouselController$listenForAnyStateToGoneKeyguardTransition$1(this, null), 7);
    }

    public final Job listenForAnyStateToLockscreenTransition$frameworks__base__packages__SystemUI__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaCarouselController$listenForAnyStateToLockscreenTransition$1(this, null), 7);
    }

    public final Job listenForLockscreenSettingChanges$frameworks__base__packages__SystemUI__android_common__SystemUI_core(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new MediaCarouselController$listenForLockscreenSettingChanges$1(this, null), 7);
    }

    public final void onCardVisibilityChanged() {
        Object obj;
        MediaDeviceManager$Entry$stop$1 mediaDeviceManager$Entry$stop$1;
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        boolean z = mediaCarouselScrollHandler.visibleToUser;
        int i = mediaCarouselScrollHandler.visibleMediaIndex;
        LogBuffer logBuffer = this.debugLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        if (z) {
            MediaPlayerData.INSTANCE.getClass();
            TreeMap treeMap = MediaPlayerData.mediaPlayers;
            if (treeMap.values().size() > i) {
                Collection collectionValues = MediaPlayerData.visibleMediaPlayers.values();
                boolean z2 = collectionValues instanceof List;
                if (z2) {
                    obj = ((List) collectionValues).get(i);
                } else {
                    CollectionsKt___CollectionsKt$$ExternalSyntheticLambda0 collectionsKt___CollectionsKt$$ExternalSyntheticLambda0 = new CollectionsKt___CollectionsKt$$ExternalSyntheticLambda0();
                    collectionsKt___CollectionsKt$$ExternalSyntheticLambda0.f$0 = i;
                    VarHandle.storeStoreFence();
                    if (!z2) {
                        if (i < 0) {
                            collectionsKt___CollectionsKt$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i));
                            throw null;
                        }
                        int i2 = 0;
                        for (Object obj2 : collectionValues) {
                            int i3 = i2 + 1;
                            if (i == i2) {
                                obj = obj2;
                            } else {
                                i2 = i3;
                            }
                        }
                        collectionsKt___CollectionsKt$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i));
                        throw null;
                    }
                    List list = (List) collectionValues;
                    if (i < 0 || i >= list.size()) {
                        collectionsKt___CollectionsKt$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i));
                        throw null;
                    }
                    obj = list.get(i);
                }
                MediaControlPanel mediaControlPanel = (MediaControlPanel) treeMap.get(obj);
                if (mediaControlPanel == null || mediaControlPanel.mMediaData.resumption || (mediaDeviceManager$Entry$stop$1 = mediaControlPanel.mOnSuggestionSpaceVisibleRunnable) == null) {
                    return;
                }
                mediaDeviceManager$Entry$stop$1.run();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Unit onDesiredLocationChanged(int i, MediaHostState mediaHostState, boolean z, long j, long j2) throws Throwable {
        long j3;
        long j4 = 4096;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaCarouselController#onDesiredLocationChanged");
        }
        Unit unit = null;
        if (mediaHostState != null) {
            try {
                if (this.desiredLocation != i) {
                    Executor executor = this.bgExecutor;
                    MediaCarouselController$onDesiredLocationChanged$1$1$1 mediaCarouselController$onDesiredLocationChanged$1$1$1 = new MediaCarouselController$onDesiredLocationChanged$1$1$1();
                    mediaCarouselController$onDesiredLocationChanged$1$1$1.this$0 = this;
                    mediaCarouselController$onDesiredLocationChanged$1$1$1.$desiredLocation = i;
                    VarHandle.storeStoreFence();
                    executor.execute(mediaCarouselController$onDesiredLocationChanged$1$1$1);
                }
                int i2 = this.desiredLocation;
                this.desiredLocation = i;
                this.desiredHostState = mediaHostState;
                boolean z2 = mediaHostState.getExpansion() > 0.0f;
                boolean z3 = this.currentlyExpanded;
                MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
                if (z3 != z2) {
                    this.currentlyExpanded = z2;
                    updateSeekbarListening(mediaCarouselScrollHandler.visibleToUser);
                }
                if (i == 4) {
                    View view = this.settingsButton;
                    ((ImageView) (view != null ? view : null).requireViewById(R.id.settings_cog)).setColorFilter(this.context.getColor(android.R.color.materialColorOnSecondary));
                } else {
                    View view2 = this.settingsButton;
                    ((ImageView) (view2 != null ? view2 : null).requireViewById(R.id.settings_cog)).setColorFilter(this.context.getColor(android.R.color.materialColorOnTertiaryFixed));
                }
                byte b = (this.currentlyExpanded || this.mediaManager.hasActiveMedia() || !mediaHostState.getShowsOnlyActiveMedia()) ? false : true;
                MediaPlayerData.INSTANCE.getClass();
                for (MediaControlPanel mediaControlPanel : MediaPlayerData.mediaPlayers.values()) {
                    if (z) {
                        MediaViewController mediaViewController = mediaControlPanel.mMediaViewController;
                        mediaViewController.animateNextStateChange = true;
                        mediaViewController.animationDuration = j;
                        j3 = j4;
                        try {
                            mediaViewController.animationDelay = j2;
                        } catch (Throwable th) {
                            th = th;
                            if (zIsTagEnabled) {
                                Trace.traceEnd(j3);
                            }
                            throw th;
                        }
                    } else {
                        j3 = j4;
                    }
                    if (b != false && mediaControlPanel.mMediaViewController.isGutsVisible) {
                        mediaControlPanel.closeGuts(!z);
                    }
                    mediaControlPanel.mMediaViewController.onLocationPreChange(mediaControlPanel.mMediaViewHolder, i, i2);
                    j4 = j3;
                }
                j3 = j4;
                mediaCarouselScrollHandler.showsSettingsButton = !mediaHostState.getShowsOnlyActiveMedia();
                mediaCarouselScrollHandler.falsingProtectionNeeded = mediaHostState.getFalsingProtectionNeeded();
                boolean visible = mediaHostState.getVisible();
                if (visible != this.playersVisible) {
                    this.playersVisible = visible;
                    if (visible) {
                        mediaCarouselScrollHandler.resetTranslation(false);
                    }
                }
                updateCarouselSize();
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                j3 = j4;
            }
        } else {
            j3 = 4096;
        }
        if (zIsTagEnabled) {
            Trace.traceEnd(j3);
        }
        return unit;
    }

    public final void onSwipeToDismiss() {
        MediaPlayerData.INSTANCE.getClass();
        MediaPlayerData.isSwipedAway = true;
        this.logger.logger.log(MediaUiEvent.DISMISS_SWIPE);
        this.mediaManager.onSwipeToDismiss();
    }

    public final MediaControlPanel removePlayer(boolean z, String str, boolean z2) {
        MediaControlPanel mediaControlPanel;
        MediaPlayerData.INSTANCE.getClass();
        MediaPlayerData.MediaSortKey mediaSortKey = (MediaPlayerData.MediaSortKey) MediaPlayerData.mediaData.remove(str);
        if (mediaSortKey != null) {
            if (z) {
                MediaPlayerData.visibleMediaPlayers.remove(str);
            }
            mediaControlPanel = (MediaControlPanel) MediaPlayerData.mediaPlayers.remove(mediaSortKey);
        } else {
            mediaControlPanel = null;
        }
        if (mediaControlPanel == null) {
            return null;
        }
        MediaViewHolder mediaViewHolder = mediaControlPanel.mMediaViewHolder;
        TransitionLayout transitionLayout = mediaViewHolder != null ? mediaViewHolder.player : null;
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        MediaScrollView mediaScrollView = mediaCarouselScrollHandler.scrollView;
        int iIndexOfChild = mediaCarouselScrollHandler.mediaContent.indexOfChild(transitionLayout);
        int i = mediaCarouselScrollHandler.visibleMediaIndex;
        boolean z3 = true;
        boolean z4 = iIndexOfChild <= i;
        if (z4) {
            mediaCarouselScrollHandler.visibleMediaIndex = Math.max(0, i - 1);
        }
        if (!mediaScrollView.isLayoutRtl() || mediaCarouselScrollHandler.visibleMediaIndex == 0) {
            z3 = z4;
        } else if (z4) {
            z3 = false;
        }
        if (z3) {
            mediaScrollView.setScrollX(Math.max(mediaScrollView.getScrollX() - mediaCarouselScrollHandler.playerWidthPlusPadding, 0));
        }
        ViewGroup viewGroup = this.mediaContent;
        MediaViewHolder mediaViewHolder2 = mediaControlPanel.mMediaViewHolder;
        viewGroup.removeView(mediaViewHolder2 != null ? mediaViewHolder2.player : null);
        mediaControlPanel.onDestroy();
        mediaCarouselScrollHandler.onPlayersChanged();
        this.mediaControlChipInteractor.updateMediaControlChipModelLegacy(MediaPlayerData.getFirstActiveMediaData());
        updatePageIndicator$1();
        if (z) {
            this.mediaManager.dismissMediaData(str, 0L, z2);
        }
        return mediaControlPanel;
    }

    public final void reorderAllPlayers() {
        this.mediaContent.removeAllViews();
        MediaPlayerData.INSTANCE.getClass();
        Iterator it = MediaPlayerData.mediaPlayers.values().iterator();
        while (it.hasNext()) {
            MediaViewHolder mediaViewHolder = ((MediaControlPanel) it.next()).mMediaViewHolder;
            if (mediaViewHolder != null) {
                this.mediaContent.addView(mediaViewHolder.player);
            }
        }
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        mediaCarouselScrollHandler.onPlayersChanged();
        MediaPlayerData.INSTANCE.getClass();
        this.mediaControlChipInteractor.updateMediaControlChipModelLegacy(MediaPlayerData.getFirstActiveMediaData());
        MediaPlayerData.visibleMediaPlayers.clear();
        for (MediaPlayerData.MediaSortKey mediaSortKey : MediaPlayerData.mediaPlayers.keySet()) {
            MediaPlayerData.visibleMediaPlayers.put(mediaSortKey.key, mediaSortKey);
        }
        if (this.isRtl && this.mediaContent.getChildCount() > 0) {
            MediaCarouselScrollHandler.scrollToPlayer$default(mediaCarouselScrollHandler, 0);
        }
        MediaPlayerData.INSTANCE.getClass();
        TreeMap treeMap = MediaPlayerData.mediaPlayers;
        if (treeMap.values().size() != this.mediaContent.getChildCount()) {
            Log.e("MediaCarouselController", MutableVectorKt$$ExternalSyntheticOutline0.m(treeMap.values().size(), this.mediaContent.getChildCount(), "Size of players list and number of views in carousel are out of sync. Players size is ", ". View count is ", "."));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setCurrentState(int r7, int r8, float r9, boolean r10) {
        /*
            r6 = this;
            int r0 = r6.currentStartLocation
            if (r7 != r0) goto L12
            int r0 = r6.currentEndLocation
            if (r8 != r0) goto L12
            float r0 = r6.currentTransitionProgress
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto L12
            if (r10 == 0) goto L11
            goto L12
        L11:
            return
        L12:
            r6.currentStartLocation = r7
            r6.currentEndLocation = r8
            r6.currentTransitionProgress = r9
            com.android.systemui.media.controls.ui.controller.MediaPlayerData r7 = com.android.systemui.media.controls.ui.controller.MediaPlayerData.INSTANCE
            r7.getClass()
            java.util.TreeMap r7 = com.android.systemui.media.controls.ui.controller.MediaPlayerData.mediaPlayers
            java.util.Collection r7 = r7.values()
            java.util.Iterator r7 = r7.iterator()
        L27:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L41
            java.lang.Object r8 = r7.next()
            com.android.systemui.media.controls.ui.controller.MediaControlPanel r8 = (com.android.systemui.media.controls.ui.controller.MediaControlPanel) r8
            com.android.systemui.media.controls.ui.controller.MediaViewController r0 = r8.mMediaViewController
            int r1 = r6.currentStartLocation
            int r2 = r6.currentEndLocation
            float r3 = r6.currentTransitionProgress
            r5 = 0
            r4 = r10
            r0.setCurrentState(r1, r2, r3, r4, r5)
            goto L27
        L41:
            com.android.systemui.media.controls.ui.controller.MediaHostStatesManager r7 = r6.mediaHostStatesManager
            java.util.Map r7 = r7.mediaHostStates
            int r8 = r6.currentEndLocation
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r7.get(r8)
            com.android.systemui.media.controls.ui.view.MediaHostState r8 = (com.android.systemui.media.controls.ui.view.MediaHostState) r8
            r9 = 1
            if (r8 == 0) goto L59
            boolean r8 = r8.getShowsOnlyActiveMedia()
            goto L5a
        L59:
            r8 = r9
        L5a:
            int r10 = r6.currentStartLocation
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r7.get(r10)
            com.android.systemui.media.controls.ui.view.MediaHostState r10 = (com.android.systemui.media.controls.ui.view.MediaHostState) r10
            if (r10 == 0) goto L6d
            boolean r10 = r10.getShowsOnlyActiveMedia()
            goto L6e
        L6d:
            r10 = r8
        L6e:
            int r0 = r6.currentStartLocation
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r7.get(r0)
            com.android.systemui.media.controls.ui.view.MediaHostState r0 = (com.android.systemui.media.controls.ui.view.MediaHostState) r0
            r1 = 0
            if (r0 == 0) goto L82
            boolean r0 = r0.getDisableScrolling()
            goto L83
        L82:
            r0 = r1
        L83:
            int r2 = r6.currentEndLocation
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r7 = r7.get(r2)
            com.android.systemui.media.controls.ui.view.MediaHostState r7 = (com.android.systemui.media.controls.ui.view.MediaHostState) r7
            if (r7 == 0) goto L95
            boolean r1 = r7.getDisableScrolling()
        L95:
            boolean r7 = r6.currentlyShowingOnlyActive
            if (r7 != r8) goto Lb0
            boolean r7 = r6.currentlyDisableScrolling
            if (r7 != r1) goto Lb0
            float r7 = r6.currentTransitionProgress
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 != 0) goto La6
            goto Lbd
        La6:
            r2 = 0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 != 0) goto Lac
            goto Lbd
        Lac:
            if (r10 != r8) goto Lb0
            if (r0 == r1) goto Lbd
        Lb0:
            r6.currentlyShowingOnlyActive = r8
            r6.currentlyDisableScrolling = r1
            com.android.systemui.media.controls.ui.view.MediaCarouselScrollHandler r7 = r6.mediaCarouselScrollHandler
            r7.resetTranslation(r9)
            boolean r8 = r6.currentlyDisableScrolling
            r7.scrollingDisabled = r8
        Lbd:
            r6.updatePageIndicatorAlpha()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.ui.controller.MediaCarouselController.setCurrentState(int, int, float, boolean):void");
    }

    public final void updateCarouselSize() {
        MeasurementInput measurementInput;
        MeasurementInput measurementInput2;
        MeasurementInput measurementInput3;
        MeasurementInput measurementInput4;
        MediaHostState mediaHostState = this.desiredHostState;
        int size = (mediaHostState == null || (measurementInput4 = mediaHostState.getMeasurementInput()) == null) ? 0 : View.MeasureSpec.getSize(measurementInput4.widthMeasureSpec);
        MediaHostState mediaHostState2 = this.desiredHostState;
        int size2 = (mediaHostState2 == null || (measurementInput3 = mediaHostState2.getMeasurementInput()) == null) ? 0 : View.MeasureSpec.getSize(measurementInput3.heightMeasureSpec);
        if ((size == this.carouselMeasureWidth || size == 0) && (size2 == this.carouselMeasureHeight || size2 == 0)) {
            return;
        }
        this.carouselMeasureWidth = size;
        this.carouselMeasureHeight = size2;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.qs_media_padding) + size;
        MediaHostState mediaHostState3 = this.desiredHostState;
        int i = (mediaHostState3 == null || (measurementInput2 = mediaHostState3.getMeasurementInput()) == null) ? 0 : measurementInput2.widthMeasureSpec;
        MediaHostState mediaHostState4 = this.desiredHostState;
        int i2 = (mediaHostState4 == null || (measurementInput = mediaHostState4.getMeasurementInput()) == null) ? 0 : measurementInput.heightMeasureSpec;
        MediaScrollView mediaScrollView = this.mediaCarousel;
        int measuredHeight = mediaScrollView.getMeasuredHeight();
        mediaScrollView.measure(i, i2);
        mediaScrollView.layout(0, 0, size, measuredHeight);
        Rect boundsOnScreen = ConvenienceExtensionsKt.getBoundsOnScreen(mediaScrollView);
        int i3 = this.desiredLocation;
        LogBuffer logBuffer = this.debugLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaCarouselCtlrLog", LogLevel.DEBUG, new MediaCarouselControllerLogger$$ExternalSyntheticLambda0(7), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = "update carousel size";
        logMessageImpl.int1 = boundsOnScreen.width();
        logMessageImpl.int2 = boundsOnScreen.height();
        logMessageImpl.long1 = i3;
        logBuffer.commit(logMessageObtain);
        ViewGroup viewGroup = this.mediaFrame;
        int measuredHeight2 = mediaScrollView.getMeasuredHeight();
        viewGroup.measure(i, i2);
        viewGroup.layout(0, 0, size, measuredHeight2);
        MediaCarouselScrollHandler mediaCarouselScrollHandler = this.mediaCarouselScrollHandler;
        mediaCarouselScrollHandler.playerWidthPlusPadding = dimensionPixelSize;
        int i4 = mediaCarouselScrollHandler.visibleMediaIndex * dimensionPixelSize;
        int i5 = mediaCarouselScrollHandler.scrollIntoCurrentMedia;
        int width = i5 > dimensionPixelSize ? (dimensionPixelSize - (i5 - dimensionPixelSize)) + i4 : i4 + i5;
        MediaScrollView mediaScrollView2 = mediaCarouselScrollHandler.scrollView;
        if (mediaScrollView2.isLayoutRtl()) {
            ViewGroup viewGroup2 = mediaScrollView2.contentContainer;
            width = ((viewGroup2 != null ? viewGroup2 : null).getWidth() - mediaScrollView2.getWidth()) - width;
        }
        mediaScrollView2.setScrollX(width);
    }

    public final void updatePageArrows() {
        MediaPlayerData.INSTANCE.getClass();
        TreeMap treeMap = MediaPlayerData.mediaPlayers;
        int size = treeMap.values().size();
        int i = 0;
        for (Object obj : treeMap.values()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
            if (size == 1 || this.currentlyDisableScrolling) {
                mediaControlPanel.setPageArrowsVisible(false);
            } else {
                mediaControlPanel.setPageArrowsVisible(true);
                if (i == 0) {
                    mediaControlPanel.mMediaViewHolder.pageLeft.setEnabled(false);
                    mediaControlPanel.mMediaViewHolder.pageRight.setEnabled(true);
                } else if (i == size - 1) {
                    mediaControlPanel.mMediaViewHolder.pageLeft.setEnabled(true);
                    mediaControlPanel.mMediaViewHolder.pageRight.setEnabled(false);
                } else {
                    mediaControlPanel.mMediaViewHolder.pageLeft.setEnabled(true);
                    mediaControlPanel.mMediaViewHolder.pageRight.setEnabled(true);
                }
            }
            mediaControlPanel.mMediaViewController.refreshState();
            i = i2;
        }
    }

    public final void updatePageIndicator$1() {
        int childCount = this.mediaContent.getChildCount();
        PageIndicator pageIndicator = this.pageIndicator;
        pageIndicator.setNumPages(childCount);
        if (childCount == 1) {
            pageIndicator.setLocation(0.0f);
        }
        updatePageIndicatorAlpha();
        if (!this.needsReordering || childCount == 1) {
            updatePageArrows();
        }
    }

    public final void updatePageIndicatorAlpha() {
        Map map = this.mediaHostStatesManager.mediaHostStates;
        MediaHostState mediaHostState = (MediaHostState) map.get(Integer.valueOf(this.currentEndLocation));
        boolean visible = mediaHostState != null ? mediaHostState.getVisible() : false;
        MediaHostState mediaHostState2 = (MediaHostState) map.get(Integer.valueOf(this.currentStartLocation));
        boolean visible2 = mediaHostState2 != null ? mediaHostState2.getVisible() : false;
        float fLerp = 1.0f;
        float f = visible2 ? 1.0f : 0.0f;
        MediaHostState mediaHostState3 = (MediaHostState) map.get(Integer.valueOf(this.currentEndLocation));
        float squishFraction = mediaHostState3 != null ? mediaHostState3.getSquishFraction() : 1.0f;
        float f2 = visible ? 1.0f : 0.0f;
        PageIndicator pageIndicator = this.pageIndicator;
        float translationY = (pageIndicator.getTranslationY() + pageIndicator.getHeight()) / this.mediaCarousel.getMeasuredHeight();
        float interpolation = TRANSFORM_BEZIER.getInterpolation(MathUtils.constrain((squishFraction - translationY) / (1.0f - translationY), 0.0f, 1.0f)) * f2;
        if (!visible || !visible2) {
            float f3 = this.currentTransitionProgress;
            if (!visible) {
                f3 = 1.0f - f3;
            }
            fLerp = MathUtils.lerp(f, interpolation, MathUtils.constrain(MathUtils.map(0.95f, 1.0f, 0.0f, 1.0f, f3), 0.0f, 1.0f));
        }
        pageIndicator.setAlpha(fLerp);
    }

    public final void updatePageIndicatorLocation() {
        int width;
        int width2;
        boolean z = this.isRtl;
        PageIndicator pageIndicator = this.pageIndicator;
        if (z) {
            width = pageIndicator.getWidth();
            width2 = this.currentCarouselWidth;
        } else {
            width = this.currentCarouselWidth;
            width2 = pageIndicator.getWidth();
        }
        pageIndicator.setTranslationX(((width - width2) / 2.0f) + this.mediaCarouselScrollHandler.contentTranslation);
        pageIndicator.setTranslationY((this.mediaCarousel.getMeasuredHeight() - pageIndicator.getHeight()) - ((ViewGroup.MarginLayoutParams) pageIndicator.getLayoutParams()).bottomMargin);
    }

    public final void updateSeekbarListening(boolean z) {
        MediaPlayerData.INSTANCE.getClass();
        for (MediaControlPanel mediaControlPanel : MediaPlayerData.mediaPlayers.values()) {
            boolean z2 = z && this.currentlyExpanded;
            SeekBarViewModel seekBarViewModel = mediaControlPanel.mSeekBarViewModel;
            RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel.bgExecutor;
            SeekBarViewModel$listening$1 seekBarViewModel$listening$1 = new SeekBarViewModel$listening$1();
            seekBarViewModel$listening$1.this$0 = seekBarViewModel;
            seekBarViewModel$listening$1.$value = z2;
            VarHandle.storeStoreFence();
            repeatableExecutorImpl.execute(seekBarViewModel$listening$1);
        }
    }

    public static /* synthetic */ void getCurrentEndLocation$annotations() {
    }

    public static /* synthetic */ void getCurrentlyExpanded$annotations() {
    }

    public static /* synthetic */ void getMediaCarousel$annotations() {
    }

    public static /* synthetic */ void getPageIndicator$annotations() {
    }

    public static /* synthetic */ void getSettingsButton$annotations() {
    }
}
