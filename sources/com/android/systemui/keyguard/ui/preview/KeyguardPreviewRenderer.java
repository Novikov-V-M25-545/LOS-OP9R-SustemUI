package com.android.systemui.keyguard.ui.preview;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.IBinder;
import android.view.Display;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.window.InputTransferToken;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ClockEventController;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.shared.clocks.ClockRegistry;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewRenderer {
    public SurfaceControlViewHost.SurfacePackage _surfacePackage;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BroadcastDispatcher broadcastDispatcher;
    public final ClockEventController clockController;
    public final ClockRegistry clockRegistry;
    public final KeyguardPreviewClockViewModel clockViewModel;
    public final Context context;
    public final DefaultShortcutsSection defaultShortcutsSection;
    public final DisposableHandles disposables;
    public SurfaceControlViewHost host;
    public final KeyguardIndicationController indicationController;
    public boolean isDestroyed;
    public final KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder;
    public View largeDateView;
    public final LockscreenSmartspaceController lockscreenSmartspaceController;
    public final Handler mainHandler;
    public final KeyguardPreviewViewModel previewViewModel;
    public final KeyguardQuickAffordancesCombinedViewModel quickAffordancesCombinedViewModel;
    public final SecureSettings secureSettings;
    public final Set shortcutsBindings;
    public View smallDateView;
    public final KeyguardPreviewSmartspaceViewModel smartspaceViewModel;
    public Integer themeStyle;
    public final UdfpsOverlayInteractor udfpsOverlayInteractor;
    public final WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisposableHandle {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardPreviewRenderer this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.clockController.unregisterListeners();
                    break;
                default:
                    KeyguardPreviewRenderer keyguardPreviewRenderer = this.this$0;
                    SurfaceControlViewHost.SurfacePackage surfacePackage = keyguardPreviewRenderer._surfacePackage;
                    if (surfacePackage != null) {
                        surfacePackage.release();
                    }
                    keyguardPreviewRenderer._surfacePackage = null;
                    SurfaceControlViewHost surfaceControlViewHost = keyguardPreviewRenderer.host;
                    (surfaceControlViewHost != null ? surfaceControlViewHost : null).release();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ DisplayManager $displayManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DisplayManager displayManager, Continuation continuation) {
            super(2, continuation);
            this.$displayManager = displayManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardPreviewRenderer.this.new AnonymousClass3(this.$displayManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KeyguardPreviewRenderer keyguardPreviewRenderer = KeyguardPreviewRenderer.this;
            DisplayManager displayManager = this.$displayManager;
            Context context = keyguardPreviewRenderer.context;
            Display display = displayManager.getDisplay(0);
            IBinder iBinder = keyguardPreviewRenderer.previewViewModel.interactor.repository.hostToken;
            keyguardPreviewRenderer.host = new SurfaceControlViewHost(context, display, iBinder != null ? new InputTransferToken(iBinder) : null, "KeyguardPreviewRenderer");
            DisposableHandles disposableHandles = keyguardPreviewRenderer.disposables;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.this$0 = keyguardPreviewRenderer;
            VarHandle.storeStoreFence();
            disposableHandles.plusAssign(anonymousClass1);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07001 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C07001(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyguardPreviewRenderer.this.fetchThemeStyleFromSetting(this);
        }
    }

    public KeyguardPreviewRenderer(Context context, CoroutineDispatcher coroutineDispatcher, Handler handler, CoroutineDispatcher coroutineDispatcher2, KeyguardPreviewViewModel keyguardPreviewViewModel, KeyguardPreviewClockViewModel keyguardPreviewClockViewModel, KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModel, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, DisplayManager displayManager, WindowManager windowManager, ClockEventController clockEventController, ClockRegistry clockRegistry, BroadcastDispatcher broadcastDispatcher, LockscreenSmartspaceController lockscreenSmartspaceController, UdfpsOverlayInteractor udfpsOverlayInteractor, KeyguardIndicationController keyguardIndicationController, SecureSettings secureSettings, DefaultShortcutsSection defaultShortcutsSection, KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder) {
        this.context = context;
        this.mainHandler = handler;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.previewViewModel = keyguardPreviewViewModel;
        this.clockViewModel = keyguardPreviewClockViewModel;
        this.smartspaceViewModel = keyguardPreviewSmartspaceViewModel;
        this.quickAffordancesCombinedViewModel = keyguardQuickAffordancesCombinedViewModel;
        this.windowManager = windowManager;
        this.clockController = clockEventController;
        this.clockRegistry = clockRegistry;
        this.broadcastDispatcher = broadcastDispatcher;
        this.lockscreenSmartspaceController = lockscreenSmartspaceController;
        this.udfpsOverlayInteractor = udfpsOverlayInteractor;
        this.indicationController = keyguardIndicationController;
        this.secureSettings = secureSettings;
        this.defaultShortcutsSection = defaultShortcutsSection;
        this.keyguardQuickAffordanceViewBinder = keyguardQuickAffordanceViewBinder;
        DisposableHandles disposableHandles = new DisposableHandles();
        this.disposables = disposableHandles;
        this.shortcutsBindings = new LinkedHashSet();
        clockEventController.isPreview = true;
        clockEventController.registerListeners();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        disposableHandles.plusAssign(anonymousClass1);
        WeatherData placeholderWeatherData = WeatherData.Companion.getPlaceholderWeatherData();
        if (clockEventController.weatherData == null) {
            clockEventController.weatherData = placeholderWeatherData;
            ClockController clockController = clockEventController.clock;
            if (clockController != null) {
                clockController.getEvents().onWeatherDataChanged(placeholderWeatherData);
            }
        }
        String string = keyguardPreviewViewModel.interactor.repository.request.getString("initially_selected_slot_id");
        keyguardQuickAffordancesCombinedViewModel.enablePreviewMode(string == null ? "bottom_start" : string, keyguardPreviewViewModel.interactor.repository.shouldHighlightSelectedAffordance);
        CoroutineTracingKt.runBlockingTraced$default(coroutineDispatcher, new AnonymousClass3(displayManager, null), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$updateClockAppearance(com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer r54, com.android.systemui.plugins.keyguard.ui.clocks.ClockController r55, android.content.res.Resources r56, kotlin.coroutines.Continuation r57) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer.access$updateClockAppearance(com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer, com.android.systemui.plugins.keyguard.ui.clocks.ClockController, android.content.res.Resources, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object fetchThemeStyleFromSetting(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "Failed to parse THEME_CUSTOMIZATION_OVERLAY_PACKAGES."
            java.lang.String r1 = "KeyguardPreviewRenderer"
            boolean r2 = r7 instanceof com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer.C07001
            if (r2 == 0) goto L17
            r2 = r7
            com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$1 r2 = (com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer.C07001) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$1 r2 = new com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$1
            r2.<init>(r7)
        L1c:
            java.lang.Object r7 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L33
            if (r4 != r5) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$overlayPackageJson$1 r7 = new com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer$fetchThemeStyleFromSetting$overlayPackageJson$1
            r4 = 0
            r7.<init>(r6, r4)
            r2.label = r5
            kotlinx.coroutines.CoroutineDispatcher r6 = r6.backgroundDispatcher
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r2)
            if (r7 != r3) goto L47
            return r3
        L47:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L6d
            int r6 = r7.length()
            if (r6 != 0) goto L52
            goto L6d
        L52:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.IllegalArgumentException -> L62 org.json.JSONException -> L64
            r6.<init>(r7)     // Catch: java.lang.IllegalArgumentException -> L62 org.json.JSONException -> L64
            java.lang.String r7 = "android.theme.customization.theme_style"
            java.lang.String r6 = r6.getString(r7)     // Catch: java.lang.IllegalArgumentException -> L62 org.json.JSONException -> L64
            int r5 = android.content.theming.ThemeStyle.valueOf(r6)     // Catch: java.lang.IllegalArgumentException -> L62 org.json.JSONException -> L64
            goto L6d
        L62:
            r6 = move-exception
            goto L66
        L64:
            r6 = move-exception
            goto L6a
        L66:
            android.util.Log.i(r1, r0, r6)
            goto L6d
        L6a:
            android.util.Log.i(r1, r0, r6)
        L6d:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.preview.KeyguardPreviewRenderer.fetchThemeStyleFromSetting(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
