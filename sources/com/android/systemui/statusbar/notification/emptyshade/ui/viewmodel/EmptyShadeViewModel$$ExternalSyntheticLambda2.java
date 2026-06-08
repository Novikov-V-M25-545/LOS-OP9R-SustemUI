package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import android.os.Build;
import android.util.Log;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.notification.emptyshade.ui.shared.model.IconMessageModel;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda2 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.show_icon_in_empty_shade to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.show_icon_in_empty_shade to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.systemui.show_icon_in_empty_shade to be enabled.");
        }
        return FlowKt.flowOf(new IconMessageModel(new Icon.Resource(R.drawable.ic_error_outline, null), "Something went wrong"));
    }
}
