package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.graphics.Insets;
import android.os.Bundle;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipController f$0;

    public /* synthetic */ PipController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        final PipController pipController = this.f$0;
        switch (i) {
            case 0:
                ShellCommandHandler shellCommandHandler = pipController.mShellCommandHandler;
                PipController$$ExternalSyntheticLambda1 pipController$$ExternalSyntheticLambda1 = new PipController$$ExternalSyntheticLambda1();
                pipController$$ExternalSyntheticLambda1.f$0 = pipController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(pipController$$ExternalSyntheticLambda1, pipController);
                PipDisplayLayoutState pipDisplayLayoutState = pipController.mPipDisplayLayoutState;
                pipDisplayLayoutState.setDisplayId(pipController.mContext.getDisplayId());
                Context context = pipController.mContext;
                pipDisplayLayoutState.mDisplayLayout.set(new DisplayLayout(context, context.getDisplay()));
                DisplayController displayController = pipController.mDisplayController;
                displayController.addDisplayChangingController(pipController);
                displayController.addDisplayWindowListener(pipController);
                DisplayInsetsController displayInsetsController = pipController.mDisplayInsetsController;
                int i2 = pipDisplayLayoutState.mDisplayId;
                displayInsetsController.addInsetsChangedListener(i2, new ImeListener(displayController, i2) { // from class: com.android.wm.shell.pip2.phone.PipController.1
                    public AnonymousClass1(DisplayController displayController2, int i22) {
                        super(displayController2, i22);
                    }

                    @Override // com.android.wm.shell.common.ImeListener
                    public final void onImeVisibilityChanged(boolean z, int i3) {
                        PipTouchHandler pipTouchHandler = PipController.this.mPipTouchHandler;
                        pipTouchHandler.mIsImeShowing = z;
                        pipTouchHandler.mImeHeight = i3;
                        pipTouchHandler.updateMovementBounds();
                        PipTransitionState pipTransitionState = pipTouchHandler.mPipTransitionState;
                        PipTouchHandler$$ExternalSyntheticLambda13 pipTouchHandler$$ExternalSyntheticLambda13 = new PipTouchHandler$$ExternalSyntheticLambda13();
                        pipTouchHandler$$ExternalSyntheticLambda13.f$0 = pipTouchHandler;
                        pipTouchHandler$$ExternalSyntheticLambda13.f$1 = z;
                        VarHandle.storeStoreFence();
                        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipTouchHandler$$ExternalSyntheticLambda13);
                    }
                });
                int i3 = pipDisplayLayoutState.mDisplayId;
                PipController.AnonymousClass2 anonymousClass2 = new PipController.AnonymousClass2();
                anonymousClass2.this$0 = pipController;
                anonymousClass2.displayController = displayController2;
                anonymousClass2.displayId = i3;
                anonymousClass2.oldInsets = Insets.NONE;
                VarHandle.storeStoreFence();
                displayInsetsController.addInsetsChangedListener(i3, anonymousClass2);
                ShellController shellController = pipController.mShellController;
                PipController$$ExternalSyntheticLambda2 pipController$$ExternalSyntheticLambda2 = new PipController$$ExternalSyntheticLambda2();
                pipController$$ExternalSyntheticLambda2.f$0 = pipController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.common.pip.IPip", pipController$$ExternalSyntheticLambda2, pipController);
                shellController.addConfigurationChangeListener(pipController);
                TaskStackListenerImpl taskStackListenerImpl = pipController.mTaskStackListener;
                PipController.AnonymousClass3 anonymousClass3 = new PipController.AnonymousClass3();
                anonymousClass3.this$0 = pipController;
                VarHandle.storeStoreFence();
                taskStackListenerImpl.addListener(anonymousClass3);
                TabletopModeController tabletopModeController = pipController.mTabletopModeController;
                PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3();
                pipController$$ExternalSyntheticLambda3.f$0 = pipController;
                VarHandle.storeStoreFence();
                if (!tabletopModeController.mListeners.contains(pipController$$ExternalSyntheticLambda3)) {
                    tabletopModeController.mListeners.add(pipController$$ExternalSyntheticLambda3);
                    pipController$$ExternalSyntheticLambda3.onTabletopModeChanged(tabletopModeController.isInTabletopMode());
                }
                pipController.mPipAppOpsListener.mCallback = pipController.mPipTouchHandler.mMotionHelper;
                break;
            default:
                pipController.getClass();
                Bundle bundle = new Bundle();
                bundle.putBoolean("display_change_pip_bounds_update", true);
                pipController.mPipTransitionState.setState(5, bundle);
                break;
        }
    }
}
