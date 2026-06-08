package com.android.systemui.display.ui.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.TextView;
import com.android.systemui.statusbar.phone.DialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MirroringConfirmationDialogDelegate implements DialogDelegate {
    public View bottomSheet;
    public final int defaultDialogBottomInset;
    public boolean enabledPressed;
    public final MirroringConfirmationDialogDelegate$insetsAnimationCallback$1 insetsAnimationCallback = new WindowInsetsAnimation.Callback() { // from class: com.android.systemui.display.ui.view.MirroringConfirmationDialogDelegate$insetsAnimationCallback$1
        public WindowInsets lastInsets;

        {
            super(0);
        }

        @Override // android.view.WindowInsetsAnimation.Callback
        public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
            WindowInsets windowInsets = this.lastInsets;
            if (windowInsets != null) {
                int typeMask = windowInsetsAnimation.getTypeMask();
                int iNavigationBars = WindowInsets.Type.navigationBars();
                if ((typeMask & iNavigationBars) != 0) {
                    MirroringConfirmationDialogDelegate mirroringConfirmationDialogDelegate = this.this$0;
                    int i = windowInsets.getInsets(iNavigationBars).bottom;
                    View view = mirroringConfirmationDialogDelegate.bottomSheet;
                    if (view == null) {
                        view = null;
                    }
                    view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(i, mirroringConfirmationDialogDelegate.defaultDialogBottomInset));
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
            int iNavigationBars = WindowInsets.Type.navigationBars();
            if ((typeMask & iNavigationBars) != 0) {
                MirroringConfirmationDialogDelegate mirroringConfirmationDialogDelegate = this.this$0;
                int i = windowInsets.getInsets(iNavigationBars).bottom;
                View view = mirroringConfirmationDialogDelegate.bottomSheet;
                if (view == null) {
                    view = null;
                }
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(i, mirroringConfirmationDialogDelegate.defaultDialogBottomInset));
            }
            return windowInsets;
        }
    };
    public final Function0 navbarBottomInsetsProvider;
    public final View.OnClickListener onCancelMirroring;
    public final View.OnClickListener onStartMirroringClickListener;
    public final boolean showConcurrentDisplayInfo;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public Context context;
        public SystemUIBottomSheetDialog.Factory dialogFactory;
    }

    /* JADX INFO: renamed from: com.android.systemui.display.ui.view.MirroringConfirmationDialogDelegate$onCreate$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DialogInterface.OnDismissListener {
        public /* synthetic */ MirroringConfirmationDialogDelegate this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            MirroringConfirmationDialogDelegate mirroringConfirmationDialogDelegate = this.this$0;
            if (mirroringConfirmationDialogDelegate.enabledPressed) {
                return;
            }
            mirroringConfirmationDialogDelegate.onCancelMirroring.onClick(null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.display.ui.view.MirroringConfirmationDialogDelegate$insetsAnimationCallback$1] */
    public MirroringConfirmationDialogDelegate(Context context, boolean z, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, Function0 function0) {
        this.showConcurrentDisplayInfo = z;
        this.onStartMirroringClickListener = onClickListener;
        this.onCancelMirroring = onClickListener2;
        this.navbarBottomInsetsProvider = function0;
        this.defaultDialogBottomInset = context.getResources().getDimensionPixelSize(R.dimen.dialog_bottom_padding);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        int iIntValue = ((Number) this.navbarBottomInsetsProvider.invoke()).intValue();
        View view = this.bottomSheet;
        if (view == null) {
            view = null;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(iIntValue, this.defaultDialogBottomInset));
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        dialog.setContentView(R.layout.connected_display_dialog);
        ((TextView) dialog.requireViewById(R.id.enable_display)).setOnClickListener(this.onStartMirroringClickListener);
        this.enabledPressed = true;
        ((TextView) dialog.requireViewById(R.id.cancel)).setOnClickListener(this.onCancelMirroring);
        ((TextView) dialog.requireViewById(R.id.dual_display_warning)).setVisibility(this.showConcurrentDisplayInfo ? 0 : 8);
        this.bottomSheet = dialog.requireViewById(R.id.cd_bottom_sheet);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        dialog.setOnDismissListener(anonymousClass4);
        int iIntValue = ((Number) this.navbarBottomInsetsProvider.invoke()).intValue();
        View view = this.bottomSheet;
        if (view == null) {
            view = null;
        }
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.max(iIntValue, this.defaultDialogBottomInset));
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
