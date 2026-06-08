package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppControlView extends LinearLayout {
    public TextView channelName;
    public ImageView iconView;

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public MaterialSwitch f58switch;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.AppControlView$onFinishInflate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ AppControlView this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaterialSwitch materialSwitch = this.this$0.f58switch;
            if (materialSwitch == null) {
                materialSwitch = null;
            }
            materialSwitch.toggle();
        }
    }

    public AppControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        this.iconView = (ImageView) requireViewById(R.id.icon);
        this.channelName = (TextView) requireViewById(R.id.app_name);
        this.f58switch = (MaterialSwitch) requireViewById(R.id.material_toggle);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        setOnClickListener(anonymousClass1);
    }
}
