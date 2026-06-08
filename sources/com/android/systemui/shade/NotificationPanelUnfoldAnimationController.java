package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import kotlin.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationPanelUnfoldAnimationController {
    public CoroutineScope backgroundScope;
    public Context context;
    public NotificationPanelUnfoldAnimationController$$ExternalSyntheticLambda0 filterShade;
    public UnfoldTransitionProgressProvider progressProvider;
    public Lazy scopedProgressProvider$delegate;
    public dagger.Lazy shadeDisplaysInteractor;
    public Lazy translateAnimator$delegate;
    public Lazy translateAnimatorStatusBar$delegate;
}
