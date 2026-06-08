package com.android.systemui.display.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.android.systemui.common.ui.view.ViewExtKt;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExternalDisplayConnectionDialogDelegate implements DialogDelegate {
    public final int defaultDialogBottomInset;
    public Button dismissButton;
    public final ExternalDisplayConnectionDialogDelegate$insetsAnimationCallback$1 insetsAnimationCallback = new WindowInsetsAnimation.Callback() { // from class: com.android.systemui.display.ui.view.ExternalDisplayConnectionDialogDelegate$insetsAnimationCallback$1
        public WindowInsets lastInsets;

        {
            super(0);
        }

        @Override // android.view.WindowInsetsAnimation.Callback
        public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
            WindowInsets windowInsets = this.lastInsets;
            if (windowInsets != null) {
                int typeMask = windowInsetsAnimation.getTypeMask();
                int iNavigationBars = WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout();
                if ((typeMask & iNavigationBars) != 0) {
                    ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate = this.this$0;
                    Insets insets = windowInsets.getInsets(iNavigationBars);
                    Button button = externalDisplayConnectionDialogDelegate.dismissButton;
                    if (button == null) {
                        button = null;
                    }
                    ViewExtKt.updateMargin$default(button, 0, 0, 0, Math.max(insets.bottom, externalDisplayConnectionDialogDelegate.defaultDialogBottomInset), 7);
                }
            }
        }

        @Override // android.view.WindowInsetsAnimation.Callback
        public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
            this.lastInsets = windowInsets;
            Iterator it = list.iterator();
            int typeMask = 0;
            while (it.hasNext()) {
                typeMask |= ((WindowInsetsAnimation) it.next()).getTypeMask();
            }
            int iNavigationBars = WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout();
            if ((typeMask & iNavigationBars) != 0) {
                ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate = this.this$0;
                Insets insets = windowInsets.getInsets(iNavigationBars);
                Button button = externalDisplayConnectionDialogDelegate.dismissButton;
                if (button == null) {
                    button = null;
                }
                ViewExtKt.updateMargin$default(button, 0, 0, 0, Math.max(insets.bottom, externalDisplayConnectionDialogDelegate.defaultDialogBottomInset), 7);
            }
            return windowInsets;
        }
    };
    public final Function0 insetsProvider;
    public final boolean isInKioskMode;
    public final View.OnClickListener onCancelClickListener;
    public final View.OnClickListener onStartDesktopClickListener;
    public final View.OnClickListener onStartMirroringClickListener;
    public boolean optionSelected;
    public final CompoundButton.OnCheckedChangeListener rememberChoiceCheckBoxListener;
    public final boolean showConcurrentDisplayInfo;

    /* JADX INFO: renamed from: com.android.systemui.display.ui.view.ExternalDisplayConnectionDialogDelegate$onCreate$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements DialogInterface.OnDismissListener {
        public /* synthetic */ ExternalDisplayConnectionDialogDelegate this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ExternalDisplayConnectionDialogDelegate externalDisplayConnectionDialogDelegate = this.this$0;
            if (externalDisplayConnectionDialogDelegate.optionSelected) {
                return;
            }
            externalDisplayConnectionDialogDelegate.onCancelClickListener.onClick(null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.display.ui.view.ExternalDisplayConnectionDialogDelegate$insetsAnimationCallback$1] */
    public ExternalDisplayConnectionDialogDelegate(Context context, boolean z, boolean z2, CompoundButton.OnCheckedChangeListener onCheckedChangeListener, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, Function0 function0) {
        this.showConcurrentDisplayInfo = z;
        this.isInKioskMode = z2;
        this.rememberChoiceCheckBoxListener = onCheckedChangeListener;
        this.onStartDesktopClickListener = onClickListener;
        this.onStartMirroringClickListener = onClickListener2;
        this.onCancelClickListener = onClickListener3;
        this.insetsProvider = function0;
        this.defaultDialogBottomInset = context.getResources().getDimensionPixelSize(R.dimen.dialog_bottom_padding);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        Insets insets = (Insets) this.insetsProvider.invoke();
        Button button = this.dismissButton;
        if (button == null) {
            button = null;
        }
        ViewExtKt.updateMargin$default(button, 0, 0, 0, Math.max(insets.bottom, this.defaultDialogBottomInset), 7);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        dialog.setContentView(R.layout.connected_display_dialog_2);
        CheckBox checkBox = (CheckBox) dialog.requireViewById(R.id.save_connection_preference);
        boolean z = this.isInKioskMode;
        if (z) {
            checkBox.setVisibility(8);
        } else {
            checkBox.setVisibility(0);
            checkBox.setOnCheckedChangeListener(this.rememberChoiceCheckBoxListener);
        }
        Button button = (Button) dialog.requireViewById(R.id.start_desktop_mode);
        if (z) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            ExternalDisplayConnectionDialogDelegate$onCreate$2$1 externalDisplayConnectionDialogDelegate$onCreate$2$1 = new ExternalDisplayConnectionDialogDelegate$onCreate$2$1(0);
            externalDisplayConnectionDialogDelegate$onCreate$2$1.this$0 = this;
            externalDisplayConnectionDialogDelegate$onCreate$2$1.$this_apply = button;
            VarHandle.storeStoreFence();
            button.setOnClickListener(externalDisplayConnectionDialogDelegate$onCreate$2$1);
        }
        Button button2 = (Button) dialog.requireViewById(R.id.start_mirroring);
        ExternalDisplayConnectionDialogDelegate$onCreate$2$1 externalDisplayConnectionDialogDelegate$onCreate$2$12 = new ExternalDisplayConnectionDialogDelegate$onCreate$2$1(1);
        externalDisplayConnectionDialogDelegate$onCreate$2$12.this$0 = this;
        externalDisplayConnectionDialogDelegate$onCreate$2$12.$this_apply = button2;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(externalDisplayConnectionDialogDelegate$onCreate$2$12);
        Button button3 = (Button) dialog.requireViewById(R.id.cancel);
        button3.setOnClickListener(this.onCancelClickListener);
        this.dismissButton = button3;
        ((TextView) dialog.requireViewById(R.id.dual_display_warning)).setVisibility(this.showConcurrentDisplayInfo ? 0 : 8);
        dialog.requireViewById(R.id.cd_bottom_sheet);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(anonymousClass6);
        Insets insets = (Insets) this.insetsProvider.invoke();
        Button button4 = this.dismissButton;
        if (button4 == null) {
            button4 = null;
        }
        ViewExtKt.updateMargin$default(button4, 0, 0, 0, Math.max(insets.bottom, this.defaultDialogBottomInset), 7);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        View decorView;
        Window window = dialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setWindowInsetsAnimationCallback(this.insetsAnimationCallback);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        View decorView;
        Window window = dialog.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setWindowInsetsAnimationCallback(null);
    }
}
