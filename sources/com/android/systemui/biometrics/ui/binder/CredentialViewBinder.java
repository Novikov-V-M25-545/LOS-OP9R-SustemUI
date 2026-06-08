package com.android.systemui.biometrics.ui.binder;

import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ImeAwareEditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.ui.CredentialPasswordView;
import com.android.systemui.biometrics.ui.CredentialPatternView;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CredentialViewBinder {
    public static void bind$default(ViewGroup viewGroup, AuthContainerView authContainerView, CredentialViewModel credentialViewModel, AuthPanelController authPanelController, Spaghetti.Callback callback) {
        TextView textView = (TextView) viewGroup.requireViewById(R.id.title);
        TextView textView2 = (TextView) viewGroup.requireViewById(R.id.subtitle);
        TextView textView3 = (TextView) viewGroup.requireViewById(R.id.description);
        LinearLayout linearLayout = (LinearLayout) viewGroup.requireViewById(R.id.customized_view_container);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.icon);
        TextView textView4 = (TextView) viewGroup.requireViewById(R.id.error);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.back_button);
        Button button = (Button) viewGroup.findViewById(R.id.cancel_button);
        Button button2 = (Button) viewGroup.requireViewById(R.id.emergencyCallButton);
        Button button3 = (Button) viewGroup.findViewById(R.id.fallback_button);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (imageButton != null) {
            CredentialViewBinder$bind$1 credentialViewBinder$bind$1 = new CredentialViewBinder$bind$1(0);
            credentialViewBinder$bind$1.$host = authContainerView;
            VarHandle.storeStoreFence();
            imageButton.setOnClickListener(credentialViewBinder$bind$1);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(viewGroup, null, new CredentialViewBinder$bind$2(false, authPanelController, viewGroup, credentialViewModel, textView, textView2, textView3, linearLayout, callback, imageView, button2, ref$ObjectRef, 3000L, textView4, button, authContainerView, imageButton, button3, null), 3);
        if (button != null) {
            CredentialViewBinder$bind$1 credentialViewBinder$bind$12 = new CredentialViewBinder$bind$1(1);
            credentialViewBinder$bind$12.$host = authContainerView;
            VarHandle.storeStoreFence();
            button.setOnClickListener(credentialViewBinder$bind$12);
        }
        if (!(viewGroup instanceof CredentialPasswordView)) {
            if (!(viewGroup instanceof CredentialPatternView)) {
                throw new IllegalStateException("unexpected view type: ".concat(viewGroup.getClass().getName()));
            }
            CredentialPatternView credentialPatternView = (CredentialPatternView) viewGroup;
            RepeatWhenAttachedKt.repeatWhenAttached$default(credentialPatternView, null, new CredentialPatternViewBinder$bind$1(credentialPatternView.requireViewById(R.id.lockPattern), authContainerView, credentialViewModel, null), 3);
            return;
        }
        CredentialPasswordView credentialPasswordView = (CredentialPasswordView) viewGroup;
        Object systemService = credentialPasswordView.getContext().getSystemService((Class<Object>) InputMethodManager.class);
        systemService.getClass();
        ImeAwareEditText imeAwareEditTextRequireViewById = credentialPasswordView.requireViewById(R.id.lockPassword);
        CredentialPasswordViewBinder$bind$onBackInvokedCallback$1 credentialPasswordViewBinder$bind$onBackInvokedCallback$1 = new CredentialPasswordViewBinder$bind$onBackInvokedCallback$1();
        credentialPasswordViewBinder$bind$onBackInvokedCallback$1.$host = authContainerView;
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(credentialPasswordView, null, new CredentialPasswordViewBinder$bind$1(credentialViewModel, imeAwareEditTextRequireViewById, true, credentialPasswordViewBinder$bind$onBackInvokedCallback$1, credentialPasswordView, (InputMethodManager) systemService, authContainerView, null), 3);
    }
}
