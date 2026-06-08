package com.android.systemui.qs.customize;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArraySet;
import android.widget.Button;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileQueryHelper {
    public Executor mBgExecutor;
    public Context mContext;
    public boolean mFinished;
    public TileAdapter mListener;
    public Executor mMainExecutor;
    public ArraySet mSpecs;
    public ArrayList mTiles;
    public UserTracker mUserTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileCollector implements QSTile.Callback {
        public QSHostAdapter mQSHost;
        public List mQSTileList;
        public /* synthetic */ TileQueryHelper this$0;

        @Override // com.android.systemui.plugins.qs.QSTile.Callback
        public final void onStateChanged(QSTile.State state) {
            TileQueryHelper tileQueryHelper = this.this$0;
            boolean z = true;
            for (TilePair tilePair : this.mQSTileList) {
                boolean z2 = tilePair.mReady;
                QSTile qSTile = tilePair.mTile;
                if (!z2 && qSTile.isTileReady()) {
                    qSTile.removeCallback(this);
                    qSTile.setListening(this, false);
                    tilePair.mReady = true;
                } else if (!tilePair.mReady) {
                    z = false;
                }
            }
            if (z) {
                Iterator it = this.mQSTileList.iterator();
                while (it.hasNext()) {
                    QSTile qSTile2 = ((TilePair) it.next()).mTile;
                    QSTile.State stateCopy = qSTile2.getState().copy();
                    stateCopy.label = qSTile2.getTileLabel();
                    qSTile2.destroy();
                    tileQueryHelper.addTile(qSTile2.getTileSpec(), null, stateCopy, true);
                }
                tileQueryHelper.getClass();
                ArrayList arrayList = new ArrayList(tileQueryHelper.mTiles);
                Executor executor = tileQueryHelper.mMainExecutor;
                TileQueryHelper$$ExternalSyntheticLambda1 tileQueryHelper$$ExternalSyntheticLambda1 = new TileQueryHelper$$ExternalSyntheticLambda1();
                tileQueryHelper$$ExternalSyntheticLambda1.f$0 = tileQueryHelper;
                tileQueryHelper$$ExternalSyntheticLambda1.f$1 = arrayList;
                tileQueryHelper$$ExternalSyntheticLambda1.f$2 = false;
                VarHandle.storeStoreFence();
                executor.execute(tileQueryHelper$$ExternalSyntheticLambda1);
                QSHostAdapter qSHostAdapter = this.mQSHost;
                Executor executor2 = tileQueryHelper.mBgExecutor;
                TileQueryHelper$$ExternalSyntheticLambda0 tileQueryHelper$$ExternalSyntheticLambda0 = new TileQueryHelper$$ExternalSyntheticLambda0();
                tileQueryHelper$$ExternalSyntheticLambda0.f$0 = tileQueryHelper;
                tileQueryHelper$$ExternalSyntheticLambda0.f$1 = qSHostAdapter;
                VarHandle.storeStoreFence();
                executor2.execute(tileQueryHelper$$ExternalSyntheticLambda0);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileInfo {
        public boolean isSystem;
        public String spec;
        public QSTile.State state;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TilePair {
        public boolean mReady;
        public QSTile mTile;
    }

    public final void addTile(String str, CharSequence charSequence, QSTile.State state, boolean z) {
        if (this.mSpecs.contains(str)) {
            return;
        }
        state.dualTarget = false;
        state.expandedAccessibilityClassName = Button.class.getName();
        if (z || TextUtils.equals(state.label, charSequence)) {
            charSequence = null;
        }
        state.secondaryLabel = charSequence;
        TileInfo tileInfo = new TileInfo();
        tileInfo.spec = str;
        tileInfo.state = state;
        tileInfo.isSystem = z;
        this.mTiles.add(tileInfo);
        this.mSpecs.add(str);
    }
}
