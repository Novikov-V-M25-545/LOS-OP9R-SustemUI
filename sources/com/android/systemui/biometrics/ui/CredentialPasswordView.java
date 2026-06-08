package com.android.systemui.biometrics.ui;

import android.content.Context;
import android.graphics.Insets;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.ui.binder.CredentialViewBinder;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialPasswordView extends LinearLayout implements CredentialView, View.OnApplyWindowInsetsListener {
    public static final /* synthetic */ int $r8$clinit = 0;

    public CredentialPasswordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        CredentialPasswordView$$ExternalSyntheticLambda0 credentialPasswordView$$ExternalSyntheticLambda0 = new CredentialPasswordView$$ExternalSyntheticLambda0();
        credentialPasswordView$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        LazyKt__LazyJVMKt.lazy(credentialPasswordView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.biometrics.ui.CredentialView
    public final void init(CredentialViewModel credentialViewModel, AuthContainerView authContainerView, AuthPanelController authPanelController, Spaghetti.Callback callback) {
        CredentialViewBinder.bind$default(this, authContainerView, credentialViewModel, authPanelController, callback);
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        TextView textView;
        Insets insets = windowInsets.getInsets(WindowInsets.Type.statusBars());
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.displayCutout());
        Insets insets3 = windowInsets.getInsets(WindowInsets.Type.ime());
        Insets insets4 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
        if (insets3.bottom != 0 && (textView = (TextView) findViewById(R.id.title)) != null) {
            textView.setSingleLine(false);
            textView.setEllipsize(null);
            textView.setSelected(false);
        }
        int i = insets2.left;
        int i2 = insets.top;
        int i3 = insets2.top;
        if (i2 < i3) {
            i2 = i3;
        }
        int i4 = insets2.right;
        int i5 = insets3.bottom;
        if (i5 == 0) {
            i5 = insets4.bottom;
        }
        setPadding(i, i2, i4, i5);
        return WindowInsets.CONSUMED;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setOnApplyWindowInsetsListener(this);
    }
}
