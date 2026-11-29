/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.NonNull
 */
package com.lunarclient.apollo.module.stopwatch;

import com.lunarclient.apollo.common.ApolloComponent;
import com.lunarclient.apollo.common.location.HudPosition;
import com.lunarclient.apollo.module.stopwatch.Stopwatch;
import com.lunarclient.apollo.module.stopwatch.StopwatchModule;
import com.lunarclient.apollo.module.stopwatch.Timer;
import com.lunarclient.apollo.network.NetworkTypes;
import com.lunarclient.apollo.player.AbstractApolloPlayer;
import com.lunarclient.apollo.recipients.Recipients;
import com.lunarclient.apollo.stopwatch.v1.AddStopwatchMessage;
import com.lunarclient.apollo.stopwatch.v1.AddTimerMessage;
import com.lunarclient.apollo.stopwatch.v1.RemoveStopwatchMessage;
import com.lunarclient.apollo.stopwatch.v1.RemoveTimerMessage;
import com.lunarclient.apollo.stopwatch.v1.ResetStopwatchMessage;
import com.lunarclient.apollo.stopwatch.v1.ResetStopwatchesMessage;
import com.lunarclient.apollo.stopwatch.v1.ResetTimerMessage;
import com.lunarclient.apollo.stopwatch.v1.ResetTimersMessage;
import com.lunarclient.apollo.stopwatch.v1.StartStopwatchMessage;
import com.lunarclient.apollo.stopwatch.v1.StartTimerMessage;
import com.lunarclient.apollo.stopwatch.v1.StopStopwatchMessage;
import com.lunarclient.apollo.stopwatch.v1.StopTimerMessage;
import java.awt.Color;
import lombok.NonNull;
import net.kyori.adventure.text.Component;

public final class StopwatchModuleImpl
extends StopwatchModule {
    public StopwatchModuleImpl() {
        super();
    }

    @Override
    public void startStopwatch(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        StartStopwatchMessage startStopwatchMessage = StartStopwatchMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(startStopwatchMessage));
    }

    @Override
    public void stopStopwatch(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        StopStopwatchMessage stopStopwatchMessage = StopStopwatchMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(stopStopwatchMessage));
    }

    @Override
    public void resetStopwatch(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetStopwatchMessage resetStopwatchMessage = ResetStopwatchMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetStopwatchMessage));
    }

    @Override
    public void addStopwatch(@NonNull Recipients recipients2, @NonNull Stopwatch stopwatch) {
        HudPosition hudPosition;
        Color color;
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (stopwatch == null) {
            throw new NullPointerException("stopwatch is marked non-null but is null");
        }
        AddStopwatchMessage.Builder builder = AddStopwatchMessage.newBuilder().setId(stopwatch.getId()).setName(stopwatch.getName()).setResetOnStart(stopwatch.isResetOnStart()).setPreventModification(stopwatch.isPreventModification()).setHideWhenStopped(stopwatch.isHideWhenStopped());
        String string = stopwatch.getDisplayFormat();
        if (string != null) {
            builder.setDisplayFormat(string);
        }
        if ((color = stopwatch.getTextColor()) != null) {
            builder.setTextColor(NetworkTypes.toProtobuf(color));
        }
        if ((hudPosition = stopwatch.getHudPosition()) != null) {
            builder.setHudPosition(NetworkTypes.toProtobuf(hudPosition));
        }
        AddStopwatchMessage addStopwatchMessage = builder.com_lunarclient_apollo_stopwatch_v1_AddStopwatchMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(addStopwatchMessage));
    }

    @Override
    public void removeStopwatch(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        RemoveStopwatchMessage removeStopwatchMessage = RemoveStopwatchMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_RemoveStopwatchMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeStopwatchMessage));
    }

    @Override
    public void startStopwatch(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        StartStopwatchMessage startStopwatchMessage = StartStopwatchMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_StartStopwatchMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(startStopwatchMessage));
    }

    @Override
    public void stopStopwatch(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        StopStopwatchMessage stopStopwatchMessage = StopStopwatchMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_StopStopwatchMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(stopStopwatchMessage));
    }

    @Override
    public void resetStopwatch(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        ResetStopwatchMessage resetStopwatchMessage = ResetStopwatchMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_ResetStopwatchMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetStopwatchMessage));
    }

    @Override
    public void resetStopwatches(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetStopwatchesMessage resetStopwatchesMessage = ResetStopwatchesMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetStopwatchesMessage));
    }

    @Override
    public void addTimer(@NonNull Recipients recipients2, @NonNull Timer timer) {
        HudPosition hudPosition;
        Color color;
        Component component;
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (timer == null) {
            throw new NullPointerException("timer is marked non-null but is null");
        }
        AddTimerMessage.Builder builder = AddTimerMessage.newBuilder().setId(timer.getId()).setName(timer.getName()).setDuration(NetworkTypes.toProtobuf(timer.getDuration())).setLoop(timer.isLoop()).setPreventModification(timer.isPreventModification()).setHideWhenStopped(timer.isHideWhenStopped()).setInGameNotification(timer.isInGameNotification());
        String string = timer.getDisplayFormat();
        if (string != null) {
            builder.setDisplayFormat(string);
        }
        if ((component = timer.getTitleText()) != null) {
            builder.setTitleTextAdventureJsonLines(ApolloComponent.toJson(component));
        }
        if ((color = timer.getTextColor()) != null) {
            builder.setTextColor(NetworkTypes.toProtobuf(color));
        }
        if ((hudPosition = timer.getHudPosition()) != null) {
            builder.setHudPosition(NetworkTypes.toProtobuf(hudPosition));
        }
        AddTimerMessage addTimerMessage = builder.com_lunarclient_apollo_stopwatch_v1_AddTimerMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(addTimerMessage));
    }

    @Override
    public void removeTimer(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        RemoveTimerMessage removeTimerMessage = RemoveTimerMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_RemoveTimerMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(removeTimerMessage));
    }

    @Override
    public void startTimer(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        StartTimerMessage startTimerMessage = StartTimerMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_StartTimerMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(startTimerMessage));
    }

    @Override
    public void stopTimer(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        StopTimerMessage stopTimerMessage = StopTimerMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_StopTimerMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(stopTimerMessage));
    }

    @Override
    public void resetTimer(@NonNull Recipients recipients2, @NonNull String string) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        if (string == null) {
            throw new NullPointerException("id is marked non-null but is null");
        }
        ResetTimerMessage resetTimerMessage = ResetTimerMessage.newBuilder().setId(string).com_lunarclient_apollo_stopwatch_v1_ResetTimerMessage_build();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetTimerMessage));
    }

    @Override
    public void resetTimers(@NonNull Recipients recipients2) {
        if (recipients2 == null) {
            throw new NullPointerException("recipients is marked non-null but is null");
        }
        ResetTimersMessage resetTimersMessage = ResetTimersMessage.getDefaultInstance();
        recipients2.forEach(recipients -> ((AbstractApolloPlayer)recipients).sendPacket(resetTimersMessage));
    }
}

