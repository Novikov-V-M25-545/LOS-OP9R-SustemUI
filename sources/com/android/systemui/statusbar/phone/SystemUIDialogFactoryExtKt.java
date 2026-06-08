package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryController$Companion$$ExternalSyntheticLambda0;
import androidx.savedstate.internal.SavedStateRegistryImpl;
import androidx.savedstate.internal.SynchronizedObject;
import com.android.systemui.util.Assert;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemUIDialogFactoryExtKt {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogDelegate {
        public /* synthetic */ Integer $dialogGravity;

        @Override // com.android.systemui.statusbar.phone.DialogDelegate
        public final void onCreate(Dialog dialog, Bundle bundle) {
            SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
            Integer num = this.$dialogGravity;
            if (num != null) {
                int iIntValue = num.intValue();
                Window window = systemUIDialog.getWindow();
                if (window != null) {
                    window.setGravity(iIntValue);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void DragHandle(android.app.Dialog r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt.DragHandle(android.app.Dialog, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.Modifier bottomSheetClickable(int r2, androidx.compose.runtime.Composer r3, androidx.compose.ui.Modifier r4, kotlin.jvm.functions.Function0 r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.android.systemui.statusbar.phone.bottomSheetClickable (SystemUIDialogFactoryExt.kt:279)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            r0 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r1 = 32
            if (r0 <= r1) goto L19
            boolean r0 = r3.changed(r5)
            if (r0 != 0) goto L1d
        L19:
            r2 = r2 & 48
            if (r2 != r1) goto L1f
        L1d:
            r2 = 1
            goto L20
        L1f:
            r2 = 0
        L20:
            java.lang.Object r0 = r3.rememberedValue()
            if (r2 != 0) goto L2e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L3b
        L2e:
            com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$bottomSheetClickable$1$1 r0 = new com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt$bottomSheetClickable$1$1
            r0.<init>()
            r0.$onClick = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r0)
        L3b:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r0 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r4, r5, r0)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt.bottomSheetClickable(int, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0):androidx.compose.ui.Modifier");
    }

    public static final ComponentSystemUIDialog create(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, DialogDelegate dialogDelegate, Function3 function3) {
        systemUIDialogFactory.getClass();
        Assert.isMainThread();
        ComponentSystemUIDialog componentSystemUIDialog = new ComponentSystemUIDialog(context, i, true, systemUIDialogFactory.dialogManager, systemUIDialogFactory.broadcastDispatcher, systemUIDialogFactory.dialogTransitionAnimator, dialogDelegate, true);
        SavedStateRegistryController$Companion$$ExternalSyntheticLambda0 savedStateRegistryController$Companion$$ExternalSyntheticLambda0 = new SavedStateRegistryController$Companion$$ExternalSyntheticLambda0();
        savedStateRegistryController$Companion$$ExternalSyntheticLambda0.f$0 = componentSystemUIDialog;
        VarHandle.storeStoreFence();
        SavedStateRegistryImpl savedStateRegistryImpl = new SavedStateRegistryImpl();
        savedStateRegistryImpl.owner = componentSystemUIDialog;
        savedStateRegistryImpl.onAttach = savedStateRegistryController$Companion$$ExternalSyntheticLambda0;
        savedStateRegistryImpl.lock = new SynchronizedObject();
        savedStateRegistryImpl.keyToProviders = new LinkedHashMap();
        savedStateRegistryImpl.isAllowingSavingState = true;
        VarHandle.storeStoreFence();
        SavedStateRegistryController savedStateRegistryController = new SavedStateRegistryController();
        savedStateRegistryController.impl = savedStateRegistryImpl;
        SavedStateRegistry savedStateRegistry = new SavedStateRegistry();
        savedStateRegistry.impl = savedStateRegistryImpl;
        VarHandle.storeStoreFence();
        savedStateRegistryController.savedStateRegistry = savedStateRegistry;
        VarHandle.storeStoreFence();
        componentSystemUIDialog.savedStateRegistryController = savedStateRegistryController;
        ComponentSystemUIDialog$onBackPressedDispatcher$1 componentSystemUIDialog$onBackPressedDispatcher$1 = new ComponentSystemUIDialog$onBackPressedDispatcher$1();
        componentSystemUIDialog$onBackPressedDispatcher$1.this$0 = componentSystemUIDialog;
        VarHandle.storeStoreFence();
        componentSystemUIDialog.onBackPressedDispatcher = new OnBackPressedDispatcher(componentSystemUIDialog$onBackPressedDispatcher$1);
        VarHandle.storeStoreFence();
        componentSystemUIDialog.create();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(0);
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$0 = function3;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$1 = componentSystemUIDialog;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-716517866, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0));
        componentSystemUIDialog.setContentView(composeView);
        return componentSystemUIDialog;
    }

    public static ComponentSystemUIDialog create$default(SystemUIDialogFactory systemUIDialogFactory, Context context, int i, Integer num, DialogDelegate dialogDelegate, ComposableLambda composableLambda, int i2) {
        if ((i2 & 1) != 0) {
            context = systemUIDialogFactory.applicationContext;
        }
        if ((i2 & 2) != 0) {
            int i3 = SystemUIDialog.$r8$clinit;
            i = R.style.Theme_SystemUI_Dialog;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        DialogDelegate dialogDelegate2 = dialogDelegate;
        if ((i2 & 16) != 0) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$dialogGravity = num;
            VarHandle.storeStoreFence();
            dialogDelegate2 = anonymousClass1;
        }
        return create(systemUIDialogFactory, context, i, dialogDelegate2, composableLambda);
    }

    /* JADX INFO: renamed from: createBottomSheet-6ZxE2Lo$default, reason: not valid java name */
    public static ComponentSystemUIDialog m2582createBottomSheet6ZxE2Lo$default(SystemUIDialogFactory systemUIDialogFactory, Context context, ComposableLambda composableLambda, boolean z, float f, int i) {
        if ((i & 1) != 0) {
            context = systemUIDialogFactory.applicationContext;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        EdgeToEdgeDialogDelegate edgeToEdgeDialogDelegate = new EdgeToEdgeDialogDelegate();
        SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda1 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda1();
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$0 = z;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$1 = f;
        systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1.f$2 = composableLambda;
        VarHandle.storeStoreFence();
        return create(systemUIDialogFactory, context, R.style.Theme_SystemUI_BottomSheet, edgeToEdgeDialogDelegate, ComposableLambdaKt.composableLambdaInstance(2126763161, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda1));
    }
}
