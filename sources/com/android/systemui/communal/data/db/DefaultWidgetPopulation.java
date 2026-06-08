package com.android.systemui.communal.data.db;

import android.content.ComponentName;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.room.RoomDatabase;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.widgets.CommunalWidgetHost;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultWidgetPopulation extends RoomDatabase.Callback {
    public final CoroutineScope bgScope;
    public final Provider communalWidgetDaoProvider;
    public final CommunalWidgetHost communalWidgetHost;
    public final String[] defaultWidgets;
    public final Logger logger;
    public SkipReason skipReason = SkipReason.NONE;
    public final UserLockedInteractor userLockedInteractor;
    public final UserManager userManager;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SkipReason {
        public static final /* synthetic */ SkipReason[] $VALUES;
        public static final SkipReason NONE;
        public static final SkipReason RESTORED_FROM_BACKUP;

        static {
            SkipReason skipReason = new SkipReason("NONE", 0);
            NONE = skipReason;
            SkipReason skipReason2 = new SkipReason("RESTORED_FROM_BACKUP", 1);
            RESTORED_FROM_BACKUP = skipReason2;
            SkipReason[] skipReasonArr = {skipReason, skipReason2};
            $VALUES = skipReasonArr;
            EnumEntriesKt.enumEntries(skipReasonArr);
        }

        public static SkipReason valueOf(String str) {
            return (SkipReason) Enum.valueOf(SkipReason.class, str);
        }

        public static SkipReason[] values() {
            return (SkipReason[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.communal.data.db.DefaultWidgetPopulation$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01021 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C01021 c01021 = new C01021(2, continuation);
                c01021.Z$0 = ((Boolean) obj).booleanValue();
                return c01021;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((C01021) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boolean.valueOf(z);
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DefaultWidgetPopulation.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numAllocateIdAndBindWidget;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultWidgetPopulation defaultWidgetPopulation = DefaultWidgetPopulation.this;
                Flow flowIsUserUnlocked = defaultWidgetPopulation.userLockedInteractor.isUserUnlocked(defaultWidgetPopulation.userManager.getMainUser());
                C01021 c01021 = new C01021(2, null);
                this.label = 1;
                if (FlowKt.first(flowIsUserUnlocked, c01021, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DefaultWidgetPopulation defaultWidgetPopulation2 = DefaultWidgetPopulation.this;
            UserHandle mainUser = defaultWidgetPopulation2.userManager.getMainUser();
            if (mainUser != null) {
                int userSerialNumber = defaultWidgetPopulation2.userManager.getUserSerialNumber(mainUser.getIdentifier());
                String[] strArr = defaultWidgetPopulation2.defaultWidgets;
                int length = strArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    String str = strArr[i3];
                    int i4 = i2 + 1;
                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                    if (componentNameUnflattenFromString != null && (numAllocateIdAndBindWidget = defaultWidgetPopulation2.communalWidgetHost.allocateIdAndBindWidget(componentNameUnflattenFromString, mainUser)) != null) {
                        CommunalWidgetDao_Impl communalWidgetDao_Impl = (CommunalWidgetDao_Impl) defaultWidgetPopulation2.communalWidgetDaoProvider.get();
                        int iIntValue = numAllocateIdAndBindWidget.intValue();
                        Integer numValueOf = Integer.valueOf(i2);
                        SpanValue.Fixed fixed = new SpanValue.Fixed();
                        fixed.value = 3;
                        VarHandle.storeStoreFence();
                        communalWidgetDao_Impl.addWidget(iIntValue, str, numValueOf, userSerialNumber, fixed);
                    }
                    i3++;
                    i2 = i4;
                }
                Logger.i$default(defaultWidgetPopulation2.logger, "Populated default widgets in the database.", null, 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    public DefaultWidgetPopulation(CoroutineScope coroutineScope, CommunalWidgetHost communalWidgetHost, dagger.internal.Provider provider, String[] strArr, LogBuffer logBuffer, UserManager userManager, UserLockedInteractor userLockedInteractor) {
        this.bgScope = coroutineScope;
        this.communalWidgetHost = communalWidgetHost;
        this.communalWidgetDaoProvider = provider;
        this.defaultWidgets = strArr;
        this.userManager = userManager;
        this.userLockedInteractor = userLockedInteractor;
        this.logger = new Logger(logBuffer, "DefaultWidgetPopulation");
    }

    @Override // androidx.room.RoomDatabase.Callback
    public final void onCreate() {
        SkipReason skipReason = this.skipReason;
        if (skipReason == SkipReason.NONE) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new AnonymousClass1(null), 7);
        } else {
            Logger.i$default(this.logger, "Skipped populating default widgets. Reason: " + skipReason, null, 2, null);
        }
    }
}
