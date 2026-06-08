package com.android.systemui.education.data.repository;

import android.content.Context;
import android.hardware.input.InputManager;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences$Key;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.education.data.model.EduDeviceConnectionTime;
import com.android.systemui.education.data.model.GestureEduModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.time.Instant;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.NotNullVar;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserContextualEducationRepository {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final Context applicationContext;
    public CoroutineScope dataStoreScope;
    public final Provider dataStoreScopeProvider;
    public final StateFlowImpl datastore;
    public final InputManager inputManager;
    public final Flow keyboardShortcutTriggered;
    public final ChannelFlowTransformLatest prefData;
    public final NotNullVar userId$delegate = new NotNullVar();

    /* JADX INFO: renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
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
            return UserContextualEducationRepository.this.updateEduDeviceConnectionTime(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = UserContextualEducationRepository.this.new AnonymousClass2(this.$transform, continuation);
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
            EduDeviceConnectionTime eduDeviceConnectionTime = (EduDeviceConnectionTime) this.$transform.invoke(UserContextualEducationRepository.access$getEduDeviceConnectionTime(UserContextualEducationRepository.this, mutablePreferences));
            UserContextualEducationRepository userContextualEducationRepository = UserContextualEducationRepository.this;
            Instant instant = eduDeviceConnectionTime.keyboardFirstConnectionTime;
            userContextualEducationRepository.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository, mutablePreferences, instant, new Preferences$Key("KEYBOARD_FIRST_CONNECTION_TIME"));
            UserContextualEducationRepository userContextualEducationRepository2 = UserContextualEducationRepository.this;
            Instant instant2 = eduDeviceConnectionTime.touchpadFirstConnectionTime;
            userContextualEducationRepository2.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository2, mutablePreferences, instant2, new Preferences$Key("TOUCHPAD_FIRST_CONNECTION_TIME"));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C06471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserContextualEducationRepository.this.updateGestureEduModel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06482 extends SuspendLambda implements Function2 {
        final /* synthetic */ GestureType $gestureType;
        final /* synthetic */ Function1 $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06482(GestureType gestureType, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$gestureType = gestureType;
            this.$transform = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06482 c06482 = UserContextualEducationRepository.this.new C06482(this.$gestureType, this.$transform, continuation);
            c06482.L$0 = obj;
            return c06482;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06482 c06482 = (C06482) create((MutablePreferences) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06482.invokeSuspend(unit);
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
            GestureEduModel gestureEduModel = (GestureEduModel) this.$transform.invoke(UserContextualEducationRepository.access$getGestureEduModel(UserContextualEducationRepository.this, this.$gestureType, mutablePreferences));
            UserContextualEducationRepository userContextualEducationRepository = UserContextualEducationRepository.this;
            GestureType gestureType = this.$gestureType;
            userContextualEducationRepository.getClass();
            mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_SIGNAL_COUNT")), new Integer(gestureEduModel.signalCount));
            UserContextualEducationRepository userContextualEducationRepository2 = UserContextualEducationRepository.this;
            GestureType gestureType2 = this.$gestureType;
            userContextualEducationRepository2.getClass();
            mutablePreferences.setUnchecked$datastore_preferences_core(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType2.name(), "_NUMBER_OF_EDU_SHOWN")), new Integer(gestureEduModel.educationShownCount));
            UserContextualEducationRepository userContextualEducationRepository3 = UserContextualEducationRepository.this;
            Instant instant = gestureEduModel.lastShortcutTriggeredTime;
            GestureType gestureType3 = this.$gestureType;
            userContextualEducationRepository3.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository3, mutablePreferences, instant, new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType3.name(), "_LAST_SHORTCUT_TRIGGERED_TIME")));
            UserContextualEducationRepository userContextualEducationRepository4 = UserContextualEducationRepository.this;
            Instant instant2 = gestureEduModel.usageSessionStartTime;
            GestureType gestureType4 = this.$gestureType;
            userContextualEducationRepository4.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository4, mutablePreferences, instant2, new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType4.name(), "_USAGE_SESSION_START_TIME")));
            UserContextualEducationRepository userContextualEducationRepository5 = UserContextualEducationRepository.this;
            Instant instant3 = gestureEduModel.lastEducationTime;
            GestureType gestureType5 = this.$gestureType;
            userContextualEducationRepository5.getClass();
            UserContextualEducationRepository.access$setInstant(userContextualEducationRepository5, mutablePreferences, instant3, new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType5.name(), "_LAST_EDUCATION_TIME")));
            return Unit.INSTANCE;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserContextualEducationRepository.class, "userId", "getUserId()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public UserContextualEducationRepository(Context context, dagger.internal.Provider provider, InputManager inputManager, CoroutineDispatcher coroutineDispatcher) {
        this.applicationContext = context;
        this.dataStoreScopeProvider = provider;
        this.inputManager = inputManager;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.datastore = stateFlowImplMutableStateFlow;
        this.prefData = FlowKt.transformLatest(FlowKt.filterNotNull(stateFlowImplMutableStateFlow), new UserContextualEducationRepository$special$$inlined$flatMapLatest$1(3, null));
        this.keyboardShortcutTriggered = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new UserContextualEducationRepository$keyboardShortcutTriggered$1(this, null)), coroutineDispatcher);
    }

    public static final EduDeviceConnectionTime access$getEduDeviceConnectionTime(UserContextualEducationRepository userContextualEducationRepository, MutablePreferences mutablePreferences) {
        userContextualEducationRepository.getClass();
        Long l = (Long) mutablePreferences.get(new Preferences$Key("KEYBOARD_FIRST_CONNECTION_TIME"));
        Instant instantOfEpochSecond = l != null ? Instant.ofEpochSecond(l.longValue()) : null;
        Long l2 = (Long) mutablePreferences.get(new Preferences$Key("TOUCHPAD_FIRST_CONNECTION_TIME"));
        return new EduDeviceConnectionTime(instantOfEpochSecond, l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null);
    }

    public static final GestureEduModel access$getGestureEduModel(UserContextualEducationRepository userContextualEducationRepository, GestureType gestureType, MutablePreferences mutablePreferences) {
        userContextualEducationRepository.getClass();
        Integer num = (Integer) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_SIGNAL_COUNT")));
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = (Integer) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_NUMBER_OF_EDU_SHOWN")));
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Long l = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_LAST_SHORTCUT_TRIGGERED_TIME")));
        Instant instantOfEpochSecond = l != null ? Instant.ofEpochSecond(l.longValue()) : null;
        Long l2 = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_USAGE_SESSION_START_TIME")));
        Instant instantOfEpochSecond2 = l2 != null ? Instant.ofEpochSecond(l2.longValue()) : null;
        Long l3 = (Long) mutablePreferences.get(new Preferences$Key(TextUndoManager$$ExternalSyntheticOutline0.m(gestureType.name(), "_LAST_EDUCATION_TIME")));
        return new GestureEduModel(gestureType, iIntValue, iIntValue2, instantOfEpochSecond, instantOfEpochSecond2, l3 != null ? Instant.ofEpochSecond(l3.longValue()) : null, ((Number) userContextualEducationRepository.userId$delegate.getValue(userContextualEducationRepository, $$delegatedProperties[0])).intValue());
    }

    public static final void access$setInstant(UserContextualEducationRepository userContextualEducationRepository, MutablePreferences mutablePreferences, Instant instant, Preferences$Key preferences$Key) {
        userContextualEducationRepository.getClass();
        if (instant != null) {
            mutablePreferences.setUnchecked$datastore_preferences_core(preferences$Key, Long.valueOf(instant.getEpochSecond()));
        } else {
            mutablePreferences.checkNotFrozen$datastore_preferences_core();
            mutablePreferences.preferencesMap.remove(preferences$Key);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (androidx.datastore.preferences.core.PreferencesKt.edit((androidx.datastore.core.DataStore) r7, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateEduDeviceConnectionTime(kotlin.jvm.functions.Function1 r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.education.data.repository.UserContextualEducationRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1 r0 = (com.android.systemui.education.data.repository.UserContextualEducationRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1 r0 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.StateFlowImpl r7 = r5.datastore
            kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 r7 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r7)
            if (r7 != r1) goto L52
            goto L64
        L52:
            androidx.datastore.core.DataStore r7 = (androidx.datastore.core.DataStore) r7
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateEduDeviceConnectionTime$2
            r4 = 0
            r2.<init>(r6, r4)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = androidx.datastore.preferences.core.PreferencesKt.edit(r7, r2, r0)
            if (r5 != r1) goto L65
        L64:
            return r1
        L65:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.data.repository.UserContextualEducationRepository.updateEduDeviceConnectionTime(kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (androidx.datastore.preferences.core.PreferencesKt.edit((androidx.datastore.core.DataStore) r8, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateGestureEduModel(com.android.systemui.contextualeducation.GestureType r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.education.data.repository.UserContextualEducationRepository.C06471
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1 r0 = (com.android.systemui.education.data.repository.UserContextualEducationRepository.C06471) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1 r0 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.contextualeducation.GestureType r5 = (com.android.systemui.contextualeducation.GestureType) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.L$0
            com.android.systemui.contextualeducation.GestureType r6 = (com.android.systemui.contextualeducation.GestureType) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5d
        L47:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.StateFlowImpl r8 = r5.datastore
            kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 r8 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r0, r8)
            if (r8 != r1) goto L5d
            goto L71
        L5d:
            androidx.datastore.core.DataStore r8 = (androidx.datastore.core.DataStore) r8
            com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2 r2 = new com.android.systemui.education.data.repository.UserContextualEducationRepository$updateGestureEduModel$2
            r4 = 0
            r2.<init>(r6, r7, r4)
            r0.L$0 = r4
            r0.L$1 = r4
            r0.label = r3
            java.lang.Object r5 = androidx.datastore.preferences.core.PreferencesKt.edit(r8, r2, r0)
            if (r5 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.education.data.repository.UserContextualEducationRepository.updateGestureEduModel(com.android.systemui.contextualeducation.GestureType, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
