package com.android.systemui.statusbar.chips.mediaprojection.ui.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EndMediaProjectionDialogHelper {
    public final Context applicationContext;
    public final SystemUIDialog.Factory dialogFactory;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper$wrapStopAction$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ FunctionReferenceImpl $stopAction;
        public /* synthetic */ EndMediaProjectionDialogHelper this$0;

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            this.this$0.dialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
            this.$stopAction.invoke();
        }
    }

    public EndMediaProjectionDialogHelper(Context context, SystemUIDialog.Factory factory, DialogTransitionAnimator dialogTransitionAnimator, PackageManager packageManager) {
        this.applicationContext = context;
        this.dialogFactory = factory;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.packageManager = packageManager;
    }

    public final SystemUIDialog createDialog(Context context, SystemUIDialog.Delegate delegate) {
        if (!Intrinsics.areEqual(context, this.applicationContext)) {
            context = context.createDisplayContext(context.getDisplay());
        }
        return this.dialogFactory.create(context, delegate);
    }

    public final CharSequence getAppName(String str) {
        try {
            return this.packageManager.getApplicationInfo(str, 0).loadLabel(this.packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("EndMediaProjectionDialogHelper", "Failed to find application info for package: " + str + " when creating end media projection dialog", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AnonymousClass1 wrapStopAction(Function0 function0) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$stopAction = (FunctionReferenceImpl) function0;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
