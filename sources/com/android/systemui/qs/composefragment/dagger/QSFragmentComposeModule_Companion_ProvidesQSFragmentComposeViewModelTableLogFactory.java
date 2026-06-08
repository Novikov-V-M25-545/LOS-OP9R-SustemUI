package com.android.systemui.qs.composefragment.dagger;

import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSFragmentComposeModule_Companion_ProvidesQSFragmentComposeViewModelTableLogFactory implements Provider {
    public static TableLogBufferImpl providesQSFragmentComposeViewModelTableLog(TableLogBufferFactoryImpl tableLogBufferFactoryImpl) {
        return tableLogBufferFactoryImpl.create(200, "QSFragmentComposeViewModel");
    }
}
