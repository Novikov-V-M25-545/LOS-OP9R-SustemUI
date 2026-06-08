package com.android.systemui.ambient.touch.dagger;

import androidx.lifecycle.LifecycleOwner;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface AmbientTouchComponent {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        AmbientTouchComponent create(LifecycleOwner lifecycleOwner, Set set, String str, int i);
    }
}
