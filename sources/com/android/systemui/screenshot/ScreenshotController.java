package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.StatusBarManager;
import android.app.assist.AssistContent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.ScrollCaptureResponse;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import android.window.WindowContext;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.screenshot.AnnouncementResolver;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ScreenshotActionsController;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$2;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getPreviewAnimator$3;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.systemui.util.Assert;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController implements ScreenshotHandler {
    public static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE = new DesktopExperienceFlags.DesktopExperienceFlag(ScreenshotController$Companion$SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE$1.INSTANCE, true, "com.android.systemui.screenshot_multidisplay_focus_change");
    public ActionExecutor actionExecutor;
    public ActionIntentCreator actionIntentCreator;
    public ScreenshotActionsController actionsController;
    public AnnouncementResolver announcementResolver;
    public AssistContentRequester assistContentRequester;
    public ExecutorService bgExecutor;
    public BroadcastDispatcher broadcastDispatcher;
    public BroadcastSender broadcastSender;
    public InterestingConfigChanges configChanges;
    public WindowContext context;
    public AnonymousClass3 copyBroadcastReceiver;
    public List currentRequestCallbacks;
    public Display display;
    public ImageCaptureImpl imageCapture;
    public ImageExporter imageExporter;
    public Executor mainExecutor;
    public MessageContainerController messageContainerController;
    public ScreenshotNotificationsController notificationController;
    public String packageLabel;
    public PackageManager packageManager;
    public String packageName;
    public Animator screenshotAnimation;
    public TimeoutHandler screenshotHandler;
    public ScreenshotSoundControllerImpl screenshotSoundController;
    public ScrollCaptureExecutor scrollCaptureExecutor;
    public StatusBarManager statusBarManager;
    public UiEventLogger uiEventLogger;
    public UserManager userManager;
    public ScreenshotShelfViewProxy viewProxy;
    public ScreenshotWindow window;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ScreenshotController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.viewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_INTERACTION_TIMEOUT, null);
                    break;
                case 1:
                    ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0.viewProxy;
                    ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
                    screenshotViewModel._scrollableRect.setValue(null);
                    screenshotViewModel._scrollingScrim.setValue(null);
                    ScreenshotAnimationController screenshotAnimationController = screenshotShelfViewProxy.animationController;
                    SpringAnimation springAnimation = screenshotAnimationController.dismissalSpring;
                    if (springAnimation != null) {
                        springAnimation.cancel();
                    }
                    Animator animator = screenshotAnimationController.animator;
                    if (animator != null) {
                        animator.cancel();
                    }
                    Iterator it = screenshotAnimationController.fadeUI.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setAlpha(1.0f);
                    }
                    screenshotAnimationController.screenshotPreview.setAlpha(1.0f);
                    ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = screenshotShelfViewProxy.callbacks;
                    if (screenshotController$reloadAssets$1 != null) {
                        screenshotController$reloadAssets$1.this$0.screenshotHandler.resetTimeout();
                    }
                    break;
                default:
                    Toast.makeText((Context) this.this$0.context, R.string.screenshot_saved_title, 0).show();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ UUID $requestId;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ ScreenshotController this$0;

        /* JADX WARN: Type inference failed for: r6v11, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            DefaultScreenshotActionsProvider defaultScreenshotActionsProvider;
            ImageExporter.Result result = (ImageExporter.Result) obj;
            Uri uri = result.uri;
            if (uri != null) {
                UserHandle userHandle = this.$screenshot.userHandle;
                long j = result.timestamp;
                ScreenshotSavedResult screenshotSavedResult = new ScreenshotSavedResult();
                screenshotSavedResult.uri = uri;
                screenshotSavedResult.user = userHandle;
                screenshotSavedResult.imageTime = j;
                screenshotSavedResult.subject = String.format("Screenshot (%s)", Arrays.copyOf(new Object[]{DateFormat.getDateTimeInstance().format(new Date(j))}, 1));
                VarHandle.storeStoreFence();
                ScreenshotActionsController screenshotActionsController = this.this$0.actionsController;
                UUID uuid = this.$requestId;
                if (!uuid.equals(screenshotActionsController.currentScreenshotId) || (defaultScreenshotActionsProvider = (DefaultScreenshotActionsProvider) screenshotActionsController.actionProviders.get(uuid)) == null) {
                    return;
                }
                if (defaultScreenshotActionsProvider.result != null) {
                    Log.e("ScreenshotActionsPrvdr", "Got a second completed screenshot for existing request!");
                    return;
                }
                defaultScreenshotActionsProvider.result = screenshotSavedResult;
                ?? r6 = defaultScreenshotActionsProvider.pendingAction;
                if (r6 != 0) {
                    BuildersKt.launch$default(defaultScreenshotActionsProvider.applicationScope, null, null, new DefaultScreenshotActionsProvider$setCompletedScreenshot$1$1(r6, screenshotSavedResult, null), 3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C07503 implements AssistContentRequester.Callback {
        public /* synthetic */ UUID $requestId;
        public /* synthetic */ ScreenshotController this$0;

        @Override // com.android.systemui.screenshot.AssistContentRequester.Callback
        public final void onAssistContentAvailable(AssistContent assistContent) {
            DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = (DefaultScreenshotActionsProvider) this.this$0.actionsController.actionProviders.get(this.$requestId);
            if (defaultScreenshotActionsProvider != null) {
                defaultScreenshotActionsProvider.webUri = assistContent != null ? assistContent.getWebUri() : null;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ Ref$ObjectRef $bounds;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ boolean $showFlash;
        public /* synthetic */ ScreenshotController this$0;

        /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$handleScreenshot$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ ScreenshotData $screenshot;
            public /* synthetic */ ScreenshotController this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        MessageContainerController messageContainerController = this.this$0.messageContainerController;
                        CoroutineTracingKt.launchTraced$default(messageContainerController.mainScope, null, null, null, new MessageContainerController$onScreenshotTaken$1(messageContainerController, this.$screenshot, null), 7);
                        break;
                    default:
                        AnnouncementResolver announcementResolver = this.this$0.announcementResolver;
                        int identifier = this.$screenshot.userHandle.getIdentifier();
                        ScreenshotController screenshotController = this.this$0;
                        ScreenshotController$saveScreenshotAndToast$1 screenshotController$saveScreenshotAndToast$1 = new ScreenshotController$saveScreenshotAndToast$1(1);
                        screenshotController$saveScreenshotAndToast$1.this$0 = screenshotController;
                        VarHandle.storeStoreFence();
                        CoroutineTracingKt.launchTraced$default(announcementResolver.mainScope, null, null, null, new AnnouncementResolver.AnonymousClass2(screenshotController$saveScreenshotAndToast$1, announcementResolver, identifier, null), 7);
                        break;
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            AnimatorSet animatorSet;
            int i2;
            AnimatorSet animatorSet2;
            ScreenshotController screenshotController = this.this$0;
            Rect rect = (Rect) this.$bounds.element;
            boolean z = this.$showFlash;
            ScreenshotData screenshotData = this.$screenshot;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = screenshotController;
            anonymousClass1.$screenshot = screenshotData;
            VarHandle.storeStoreFence();
            Animator animator = screenshotController.screenshotAnimation;
            if (animator != null && animator.isRunning()) {
                animator.cancel();
            }
            ScreenshotShelfViewProxy screenshotShelfViewProxy = screenshotController.viewProxy;
            ScreenshotAnimationController screenshotAnimationController = screenshotShelfViewProxy.animationController;
            ScreenshotShelfViewProxy$$ExternalSyntheticLambda1 screenshotShelfViewProxy$$ExternalSyntheticLambda1 = new ScreenshotShelfViewProxy$$ExternalSyntheticLambda1(2);
            screenshotShelfViewProxy$$ExternalSyntheticLambda1.f$0 = screenshotShelfViewProxy;
            VarHandle.storeStoreFence();
            screenshotAnimationController.getClass();
            AnimatorSet animatorSet3 = new AnimatorSet();
            ScreenshotShelfView screenshotShelfView = screenshotAnimationController.view;
            screenshotShelfView.setAlpha(1.0f);
            screenshotShelfView.setTranslationX(0.0f);
            Rect rect2 = new Rect();
            screenshotAnimationController.screenshotPreview.getHitRect(rect2);
            if (rect2.width() == 0 || rect2.height() == 0) {
                i = 0;
                animatorSet = animatorSet3;
                i2 = 1;
                Log.wtf("ScreenshotAnimationController", "screenshot preview target rect was empty, skipping animation");
                animatorSet2 = new AnimatorSet();
                ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(5);
                screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                animatorSet2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1);
            } else {
                i2 = 1;
                float fWidth = rect.width() / rect2.width();
                i = 0;
                float fHeight = rect.height() / rect2.height();
                PointF pointF = new PointF(rect.exactCenterX(), rect.exactCenterY());
                PointF pointF2 = new PointF(rect2.exactCenterX(), rect2.exactCenterY());
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(pointF.y, pointF2.y);
                animatorSet = animatorSet3;
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setInterpolator(screenshotAnimationController.fastOutSlowIn);
                ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(4);
                screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(234L);
                valueAnimatorOfFloat2.setInterpolator(screenshotAnimationController.fastOutSlowIn);
                ScreenshotAnimationController$getPreviewAnimator$3 screenshotAnimationController$getPreviewAnimator$3 = new ScreenshotAnimationController$getPreviewAnimator$3();
                screenshotAnimationController$getPreviewAnimator$3.this$0 = screenshotAnimationController;
                screenshotAnimationController$getPreviewAnimator$3.$startXScale = fWidth;
                screenshotAnimationController$getPreviewAnimator$3.$startYScale = fHeight;
                screenshotAnimationController$getPreviewAnimator$3.$startPos = pointF;
                screenshotAnimationController$getPreviewAnimator$3.$endPos = pointF2;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat2.addUpdateListener(screenshotAnimationController$getPreviewAnimator$3);
                animatorSet2 = new AnimatorSet();
                animatorSet2.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
                ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1 screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1();
                screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1.this$0 = screenshotAnimationController;
                screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1.$endPos$inlined = pointF2;
                VarHandle.storeStoreFence();
                animatorSet2.addListener(screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1);
                ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(6);
                screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                animatorSet2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12);
            }
            if (z) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(screenshotAnimationController.flashView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(133L);
                objectAnimatorOfFloat.setInterpolator(screenshotAnimationController.fastOutSlowIn);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(screenshotAnimationController.flashView, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(screenshotAnimationController.fastOutSlowIn);
                ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(2);
                screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13);
                ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i);
                screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                objectAnimatorOfFloat2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14);
                animatorSet.play(objectAnimatorOfFloat2).after(objectAnimatorOfFloat);
                animatorSet.play(animatorSet2).with(objectAnimatorOfFloat2);
                ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(3);
                screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15.this$0 = screenshotAnimationController;
                VarHandle.storeStoreFence();
                animatorSet.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15);
            }
            float height = screenshotShelfView.getHeight() - screenshotAnimationController.actionContainer.getTop();
            float[] fArr = new float[2];
            fArr[0] = height;
            fArr[i2] = 0.0f;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat3.setDuration(500L);
            valueAnimatorOfFloat3.setInterpolator(screenshotAnimationController.fastOutSlowIn);
            ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$12 = new ScreenshotAnimationController$getActionsAnimator$1(0);
            screenshotAnimationController$getActionsAnimator$12.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(screenshotAnimationController$getActionsAnimator$12);
            screenshotAnimationController.actionContainer.setTranslationY(height);
            animatorSet.play(valueAnimatorOfFloat3).with(animatorSet2);
            int i3 = i2;
            float[] fArr2 = new float[i3];
            fArr2[0] = 0.0f;
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fArr2);
            valueAnimatorOfFloat4.setDuration(0L);
            valueAnimatorOfFloat4.setStartDelay(200L);
            ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(i3);
            screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1.$onTransitionEnd$inlined = screenshotShelfViewProxy$$ExternalSyntheticLambda1;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat4.addListener(screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1);
            animatorSet.play(valueAnimatorOfFloat4).with(valueAnimatorOfFloat3);
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
            ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$13 = new ScreenshotAnimationController$getActionsAnimator$1(3);
            screenshotAnimationController$getActionsAnimator$13.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat5.addUpdateListener(screenshotAnimationController$getActionsAnimator$13);
            animatorSet.play(valueAnimatorOfFloat5).after(animatorSet2);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(4);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16);
            int i4 = 1;
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i4);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17.this$0 = screenshotAnimationController;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17);
            screenshotAnimationController.animator = animatorSet;
            ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(2);
            screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1.this$0 = screenshotShelfViewProxy;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1);
            ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12 = new ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(i4);
            screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12.this$0 = screenshotShelfViewProxy;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$12);
            ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 = new ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1();
            screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1.$onAnimationComplete$inlined = anonymousClass1;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1);
            ScreenshotSoundControllerImpl screenshotSoundControllerImpl = screenshotController.screenshotSoundController;
            CoroutineTracingKt.launchTraced$default(screenshotSoundControllerImpl.coroutineScope, null, null, null, new ScreenshotSoundControllerImpl$playScreenshotSoundAsync$1(screenshotSoundControllerImpl, null), 7);
            animatorSet.start();
            screenshotController.screenshotAnimation = animatorSet;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$saveScreenshotInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07511 implements Runnable {
        public /* synthetic */ TakeScreenshotExecutorImpl$sam$java_util_function_Consumer$0 $finisher;
        public /* synthetic */ CallbackToFutureAdapter.SafeFuture $future;
        public /* synthetic */ Consumer $onResult;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ ScreenshotController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ImageExporter.Result result = (ImageExporter.Result) this.$future.get();
                DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ScreenshotController.SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE;
                Log.d("Screenshot", "Saved screenshot: " + result);
                ScreenshotController.access$logScreenshotResultStatus(this.this$0, result.uri, this.$screenshot.userHandle);
                this.$onResult.accept(result);
                this.$finisher.accept(result.uri);
            } catch (Exception e) {
                DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag2 = ScreenshotController.SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE;
                Log.d("Screenshot", "Failed to store screenshot", e);
                this.$finisher.accept(null);
            }
        }
    }

    public static final void access$logScreenshotResultStatus(ScreenshotController screenshotController, Uri uri, UserHandle userHandle) {
        if (uri == null) {
            screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_NOT_SAVED, 0, screenshotController.packageName);
            screenshotController.notificationController.notifyScreenshotError(R.string.screenshot_failed_to_save_text);
        } else {
            screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED, 0, screenshotController.packageName);
            if (screenshotController.userManager.isManagedProfile(userHandle.getIdentifier())) {
                screenshotController.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED_TO_WORK_PROFILE, 0, screenshotController.packageName);
            }
        }
    }

    public static final void access$requestScrollCapture(ScreenshotController screenshotController, UUID uuid, UserHandle userHandle) {
        ScrollCaptureExecutor scrollCaptureExecutor = screenshotController.scrollCaptureExecutor;
        int displayId = screenshotController.display.getDisplayId();
        IBinder windowToken = screenshotController.window.window.getDecorView().getWindowToken();
        ScreenshotController$$ExternalSyntheticLambda1 screenshotController$$ExternalSyntheticLambda1 = new ScreenshotController$$ExternalSyntheticLambda1();
        screenshotController$$ExternalSyntheticLambda1.f$0 = screenshotController;
        screenshotController$$ExternalSyntheticLambda1.f$1 = uuid;
        screenshotController$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        ScrollCaptureClient scrollCaptureClient = scrollCaptureExecutor.scrollCaptureClient;
        if (scrollCaptureExecutor.isLowRamDevice) {
            Log.d("ScrollCaptureExecutor", "Long screenshots not supported on this device");
            return;
        }
        scrollCaptureClient.mHostWindowToken = windowToken;
        CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureExecutor.lastScrollCaptureRequest;
        int i = 1;
        if (safeFuture != null) {
            safeFuture.cancel(true);
        }
        ScrollCaptureClient$$ExternalSyntheticLambda1 scrollCaptureClient$$ExternalSyntheticLambda1 = new ScrollCaptureClient$$ExternalSyntheticLambda1();
        scrollCaptureClient$$ExternalSyntheticLambda1.f$0 = scrollCaptureClient;
        scrollCaptureClient$$ExternalSyntheticLambda1.f$1 = displayId;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$$ExternalSyntheticLambda1);
        ScrollCaptureExecutor$executeBatchScrollCapture$2 scrollCaptureExecutor$executeBatchScrollCapture$2 = new ScrollCaptureExecutor$executeBatchScrollCapture$2(i);
        scrollCaptureExecutor$executeBatchScrollCapture$2.this$0 = scrollCaptureExecutor;
        scrollCaptureExecutor$executeBatchScrollCapture$2.$longScreenshot = future;
        scrollCaptureExecutor$executeBatchScrollCapture$2.$onCaptureComplete = screenshotController$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        future.delegate.addListener(scrollCaptureExecutor$executeBatchScrollCapture$2, scrollCaptureExecutor.mainExecutor);
        scrollCaptureExecutor.lastScrollCaptureRequest = future;
    }

    public final void finishDismiss() {
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.viewProxy;
        Log.d("Screenshot", "finishDismiss");
        this.actionsController.currentScreenshotId = null;
        ScrollCaptureExecutor scrollCaptureExecutor = this.scrollCaptureExecutor;
        CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureExecutor.lastScrollCaptureRequest;
        if (safeFuture != null) {
            safeFuture.cancel(true);
        }
        scrollCaptureExecutor.lastScrollCaptureRequest = null;
        ScrollCaptureResponse scrollCaptureResponse = scrollCaptureExecutor.lastScrollCaptureResponse;
        if (scrollCaptureResponse != null) {
            scrollCaptureResponse.close();
        }
        scrollCaptureExecutor.lastScrollCaptureResponse = null;
        CallbackToFutureAdapter.SafeFuture safeFuture2 = scrollCaptureExecutor.longScreenshotFuture;
        if (safeFuture2 != null) {
            safeFuture2.cancel(true);
        }
        Iterator it = this.currentRequestCallbacks.iterator();
        while (it.hasNext()) {
            ((TakeScreenshotService.RequestCallback) it.next()).onFinish();
        }
        this.currentRequestCallbacks.clear();
        screenshotShelfViewProxy.reset();
        this.window.removeWindow();
        screenshotShelfViewProxy.stopInputListening();
        this.screenshotHandler.removeMessages(2);
    }

    @Override // com.android.systemui.screenshot.ScreenshotHandler
    public final void handleScreenshot(ScreenshotData screenshotData, TakeScreenshotExecutorImpl$sam$java_util_function_Consumer$0 takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0, TakeScreenshotService.RequestCallback requestCallback) {
        Object objCreateFailure;
        boolean z;
        int i = screenshotData.type;
        ScreenshotActionsController screenshotActionsController = this.actionsController;
        ScrollCaptureExecutor scrollCaptureExecutor = this.scrollCaptureExecutor;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.viewProxy;
        ScreenshotWindow screenshotWindow = this.window;
        Assert.isMainThread();
        this.screenshotHandler.resetTimeout();
        int i2 = 0;
        try {
            objCreateFailure = this.packageManager.getApplicationInfo(screenshotData.getPackageNameString(), 0).loadLabel(this.packageManager).toString();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        if (objCreateFailure instanceof Result.Failure) {
            objCreateFailure = "";
        }
        String str = (String) objCreateFailure;
        this.packageLabel = str;
        scrollCaptureExecutor.longScreenshotHolder.mForegroundAppName = str;
        int i3 = 1;
        if (i == 2) {
            UserHandle userHandleMyUserHandle = Process.myUserHandle();
            WindowContext windowContext = this.context;
            Bitmap bitmapCaptureDisplay = this.imageCapture.captureDisplay(this.display.getDisplayId(), null);
            ScrollCaptureController.BitmapScreenshot bitmapScreenshot = new ScrollCaptureController.BitmapScreenshot(null, null);
            bitmapScreenshot.mBitmap = bitmapCaptureDisplay;
            bitmapScreenshot.mBitmapDrawable = new BitmapDrawable(windowContext.getResources(), bitmapCaptureDisplay);
            VarHandle.storeStoreFence();
            ScreenshotController$executeBatchScrollCapture$1 screenshotController$executeBatchScrollCapture$1 = new ScreenshotController$executeBatchScrollCapture$1(i3);
            screenshotController$executeBatchScrollCapture$1.this$0 = this;
            screenshotController$executeBatchScrollCapture$1.$owner = userHandleMyUserHandle;
            VarHandle.storeStoreFence();
            scrollCaptureExecutor.lastScrollCaptureResponse = null;
            CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureExecutor.longScreenshotFuture;
            if (safeFuture != null) {
                safeFuture.cancel(true);
            }
            Executor executor = scrollCaptureExecutor.mainExecutor;
            ScrollCaptureExecutor$executeBatchScrollCapture$2 scrollCaptureExecutor$executeBatchScrollCapture$2 = new ScrollCaptureExecutor$executeBatchScrollCapture$2(i2);
            scrollCaptureExecutor$executeBatchScrollCapture$2.this$0 = scrollCaptureExecutor;
            scrollCaptureExecutor$executeBatchScrollCapture$2.$longScreenshot = bitmapScreenshot;
            scrollCaptureExecutor$executeBatchScrollCapture$2.$onCaptureComplete = screenshotController$executeBatchScrollCapture$1;
            VarHandle.storeStoreFence();
            executor.execute(scrollCaptureExecutor$executeBatchScrollCapture$2);
            takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0.accept(null);
            return;
        }
        Bitmap bitmap = screenshotData.bitmap;
        if (bitmap == null) {
            Log.e("Screenshot", "handleScreenshot: Screenshot bitmap was null");
            this.notificationController.notifyScreenshotError(R.string.screenshot_failed_to_capture_text);
            requestCallback.reportError();
            return;
        }
        String str2 = this.packageName;
        this.packageName = screenshotData.getPackageNameString();
        if (Settings.Secure.getInt(this.context.createContextAsUser(Process.myUserHandle(), 0).getContentResolver(), "user_setup_complete", 0) != 1) {
            Log.w("Screenshot", "User setup not complete, displaying toast only");
            ScreenshotSoundControllerImpl screenshotSoundControllerImpl = this.screenshotSoundController;
            CoroutineTracingKt.launchTraced$default(screenshotSoundControllerImpl.coroutineScope, null, null, null, new ScreenshotSoundControllerImpl$playScreenshotSoundAsync$1(screenshotSoundControllerImpl, null), 7);
            UUID uuidRandomUUID = UUID.randomUUID();
            ScreenshotController$saveScreenshotAndToast$1 screenshotController$saveScreenshotAndToast$1 = new ScreenshotController$saveScreenshotAndToast$1(0);
            screenshotController$saveScreenshotAndToast$1.this$0 = this;
            VarHandle.storeStoreFence();
            saveScreenshotInBackground(screenshotData, uuidRandomUUID, takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0, screenshotController$saveScreenshotAndToast$1);
            requestCallback.onFinish();
            return;
        }
        this.currentRequestCallbacks.add(requestCallback);
        this.broadcastSender.sendBroadcast(new Intent("com.android.systemui.SCREENSHOT"));
        int i4 = this.context.getResources().getConfiguration().orientation;
        bitmap.setHasAlpha(false);
        bitmap.prepareToDraw();
        AnonymousClass4.AnonymousClass1 anonymousClass1 = new AnonymousClass4.AnonymousClass1(i3);
        anonymousClass1.this$0 = this;
        anonymousClass1.$screenshot = screenshotData;
        VarHandle.storeStoreFence();
        screenshotWindow.whenWindowAttached(anonymousClass1);
        screenshotShelfViewProxy.reset();
        ScreenshotShelfView screenshotShelfView = screenshotShelfViewProxy.view;
        if (screenshotShelfView.isAttachedToWindow() && !screenshotShelfViewProxy.isDismissing) {
            this.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_REENTERED, 0, str2);
        }
        screenshotShelfViewProxy.packageName = this.packageName;
        screenshotActionsController.getClass();
        UUID uuidRandomUUID2 = UUID.randomUUID();
        screenshotActionsController.currentScreenshotId = uuidRandomUUID2;
        Map map = screenshotActionsController.actionProviders;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass169 anonymousClass169 = screenshotActionsController.actionsProviderFactory;
        uuidRandomUUID2.getClass();
        ActionExecutor actionExecutor = screenshotActionsController.actionExecutor;
        ScreenshotActionsController.ActionsCallback actionsCallback = new ScreenshotActionsController.ActionsCallback();
        actionsCallback.this$0 = screenshotActionsController;
        actionsCallback.screenshotId = uuidRandomUUID2;
        VarHandle.storeStoreFence();
        map.put(uuidRandomUUID2, anonymousClass169.create(uuidRandomUUID2, screenshotData, actionExecutor, actionsCallback));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$screenshot = screenshotData;
        anonymousClass2.this$0 = this;
        anonymousClass2.$requestId = uuidRandomUUID2;
        VarHandle.storeStoreFence();
        saveScreenshotInBackground(screenshotData, uuidRandomUUID2, takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0, anonymousClass2);
        int i5 = screenshotData.taskId;
        if (i5 >= 0) {
            AssistContentRequester assistContentRequester = this.assistContentRequester;
            C07503 c07503 = new C07503();
            c07503.this$0 = this;
            c07503.$requestId = uuidRandomUUID2;
            VarHandle.storeStoreFence();
            Executor executor2 = assistContentRequester.mSystemInteractionExecutor;
            AssistContentRequester$$ExternalSyntheticLambda0 assistContentRequester$$ExternalSyntheticLambda0 = new AssistContentRequester$$ExternalSyntheticLambda0();
            assistContentRequester$$ExternalSyntheticLambda0.f$0 = assistContentRequester;
            assistContentRequester$$ExternalSyntheticLambda0.f$1 = c07503;
            assistContentRequester$$ExternalSyntheticLambda0.f$2 = i5;
            VarHandle.storeStoreFence();
            executor2.execute(assistContentRequester$$ExternalSyntheticLambda0);
        } else {
            DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = (DefaultScreenshotActionsProvider) screenshotActionsController.actionProviders.get(uuidRandomUUID2);
            if (defaultScreenshotActionsProvider != null) {
                defaultScreenshotActionsProvider.webUri = null;
            }
        }
        screenshotWindow.setFocusable(true);
        screenshotShelfView.requestFocus();
        UserHandle userHandle = screenshotData.userHandle;
        ScreenshotController$enqueueScrollCaptureRequest$1 screenshotController$enqueueScrollCaptureRequest$1 = new ScreenshotController$enqueueScrollCaptureRequest$1(0);
        screenshotController$enqueueScrollCaptureRequest$1.this$0 = this;
        screenshotController$enqueueScrollCaptureRequest$1.$requestId = uuidRandomUUID2;
        screenshotController$enqueueScrollCaptureRequest$1.$owner = userHandle;
        VarHandle.storeStoreFence();
        screenshotWindow.whenWindowAttached(screenshotController$enqueueScrollCaptureRequest$1);
        screenshotWindow.attachWindow();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Rect rect = screenshotData.originalScreenBounds;
        if (rect == null) {
            rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        ref$ObjectRef.element = rect;
        if (i == 3) {
            Insets insets = screenshotData.originalInsets;
            if (screenshotData.originalScreenBounds != null) {
                int width = (bitmap.getWidth() - insets.left) - insets.right;
                if ((bitmap.getHeight() - insets.top) - insets.bottom != 0 && width != 0 && bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && Math.abs((width / r9) - (r5.width() / r5.height())) < 0.10000000149011612d) {
                    z = false;
                }
            }
            ref$ObjectRef.element = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            z = true;
        } else {
            z = true;
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.$bounds = ref$ObjectRef;
        anonymousClass4.$showFlash = z;
        anonymousClass4.$screenshot = screenshotData;
        VarHandle.storeStoreFence();
        ViewTreeObserver viewTreeObserver = screenshotShelfView.getViewTreeObserver();
        ScreenshotShelfViewProxy$prepareEntranceAnimation$1 screenshotShelfViewProxy$prepareEntranceAnimation$1 = new ScreenshotShelfViewProxy$prepareEntranceAnimation$1();
        screenshotShelfViewProxy$prepareEntranceAnimation$1.this$0 = screenshotShelfViewProxy;
        screenshotShelfViewProxy$prepareEntranceAnimation$1.$runnable = anonymousClass4;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(screenshotShelfViewProxy$prepareEntranceAnimation$1);
        ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
        screenshotViewModel._preview.setValue(screenshotData.bitmap);
        Drawable drawable = AppCompatResources.getDrawable(R.drawable.overlay_badge_background, screenshotShelfViewProxy.context);
        UserHandle userHandle2 = screenshotData.userHandle;
        if (drawable == null || userHandle2 == null) {
            return;
        }
        screenshotViewModel._badge.setValue(screenshotShelfViewProxy.context.getPackageManager().getUserBadgedIcon(drawable, userHandle2));
    }

    public final void onDestroy() {
        this.window.removeWindow();
        this.viewProxy.stopInputListening();
        ScreenshotSoundControllerImpl screenshotSoundControllerImpl = this.screenshotSoundController;
        CoroutineTracingKt.launchTraced$default(screenshotSoundControllerImpl.coroutineScope, null, null, null, new ScreenshotSoundControllerImpl$releaseScreenshotSoundAsync$1(screenshotSoundControllerImpl, null), 7);
        this.broadcastDispatcher.unregisterReceiver(this.copyBroadcastReceiver);
        this.context.release();
        this.bgExecutor.shutdown();
        this.screenshotHandler.removeMessages(2);
    }

    public final void saveScreenshotInBackground(ScreenshotData screenshotData, UUID uuid, TakeScreenshotExecutorImpl$sam$java_util_function_Consumer$0 takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0, Consumer consumer) {
        CallbackToFutureAdapter.SafeFuture safeFutureExport = this.imageExporter.export(this.bgExecutor, uuid, screenshotData.bitmap, screenshotData.userHandle, this.display.getDisplayId(), this.packageLabel);
        RunnableC07511 runnableC07511 = new RunnableC07511();
        runnableC07511.$future = safeFutureExport;
        runnableC07511.this$0 = this;
        runnableC07511.$screenshot = screenshotData;
        runnableC07511.$onResult = consumer;
        runnableC07511.$finisher = takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0;
        VarHandle.storeStoreFence();
        safeFutureExport.delegate.addListener(runnableC07511, this.mainExecutor);
    }
}
