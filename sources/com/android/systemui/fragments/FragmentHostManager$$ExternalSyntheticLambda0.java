package com.android.systemui.fragments;

import android.app.Fragment;
import com.android.systemui.fragments.FragmentHostManager;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentHostManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Fragment f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Fragment fragment = this.f$1;
        FragmentHostManager.FragmentListener fragmentListener = (FragmentHostManager.FragmentListener) obj;
        switch (i) {
            case 0:
                fragmentListener.onFragmentViewCreated(fragment);
                break;
            default:
                fragmentListener.onFragmentViewDestroyed(fragment);
                break;
        }
    }
}
