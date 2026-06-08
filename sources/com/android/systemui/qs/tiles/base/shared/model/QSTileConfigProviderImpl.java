package com.android.systemui.qs.tiles.base.shared.model;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.internal.util.Preconditions;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileConfigProviderImpl {
    public final Map configs;
    public final QsEventLoggerImpl qsEventLogger;

    public QSTileConfigProviderImpl(Map map, QsEventLoggerImpl qsEventLoggerImpl) {
        this.configs = map;
        this.qsEventLogger = qsEventLoggerImpl;
        for (Map.Entry entry : map.entrySet()) {
            String spec = ((QSTileConfig) entry.getValue()).tileSpec.getSpec();
            String str = (String) entry.getKey();
            Preconditions.checkArgument(Intrinsics.areEqual(spec, str), TraceContextElement$$ExternalSyntheticOutline0.m("A wrong config is injected keySpec=", str, " configSpec=", spec), new Object[0]);
        }
    }

    public final QSTileConfig getConfig(String str) {
        TileSpec tileSpecCreate = TileSpec.Companion.create(str);
        if (tileSpecCreate instanceof TileSpec.PlatformTileSpec) {
            QSTileConfig qSTileConfig = (QSTileConfig) this.configs.get(str);
            if (qSTileConfig != null) {
                return qSTileConfig;
            }
            throw new IllegalArgumentException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("There is no config for spec=", str));
        }
        if (tileSpecCreate instanceof TileSpec.CustomTileSpec) {
            return new QSTileConfig(tileSpecCreate, QSTileUIConfig.Empty.INSTANCE, this.qsEventLogger.sequence.newInstanceId(), TileCategory.PROVIDED_BY_APP, null, null, 112);
        }
        if (tileSpecCreate instanceof TileSpec.Invalid) {
            throw new IllegalArgumentException("TileSpec.Invalid doesn't support configs");
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean hasConfig(String str) {
        TileSpec tileSpecCreate = TileSpec.Companion.create(str);
        if (tileSpecCreate instanceof TileSpec.PlatformTileSpec) {
            return this.configs.containsKey(str);
        }
        if (tileSpecCreate instanceof TileSpec.CustomTileSpec) {
            return true;
        }
        if (tileSpecCreate instanceof TileSpec.Invalid) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
