package androidx.fragment.app;

import androidx.core.util.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentActivity$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FragmentActivity f$0;

    public /* synthetic */ FragmentActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FragmentActivity fragmentActivity = this.f$0;
        switch (i) {
            case 0:
                fragmentActivity.mFragments.noteStateNotSaved();
                break;
            default:
                fragmentActivity.mFragments.noteStateNotSaved();
                break;
        }
    }
}
