package com.android.systemui.animation;

import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteAnimationTargetCompat$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ boolean f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean z = this.f$0;
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        if (change.getActivityComponent() != null) {
            return false;
        }
        return z ? TransitionUtil.isWallpaper(change) : TransitionUtil.isNonApp(change);
    }
}
