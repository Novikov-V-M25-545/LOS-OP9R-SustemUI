package com.android.systemui.statusbar.policy;

import android.content.Context;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherController {
    public final ActivityStarter activityStarter;
    public final Context applicationContext;
    public final Map callbackCompatMap;
    public final Lazy guestUserInteractor$delegate;
    public final dagger.Lazy guestUserInteractorLazy;
    public final Lazy keyguardInteractor$delegate;
    public final dagger.Lazy keyguardInteractorLazy;
    public final Lazy mUserSwitcherInteractor$delegate;
    public final dagger.Lazy userSwitcherInteractorLazy;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface UserSwitchCallback {
        void onUserSwitched();
    }

    public UserSwitcherController(Context context, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, ActivityStarter activityStarter) {
        this.applicationContext = context;
        this.userSwitcherInteractorLazy = lazy;
        this.guestUserInteractorLazy = lazy2;
        this.keyguardInteractorLazy = lazy3;
        this.activityStarter = activityStarter;
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda0 = new UserSwitcherController$$ExternalSyntheticLambda0(0);
        userSwitcherController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitcherInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda0);
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda02 = new UserSwitcherController$$ExternalSyntheticLambda0(1);
        userSwitcherController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.guestUserInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda02);
        UserSwitcherController$$ExternalSyntheticLambda0 userSwitcherController$$ExternalSyntheticLambda03 = new UserSwitcherController$$ExternalSyntheticLambda0(2);
        userSwitcherController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardInteractor$delegate = LazyKt__LazyJVMKt.lazy(userSwitcherController$$ExternalSyntheticLambda03);
        this.callbackCompatMap = new LinkedHashMap();
    }

    public final void addUserSwitchCallback(UserSwitchCallback userSwitchCallback) {
        UserSwitcherController$addUserSwitchCallback$interactorCallback$1 userSwitcherController$addUserSwitchCallback$interactorCallback$1 = new UserSwitcherController$addUserSwitchCallback$interactorCallback$1();
        userSwitcherController$addUserSwitchCallback$interactorCallback$1.$callback = userSwitchCallback;
        VarHandle.storeStoreFence();
        this.callbackCompatMap.put(userSwitchCallback, userSwitcherController$addUserSwitchCallback$interactorCallback$1);
        getMUserSwitcherInteractor().addCallback(userSwitcherController$addUserSwitchCallback$interactorCallback$1);
    }

    public final UserSwitcherInteractor getMUserSwitcherInteractor() {
        return (UserSwitcherInteractor) this.mUserSwitcherInteractor$delegate.getValue();
    }
}
