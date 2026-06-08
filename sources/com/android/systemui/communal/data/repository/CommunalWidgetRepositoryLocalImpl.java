package com.android.systemui.communal.data.repository;

import android.app.backup.BackupManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.room.util.DBUtil;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.data.repository.PackageChangeRepository;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import com.android.systemui.communal.data.db.CommunalDatabase;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$$ExternalSyntheticLambda1;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$$ExternalSyntheticLambda3;
import com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$$ExternalSyntheticLambda4;
import com.android.systemui.communal.data.db.DefaultWidgetPopulation;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.communal.widgets.CommunalWidgetHost;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetRepositoryLocalImpl implements CommunalWidgetRepository {
    public final CommunalAppWidgetHost appWidgetHost;
    public final BackupManager backupManager;
    public final CommunalBackupUtils backupUtils;
    public final CoroutineScope bgScope;
    public final CommunalWidgetDao_Impl communalWidgetDao;
    public final CommunalWidgetHost communalWidgetHost;
    public final Flow communalWidgets;
    public final DefaultWidgetPopulation defaultWidgetPopulation;
    public final Logger logger;
    public final UserManager userManager;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 widgetEntries;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CommunalWidgetEntry {
        public int appWidgetId;
        public String componentName;
        public AppWidgetProviderInfo providerInfo;
        public int rank;
        public int spanY;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CommunalWidgetEntry)) {
                return false;
            }
            CommunalWidgetEntry communalWidgetEntry = (CommunalWidgetEntry) obj;
            return this.appWidgetId == communalWidgetEntry.appWidgetId && Intrinsics.areEqual(this.componentName, communalWidgetEntry.componentName) && this.rank == communalWidgetEntry.rank && this.spanY == communalWidgetEntry.spanY && Intrinsics.areEqual(this.providerInfo, communalWidgetEntry.providerInfo);
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.spanY, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rank, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.appWidgetId) * 31, this.componentName, 31), 31), 31);
            AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
            return iM + (appWidgetProviderInfo == null ? 0 : appWidgetProviderInfo.hashCode());
        }

        public final String toString() {
            int i = this.appWidgetId;
            String str = this.componentName;
            int i2 = this.rank;
            int i3 = this.spanY;
            AppWidgetProviderInfo appWidgetProviderInfo = this.providerInfo;
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "CommunalWidgetEntry(appWidgetId=", ", componentName=", str, ", rank=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i2, ", spanY=", i3, ", providerInfo=");
            sbM.append(appWidgetProviderInfo);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$abortRestoreWidgets$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger.i$default(CommunalWidgetRepositoryLocalImpl.this.logger, "Restore widgets aborted", null, 2, null);
            CommunalBackupUtils communalBackupUtils = CommunalWidgetRepositoryLocalImpl.this.backupUtils;
            communalBackupUtils.getClass();
            new File(communalBackupUtils.context.getFilesDir(), "communal_restore").delete();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$addWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06121 extends SuspendLambda implements Function2 {
        final /* synthetic */ WidgetConfigurator $configurator;
        final /* synthetic */ ComponentName $provider;
        final /* synthetic */ Integer $rank;
        final /* synthetic */ UserHandle $user;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06121(ComponentName componentName, UserHandle userHandle, WidgetConfigurator widgetConfigurator, Integer num, Continuation continuation) {
            super(2, continuation);
            this.$provider = componentName;
            this.$user = userHandle;
            this.$configurator = widgetConfigurator;
            this.$rank = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C06121(this.$provider, this.$user, this.$configurator, this.$rank, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 368
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.C06121.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$deleteWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06131 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $widgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06131(int i, Continuation continuation) {
            super(2, continuation);
            this.$widgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C06131(this.$widgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06131 c06131 = (C06131) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06131.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetDao_Impl communalWidgetDao_Impl = CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao;
            int i = this.$widgetId;
            CommunalDatabase communalDatabase = communalWidgetDao_Impl.__db;
            CommunalWidgetDao_Impl$$ExternalSyntheticLambda3 communalWidgetDao_Impl$$ExternalSyntheticLambda3 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda3(0);
            communalWidgetDao_Impl$$ExternalSyntheticLambda3.f$0 = communalWidgetDao_Impl;
            communalWidgetDao_Impl$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            if (((Boolean) DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda3)).booleanValue()) {
                CommunalWidgetRepositoryLocalImpl.this.appWidgetHost.deleteAppWidgetId(this.$widgetId);
                Logger.i$default(CommunalWidgetRepositoryLocalImpl.this.logger, ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.$widgetId, "Deleted widget with id ", "."), null, 2, null);
                CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$resizeWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06141 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ SpanValue $spanValue;
        final /* synthetic */ int $spanY;
        final /* synthetic */ Map $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06141(int i, SpanValue spanValue, Map map, int i2, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
            this.$spanValue = spanValue;
            this.$widgetIdToRankMap = map;
            this.$spanY = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C06141(this.$appWidgetId, this.$spanValue, this.$widgetIdToRankMap, this.$spanY, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06141 c06141 = (C06141) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06141.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetDao_Impl communalWidgetDao_Impl = CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao;
            int i = this.$appWidgetId;
            SpanValue spanValue = this.$spanValue;
            Map map = this.$widgetIdToRankMap;
            CommunalDatabase communalDatabase = communalWidgetDao_Impl.__db;
            CommunalWidgetDao_Impl$$ExternalSyntheticLambda4 communalWidgetDao_Impl$$ExternalSyntheticLambda4 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda4();
            communalWidgetDao_Impl$$ExternalSyntheticLambda4.f$0 = communalWidgetDao_Impl;
            communalWidgetDao_Impl$$ExternalSyntheticLambda4.f$1 = i;
            communalWidgetDao_Impl$$ExternalSyntheticLambda4.f$2 = spanValue;
            communalWidgetDao_Impl$$ExternalSyntheticLambda4.f$3 = map;
            VarHandle.storeStoreFence();
            DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda4);
            Logger logger = CommunalWidgetRepositoryLocalImpl.this.logger;
            CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 = new CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0(0);
            int i2 = this.$appWidgetId;
            int i3 = this.$spanY;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setInt1(i2);
            logMessageObtain.setInt2(i3);
            logger.getBuffer().commit(logMessageObtain);
            CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$restoreWidgets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06151 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map $oldToNewWidgetIdMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06151(Map map, Continuation continuation) {
            super(2, continuation);
            this.$oldToNewWidgetIdMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C06151(this.$oldToNewWidgetIdMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06151 c06151 = (C06151) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06151.invokeSuspend(unit);
            return unit;
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x01ea  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01ed A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 819
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl.C06151.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryLocalImpl$updateWidgetOrder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06161 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06161(Map map, Continuation continuation) {
            super(2, continuation);
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryLocalImpl.this.new C06161(this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06161 c06161 = (C06161) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06161.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalWidgetDao_Impl communalWidgetDao_Impl = CommunalWidgetRepositoryLocalImpl.this.communalWidgetDao;
            Map map = this.$widgetIdToRankMap;
            CommunalDatabase communalDatabase = communalWidgetDao_Impl.__db;
            CommunalWidgetDao_Impl$$ExternalSyntheticLambda1 communalWidgetDao_Impl$$ExternalSyntheticLambda1 = new CommunalWidgetDao_Impl$$ExternalSyntheticLambda1(0);
            communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$0 = communalWidgetDao_Impl;
            communalWidgetDao_Impl$$ExternalSyntheticLambda1.f$1 = map;
            VarHandle.storeStoreFence();
            DBUtil.performBlocking(communalDatabase, false, true, communalWidgetDao_Impl$$ExternalSyntheticLambda1);
            Logger logger = CommunalWidgetRepositoryLocalImpl.this.logger;
            CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0 = new CommunalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0(8);
            Map map2 = this.$widgetIdToRankMap;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalWidgetRepositoryLocalImpl$resizeWidget$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(map2.toString());
            logger.getBuffer().commit(logMessageObtain);
            CommunalWidgetRepositoryLocalImpl.this.backupManager.dataChanged();
            return Unit.INSTANCE;
        }
    }

    public CommunalWidgetRepositoryLocalImpl(CommunalAppWidgetHost communalAppWidgetHost, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalWidgetHost communalWidgetHost, CommunalWidgetDao_Impl communalWidgetDao_Impl, LogBuffer logBuffer, BackupManager backupManager, CommunalBackupUtils communalBackupUtils, PackageChangeRepository packageChangeRepository, UserManager userManager, DefaultWidgetPopulation defaultWidgetPopulation) {
        this.appWidgetHost = communalAppWidgetHost;
        this.bgScope = coroutineScope;
        this.communalWidgetHost = communalWidgetHost;
        this.communalWidgetDao = communalWidgetDao_Impl;
        this.backupManager = backupManager;
        this.backupUtils = communalBackupUtils;
        this.userManager = userManager;
        this.defaultWidgetPopulation = defaultWidgetPopulation;
        this.logger = new Logger(logBuffer, "CommunalWidgetRepositoryLocalImpl");
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(communalWidgetDao_Impl.getWidgets(), communalWidgetHost.appWidgetProviders, new CommunalWidgetRepositoryLocalImpl$widgetEntries$1(3, null));
        this.widgetEntries = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.communalWidgets = FlowKt.flowOn(FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new CommunalWidgetRepositoryLocalImpl$special$$inlined$flatMapLatest$1(null, packageChangeRepository, this)), coroutineDispatcher);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void abortRestoreWidgets() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06121(componentName, userHandle, widgetConfigurator, num, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void deleteWidget(int i) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06131(i, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final Flow getCommunalWidgets() {
        return this.communalWidgets;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void resizeWidget(int i, int i2, Map map) {
        SpanValue.Responsive responsive = new SpanValue.Responsive();
        responsive.value = i2;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06141(i, responsive, map, i2, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void restoreWidgets(Map map) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06151(map, null), 7);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void updateWidgetOrder(Map map) {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06161(map, null), 7);
    }
}
