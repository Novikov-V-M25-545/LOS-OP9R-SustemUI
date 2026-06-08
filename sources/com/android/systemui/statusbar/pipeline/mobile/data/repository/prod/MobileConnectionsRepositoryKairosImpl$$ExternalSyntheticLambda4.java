package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryKairosImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
        switch (i) {
            case 0:
                LogBuffer logBuffer = mobileConnectionsRepositoryKairosImpl.logger.buffer;
                logBuffer.commit(logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(0), null));
                break;
            case 1:
                if (!((Boolean) obj2).booleanValue()) {
                }
                break;
            case 2:
                LogBuffer logBuffer2 = mobileConnectionsRepositoryKairosImpl.logger.buffer;
                LogMessage logMessageObtain = logBuffer2.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(10), null);
                ((LogMessageImpl) logMessageObtain).str1 = ((Map) obj2).toString();
                logBuffer2.commit(logMessageObtain);
                break;
            case 3:
                Map.Entry entry = (Map.Entry) obj2;
                int iIntValue = ((Number) entry.getKey()).intValue();
                entry.getValue();
                MobileConnectionRepositoryKairosFactoryImpl mobileConnectionRepositoryKairosFactoryImpl = (MobileConnectionRepositoryKairosFactoryImpl) mobileConnectionsRepositoryKairosImpl.mobileRepoFactory.get();
                mobileConnectionRepositoryKairosFactoryImpl.getClass();
                MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0();
                mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryKairosFactoryImpl;
                mobileConnectionRepositoryKairosFactoryImpl$$ExternalSyntheticLambda0.f$1 = iIntValue;
                VarHandle.storeStoreFence();
                break;
            case 4:
                MobileConnectionsRepositoryKairosImpl.DumpCache dumpCache = new MobileConnectionsRepositoryKairosImpl.DumpCache();
                dumpCache.repos = (Map) obj2;
                VarHandle.storeStoreFence();
                mobileConnectionsRepositoryKairosImpl.dumpCache = dumpCache;
                break;
            default:
                LogBuffer logBuffer3 = mobileConnectionsRepositoryKairosImpl.logger.buffer;
                LogMessage logMessageObtain2 = logBuffer3.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(11), null);
                ((LogMessageImpl) logMessageObtain2).str1 = ((SignalIcon$MobileIconGroup) obj2).name;
                logBuffer3.commit(logMessageObtain2);
                break;
        }
        return unit;
    }
}
