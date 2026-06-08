package androidx.compose.ui.text.input;

import android.R;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.core.view.SoftwareKeyboardControllerCompat;
import androidx.core.view.SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0;
import androidx.core.view.SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextInputServiceAndroid$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TextInputServiceAndroid f$0;

    @Override // java.lang.Runnable
    public final void run() {
        WindowInsetsController windowInsetsController;
        View view;
        View viewFindFocus;
        TextInputServiceAndroid textInputServiceAndroid = this.f$0;
        InputMethodManagerImpl inputMethodManagerImpl = textInputServiceAndroid.inputMethodManager;
        textInputServiceAndroid.frameCallback = null;
        MutableVector mutableVector = textInputServiceAndroid.textInputCommandQueue;
        AndroidComposeView androidComposeView = textInputServiceAndroid.view;
        if (!androidComposeView.isFocused() && (viewFindFocus = androidComposeView.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
            mutableVector.clear();
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            TextInputServiceAndroid.TextInputCommand textInputCommand = (TextInputServiceAndroid.TextInputCommand) objArr[i2];
            int iOrdinal = textInputCommand.ordinal();
            if (iOrdinal == 0) {
                Boolean bool = Boolean.TRUE;
                ref$ObjectRef.element = bool;
                ref$ObjectRef2.element = bool;
            } else if (iOrdinal == 1) {
                Boolean bool2 = Boolean.FALSE;
                ref$ObjectRef.element = bool2;
                ref$ObjectRef2.element = bool2;
            } else {
                if (iOrdinal != 2 && iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.areEqual(ref$ObjectRef.element, Boolean.FALSE)) {
                    ref$ObjectRef2.element = Boolean.valueOf(textInputCommand == TextInputServiceAndroid.TextInputCommand.ShowKeyboard);
                }
            }
        }
        mutableVector.clear();
        if (Intrinsics.areEqual(ref$ObjectRef.element, Boolean.TRUE)) {
            ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).restartInput(inputMethodManagerImpl.view);
        }
        Boolean bool3 = (Boolean) ref$ObjectRef2.element;
        if (bool3 != null) {
            if (bool3.booleanValue()) {
                SoftwareKeyboardControllerCompat.Impl30 impl30 = inputMethodManagerImpl.softwareKeyboardControllerCompat.mImpl;
                View view2 = impl30.mView;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
                if (windowInsetsController != null) {
                    windowInsetsController.show(WindowInsets.Type.ime());
                }
                View viewFindViewById = impl30.mView$1;
                if (viewFindViewById != null) {
                    if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                        viewFindViewById.requestFocus();
                    } else {
                        viewFindViewById = viewFindViewById.getRootView().findFocus();
                    }
                    if (viewFindViewById == null) {
                        viewFindViewById = impl30.mView$1.getRootView().findViewById(R.id.content);
                    }
                    if (viewFindViewById != null && viewFindViewById.hasWindowFocus()) {
                        SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0 = new SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0();
                        softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0.f$0 = viewFindViewById;
                        VarHandle.storeStoreFence();
                        viewFindViewById.post(softwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0);
                    }
                }
            } else {
                SoftwareKeyboardControllerCompat.Impl30 impl302 = inputMethodManagerImpl.softwareKeyboardControllerCompat.mImpl;
                View view3 = impl302.mView;
                windowInsetsController = view3 != null ? view3.getWindowInsetsController() : null;
                if (windowInsetsController != null) {
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0 softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0 = new SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0();
                    softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0.f$0 = atomicBoolean;
                    VarHandle.storeStoreFence();
                    windowInsetsController.addOnControllableInsetsChangedListener(softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0);
                    if (!atomicBoolean.get() && (view = impl302.mView) != null) {
                        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(impl302.mView.getWindowToken(), 0);
                    }
                    windowInsetsController.removeOnControllableInsetsChangedListener(softwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0);
                    windowInsetsController.hide(WindowInsets.Type.ime());
                } else {
                    View view4 = impl302.mView$1;
                    if (view4 != null) {
                        ((InputMethodManager) view4.getContext().getSystemService("input_method")).hideSoftInputFromWindow(impl302.mView$1.getWindowToken(), 0);
                    }
                }
            }
        }
        if (Intrinsics.areEqual(ref$ObjectRef.element, Boolean.FALSE)) {
            ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).restartInput(inputMethodManagerImpl.view);
        }
    }
}
