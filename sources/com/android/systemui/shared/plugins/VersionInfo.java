package com.android.systemui.shared.plugins;

import android.util.ArrayMap;
import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.annotations.Requirements;
import com.android.systemui.plugins.annotations.Requires;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VersionInfo {
    public Class mDefault;
    public final ArrayMap mVersions = new ArrayMap();

    /* JADX INFO: renamed from: com.android.systemui.shared.plugins.VersionInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ VersionInfo this$0;
        public /* synthetic */ ArrayMap val$versions;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            Class cls = (Class) obj;
            Version version = (Version) obj2;
            Version version2 = (Version) this.val$versions.remove(cls);
            if (version2 == null) {
                ProvidesInterface providesInterface = (ProvidesInterface) cls.getDeclaredAnnotation(ProvidesInterface.class);
                version2 = providesInterface != null ? new Version(providesInterface.version(), false) : null;
            }
            if (version2 == null) {
                throw new InvalidVersionException(cls.getSimpleName().concat(" does not provide an interface"));
            }
            int i = version2.mVersion;
            int i2 = version.mVersion;
            if (i != i2) {
                throw new InvalidVersionException(cls, i < i2, i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shared.plugins.VersionInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements BiConsumer {
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            Class cls = (Class) obj;
            if (((Version) obj2).mRequired) {
                throw new InvalidVersionException("Missing required dependency ".concat(cls.getSimpleName()));
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Version {
        public final boolean mRequired;
        public final int mVersion;

        public Version(int i, boolean z) {
            this.mVersion = i;
            this.mRequired = z;
        }
    }

    public final void addClass(Class cls, boolean z) {
        if (this.mVersions.containsKey(cls)) {
            return;
        }
        ProvidesInterface providesInterface = (ProvidesInterface) cls.getDeclaredAnnotation(ProvidesInterface.class);
        if (providesInterface != null) {
            this.mVersions.put(cls, new Version(providesInterface.version(), true));
        }
        Requires requires = (Requires) cls.getDeclaredAnnotation(Requires.class);
        if (requires != null) {
            this.mVersions.put(requires.target(), new Version(requires.version(), z));
        }
        Requirements requirements = (Requirements) cls.getDeclaredAnnotation(Requirements.class);
        if (requirements != null) {
            for (Requires requires2 : requirements.value()) {
                this.mVersions.put(requires2.target(), new Version(requires2.version(), z));
            }
        }
        DependsOn dependsOn = (DependsOn) cls.getDeclaredAnnotation(DependsOn.class);
        if (dependsOn != null) {
            addClass(dependsOn.target(), true);
        }
        Dependencies dependencies = (Dependencies) cls.getDeclaredAnnotation(Dependencies.class);
        if (dependencies != null) {
            for (DependsOn dependsOn2 : dependencies.value()) {
                addClass(dependsOn2.target(), true);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class InvalidVersionException extends RuntimeException {
        private int mActual;
        private int mExpected;
        private final boolean mTooNew;

        public InvalidVersionException(String str) {
            super(str);
            this.mTooNew = false;
        }

        public final boolean isTooNew() {
            return this.mTooNew;
        }

        public InvalidVersionException(Class cls, boolean z, int i, int i2) {
            super(cls.getSimpleName() + " expected version " + i + " but had " + i2);
            this.mTooNew = z;
            this.mExpected = i;
            this.mActual = i2;
        }
    }
}
