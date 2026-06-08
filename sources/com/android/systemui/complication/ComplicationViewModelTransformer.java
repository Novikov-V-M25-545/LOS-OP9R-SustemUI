package com.android.systemui.complication;

import com.android.systemui.complication.ComplicationId;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationViewModelTransformer {
    public ComplicationId.Factory mComplicationIdFactory;
    public HashMap mComplicationIdMapping;
    public DaggerReferenceGlobalRootComponent.ComplicationViewModelComponentFactory mViewModelComponentFactory;
}
