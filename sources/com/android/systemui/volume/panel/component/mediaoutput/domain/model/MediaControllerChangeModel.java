package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MediaControllerChangeModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AudioInfoChanged implements MediaControllerChangeModel {
        public final MediaController.PlaybackInfo info;

        public AudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            this.info = playbackInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AudioInfoChanged) && Intrinsics.areEqual(this.info, ((AudioInfoChanged) obj).info);
        }

        public final int hashCode() {
            return this.info.hashCode();
        }

        public final String toString() {
            return "AudioInfoChanged(info=" + this.info + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExtrasChanged implements MediaControllerChangeModel {
        public Bundle extras;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExtrasChanged) && Intrinsics.areEqual(this.extras, ((ExtrasChanged) obj).extras);
        }

        public final int hashCode() {
            Bundle bundle = this.extras;
            if (bundle == null) {
                return 0;
            }
            return bundle.hashCode();
        }

        public final String toString() {
            return "ExtrasChanged(extras=" + this.extras + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MetadataChanged implements MediaControllerChangeModel {
        public MediaMetadata metadata;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MetadataChanged) && Intrinsics.areEqual(this.metadata, ((MetadataChanged) obj).metadata);
        }

        public final int hashCode() {
            MediaMetadata mediaMetadata = this.metadata;
            if (mediaMetadata == null) {
                return 0;
            }
            return mediaMetadata.hashCode();
        }

        public final String toString() {
            return "MetadataChanged(metadata=" + this.metadata + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PlaybackStateChanged implements MediaControllerChangeModel {
        public final PlaybackState state;

        public PlaybackStateChanged(PlaybackState playbackState) {
            this.state = playbackState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlaybackStateChanged) && Intrinsics.areEqual(this.state, ((PlaybackStateChanged) obj).state);
        }

        public final int hashCode() {
            PlaybackState playbackState = this.state;
            if (playbackState == null) {
                return 0;
            }
            return playbackState.hashCode();
        }

        public final String toString() {
            return "PlaybackStateChanged(state=" + this.state + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class QueueChanged implements MediaControllerChangeModel {
        public List queue;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QueueChanged) && Intrinsics.areEqual(this.queue, ((QueueChanged) obj).queue);
        }

        public final int hashCode() {
            List list = this.queue;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public final String toString() {
            return "QueueChanged(queue=" + this.queue + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class QueueTitleChanged implements MediaControllerChangeModel {
        public CharSequence title;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QueueTitleChanged) && Intrinsics.areEqual(this.title, ((QueueTitleChanged) obj).title);
        }

        public final int hashCode() {
            CharSequence charSequence = this.title;
            if (charSequence == null) {
                return 0;
            }
            return charSequence.hashCode();
        }

        public final String toString() {
            return "QueueTitleChanged(title=" + ((Object) this.title) + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SessionDestroyed implements MediaControllerChangeModel {
        public static final SessionDestroyed INSTANCE = new SessionDestroyed();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SessionDestroyed);
        }

        public final int hashCode() {
            return -1843492958;
        }

        public final String toString() {
            return "SessionDestroyed";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SessionEvent implements MediaControllerChangeModel {
        public String event;
        public Bundle extras;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionEvent)) {
                return false;
            }
            SessionEvent sessionEvent = (SessionEvent) obj;
            return Intrinsics.areEqual(this.event, sessionEvent.event) && Intrinsics.areEqual(this.extras, sessionEvent.extras);
        }

        public final int hashCode() {
            int iHashCode = this.event.hashCode() * 31;
            Bundle bundle = this.extras;
            return iHashCode + (bundle == null ? 0 : bundle.hashCode());
        }

        public final String toString() {
            return "SessionEvent(event=" + this.event + ", extras=" + this.extras + ")";
        }
    }
}
