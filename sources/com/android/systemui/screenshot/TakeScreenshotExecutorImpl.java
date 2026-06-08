package com.android.systemui.screenshot;

import android.hardware.display.DisplayManager;
import android.view.Display;
import android.window.DesktopExperienceFlags;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.screenshot.ScreenshotNotificationsController;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.systemui.screenshot.policy.PolicyRequestProcessor;
import com.android.systemui.screenshot.proxy.ScreenshotProxyClient;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TakeScreenshotExecutorImpl implements TakeScreenshotExecutor {
    public static final List ALLOWED_DISPLAY_TYPES = Arrays.asList(2, 1, 4, 3);
    public static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE = new DesktopExperienceFlags.DesktopExperienceFlag(TakeScreenshotExecutorImpl$Companion$SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE$1.INSTANCE, true, "com.android.systemui.screenshot_multidisplay_focus_change");
    public final CoroutineDispatcher backgroundDispatcher;
    public final DisplayManager displayManager;
    public final StateFlow displays;
    public final HeadlessScreenshotHandler headlessScreenshotHandler;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass165 interactiveScreenshotHandlerFactory;
    public final CoroutineScope mainScope;
    public final Map notificationControllers = new LinkedHashMap();
    public ScreenshotController screenshotController;
    public final ScreenshotNotificationsController.Factory screenshotNotificationControllerFactory;
    public final ScreenshotProxyClient screenshotProxy;
    public final PolicyRequestProcessor screenshotRequestProcessor;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MultiResultCallbackWrapper {
        public Set idsPending;
        public Set idsWithErrors;
        public TakeScreenshotService.RequestCallback originalCallback;

        public static final void access$reportToOriginalIfNeeded(MultiResultCallbackWrapper multiResultCallbackWrapper) {
            TakeScreenshotService.RequestCallback requestCallback = multiResultCallbackWrapper.originalCallback;
            if (multiResultCallbackWrapper.idsPending.isEmpty()) {
                if (multiResultCallbackWrapper.idsWithErrors.isEmpty()) {
                    requestCallback.onFinish();
                } else {
                    requestCallback.reportError();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$dispatchToController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TakeScreenshotExecutorImpl.this.dispatchToController(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshots$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07531 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C07531(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TakeScreenshotExecutorImpl.this.executeScreenshots(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07541(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TakeScreenshotExecutorImpl.this.getDisplayToScreenshot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplaysToScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07551 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C07551(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TakeScreenshotExecutorImpl.this.getDisplaysToScreenshot(0, this);
        }
    }

    public TakeScreenshotExecutorImpl(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass165 anonymousClass165, DisplayRepositoryImpl displayRepositoryImpl, DisplayManager displayManager, CoroutineScope coroutineScope, PolicyRequestProcessor policyRequestProcessor, UiEventLogger uiEventLogger, ScreenshotNotificationsController.Factory factory, HeadlessScreenshotHandler headlessScreenshotHandler, ScreenshotProxyClient screenshotProxyClient, CoroutineDispatcher coroutineDispatcher) {
        this.interactiveScreenshotHandlerFactory = anonymousClass165;
        this.displayManager = displayManager;
        this.mainScope = coroutineScope;
        this.screenshotRequestProcessor = policyRequestProcessor;
        this.uiEventLogger = uiEventLogger;
        this.screenshotNotificationControllerFactory = factory;
        this.headlessScreenshotHandler = headlessScreenshotHandler;
        this.screenshotProxy = screenshotProxyClient;
        this.backgroundDispatcher = coroutineDispatcher;
        this.displays = displayRepositoryImpl.displayRepositoryFromLib.getDisplays();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dispatchToController(com.android.systemui.screenshot.ScreenshotHandler r7, com.android.systemui.screenshot.ScreenshotData r8, kotlin.jvm.functions.Function1 r9, com.android.systemui.screenshot.TakeScreenshotService.RequestCallback r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.dispatchToController(com.android.systemui.screenshot.ScreenshotHandler, com.android.systemui.screenshot.ScreenshotData, kotlin.jvm.functions.Function1, com.android.systemui.screenshot.TakeScreenshotService$RequestCallback, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0122, code lost:
    
        if (r0.dispatchToController(r1, r16, r3, r4, r5) != r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x013a, code lost:
    
        if (r4 == r6) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0221 -> B:52:0x0222). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object executeScreenshots(com.android.internal.util.ScreenshotRequest r28, com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0 r29, com.android.systemui.screenshot.TakeScreenshotService.RequestCallback r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.executeScreenshots(com.android.internal.util.ScreenshotRequest, com.android.systemui.screenshot.TakeScreenshotExecutorImpl$executeScreenshotsAsync$1$$ExternalSyntheticLambda0, com.android.systemui.screenshot.TakeScreenshotService$RequestCallback, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getDisplayToScreenshot(com.android.internal.util.ScreenshotRequest r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C07541
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1 r0 = (com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C07541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1 r0 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplayToScreenshot$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            java.lang.String r3 = "Can't find default display"
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            java.lang.Object r7 = r0.L$0
            com.android.internal.util.ScreenshotRequest r7 = (com.android.internal.util.ScreenshotRequest) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            int r8 = r7.getSource()
            if (r8 == r5) goto La8
            r2 = 3
            if (r8 == r2) goto L8c
            r2 = 6
            if (r8 == r2) goto La8
            r2 = 7
            if (r8 == r2) goto L8c
            r7 = 0
            r0.L$0 = r7
            r0.label = r5
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getFocusedDisplay$2 r8 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getFocusedDisplay$2
            r8.<init>(r6, r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Focused display ID is "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "Screenshot"
            android.util.Log.i(r0, r8)
            android.hardware.display.DisplayManager r8 = r6.displayManager
            android.view.Display r7 = r8.getDisplay(r7)
            if (r7 != 0) goto L8b
            android.hardware.display.DisplayManager r6 = r6.displayManager
            android.view.Display r6 = r6.getDisplay(r4)
            if (r6 == 0) goto L85
            return r6
        L85:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L8b:
            return r7
        L8c:
            android.hardware.display.DisplayManager r8 = r6.displayManager
            int r7 = r7.getDisplayId()
            android.view.Display r7 = r8.getDisplay(r7)
            if (r7 != 0) goto La7
            android.hardware.display.DisplayManager r6 = r6.displayManager
            android.view.Display r6 = r6.getDisplay(r4)
            if (r6 == 0) goto La1
            return r6
        La1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        La7:
            return r7
        La8:
            android.hardware.display.DisplayManager r6 = r6.displayManager
            android.view.Display r6 = r6.getDisplay(r4)
            if (r6 == 0) goto Lb1
            return r6
        Lb1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.getDisplayToScreenshot(com.android.internal.util.ScreenshotRequest, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getDisplaysToScreenshot(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C07551
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplaysToScreenshot$1 r0 = (com.android.systemui.screenshot.TakeScreenshotExecutorImpl.C07551) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplaysToScreenshot$1 r0 = new com.android.systemui.screenshot.TakeScreenshotExecutorImpl$getDisplaysToScreenshot$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.I$0 = r5
            r0.label = r3
            kotlinx.coroutines.flow.StateFlow r4 = r4.displays
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)
            if (r6 != r1) goto L41
            return r1
        L41:
            java.util.Set r6 = (java.util.Set) r6
            r4 = 3
            if (r5 != r4) goto L69
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r6.iterator()
        L51:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L68
            java.lang.Object r6 = r5.next()
            r0 = r6
            android.view.Display r0 = (android.view.Display) r0
            int r0 = r0.getDisplayId()
            if (r0 != 0) goto L51
            r4.add(r6)
            goto L51
        L68:
            return r4
        L69:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r6.iterator()
        L74:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r5.next()
            r0 = r6
            android.view.Display r0 = (android.view.Display) r0
            java.util.List r1 = com.android.systemui.screenshot.TakeScreenshotExecutorImpl.ALLOWED_DISPLAY_TYPES
            int r0 = r0.getType()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L74
            r4.add(r6)
            goto L74
        L96:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.TakeScreenshotExecutorImpl.getDisplaysToScreenshot(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final ScreenshotController getScreenshotController(Display display) {
        if (SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE.isTrue()) {
            ScreenshotController screenshotController = this.screenshotController;
            if (!Intrinsics.areEqual(screenshotController != null ? screenshotController.display : null, display)) {
                ScreenshotController screenshotController2 = this.screenshotController;
                if (screenshotController2 != null) {
                    screenshotController2.onDestroy();
                }
                this.screenshotController = null;
            }
        }
        ScreenshotController screenshotControllerCreate = this.screenshotController;
        if (screenshotControllerCreate == null) {
            screenshotControllerCreate = this.interactiveScreenshotHandlerFactory.create(display);
        }
        this.screenshotController = screenshotControllerCreate;
        return screenshotControllerCreate;
    }

    public final void onFailedScreenshotRequest(ScreenshotData screenshotData, TakeScreenshotService.RequestCallback requestCallback) {
        this.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_CAPTURE_FAILED, 0, screenshotData.getPackageNameString());
        int i = screenshotData.displayId;
        Map map = this.notificationControllers;
        Integer numValueOf = Integer.valueOf(i);
        TakeScreenshotExecutorImpl$getNotificationController$1 takeScreenshotExecutorImpl$getNotificationController$1 = new TakeScreenshotExecutorImpl$getNotificationController$1();
        takeScreenshotExecutorImpl$getNotificationController$1.this$0 = this;
        takeScreenshotExecutorImpl$getNotificationController$1.$id = i;
        VarHandle.storeStoreFence();
        ((ScreenshotNotificationsController) map.computeIfAbsent(numValueOf, takeScreenshotExecutorImpl$getNotificationController$1)).notifyScreenshotError(R.string.screenshot_failed_to_capture_text);
        requestCallback.reportError();
    }
}
