package com.android.systemui.keyguard.ui.transitions;

import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface PrimaryBouncerTransition {
    Flow getNotificationBlurRadius();

    Flow getWindowBlurRadius();
}
