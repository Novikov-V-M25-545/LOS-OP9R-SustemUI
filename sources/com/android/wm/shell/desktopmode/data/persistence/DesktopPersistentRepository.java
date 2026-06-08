package com.android.wm.shell.desktopmode.data.persistence;

import android.content.Context;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.window.DesktopExperienceFlags;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.DataStoreImpl;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.UncloseableOutputStream;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.android.framework.protobuf.InvalidProtocolBufferException;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopDisplay;
import com.android.wm.shell.desktopmode.data.persistence.Desktop;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories;
import com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTask;
import com.android.wm.shell.desktopmode.data.persistence.PreservedDisplay;
import com.android.wm.shell.desktopmode.data.persistence.Rect;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopPersistentRepository {
    public static final Companion Companion = null;
    public final DataStoreImpl dataStore;
    public final FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 dataStoreFlow;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class DesktopPersistentRepositoriesSerializer implements Serializer {
            public static final DesktopPersistentRepositoriesSerializer INSTANCE = new DesktopPersistentRepositoriesSerializer();
            public static final DesktopPersistentRepositories defaultValue = DesktopPersistentRepositories.getDefaultInstance();

            @Override // androidx.datastore.core.Serializer
            public final Object getDefaultValue() {
                return defaultValue;
            }

            @Override // androidx.datastore.core.Serializer
            public final Object readFrom(InputStream inputStream) throws CorruptionException {
                try {
                    return DesktopPersistentRepositories.parseFrom(inputStream);
                } catch (InvalidProtocolBufferException e) {
                    throw new CorruptionException("Cannot read proto.", e);
                }
            }

            @Override // androidx.datastore.core.Serializer
            public final void writeTo(Object obj, UncloseableOutputStream uncloseableOutputStream) {
                ((DesktopPersistentRepositories) obj).writeTo(uncloseableOutputStream);
            }
        }

        public static final void access$updateZOrder(Desktop.Builder builder, ArrayList arrayList) {
            builder.copyOnWrite();
            Desktop.m2614$$Nest$mclearZOrderedTasks((Desktop) builder.instance);
            builder.copyOnWrite();
            Desktop.m2613$$Nest$maddAllZOrderedTasks((Desktop) builder.instance, arrayList);
        }

        public static DesktopTask createDesktopTask(int i, DesktopTaskState desktopTaskState, DesktopTaskTilingState desktopTaskTilingState, android.graphics.Rect rect) {
            DesktopTask.Builder builderNewBuilder = DesktopTask.newBuilder();
            builderNewBuilder.copyOnWrite();
            DesktopTask.m2626$$Nest$msetTaskId((DesktopTask) builderNewBuilder.instance, i);
            builderNewBuilder.copyOnWrite();
            DesktopTask.m2623$$Nest$msetDesktopTaskState((DesktopTask) builderNewBuilder.instance, desktopTaskState);
            builderNewBuilder.copyOnWrite();
            DesktopTask.m2624$$Nest$msetDesktopTaskTilingState((DesktopTask) builderNewBuilder.instance, desktopTaskTilingState);
            Rect.Builder builderNewBuilder2 = Rect.newBuilder();
            int i2 = rect.left;
            builderNewBuilder2.copyOnWrite();
            Rect.m2630$$Nest$msetLeft((Rect) builderNewBuilder2.instance, i2);
            int i3 = rect.top;
            builderNewBuilder2.copyOnWrite();
            Rect.m2632$$Nest$msetTop((Rect) builderNewBuilder2.instance, i3);
            int i4 = rect.right;
            builderNewBuilder2.copyOnWrite();
            Rect.m2631$$Nest$msetRight((Rect) builderNewBuilder2.instance, i4);
            int i5 = rect.bottom;
            builderNewBuilder2.copyOnWrite();
            Rect.m2629$$Nest$msetBottom((Rect) builderNewBuilder2.instance, i5);
            builderNewBuilder.copyOnWrite();
            DesktopTask.m2625$$Nest$msetTaskBounds((DesktopTask) builderNewBuilder.instance, (Rect) builderNewBuilder2.build());
            return (DesktopTask) builderNewBuilder.build();
        }

        public static void updateTaskStates(Desktop.Builder builder, ArraySet arraySet, ArraySet arraySet2, ArrayList arrayList, Integer num, Integer num2, Map map) {
            DesktopTaskTilingState desktopTaskTilingState;
            builder.copyOnWrite();
            Desktop.m2615$$Nest$mgetMutableTasksByTaskIdMap((Desktop) builder.instance).clear();
            if (arrayList.size() > arraySet2.size() + arraySet.size() && arraySet.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (!arraySet2.contains(Integer.valueOf(((Number) obj).intValue()))) {
                        arrayList2.add(obj);
                    }
                }
                arraySet.addAll(arrayList2);
            }
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arraySet, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            Iterator it = arraySet.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                desktopTaskTilingState = DesktopTaskTilingState.NONE;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                Integer num3 = (Integer) next;
                num3.getClass();
                int iIntValue = num3.intValue();
                int iIntValue2 = num3.intValue();
                if (num != null && iIntValue2 == num.intValue()) {
                    desktopTaskTilingState = DesktopTaskTilingState.LEFT;
                } else if (num2 != null && iIntValue2 == num2.intValue()) {
                    desktopTaskTilingState = DesktopTaskTilingState.RIGHT;
                }
                android.graphics.Rect rect = (android.graphics.Rect) map.get(num3);
                if (rect == null) {
                    rect = new android.graphics.Rect();
                }
                linkedHashMap.put(next, createDesktopTask(iIntValue, DesktopTaskState.VISIBLE, desktopTaskTilingState, rect));
            }
            builder.copyOnWrite();
            Desktop.m2615$$Nest$mgetMutableTasksByTaskIdMap((Desktop) builder.instance).putAll(linkedHashMap);
            int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arraySet2, 10));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
            for (Object obj2 : arraySet2) {
                Integer num4 = (Integer) obj2;
                num4.getClass();
                int iIntValue3 = num4.intValue();
                android.graphics.Rect rect2 = (android.graphics.Rect) map.get(num4);
                if (rect2 == null) {
                    rect2 = new android.graphics.Rect();
                }
                linkedHashMap2.put(obj2, createDesktopTask(iIntValue3, DesktopTaskState.MINIMIZED, desktopTaskTilingState, rect2));
            }
            builder.copyOnWrite();
            Desktop.m2615$$Nest$mgetMutableTasksByTaskIdMap((Desktop) builder.instance).putAll(linkedHashMap2);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.addOrUpdateDesktop(0, 0, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $desktopId;
        final /* synthetic */ ArrayList $freeformTasksInZOrder;
        final /* synthetic */ Integer $leftTiledTask;
        final /* synthetic */ ArraySet $minimizedTasks;
        final /* synthetic */ Integer $rightTiledTask;
        final /* synthetic */ String $uniqueDisplayId;
        final /* synthetic */ int $userId;
        final /* synthetic */ ArraySet $visibleTasks;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DesktopPersistentRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, DesktopPersistentRepository desktopPersistentRepository, ArrayList arrayList, int i2, ArraySet arraySet, ArraySet arraySet2, Integer num, Integer num2, String str, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.this$0 = desktopPersistentRepository;
            this.$freeformTasksInZOrder = arrayList;
            this.$desktopId = i2;
            this.$visibleTasks = arraySet;
            this.$minimizedTasks = arraySet2;
            this.$leftTiledTask = num;
            this.$rightTiledTask = num2;
            this.$uniqueDisplayId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$userId, this.this$0, this.$freeformTasksInZOrder, this.$desktopId, this.$visibleTasks, this.$minimizedTasks, this.$leftTiledTask, this.$rightTiledTask, this.$uniqueDisplayId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((DesktopPersistentRepositories) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DesktopRepositoryState desktopRepoByUserOrDefault = desktopPersistentRepositories.getDesktopRepoByUserOrDefault(this.$userId, DesktopRepositoryState.getDefaultInstance());
            DesktopPersistentRepository desktopPersistentRepository = this.this$0;
            ArrayList arrayList = this.$freeformTasksInZOrder;
            desktopPersistentRepository.getClass();
            if (arrayList.isEmpty()) {
                DesktopPersistentRepositories.Builder builder = (DesktopPersistentRepositories.Builder) desktopPersistentRepositories.toBuilder();
                int i = this.$userId;
                DesktopRepositoryState.Builder builder2 = (DesktopRepositoryState.Builder) desktopRepoByUserOrDefault.toBuilder();
                builder2.removeDesktop(this.$desktopId);
                builder.putDesktopRepoByUser(i, (DesktopRepositoryState) builder2.build());
                return (DesktopPersistentRepositories) builder.build();
            }
            DesktopPersistentRepository desktopPersistentRepository2 = this.this$0;
            desktopRepoByUserOrDefault.getClass();
            int i2 = this.$desktopId;
            desktopPersistentRepository2.getClass();
            Desktop.Builder builderNewBuilder = Desktop.newBuilder();
            builderNewBuilder.copyOnWrite();
            Desktop.m2616$$Nest$msetDesktopId(i2, (Desktop) builderNewBuilder.instance);
            builderNewBuilder.copyOnWrite();
            Desktop.m2617$$Nest$msetDisplayId(0, (Desktop) builderNewBuilder.instance);
            Desktop.Builder builder3 = (Desktop.Builder) desktopRepoByUserOrDefault.getDesktopOrDefault(i2, (Desktop) builderNewBuilder.build()).toBuilder();
            Companion.updateTaskStates(builder3, this.$visibleTasks, this.$minimizedTasks, this.$freeformTasksInZOrder, this.$leftTiledTask, this.$rightTiledTask, new LinkedHashMap());
            Companion.access$updateZOrder(builder3, this.$freeformTasksInZOrder);
            String str = this.$uniqueDisplayId;
            if (str != null) {
                builder3.copyOnWrite();
                Desktop.m2618$$Nest$msetUniqueDisplayId((Desktop) builder3.instance, str);
            }
            DesktopPersistentRepositories.Builder builder4 = (DesktopPersistentRepositories.Builder) desktopPersistentRepositories.toBuilder();
            int i3 = this.$userId;
            DesktopRepositoryState.Builder builder5 = (DesktopRepositoryState.Builder) desktopRepoByUserOrDefault.toBuilder();
            int i4 = this.$desktopId;
            Desktop desktop = (Desktop) builder3.build();
            builder5.copyOnWrite();
            DesktopRepositoryState.m2621$$Nest$mgetMutableDesktopMap((DesktopRepositoryState) builder5.instance).put(Integer.valueOf(i4), desktop);
            builder4.putDesktopRepoByUser(i3, (DesktopRepositoryState) builder5.build());
            return (DesktopPersistentRepositories) builder4.build();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08651 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C08651(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.addOrUpdateRepository(0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08662 extends SuspendLambda implements Function2 {
        final /* synthetic */ Integer $activeDeskId;
        final /* synthetic */ List $desks;
        final /* synthetic */ ArrayMap $preservedDisplays;
        final /* synthetic */ int $userId;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DesktopPersistentRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08662(int i, List list, Integer num, DesktopPersistentRepository desktopPersistentRepository, ArrayMap arrayMap, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$desks = list;
            this.$activeDeskId = num;
            this.this$0 = desktopPersistentRepository;
            this.$preservedDisplays = arrayMap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08662 c08662 = new C08662(this.$userId, this.$desks, this.$activeDeskId, this.this$0, this.$preservedDisplays, continuation);
            c08662.L$0 = obj;
            return c08662;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08662) create((DesktopPersistentRepositories) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DesktopRepositoryState desktopRepoByUserOrDefault = desktopPersistentRepositories.getDesktopRepoByUserOrDefault(this.$userId, DesktopRepositoryState.getDefaultInstance());
            DesktopRepositoryState.Builder builder = (DesktopRepositoryState.Builder) desktopRepoByUserOrDefault.toBuilder();
            List<Desk> list = this.$desks;
            DesktopPersistentRepository desktopPersistentRepository = this.this$0;
            Integer num = this.$activeDeskId;
            for (Desk desk : list) {
                ArrayList arrayList = desk.freeformTasksInZOrder;
                int i = desk.deskId;
                desktopPersistentRepository.getClass();
                if (arrayList.isEmpty()) {
                    builder.removeDesktop(i);
                } else {
                    int i2 = desk.displayId;
                    Desktop.Builder builderNewBuilder = Desktop.newBuilder();
                    builderNewBuilder.copyOnWrite();
                    Desktop.m2616$$Nest$msetDesktopId(i, (Desktop) builderNewBuilder.instance);
                    builderNewBuilder.copyOnWrite();
                    Desktop.m2617$$Nest$msetDisplayId(i2, (Desktop) builderNewBuilder.instance);
                    Desktop.Builder builder2 = (Desktop.Builder) desktopRepoByUserOrDefault.getDesktopOrDefault(i, (Desktop) builderNewBuilder.build()).toBuilder();
                    Companion.updateTaskStates(builder2, desk.visibleTasks, desk.minimizedTasks, desk.freeformTasksInZOrder, desk.leftTiledTaskId, desk.rightTiledTaskId, desk.boundsByTaskId);
                    Companion.access$updateZOrder(builder2, desk.freeformTasksInZOrder);
                    String str = desk.uniqueDisplayId;
                    if (str != null) {
                        builder2.copyOnWrite();
                        Desktop.m2618$$Nest$msetUniqueDisplayId((Desktop) builder2.instance, str);
                    }
                    Desktop desktop = (Desktop) builder2.build();
                    builder.copyOnWrite();
                    DesktopRepositoryState.m2621$$Nest$mgetMutableDesktopMap((DesktopRepositoryState) builder.instance).put(Integer.valueOf(i), desktop);
                    String str2 = desk.uniqueDisplayId;
                    if (str2 != null && DesktopExperienceFlags.ENABLE_EXTERNAL_DISPLAY_PERSISTENCE_BUGFIX.isTrue() && num != null && i == num.intValue()) {
                        builder.copyOnWrite();
                        DesktopRepositoryState.m2620$$Nest$mgetMutableActiveDeskByUniqueDisplayIdMap((DesktopRepositoryState) builder.instance).put(str2, Integer.valueOf(i));
                    }
                }
            }
            if (DesktopExperienceFlags.ENABLE_EXTERNAL_DISPLAY_PERSISTENCE_BUGFIX.isTrue()) {
                if (this.$activeDeskId == null) {
                    String str3 = ((Desk) CollectionsKt.first(this.$desks)).uniqueDisplayId;
                    str3.getClass();
                    builder.copyOnWrite();
                    DesktopRepositoryState.m2620$$Nest$mgetMutableActiveDeskByUniqueDisplayIdMap((DesktopRepositoryState) builder.instance).remove(str3);
                }
                DesktopPersistentRepository desktopPersistentRepository2 = this.this$0;
                ArrayMap arrayMap = this.$preservedDisplays;
                desktopPersistentRepository2.getClass();
                builder.copyOnWrite();
                DesktopRepositoryState.m2622$$Nest$mgetMutablePreservedDisplayByUniqueIdMap((DesktopRepositoryState) builder.instance).clear();
                for (Map.Entry entry : arrayMap.entrySet()) {
                    PreservedDisplay.Builder builderNewBuilder2 = PreservedDisplay.newBuilder();
                    Integer num2 = ((DesktopDisplay) entry.getValue()).activeDeskId;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        builderNewBuilder2.copyOnWrite();
                        PreservedDisplay.m2628$$Nest$msetActiveDeskId((PreservedDisplay) builderNewBuilder2.instance, iIntValue);
                    }
                    for (Desk desk2 : ((DesktopDisplay) entry.getValue()).orderedDesks) {
                        Desktop.Builder builderNewBuilder3 = Desktop.newBuilder();
                        int i3 = desk2.deskId;
                        builderNewBuilder3.copyOnWrite();
                        Desktop.m2616$$Nest$msetDesktopId(i3, (Desktop) builderNewBuilder3.instance);
                        int i4 = desk2.displayId;
                        builderNewBuilder3.copyOnWrite();
                        Desktop.m2617$$Nest$msetDisplayId(i4, (Desktop) builderNewBuilder3.instance);
                        Companion.updateTaskStates(builderNewBuilder3, desk2.visibleTasks, desk2.minimizedTasks, desk2.freeformTasksInZOrder, desk2.leftTiledTaskId, desk2.rightTiledTaskId, desk2.boundsByTaskId);
                        Companion.access$updateZOrder(builderNewBuilder3, desk2.freeformTasksInZOrder);
                        String str4 = desk2.uniqueDisplayId;
                        if (str4 != null) {
                            builderNewBuilder3.copyOnWrite();
                            Desktop.m2618$$Nest$msetUniqueDisplayId((Desktop) builderNewBuilder3.instance, str4);
                        }
                        Desktop desktop2 = (Desktop) builderNewBuilder3.build();
                        int i5 = desk2.deskId;
                        builderNewBuilder2.getClass();
                        builderNewBuilder2.copyOnWrite();
                        PreservedDisplay.m2627$$Nest$mgetMutablePreservedDesktopMap((PreservedDisplay) builderNewBuilder2.instance).put(Integer.valueOf(i5), desktop2);
                    }
                    String str5 = (String) entry.getKey();
                    PreservedDisplay preservedDisplay = (PreservedDisplay) builderNewBuilder2.build();
                    str5.getClass();
                    builder.copyOnWrite();
                    DesktopRepositoryState.m2622$$Nest$mgetMutablePreservedDisplayByUniqueIdMap((DesktopRepositoryState) builder.instance).put(str5, preservedDisplay);
                }
            }
            DesktopPersistentRepositories.Builder builder3 = (DesktopPersistentRepositories.Builder) desktopPersistentRepositories.toBuilder();
            builder3.putDesktopRepoByUser(this.$userId, (DesktopRepositoryState) builder.build());
            return builder3.build();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08671 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C08671(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.getDesktopRepositoryState(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08681 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C08681(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.getUserDesktopRepositoryMap(this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08691 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public C08691(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.readDesktop(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08701 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public C08701(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.removeDesktop(0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08712 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $desktopId;
        final /* synthetic */ int $userId;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08712(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
            this.$desktopId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08712 c08712 = new C08712(this.$userId, this.$desktopId, continuation);
            c08712.L$0 = obj;
            return c08712;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08712) create((DesktopPersistentRepositories) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DesktopRepositoryState desktopRepoByUserOrDefault = desktopPersistentRepositories.getDesktopRepoByUserOrDefault(this.$userId, DesktopRepositoryState.getDefaultInstance());
            DesktopPersistentRepositories.Builder builder = (DesktopPersistentRepositories.Builder) desktopPersistentRepositories.toBuilder();
            int i = this.$userId;
            DesktopRepositoryState.Builder builder2 = (DesktopRepositoryState.Builder) desktopRepoByUserOrDefault.toBuilder();
            builder2.removeDesktop(this.$desktopId);
            builder.putDesktopRepoByUser(i, (DesktopRepositoryState) builder2.build());
            return builder.build();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C08721(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DesktopPersistentRepository.this.removeUsers(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08732 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $uids;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08732(List list, Continuation continuation) {
            super(2, continuation);
            this.$uids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08732 c08732 = new C08732(this.$uids, continuation);
            c08732.L$0 = obj;
            return c08732;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08732) create((DesktopPersistentRepositories) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopPersistentRepositories desktopPersistentRepositories = (DesktopPersistentRepositories) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DesktopPersistentRepositories.Builder builder = (DesktopPersistentRepositories.Builder) desktopPersistentRepositories.toBuilder();
            Iterator it = this.$uids.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                builder.copyOnWrite();
                DesktopPersistentRepositories.m2619$$Nest$mgetMutableDesktopRepoByUserMap((DesktopPersistentRepositories) builder.instance).remove(Integer.valueOf(iIntValue));
            }
            return builder.build();
        }
    }

    public DesktopPersistentRepository(Context context, CoroutineScope coroutineScope) {
        Companion.DesktopPersistentRepositoriesSerializer desktopPersistentRepositoriesSerializer = Companion.DesktopPersistentRepositoriesSerializer.INSTANCE;
        ReplaceFileCorruptionHandler replaceFileCorruptionHandler = new ReplaceFileCorruptionHandler(new DesktopPersistentRepository$$ExternalSyntheticLambda0());
        DesktopPersistentRepository$$ExternalSyntheticLambda1 desktopPersistentRepository$$ExternalSyntheticLambda1 = new DesktopPersistentRepository$$ExternalSyntheticLambda1();
        desktopPersistentRepository$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        DataStoreImpl dataStoreImplCreate$default = DataStoreFactory.create$default(desktopPersistentRepositoriesSerializer, replaceFileCorruptionHandler, coroutineScope, desktopPersistentRepository$$ExternalSyntheticLambda1, 4);
        this.dataStore = dataStoreImplCreate$default;
        this.dataStoreFlow = FlowKt.m2681catch(dataStoreImplCreate$default.data, new DesktopPersistentRepository$dataStoreFlow$1(3, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addOrUpdateDesktop(int r16, int r17, java.lang.String r18, android.util.ArraySet r19, android.util.ArraySet r20, java.util.ArrayList r21, java.lang.Integer r22, java.lang.Integer r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            r15 = this;
            r0 = r24
            boolean r1 = r0 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.AnonymousClass1
            if (r1 == 0) goto L16
            r1 = r0
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1 r1 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.AnonymousClass1) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.label = r3
        L14:
            r11 = r1
            goto L1c
        L16:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1 r1 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r11.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r13 = 1
            if (r1 == 0) goto L4b
            if (r1 != r13) goto L43
            java.lang.Object r1 = r11.L$5
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r11.L$4
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r11.L$3
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.Object r1 = r11.L$2
            android.util.ArraySet r1 = (android.util.ArraySet) r1
            java.lang.Object r1 = r11.L$1
            android.util.ArraySet r1 = (android.util.ArraySet) r1
            java.lang.Object r1 = r11.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L85
            goto L8d
        L43:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.datastore.core.DataStoreImpl r14 = r15.dataStore     // Catch: java.lang.Exception -> L85
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateDesktop$2     // Catch: java.lang.Exception -> L85
            r10 = 0
            r2 = r15
            r1 = r16
            r4 = r17
            r9 = r18
            r5 = r19
            r6 = r20
            r3 = r21
            r7 = r22
            r8 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L85
            r1 = 0
            r11.L$0 = r1     // Catch: java.lang.Exception -> L85
            r11.L$1 = r1     // Catch: java.lang.Exception -> L85
            r11.L$2 = r1     // Catch: java.lang.Exception -> L85
            r11.L$3 = r1     // Catch: java.lang.Exception -> L85
            r11.L$4 = r1     // Catch: java.lang.Exception -> L85
            r11.L$5 = r1     // Catch: java.lang.Exception -> L85
            r1 = r16
            r11.I$0 = r1     // Catch: java.lang.Exception -> L85
            r4 = r17
            r11.I$1 = r4     // Catch: java.lang.Exception -> L85
            r11.label = r13     // Catch: java.lang.Exception -> L85
            java.lang.Object r0 = r14.updateData(r11, r0)     // Catch: java.lang.Exception -> L85
            if (r0 != r12) goto L8d
            return r12
        L85:
            r0 = move-exception
            java.lang.String r1 = "DesktopPersistenceRepo"
            java.lang.String r2 = "Error in updating desktop mode related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r1, r2, r0)
        L8d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.addOrUpdateDesktop(int, int, java.lang.String, android.util.ArraySet, android.util.ArraySet, java.util.ArrayList, java.lang.Integer, java.lang.Integer, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addOrUpdateRepository(int r12, java.util.List r13, java.lang.Integer r14, android.util.ArrayMap r15, kotlin.coroutines.jvm.internal.ContinuationImpl r16) {
        /*
            r11 = this;
            r0 = r16
            boolean r1 = r0 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08651
            if (r1 == 0) goto L16
            r1 = r0
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1 r1 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08651) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1 r1 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$1
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r8 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r9 = 1
            if (r1 == 0) goto L3f
            if (r1 != r9) goto L37
            java.lang.Object r1 = r7.L$2
            android.util.ArrayMap r1 = (android.util.ArrayMap) r1
            java.lang.Object r1 = r7.L$1
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r7.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L61
            goto L69
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r0)
            androidx.datastore.core.DataStoreImpl r10 = r11.dataStore     // Catch: java.lang.Exception -> L61
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$addOrUpdateRepository$2     // Catch: java.lang.Exception -> L61
            r6 = 0
            r4 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L61
            r1 = 0
            r7.L$0 = r1     // Catch: java.lang.Exception -> L61
            r7.L$1 = r1     // Catch: java.lang.Exception -> L61
            r7.L$2 = r1     // Catch: java.lang.Exception -> L61
            r7.I$0 = r12     // Catch: java.lang.Exception -> L61
            r7.label = r9     // Catch: java.lang.Exception -> L61
            java.lang.Object r0 = r10.updateData(r7, r0)     // Catch: java.lang.Exception -> L61
            if (r0 != r8) goto L69
            return r8
        L61:
            r0 = move-exception
            java.lang.String r1 = "DesktopPersistenceRepo"
            java.lang.String r2 = "Error in updating desktop mode related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r1, r2, r0)
        L69:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.addOrUpdateRepository(int, java.util.List, java.lang.Integer, android.util.ArrayMap, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getDesktopRepositoryState(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08671
            if (r0 == 0) goto L13
            r0 = r6
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getDesktopRepositoryState$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L53
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 r4 = r4.dataStoreFlow     // Catch: java.lang.Exception -> L53
            r0.I$0 = r5     // Catch: java.lang.Exception -> L53
            r0.label = r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)     // Catch: java.lang.Exception -> L53
            if (r6 != r1) goto L41
            return r1
        L41:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories r6 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories) r6     // Catch: java.lang.Exception -> L53
            java.util.Map r4 = r6.getDesktopRepoByUserMap()     // Catch: java.lang.Exception -> L53
            java.lang.Integer r6 = new java.lang.Integer     // Catch: java.lang.Exception -> L53
            r6.<init>(r5)     // Catch: java.lang.Exception -> L53
            java.lang.Object r4 = r4.get(r6)     // Catch: java.lang.Exception -> L53
            com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r4 = (com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState) r4     // Catch: java.lang.Exception -> L53
            return r4
        L53:
            r4 = move-exception
            java.lang.String r5 = "DesktopPersistenceRepo"
            java.lang.String r6 = "Unable to read from datastore"
            android.util.Log.e(r5, r6, r4)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.getDesktopRepositoryState(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserDesktopRepositoryMap(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08681
            if (r0 == 0) goto L13
            r0 = r5
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$getUserDesktopRepositoryMap$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L44
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 r4 = r4.dataStoreFlow     // Catch: java.lang.Exception -> L44
            r0.label = r3     // Catch: java.lang.Exception -> L44
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)     // Catch: java.lang.Exception -> L44
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories r5 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepositories) r5     // Catch: java.lang.Exception -> L44
            java.util.Map r4 = r5.getDesktopRepoByUserMap()     // Catch: java.lang.Exception -> L44
            return r4
        L44:
            r4 = move-exception
            java.lang.String r5 = "DesktopPersistenceRepo"
            java.lang.String r0 = "Unable to read from datastore"
            android.util.Log.e(r5, r0, r4)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.getUserDesktopRepositoryMap(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object readDesktop(int r6, int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08691
            if (r0 == 0) goto L13
            r0 = r8
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$readDesktop$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            int r7 = r0.I$1
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2a
            goto L44
        L2a:
            r5 = move-exception
            goto L4e
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.I$0 = r6     // Catch: java.lang.Exception -> L2a
            r0.I$1 = r7     // Catch: java.lang.Exception -> L2a
            r0.label = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r8 = r5.getDesktopRepositoryState(r6, r0)     // Catch: java.lang.Exception -> L2a
            if (r8 != r1) goto L44
            return r1
        L44:
            com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState r8 = (com.android.wm.shell.desktopmode.data.persistence.DesktopRepositoryState) r8     // Catch: java.lang.Exception -> L2a
            if (r8 == 0) goto L4d
            com.android.wm.shell.desktopmode.data.persistence.Desktop r5 = r8.getDesktopOrThrow(r7)     // Catch: java.lang.Exception -> L2a
            return r5
        L4d:
            return r3
        L4e:
            java.lang.String r6 = "DesktopPersistenceRepo"
            java.lang.String r7 = "Unable to get desktop info from persistent repository"
            android.util.Log.e(r6, r7, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.readDesktop(int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeDesktop(int r5, int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08701
            if (r0 == 0) goto L13
            r0 = r7
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L47
            goto L4f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.datastore.core.DataStoreImpl r4 = r4.dataStore     // Catch: java.lang.Throwable -> L47
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2 r7 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeDesktop$2     // Catch: java.lang.Throwable -> L47
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: java.lang.Throwable -> L47
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L47
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L47
            r0.label = r3     // Catch: java.lang.Throwable -> L47
            java.lang.Object r4 = r4.updateData(r0, r7)     // Catch: java.lang.Throwable -> L47
            if (r4 != r1) goto L4f
            return r1
        L47:
            r4 = move-exception
            java.lang.String r5 = "DesktopPersistenceRepo"
            java.lang.String r6 = "Error in removing desktop related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r5, r6, r4)
        L4f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.removeDesktop(int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object removeUsers(java.util.List r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08721
            if (r0 == 0) goto L13
            r0 = r6
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1 r0 = (com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.C08721) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1 r0 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L49
            goto L51
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.datastore.core.DataStoreImpl r4 = r4.dataStore     // Catch: java.lang.Exception -> L49
            com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2 r6 = new com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository$removeUsers$2     // Catch: java.lang.Exception -> L49
            r2 = 0
            r6.<init>(r5, r2)     // Catch: java.lang.Exception -> L49
            r0.L$0 = r2     // Catch: java.lang.Exception -> L49
            r0.label = r3     // Catch: java.lang.Exception -> L49
            java.lang.Object r4 = r4.updateData(r0, r6)     // Catch: java.lang.Exception -> L49
            if (r4 != r1) goto L51
            return r1
        L49:
            r4 = move-exception
            java.lang.String r5 = "DesktopPersistenceRepo"
            java.lang.String r6 = "Error in removing user related data, data is stored in a file named desktop_persistent_repositories.pb"
            android.util.Log.e(r5, r6, r4)
        L51:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository.removeUsers(java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
