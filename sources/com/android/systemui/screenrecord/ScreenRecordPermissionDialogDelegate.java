package com.android.systemui.screenrecord;

import android.app.Dialog;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.UserHandle;
import android.view.View;
import android.widget.TextView;
import android.window.DesktopExperienceFlags;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1;
import com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordPermissionDialogDelegate extends BaseMediaProjectionPermissionDialogDelegate implements SystemUIDialog.Delegate {
    public ActivityStarter activityStarter;
    public Context context;
    public ScreenRecordUxController controller;
    public DisplayManager displayManager;
    public int hostUid;
    public UserHandle hostUserHandle;
    public MediaProjectionMetricsLogger mediaProjectionMetricsLogger;
    public Runnable onStartRecordingClicked;
    public ScreenRecordingStartStopInteractor screenRecordingStartStopInteractor;
    public ShadeDialogContextInteractorImpl shadeDialogContextInteractor;
    public SystemUIDialog.Factory systemUIDialogFactory;
    public int theme;

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;
        public /* synthetic */ ScreenRecordPermissionDialogDelegate this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.this$0.contentManager;
            if (baseMediaProjectionPermissionContentManager == null) {
                baseMediaProjectionPermissionContentManager = null;
            }
            ScreenRecordPermissionContentManager screenRecordPermissionContentManager = (ScreenRecordPermissionContentManager) baseMediaProjectionPermissionContentManager;
            if (screenRecordPermissionContentManager != null) {
                screenRecordPermissionContentManager.startButtonOnClicked();
            }
            this.$dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$dialog.dismiss();
        }
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate
    public final BaseMediaProjectionPermissionContentManager createContentManager() {
        return new ScreenRecordPermissionContentManager(this.hostUserHandle, this.hostUid, this.mediaProjectionMetricsLogger, this.defaultSelectedMode, this.displayManager, this.controller, this.activityStarter, this.onStartRecordingClicked, this.screenRecordingStartStopInteractor);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
        return this.systemUIDialogFactory.create(this, ShadeWindowGoesAround.FLAG.isTrue() ? this.shadeDialogContextInteractor.getContext() : this.context, this.theme, true);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        onCreate(systemUIDialog);
        setDialogTitle(R.string.screenrecord_permission_dialog_title);
        systemUIDialog.setTitle(R.string.screenrecord_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        BaseMediaProjectionPermissionContentManager baseMediaProjectionPermissionContentManager = this.contentManager;
        if (baseMediaProjectionPermissionContentManager == null) {
            baseMediaProjectionPermissionContentManager = null;
        }
        TextView textView = baseMediaProjectionPermissionContentManager.startButton;
        if (textView == null) {
            textView = null;
        }
        BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1 = new BaseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1();
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.this$0 = baseMediaProjectionPermissionContentManager;
        baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1.$listener = anonymousClass1;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(baseMediaProjectionPermissionContentManager$setStartButtonOnClickListener$1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        TextView textView2 = this.cancelButton;
        (textView2 != null ? textView2 : null).setOnClickListener(anonymousClass2);
    }
}
