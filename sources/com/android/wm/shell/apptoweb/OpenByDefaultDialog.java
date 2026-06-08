package com.android.wm.shell.apptoweb;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.verify.domain.DomainVerificationManager;
import android.content.pm.verify.domain.DomainVerificationUserState;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Binder;
import android.view.Display;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.window.InputTransferToken;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.compatui.DialogAnimationController;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OpenByDefaultDialog {
    public final DialogAnimationController animationController;
    public final ImageView appIconView;
    public final TextView appNameView;
    public final Context context;
    public final DesktopModeUiEventLogger desktopModeUiEventLogger;
    public final OpenByDefaultDialogView dialog;
    public DialogWindowManager dialogWindowManager;
    public final DisplayController displayController;
    public final DomainVerificationManager domainVerificationManager;
    public final boolean linkHandlingAllowed;
    public final DialogLifecycleListener listener;
    public final StandaloneCoroutine loadAppInfoJob;
    public final CoroutineScope mainScope;
    public final RadioButton openInAppButton;
    public final RadioButton openInBrowserButton;
    public final String packageName;
    public final Supplier surfaceControlTransactionSupplier;
    public final ActivityManager.RunningTaskInfo taskInfo;
    public final WindowDecorTaskResourceLoader taskResourceLoader;
    public final SurfaceControl taskSurface;
    public SurfaceControlViewHost viewHost;

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.OpenByDefaultDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = OpenByDefaultDialog.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return unit;
                }
                OpenByDefaultDialog openByDefaultDialog = OpenByDefaultDialog.this;
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = openByDefaultDialog.taskResourceLoader;
                ActivityManager.RunningTaskInfo runningTaskInfo = openByDefaultDialog.taskInfo;
                this.L$0 = null;
                this.label = 1;
                obj = ((WindowDecorTaskResourceLoaderImpl) windowDecorTaskResourceLoader).getNameAndHeaderIcon(runningTaskInfo, (SuspendLambda) this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            CharSequence charSequence = (CharSequence) pair.component1();
            Bitmap bitmap = (Bitmap) pair.component2();
            OpenByDefaultDialog openByDefaultDialog2 = OpenByDefaultDialog.this;
            ImageView imageView = openByDefaultDialog2.appIconView;
            if (imageView == null) {
                imageView = null;
            }
            imageView.setImageBitmap(bitmap);
            TextView textView = openByDefaultDialog2.appNameView;
            (textView != null ? textView : null).setText(charSequence);
            return unit;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DialogWindowManager extends WindowlessWindowManager {
        public SurfaceControl leash;

        public DialogWindowManager(Configuration configuration) {
            super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        }

        public final SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setContainerLayer().setName("OpenByDefaultDialogLeash").setParent(OpenByDefaultDialog.this.taskSurface).setCallsite("OpenByDefaultDialog.getParentSurface").build();
            this.leash = surfaceControlBuild;
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) OpenByDefaultDialog.this.surfaceControlTransactionSupplier.get();
            Rect bounds = OpenByDefaultDialog.this.taskInfo.configuration.windowConfiguration.getBounds();
            transaction.setPosition(surfaceControlBuild, 0.0f, 0.0f).setWindowCrop(surfaceControlBuild, bounds.width(), bounds.height()).setLayer(surfaceControlBuild, 20000).show(surfaceControlBuild).apply();
            return surfaceControlBuild;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.OpenByDefaultDialog$closeMenu$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08491 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OpenByDefaultDialog this$0;

        public /* synthetic */ RunnableC08491(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OpenByDefaultDialogView openByDefaultDialogView;
            switch (this.$r8$classId) {
                case 0:
                    SurfaceControlViewHost surfaceControlViewHost = this.this$0.viewHost;
                    if (surfaceControlViewHost == null) {
                        surfaceControlViewHost = null;
                    }
                    surfaceControlViewHost.release();
                    DialogWindowManager dialogWindowManager = this.this$0.dialogWindowManager;
                    if (dialogWindowManager == null) {
                        dialogWindowManager = null;
                    }
                    SurfaceControl surfaceControl = dialogWindowManager.leash;
                    if (surfaceControl != null) {
                        ((SurfaceControl.Transaction) OpenByDefaultDialog.this.surfaceControlTransactionSupplier.get()).remove(surfaceControl).apply();
                    }
                    dialogWindowManager.leash = null;
                    this.this$0.listener.onDialogDismissed();
                    break;
                case 1:
                    OpenByDefaultDialog openByDefaultDialog = this.this$0;
                    Display display = openByDefaultDialog.displayController.mDisplayManager.getDisplay(openByDefaultDialog.taskInfo.displayId);
                    Rect bounds = openByDefaultDialog.taskInfo.configuration.windowConfiguration.getBounds();
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(bounds.width(), bounds.height(), 1000, 32, -3);
                    layoutParams.token = new Binder();
                    layoutParams.setTitle("Open by default settings dialog of task=" + openByDefaultDialog.taskInfo.taskId);
                    layoutParams.setTrustedOverlay();
                    openByDefaultDialog.dialogWindowManager = openByDefaultDialog.new DialogWindowManager(openByDefaultDialog.taskInfo.configuration);
                    Context context = openByDefaultDialog.context;
                    DialogWindowManager dialogWindowManager2 = openByDefaultDialog.dialogWindowManager;
                    if (dialogWindowManager2 == null) {
                        dialogWindowManager2 = null;
                    }
                    SurfaceControlViewHost surfaceControlViewHost2 = new SurfaceControlViewHost(context, display, dialogWindowManager2, "Dialog");
                    OpenByDefaultDialogView openByDefaultDialogView2 = openByDefaultDialog.dialog;
                    if (openByDefaultDialogView2 == null) {
                        openByDefaultDialogView2 = null;
                    }
                    surfaceControlViewHost2.setView(openByDefaultDialogView2, layoutParams);
                    openByDefaultDialog.viewHost = surfaceControlViewHost2;
                    DialogAnimationController dialogAnimationController = openByDefaultDialog.animationController;
                    OpenByDefaultDialogView openByDefaultDialogView3 = openByDefaultDialog.dialog;
                    openByDefaultDialogView = openByDefaultDialogView3 != null ? openByDefaultDialogView3 : null;
                    RunnableC08491 runnableC08491 = new RunnableC08491(2);
                    runnableC08491.this$0 = openByDefaultDialog;
                    VarHandle.storeStoreFence();
                    dialogAnimationController.startEnterAnimation(openByDefaultDialogView, runnableC08491);
                    break;
                case 2:
                    OpenByDefaultDialog openByDefaultDialog2 = this.this$0;
                    OpenByDefaultDialogView openByDefaultDialogView4 = openByDefaultDialog2.dialog;
                    openByDefaultDialogView = openByDefaultDialogView4 != null ? openByDefaultDialogView4 : null;
                    RunnableC08491 runnableC084912 = new RunnableC08491(3);
                    runnableC084912.this$0 = openByDefaultDialog2;
                    VarHandle.storeStoreFence();
                    openByDefaultDialogView.post(runnableC084912);
                    break;
                default:
                    OpenByDefaultDialogView openByDefaultDialogView5 = this.this$0.dialog;
                    if (openByDefaultDialogView5 == null) {
                        openByDefaultDialogView5 = null;
                    }
                    openByDefaultDialogView5.sendAccessibilityEvent(32);
                    OpenByDefaultDialogView openByDefaultDialogView6 = this.this$0.dialog;
                    TextView textView = (TextView) (openByDefaultDialogView6 != null ? openByDefaultDialogView6 : null).requireViewById(R.id.dialog_subheader);
                    textView.requestFocus();
                    textView.requestAccessibilityFocus();
                    break;
            }
        }
    }

    public OpenByDefaultDialog(Context context, Context context2, Transitions transitions, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, Supplier supplier, CoroutineScope coroutineScope, DialogLifecycleListener dialogLifecycleListener, DesktopModeUiEventLogger desktopModeUiEventLogger) {
        DomainVerificationUserState domainVerificationUserState;
        this.context = context;
        this.taskInfo = runningTaskInfo;
        this.taskSurface = surfaceControl;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.surfaceControlTransactionSupplier = supplier;
        this.mainScope = coroutineScope;
        this.listener = dialogLifecycleListener;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.animationController = new DialogAnimationController(context, "OpenByDefaultDialog");
        Object systemService = context2.getSystemService((Class<Object>) DomainVerificationManager.class);
        systemService.getClass();
        DomainVerificationManager domainVerificationManager = (DomainVerificationManager) systemService;
        this.domainVerificationManager = domainVerificationManager;
        ComponentName componentName = runningTaskInfo.baseActivity;
        String packageName = componentName != null ? componentName.getPackageName() : null;
        packageName.getClass();
        this.packageName = packageName;
        OpenByDefaultDialogView openByDefaultDialogView = (OpenByDefaultDialogView) LayoutInflater.from(context).inflate(R.layout.open_by_default_settings_dialog, (ViewGroup) null);
        this.dialog = openByDefaultDialogView;
        this.appIconView = (ImageView) (openByDefaultDialogView == null ? null : openByDefaultDialogView).requireViewById(R.id.application_icon);
        OpenByDefaultDialogView openByDefaultDialogView2 = this.dialog;
        this.appNameView = (TextView) (openByDefaultDialogView2 == null ? null : openByDefaultDialogView2).requireViewById(R.id.application_name);
        RunnableC08491 runnableC08491 = new RunnableC08491(1);
        runnableC08491.this$0 = this;
        VarHandle.storeStoreFence();
        transitions.runOnIdle(runnableC08491);
        OpenByDefaultDialogView openByDefaultDialogView3 = this.dialog;
        openByDefaultDialogView3 = openByDefaultDialogView3 == null ? null : openByDefaultDialogView3;
        final OpenByDefaultDialog$$ExternalSyntheticLambda0 openByDefaultDialog$$ExternalSyntheticLambda0 = new OpenByDefaultDialog$$ExternalSyntheticLambda0(0);
        openByDefaultDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        openByDefaultDialogView3.getClass();
        openByDefaultDialogView3.setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultDialogView$sam$android_view_View_OnClickListener$0
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                openByDefaultDialog$$ExternalSyntheticLambda0.invoke(view);
            }
        });
        View view = openByDefaultDialogView3.dialogContainer;
        (view == null ? null : view).setOnClickListener(OpenByDefaultDialogView$setDismissOnClickListener$1.INSTANCE);
        OpenByDefaultDialogView openByDefaultDialogView4 = this.dialog;
        openByDefaultDialogView4 = openByDefaultDialogView4 == null ? null : openByDefaultDialogView4;
        final OpenByDefaultDialog$$ExternalSyntheticLambda0 openByDefaultDialog$$ExternalSyntheticLambda02 = new OpenByDefaultDialog$$ExternalSyntheticLambda0(1);
        openByDefaultDialog$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Button button = openByDefaultDialogView4.dismissButton;
        (button == null ? null : button).setOnClickListener(new View.OnClickListener() { // from class: com.android.wm.shell.apptoweb.OpenByDefaultDialogView$sam$android_view_View_OnClickListener$0
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                openByDefaultDialog$$ExternalSyntheticLambda02.invoke(view2);
            }
        });
        dialogLifecycleListener.onDialogCreated();
        OpenByDefaultDialogView openByDefaultDialogView5 = this.dialog;
        this.openInAppButton = (RadioButton) (openByDefaultDialogView5 == null ? null : openByDefaultDialogView5).requireViewById(R.id.open_in_app_button);
        OpenByDefaultDialogView openByDefaultDialogView6 = this.dialog;
        this.openInBrowserButton = (RadioButton) (openByDefaultDialogView6 == null ? null : openByDefaultDialogView6).requireViewById(R.id.open_in_browser_button);
        Intent intent = AppToWebUtils.GenericBrowserIntent;
        try {
            domainVerificationUserState = domainVerificationManager.getDomainVerificationUserState(packageName);
        } catch (PackageManager.NameNotFoundException e) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String message = e.getMessage();
            message.getClass();
            ProtoLog.w(shellProtoLogGroup, "%s: Failed to get domain verification user state: %s", new Object[]{"AppToWebUtils", message});
            domainVerificationUserState = null;
        }
        if (domainVerificationUserState != null) {
            boolean zIsLinkHandlingAllowed = domainVerificationUserState.isLinkHandlingAllowed();
            this.linkHandlingAllowed = zIsLinkHandlingAllowed;
            RadioButton radioButton = this.openInAppButton;
            (radioButton == null ? null : radioButton).setChecked(zIsLinkHandlingAllowed);
            RadioButton radioButton2 = this.openInBrowserButton;
            (radioButton2 == null ? null : radioButton2).setChecked(!this.linkHandlingAllowed);
        }
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
    }

    public final void closeMenu() {
        StandaloneCoroutine standaloneCoroutine = this.loadAppInfoJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        OpenByDefaultDialogView openByDefaultDialogView = this.dialog;
        OpenByDefaultDialogView openByDefaultDialogView2 = openByDefaultDialogView != null ? openByDefaultDialogView : null;
        RunnableC08491 runnableC08491 = new RunnableC08491(0);
        runnableC08491.this$0 = this;
        VarHandle.storeStoreFence();
        this.animationController.startExitAnimation(openByDefaultDialogView2, runnableC08491);
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        DialogWindowManager dialogWindowManager = this.dialogWindowManager;
        if (dialogWindowManager == null) {
            dialogWindowManager = null;
        }
        SurfaceControl surfaceControl = dialogWindowManager.leash;
        if (surfaceControl != null) {
            ((SurfaceControl.Transaction) OpenByDefaultDialog.this.surfaceControlTransactionSupplier.get()).setWindowCrop(surfaceControl, bounds.width(), bounds.height()).apply();
        }
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        (surfaceControlViewHost != null ? surfaceControlViewHost : null).relayout(bounds.width(), bounds.height());
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DialogLifecycleListener {
        void onDialogDismissed();

        default void onDialogCreated() {
        }
    }
}
