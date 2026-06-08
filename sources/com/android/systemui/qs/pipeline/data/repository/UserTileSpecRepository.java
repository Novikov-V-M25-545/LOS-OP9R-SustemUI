package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.data.model.AllowedTiles;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TilesUpgradePath;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTileSpecRepository {
    public static final Companion Companion = new Companion();
    public StateFlow _tiles;
    public BufferedChannel _tilesUpgradePath;
    public CoroutineScope applicationScope;
    public CoroutineDispatcher backgroundDispatcher;
    public SharedFlowImpl changeEvents;
    public DefaultTilesQSHostRepository defaultTilesRepository;
    public boolean isHeadlessSystemUser;
    public QSPipelineLogger logger;
    public SecureSettings secureSettings;
    public BufferedChannel tilesUpgradePath;
    public int userId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AddTile implements ChangeAction {
        public int position;
        public TileSpec tileSpec;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            int i = this.position;
            ArrayList arrayList = new ArrayList(list);
            TileSpec tileSpec = this.tileSpec;
            if (!arrayList.contains(tileSpec)) {
                if (i >= 0 && i < arrayList.size()) {
                    arrayList.add(i, tileSpec);
                    return arrayList;
                }
                arrayList.add(tileSpec);
            }
            return arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AddTile)) {
                return false;
            }
            AddTile addTile = (AddTile) obj;
            return Intrinsics.areEqual(this.tileSpec, addTile.tileSpec) && this.position == addTile.position;
        }

        public final int hashCode() {
            return Integer.hashCode(this.position) + (this.tileSpec.hashCode() * 31);
        }

        public final String toString() {
            return "AddTile(tileSpec=" + this.tileSpec + ", position=" + this.position + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ChangeAction {
        List apply(List list);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChangeTiles implements ChangeAction {
        public List newTiles;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            List list2 = this.newTiles;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                    arrayList.add(obj);
                }
            }
            return !arrayList.isEmpty() ? arrayList : list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ChangeTiles) && Intrinsics.areEqual(this.newTiles, ((ChangeTiles) obj).newTiles);
        }

        public final int hashCode() {
            return this.newTiles.hashCode();
        }

        public final String toString() {
            return "ChangeTiles(newTiles=" + this.newTiles + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PrependDefault implements ChangeAction {
        public List defaultTiles;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            return CollectionsKt.plus((Iterable) list, (Collection) this.defaultTiles);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PrependDefault) && Intrinsics.areEqual(this.defaultTiles, ((PrependDefault) obj).defaultTiles);
        }

        public final int hashCode() {
            return this.defaultTiles.hashCode();
        }

        public final String toString() {
            return "PrependDefault(defaultTiles=" + this.defaultTiles + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RemoveTiles implements ChangeAction {
        public Collection tileSpecs;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.removeAll(this.tileSpecs);
            return arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoveTiles) && Intrinsics.areEqual(this.tileSpecs, ((RemoveTiles) obj).tileSpecs);
        }

        public final int hashCode() {
            return this.tileSpecs.hashCode();
        }

        public final String toString() {
            return "RemoveTiles(tileSpecs=" + this.tileSpecs + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResetToDefault implements ChangeAction {
        public List defaultTiles;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            return this.defaultTiles;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResetToDefault) && Intrinsics.areEqual(this.defaultTiles, ((ResetToDefault) obj).defaultTiles);
        }

        public final int hashCode() {
            return this.defaultTiles.hashCode();
        }

        public final String toString() {
            return "ResetToDefault(defaultTiles=" + this.defaultTiles + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestoreTiles implements ChangeAction {
        public Set currentAutoAdded;
        public RestoreData restoreData;

        @Override // com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.ChangeAction
        public final List apply(List list) {
            Set set = this.currentAutoAdded;
            RestoreData restoreData = this.restoreData;
            ArrayList arrayList = new ArrayList(restoreData.restoredTiles);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (!restoreData.restoredAutoAddedTiles.contains((TileSpec) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                TileSpec tileSpec = (TileSpec) obj2;
                if (list.contains(tileSpec) && !restoreData.restoredTiles.contains(tileSpec)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList3.get(i3);
                i3++;
                TileSpec tileSpec2 = (TileSpec) obj3;
                arrayList4.add(new Pair(tileSpec2, Integer.valueOf(list.indexOf(tileSpec2))));
            }
            for (Object obj4 : CollectionsKt.sortedWith(arrayList4, new UserTileSpecRepository$Companion$reconcileTiles$$inlined$sortedBy$1())) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Pair pair = (Pair) obj4;
                TileSpec tileSpec3 = (TileSpec) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue() + i;
                if (iIntValue > arrayList.size()) {
                    arrayList.add(tileSpec3);
                } else {
                    arrayList.add(iIntValue, tileSpec3);
                }
                i = i4;
            }
            return arrayList;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RestoreTiles)) {
                return false;
            }
            RestoreTiles restoreTiles = (RestoreTiles) obj;
            return Intrinsics.areEqual(this.restoreData, restoreTiles.restoreData) && Intrinsics.areEqual(this.currentAutoAdded, restoreTiles.currentAutoAdded);
        }

        public final int hashCode() {
            return this.currentAutoAdded.hashCode() + (this.restoreData.hashCode() * 31);
        }

        public final String toString() {
            return "RestoreTiles(restoreData=" + this.restoreData + ", currentAutoAdded=" + this.currentAutoAdded + ")";
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserTileSpecRepository.this.loadTilesFromSettings(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTileSpecRepository.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String stringForUser = ((SecureSettingsImpl) UserTileSpecRepository.this.secureSettings).getStringForUser(this.$userId, "sysui_qs_tiles");
            return stringForUser == null ? "" : stringForUser;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07271 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C07271(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserTileSpecRepository.this.loadTilesFromSettingsAndParse(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C07281(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserTileSpecRepository.this.resetToDefault(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C07291(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserTileSpecRepository.this.tiles(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07302 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public C07302(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTileSpecRepository.this.new C07302(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07302 c07302 = (C07302) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07302.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserTileSpecRepository userTileSpecRepository;
            boolean z;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                z = true;
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                userTileSpecRepository = (UserTileSpecRepository) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                }
                userTileSpecRepository.isHeadlessSystemUser = z;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            userTileSpecRepository = UserTileSpecRepository.this;
            z = false;
            userTileSpecRepository.isHeadlessSystemUser = z;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        int I$0;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = UserTileSpecRepository.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (List) obj;
            anonymousClass3.L$1 = (ChangeAction) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listApply;
            List list;
            List list2 = (List) this.L$0;
            ChangeAction changeAction = (ChangeAction) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                listApply = changeAction.apply(list2);
                UserTileSpecRepository userTileSpecRepository = UserTileSpecRepository.this;
                if (!Intrinsics.areEqual(list2, listApply)) {
                    if (changeAction instanceof RestoreTiles) {
                        QSPipelineLogger qSPipelineLogger = userTileSpecRepository.logger;
                        int i2 = userTileSpecRepository.userId;
                        LogBuffer logBuffer = qSPipelineLogger.tileListLogBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("QSTileListLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(23), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = list2.toString();
                        logMessageImpl.str2 = listApply.toString();
                        logMessageImpl.int1 = i2;
                        logBuffer.commit(logMessageObtain);
                    } else {
                        QSPipelineLogger qSPipelineLogger2 = userTileSpecRepository.logger;
                        int i3 = userTileSpecRepository.userId;
                        LogBuffer logBuffer2 = qSPipelineLogger2.tileListLogBuffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("QSTileListLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(19), null);
                        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                        logMessageImpl2.str1 = changeAction.toString();
                        logMessageImpl2.str2 = listApply.toString();
                        logMessageImpl2.int1 = i3;
                        logBuffer2.commit(logMessageObtain2);
                    }
                }
                if (changeAction instanceof RestoreTiles) {
                    BufferedChannel bufferedChannel = userTileSpecRepository._tilesUpgradePath;
                    Set set = CollectionsKt.toSet(listApply);
                    TilesUpgradePath.RestoreFromBackup restoreFromBackup = new TilesUpgradePath.RestoreFromBackup();
                    restoreFromBackup.value = set;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = listApply;
                    this.L$3 = null;
                    this.I$0 = 0;
                    this.label = 1;
                    if (bufferedChannel.send(restoreFromBackup, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    list = listApply;
                }
                return CollectionsKt.distinct(listApply);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            ResultKt.throwOnFailure(obj);
            listApply = list;
            return CollectionsKt.distinct(listApply);
        }
    }

    public static final Object access$storeTiles(UserTileSpecRepository userTileSpecRepository, int i, List list, Continuation continuation) throws Throwable {
        userTileSpecRepository.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((TileSpec) obj) instanceof TileSpec.Invalid)) {
                arrayList.add(obj);
            }
        }
        Object objWithContext = BuildersKt.withContext(userTileSpecRepository.backgroundDispatcher, new UserTileSpecRepository$storeTiles$2(userTileSpecRepository, CollectionsKt.joinToString$default(arrayList, ",", null, null, new PropertyReference1Impl() { // from class: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$storeTiles$toStore$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj2) {
                return ((TileSpec) obj2).getSpec();
            }
        }, 30), i, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final List getDefaultTiles() {
        DefaultTilesQSHostRepository defaultTilesQSHostRepository = this.defaultTilesRepository;
        if (this.isHeadlessSystemUser) {
            AllowedTiles allowedTiles = defaultTilesQSHostRepository.hsuTilesRepository.allowedTiles;
            if (allowedTiles instanceof AllowedTiles.SpecificTiles) {
                return ((AllowedTiles.SpecificTiles) allowedTiles).tiles;
            }
        }
        Resources resources = defaultTilesQSHostRepository.resources;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(resources.getString(R.string.quick_settings_tiles_new_default).split(",")));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(TileSpec.Companion.create((String) obj));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (!Intrinsics.areEqual((TileSpec) obj2, TileSpec.Invalid.INSTANCE)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadTilesFromSettings(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$Companion r5 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.Companion) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.backgroundDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2 r2 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettings$2
            r4 = 0
            r2.<init>(r6, r4)
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$Companion r5 = com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.Companion
            r0.L$0 = r5
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            java.lang.String r7 = (java.lang.String) r7
            r5.getClass()
            java.util.List r5 = com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter.toTilesList(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.loadTilesFromSettings(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r0.send(r4, r1) == r2) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        r0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        if (r0.send(com.android.systemui.qs.pipeline.shared.TilesUpgradePath.DefaultSet.INSTANCE, r1) == r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadTilesFromSettingsAndParse(int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlinx.coroutines.channels.BufferedChannel r0 = r7._tilesUpgradePath
            boolean r1 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07271
            if (r1 == 0) goto L15
            r1 = r9
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1 r1 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07271) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1 r1 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$loadTilesFromSettingsAndParse$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L44
            if (r3 == r6) goto L3e
            if (r3 == r5) goto L34
            if (r3 != r4) goto L2c
            goto L34
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            int r8 = r1.I$0
            java.lang.Object r0 = r1.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L3e:
            int r8 = r1.I$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L52
        L44:
            kotlin.ResultKt.throwOnFailure(r9)
            r1.I$0 = r8
            r1.label = r6
            java.lang.Object r9 = r7.loadTilesFromSettings(r8, r1)
            if (r9 != r2) goto L52
            goto L85
        L52:
            java.util.List r9 = (java.util.List) r9
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L77
            java.util.Set r3 = kotlin.collections.CollectionsKt.toSet(r9)
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath$ReadFromSettings r4 = new com.android.systemui.qs.pipeline.shared.TilesUpgradePath$ReadFromSettings
            r4.<init>()
            r4.value = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.L$0 = r9
            r1.I$0 = r8
            r1.label = r5
            java.lang.Object r0 = r0.send(r4, r1)
            if (r0 != r2) goto L75
            goto L85
        L75:
            r0 = r9
            goto L86
        L77:
            r1.L$0 = r9
            r1.I$0 = r8
            r1.label = r4
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath$DefaultSet r3 = com.android.systemui.qs.pipeline.shared.TilesUpgradePath.DefaultSet.INSTANCE
            java.lang.Object r0 = r0.send(r3, r1)
            if (r0 != r2) goto L75
        L85:
            return r2
        L86:
            com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger r9 = r7.logger
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L93
            r7 = 0
            r9.logParsedTiles(r8, r0, r7)
            return r0
        L93:
            java.util.List r7 = r7.getDefaultTiles()
            r9.logParsedTiles(r8, r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.loadTilesFromSettingsAndParse(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object resetToDefault(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07281
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1 r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07281) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1 r0 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$resetToDefault$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.SharedFlowImpl r6 = r5.changeEvents
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ResetToDefault r2 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$ResetToDefault
            java.util.List r4 = r5.getDefaultTiles()
            r2.<init>()
            r2.defaultTiles = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r3
            java.lang.Object r6 = r6.emit(r2, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            java.util.List r5 = r5.getDefaultTiles()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.resetToDefault(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object tiles(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            kotlinx.coroutines.CoroutineDispatcher r0 = r8.backgroundDispatcher
            boolean r1 = r9 instanceof com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07291
            if (r1 == 0) goto L15
            r1 = r9
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1 r1 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.C07291) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1 r1 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$1
            r1.<init>(r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L4c
            if (r3 == r6) goto L48
            if (r3 == r5) goto L3c
            if (r3 != r4) goto L34
            java.lang.Object r0 = r1.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r0 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L90
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r3 = r1.L$1
            kotlinx.coroutines.flow.Flow r3 = (kotlinx.coroutines.flow.Flow) r3
            java.lang.Object r5 = r1.L$0
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r5 = (com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L73
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L4c:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.StateFlow r9 = r8._tiles
            if (r9 != 0) goto La3
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2 r9 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$2
            r9.<init>(r7)
            r1.label = r6
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r0, r9, r1)
            if (r9 != r2) goto L61
            goto L8e
        L61:
            kotlinx.coroutines.flow.SharedFlowImpl r3 = r8.changeEvents
            int r9 = r8.userId
            r1.L$0 = r8
            r1.L$1 = r3
            r1.label = r5
            java.lang.Object r9 = r8.loadTilesFromSettingsAndParse(r9, r1)
            if (r9 != r2) goto L72
            goto L8e
        L72:
            r5 = r8
        L73:
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3 r6 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$tiles$3
            r6.<init>(r7)
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 r9 = kotlinx.coroutines.flow.FlowKt.runningFold(r3, r9, r6)
            kotlinx.coroutines.flow.Flow r9 = kotlinx.coroutines.flow.FlowKt.flowOn(r9, r0)
            kotlinx.coroutines.CoroutineScope r0 = r8.applicationScope
            r1.L$0 = r5
            r1.L$1 = r7
            r1.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.stateIn(r9, r0, r1)
            if (r9 != r2) goto L8f
        L8e:
            return r2
        L8f:
            r0 = r5
        L90:
            kotlinx.coroutines.flow.StateFlow r9 = (kotlinx.coroutines.flow.StateFlow) r9
            kotlinx.coroutines.CoroutineScope r1 = r8.applicationScope
            kotlinx.coroutines.CoroutineDispatcher r3 = r8.backgroundDispatcher
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1 r5 = new com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository$startFlowCollections$1
            r5.<init>(r8, r7, r9)
            r6 = 5
            r2 = 0
            r4 = 0
            com.android.app.tracing.coroutines.CoroutineTracingKt.launchTraced$default(r1, r2, r3, r4, r5, r6)
            r0._tiles = r9
        La3:
            kotlinx.coroutines.flow.StateFlow r8 = r8._tiles
            if (r8 != 0) goto La8
            return r7
        La8:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository.tiles(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
