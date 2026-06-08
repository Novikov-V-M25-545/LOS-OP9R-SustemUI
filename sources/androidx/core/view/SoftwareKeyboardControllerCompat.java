package androidx.core.view;

import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SoftwareKeyboardControllerCompat {
    public final Impl30 mImpl;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Impl30 {
        public View mView;
        public View mView$1;
    }

    public SoftwareKeyboardControllerCompat(View view) {
        Impl30 impl30 = new Impl30();
        impl30.mView$1 = view;
        impl30.mView = view;
        VarHandle.storeStoreFence();
        this.mImpl = impl30;
    }
}
