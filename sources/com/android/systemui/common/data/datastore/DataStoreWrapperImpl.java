package com.android.systemui.common.data.datastore;

import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.Preferences$Key;
import androidx.datastore.preferences.core.PreferencesKt;
import com.android.systemui.scene.data.repository.DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DataStoreWrapperImpl implements DataStoreWrapper {
    public DataStoreWrapperImpl$special$$inlined$map$1 data;
    public PreferenceDataStore dataStore;

    /* JADX INFO: renamed from: com.android.systemui.common.data.datastore.DataStoreWrapperImpl$edit$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DataStoreWrapperImpl.this.new AnonymousClass2(this.$block, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((MutablePreferences) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap(DataStoreWrapperImpl.access$toStringMap(DataStoreWrapperImpl.this, mutablePreferences));
            this.$block.invoke(linkedHashMap);
            mutablePreferences.checkNotFrozen$datastore_preferences_core();
            mutablePreferences.preferencesMap.clear();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(str), (String) entry.getValue());
            }
            return Unit.INSTANCE;
        }
    }

    public static final Map access$toStringMap(DataStoreWrapperImpl dataStoreWrapperImpl, MutablePreferences mutablePreferences) {
        dataStoreWrapperImpl.getClass();
        Map mapAsMap = mutablePreferences.asMap();
        ArrayList arrayList = new ArrayList(mapAsMap.size());
        for (Map.Entry entry : mapAsMap.entrySet()) {
            arrayList.add(new Pair(((Preferences$Key) entry.getKey()).name, entry.getValue().toString()));
        }
        return MapsKt.toMap(arrayList);
    }

    public final Object edit(DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0, Continuation continuation) {
        Object objEdit = PreferencesKt.edit(this.dataStore, new AnonymousClass2(dualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0, null), (ContinuationImpl) continuation);
        return objEdit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEdit : Unit.INSTANCE;
    }
}
