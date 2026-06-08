package com.android.systemui.qs.tileimpl;

import android.content.Context;
import android.util.Log;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.qs.QSFactory;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import dagger.Lazy;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFactoryImpl implements QSFactory {
    public final Provider mCustomTileFactoryProvider;
    public final Lazy mQsHostLazy;
    public final Map mTileMap;

    public QSFactoryImpl(Lazy lazy, dagger.internal.Provider provider, Map map) {
        this.mQsHostLazy = lazy;
        this.mCustomTileFactoryProvider = provider;
        this.mTileMap = map;
    }

    @Override // com.android.systemui.plugins.qs.QSFactory
    public final QSTile createTile(String str) {
        QSTileImpl qSTileImplCreate;
        if (this.mTileMap.containsKey(str)) {
            qSTileImplCreate = (QSTileImpl) ((Provider) this.mTileMap.get(str)).get();
        } else if (str.startsWith("custom(")) {
            DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass55 anonymousClass55 = (DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass55) this.mCustomTileFactoryProvider.get();
            Context userContext = ((QSHostAdapter) this.mQsHostLazy.get()).getUserContext();
            if (!str.startsWith("custom(") || !str.endsWith(")")) {
                throw new IllegalArgumentException("Bad custom tile spec: ".concat(str));
            }
            String strSubstring = str.substring(7, str.length() - 1);
            if (strSubstring.isEmpty()) {
                throw new IllegalArgumentException("Empty custom tile spec action");
            }
            qSTileImplCreate = anonymousClass55.create(strSubstring, userContext);
        } else {
            Log.w("QSFactory", "No stock tile spec: ".concat(str));
            qSTileImplCreate = null;
        }
        if (qSTileImplCreate != null) {
            QSTileImpl.H h = qSTileImplCreate.mHandler;
            h.sendEmptyMessage(12);
            h.sendEmptyMessage(11);
            qSTileImplCreate.setTileSpec(str);
        }
        return qSTileImplCreate;
    }
}
