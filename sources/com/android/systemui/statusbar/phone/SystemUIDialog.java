package com.android.systemui.statusbar.phone;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.Dependency;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.DialogKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SystemUIDialog extends AlertDialog implements ViewRootImpl.ConfigChangedCallback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context mContext;
    public final DialogDelegate mDelegate;
    public final SystemUIDialogManager mDialogManager;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final DismissReceiver mDismissReceiver;
    public final Handler mHandler;
    public int mLastConfigurationHeightDp;
    public int mLastConfigurationWidthDp;
    public int mLastHeight;
    public int mLastWidth;
    public final List mOnCreateRunnables;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.SystemUIDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogDelegate {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Delegate extends DialogDelegate {
        SystemUIDialog createDialog();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissReceiver extends BroadcastReceiver {
        public final BroadcastDispatcher mBroadcastDispatcher;
        public final Dialog mDialog;
        public final DialogTransitionAnimator mDialogTransitionAnimator;
        public final IntentFilter mIntentFilter;
        public boolean mRegistered;

        public DismissReceiver(Dialog dialog, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, boolean z) {
            IntentFilter intentFilter = new IntentFilter();
            this.mIntentFilter = intentFilter;
            this.mDialog = dialog;
            this.mBroadcastDispatcher = broadcastDispatcher;
            this.mDialogTransitionAnimator = dialogTransitionAnimator;
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            if (z) {
                intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
            this.mDialog.dismiss();
        }
    }

    public SystemUIDialog(Context context) {
        this(R.style.Theme_SystemUI_Dialog, context, true);
    }

    public static void applyFlags(AlertDialog alertDialog, boolean z) {
        Window window = alertDialog.getWindow();
        window.setType(2017);
        window.addFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE);
        if (z) {
            window.addFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        }
        window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
    }

    public static int calculateDialogWidthWithInsets(Dialog dialog, int i) {
        return Math.round(TypedValue.applyDimension(1, i, dialog.getContext().getResources().getDisplayMetrics()) + getHorizontalInsets(dialog));
    }

    public static int getDefaultDialogWidth(Dialog dialog) {
        Context context = dialog.getContext();
        int i = SystemProperties.getInt("persist.systemui.flag_tablet_dialog_width", 0);
        if (i == -1) {
            return calculateDialogWidthWithInsets(dialog, 624);
        }
        if (i == -2) {
            return calculateDialogWidthWithInsets(dialog, 348);
        }
        if (i > 0) {
            return calculateDialogWidthWithInsets(dialog, i);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.large_dialog_width);
        return dimensionPixelSize > 0 ? getHorizontalInsets(dialog) + dimensionPixelSize : dimensionPixelSize;
    }

    public static int getHorizontalInsets(Dialog dialog) {
        View decorView = dialog.getWindow().getDecorView();
        if (decorView == null) {
            return 0;
        }
        View viewFindViewByPredicate = decorView.findViewByPredicate(new SystemUIDialog$$ExternalSyntheticLambda4());
        Drawable background = viewFindViewByPredicate != null ? viewFindViewByPredicate.getBackground() : decorView.getBackground();
        Insets opticalInsets = background != null ? background.getOpticalInsets() : Insets.NONE;
        return opticalInsets.left + opticalInsets.right;
    }

    public static void registerDismissListener(Dialog dialog, Runnable runnable) {
        DismissReceiver dismissReceiver = new DismissReceiver(dialog, (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class), true);
        SystemUIDialog$$ExternalSyntheticLambda3 systemUIDialog$$ExternalSyntheticLambda3 = new SystemUIDialog$$ExternalSyntheticLambda3();
        systemUIDialog$$ExternalSyntheticLambda3.f$0 = dismissReceiver;
        systemUIDialog$$ExternalSyntheticLambda3.f$1 = runnable;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(systemUIDialog$$ExternalSyntheticLambda3);
        dismissReceiver.mBroadcastDispatcher.registerReceiver(dismissReceiver, dismissReceiver.mIntentFilter, null, UserHandle.CURRENT);
        dismissReceiver.mRegistered = true;
    }

    public static void setDialogSize(Dialog dialog) {
        dialog.create();
        dialog.getWindow().setLayout(getDefaultDialogWidth(dialog), -2);
    }

    public static void setShowForAllUsers(Dialog dialog) {
        dialog.getWindow().getAttributes().privateFlags |= 16;
    }

    public static void setWindowOnTop(Dialog dialog, boolean z) {
        Window window = dialog.getWindow();
        window.setType(2017);
        if (z) {
            window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() & (~WindowInsets.Type.statusBars()));
        }
    }

    public int getHeight() {
        return this.mDelegate.getHeight(this);
    }

    public int getWidth() {
        return this.mDelegate.getWidth(this);
    }

    public void onConfigurationChanged(Configuration configuration) {
        int i = this.mLastConfigurationWidthDp;
        int i2 = configuration.screenWidthDp;
        if (i != i2 || this.mLastConfigurationHeightDp != configuration.screenHeightDp) {
            this.mLastConfigurationWidthDp = i2;
            this.mLastConfigurationHeightDp = configuration.compatScreenWidthDp;
            updateWindowSize();
        }
        this.mDelegate.onConfigurationChanged(this, configuration);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        this.mDelegate.beforeCreate(this);
        super.onCreate(bundle);
        this.mDelegate.onCreate(this, bundle);
        Configuration configuration = getContext().getResources().getConfiguration();
        this.mLastConfigurationWidthDp = configuration.screenWidthDp;
        this.mLastConfigurationHeightDp = configuration.screenHeightDp;
        updateWindowSize();
        for (int i = 0; i < ((ArrayList) this.mOnCreateRunnables).size(); i++) {
            ((Runnable) ((ArrayList) this.mOnCreateRunnables).get(i)).run();
        }
        View decorView = getWindow().getDecorView();
        DialogDelegate dialogDelegate = this.mDelegate;
        SystemUIDialog$$ExternalSyntheticLambda2 systemUIDialog$$ExternalSyntheticLambda2 = new SystemUIDialog$$ExternalSyntheticLambda2();
        systemUIDialog$$ExternalSyntheticLambda2.f$0 = decorView;
        VarHandle.storeStoreFence();
        DialogKt.registerAnimationOnBackInvoked(this, decorView, dialogDelegate.getBackAnimationSpec(systemUIDialog$$ExternalSyntheticLambda2));
        getWindow().setElevation(0.0f);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        DismissReceiver dismissReceiver = this.mDismissReceiver;
        if (dismissReceiver != null) {
            dismissReceiver.mBroadcastDispatcher.registerReceiver(dismissReceiver, dismissReceiver.mIntentFilter, null, UserHandle.CURRENT);
            dismissReceiver.mRegistered = true;
        }
        ViewRootImpl.addConfigCallback(this);
        this.mDialogManager.setShowing(this, true);
        this.mDelegate.onStart(this);
        start();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        DismissReceiver dismissReceiver = this.mDismissReceiver;
        if (dismissReceiver != null && dismissReceiver.mRegistered) {
            dismissReceiver.mBroadcastDispatcher.unregisterReceiver(dismissReceiver);
            dismissReceiver.mRegistered = false;
        }
        ViewRootImpl.removeConfigCallback(this);
        this.mDialogManager.setShowing(this, false);
        this.mDelegate.onStop(this);
        stop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.mDelegate.onWindowFocusChanged(this, z);
        if (z) {
            this.mDialogManager.setShowing(this, true);
        }
    }

    public final void setButton(int i, int i2, DialogInterface.OnClickListener onClickListener, boolean z) {
        if (z) {
            setButton(i, this.mContext.getString(i2), onClickListener);
            return;
        }
        setButton(i, this.mContext.getString(i2), (DialogInterface.OnClickListener) null);
        List list = this.mOnCreateRunnables;
        SystemUIDialog$$ExternalSyntheticLambda1 systemUIDialog$$ExternalSyntheticLambda1 = new SystemUIDialog$$ExternalSyntheticLambda1();
        systemUIDialog$$ExternalSyntheticLambda1.f$0 = this;
        systemUIDialog$$ExternalSyntheticLambda1.f$1 = i;
        systemUIDialog$$ExternalSyntheticLambda1.f$2 = onClickListener;
        VarHandle.storeStoreFence();
        list.add(systemUIDialog$$ExternalSyntheticLambda1);
    }

    public final void setMessage(int i) {
        setMessage(this.mContext.getString(i));
    }

    public final void setNegativeButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        setButton(-2, i, onClickListener, z);
    }

    public final void setNeutralButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        setButton(-3, i, onClickListener, z);
    }

    public final void setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        setButton(-1, i, onClickListener, true);
    }

    public final void updateWindowSize() {
        if (Looper.myLooper() != this.mHandler.getLooper()) {
            Handler handler = this.mHandler;
            SystemUIDialog$$ExternalSyntheticLambda0 systemUIDialog$$ExternalSyntheticLambda0 = new SystemUIDialog$$ExternalSyntheticLambda0();
            systemUIDialog$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(systemUIDialog$$ExternalSyntheticLambda0);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width == this.mLastWidth && height == this.mLastHeight) {
            return;
        }
        this.mLastWidth = width;
        this.mLastHeight = height;
        getWindow().setLayout(width, height);
    }

    public SystemUIDialog(int i, Context context, boolean z) {
        this(context, i, z, (SystemUIDialogManager) Dependency.sDependency.getDependencyInner(SystemUIDialogManager.class), (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), (DialogTransitionAnimator) Dependency.sDependency.getDependencyInner(DialogTransitionAnimator.class), new AnonymousClass1(), true);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public final BroadcastDispatcher mBroadcastDispatcher;
        public final Context mContext;
        public final DialogTransitionAnimator mDialogTransitionAnimator;
        public final SystemUIDialogManager mSystemUIDialogManager;

        public Factory(Context context, SystemUIDialogManager systemUIDialogManager, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator) {
            this.mContext = context;
            this.mSystemUIDialogManager = systemUIDialogManager;
            this.mBroadcastDispatcher = broadcastDispatcher;
            this.mDialogTransitionAnimator = dialogTransitionAnimator;
        }

        public final SystemUIDialog create() {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            Context context = this.mContext;
            int i = SystemUIDialog.$r8$clinit;
            return create(anonymousClass1, context, R.style.Theme_SystemUI_Dialog, true);
        }

        public final SystemUIDialog create(Context context) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            int i = SystemUIDialog.$r8$clinit;
            return create(anonymousClass1, context, R.style.Theme_SystemUI_Dialog, true);
        }

        public final SystemUIDialog create(Context context, Delegate delegate) {
            int i = SystemUIDialog.$r8$clinit;
            return create(delegate, context, R.style.Theme_SystemUI_Dialog, true);
        }

        public final SystemUIDialog create(DialogDelegate dialogDelegate, Context context, int i, boolean z) {
            return new SystemUIDialog(context, i, true, this.mSystemUIDialogManager, this.mBroadcastDispatcher, this.mDialogTransitionAnimator, dialogDelegate, z);
        }
    }

    public SystemUIDialog(Context context, int i, boolean z, SystemUIDialogManager systemUIDialogManager, BroadcastDispatcher broadcastDispatcher, DialogTransitionAnimator dialogTransitionAnimator, DialogDelegate dialogDelegate, boolean z2) {
        super(context, i);
        this.mHandler = new Handler();
        this.mLastWidth = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.mLastHeight = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.mLastConfigurationWidthDp = -1;
        this.mLastConfigurationHeightDp = -1;
        this.mOnCreateRunnables = new ArrayList();
        this.mContext = context;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mDelegate = dialogDelegate;
        applyFlags(this, true);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.setTitle(getClass().getSimpleName());
        getWindow().setAttributes(attributes);
        this.mDismissReceiver = z ? new DismissReceiver(this, broadcastDispatcher, dialogTransitionAnimator, z2) : null;
        this.mDialogManager = systemUIDialogManager;
    }

    public void start() {
    }

    public void stop() {
    }
}
