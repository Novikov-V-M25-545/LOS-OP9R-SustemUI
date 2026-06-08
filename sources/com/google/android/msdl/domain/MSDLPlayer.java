package com.google.android.msdl.domain;

import android.os.Vibrator;
import android.util.Log;
import com.google.android.msdl.data.model.FeedbackLevel;
import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.data.repository.MSDLRepositoryImpl;
import com.google.android.msdl.data.repository.MSDLRepositoryImpl$Companion$HAPTIC_DATA$1;
import com.google.android.msdl.logging.MSDLEvent;
import com.google.android.msdl.logging.MSDLHistoryLoggerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MSDLPlayer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final FeedbackLevel SYSTEM_FEEDBACK_LEVEL = FeedbackLevel.DEFAULT;

        public static MSDLPlayer createPlayer(Vibrator vibrator, Executor executor) {
            boolean z;
            if (vibrator == null) {
                Log.w("MSDLPlayer", "A null vibrator was used to create a MSDLPlayer. An empty player was created");
                return new EmptyMSDLPlayer();
            }
            MSDLRepositoryImpl mSDLRepositoryImpl = new MSDLRepositoryImpl();
            List list = MSDLPlayerImpl.REQUIRED_PRIMITIVES;
            int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            for (Object obj : list) {
                boolean[] zArrArePrimitivesSupported = vibrator.arePrimitivesSupported(((Number) obj).intValue());
                if (zArrArePrimitivesSupported.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                linkedHashMap.put(obj, Boolean.valueOf(zArrArePrimitivesSupported[0]));
            }
            List list2 = MSDLToken.$ENTRIES;
            int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
            for (Object obj2 : (AbstractList) list2) {
                MSDLRepositoryImpl$Companion$HAPTIC_DATA$1 mSDLRepositoryImpl$Companion$HAPTIC_DATA$1 = (MSDLRepositoryImpl$Companion$HAPTIC_DATA$1) MSDLRepositoryImpl.HAPTIC_DATA.get(((MSDLToken) obj2).getHapticToken());
                HapticComposition hapticComposition = mSDLRepositoryImpl$Companion$HAPTIC_DATA$1 != null ? mSDLRepositoryImpl$Companion$HAPTIC_DATA$1.get() : null;
                HapticComposition hapticComposition2 = hapticComposition != null ? hapticComposition : null;
                if (hapticComposition2 != null) {
                    Iterator it = hapticComposition2.primitives.iterator();
                    while (it.hasNext()) {
                        Boolean bool = (Boolean) linkedHashMap.get(Integer.valueOf(((HapticCompositionPrimitive) it.next()).primitiveId));
                        if (bool == null || bool.equals(Boolean.FALSE)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                linkedHashMap2.put(obj2, Boolean.valueOf(z));
            }
            MSDLPlayerImpl mSDLPlayerImpl = new MSDLPlayerImpl();
            mSDLPlayerImpl.repository = mSDLRepositoryImpl;
            mSDLPlayerImpl.vibrator = vibrator;
            mSDLPlayerImpl.executor = executor;
            mSDLPlayerImpl.useHapticFallbackForToken = linkedHashMap2;
            MSDLHistoryLoggerImpl mSDLHistoryLoggerImpl = new MSDLHistoryLoggerImpl();
            mSDLHistoryLoggerImpl.maxHistorySize = 50;
            mSDLHistoryLoggerImpl.history = new MSDLEvent[50];
            VarHandle.storeStoreFence();
            mSDLPlayerImpl.historyLogger = mSDLHistoryLoggerImpl;
            VarHandle.storeStoreFence();
            return mSDLPlayerImpl;
        }
    }

    List getHistory();

    void playToken(MSDLToken mSDLToken, InteractionProperties interactionProperties);
}
