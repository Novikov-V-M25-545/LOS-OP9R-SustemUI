package com.android.keyguard;

import android.content.Context;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.shade.NotificationShadeWindowView;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardUnfoldTransition {
    public Context context;
    public KeyguardUnfoldTransition$$ExternalSyntheticLambda1 filterKeyguard;
    public KeyguardUnfoldTransition$$ExternalSyntheticLambda2 filterKeyguardAndSplitShadeOnly;
    public KeyguardRootView keyguardRootView;
    public NotificationShadeWindowView shadeWindowView;
    public Lazy shortcutButtonsAnimator$delegate;
    public boolean statusViewCentered;
    public Lazy translateAnimator$delegate;
}
