package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MuxPromptKt {
    public static final MuxLifecycle switchPromptImpl(NameData nameData, Function1 function1, Function1 function12, MutableMapK.Factory factory) {
        MuxPromptActivator muxPromptActivator = new MuxPromptActivator();
        muxPromptActivator.nameData = nameData;
        muxPromptActivator.getStorage = function1;
        muxPromptActivator.storeFactory = factory;
        muxPromptActivator.getPatches = function12;
        TaggingKt.forceInit(nameData);
        VarHandle.storeStoreFence();
        return new MuxLifecycle(new MuxLifecycleState.Inactive(muxPromptActivator));
    }
}
