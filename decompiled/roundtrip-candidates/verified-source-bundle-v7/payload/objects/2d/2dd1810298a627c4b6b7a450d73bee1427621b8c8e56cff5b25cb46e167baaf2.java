/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.stats;

import com.lunarclient.apollo.Apollo;
import com.lunarclient.apollo.ApolloManager;
import com.lunarclient.apollo.ApolloPlatform;
import com.lunarclient.apollo.api.ApolloHttpManager;
import com.lunarclient.apollo.api.request.heartbeat.ServerHeartbeatRequest;
import com.lunarclient.apollo.option.Options;
import com.lunarclient.apollo.stats.ApolloStats;
import com.lunarclient.apollo.stats.ApolloStatsManager;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public final class ApolloStatsThread
extends Thread {
    private static final long MB_BYTES = 0x100000L;
    private static final OperatingSystemMXBean MX_BEAN = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean.class);
    private static final long HEARTBEAT_INTERVAL = TimeUnit.MINUTES.toMillis(15L);

    public ApolloStatsThread() {
        super();
        this.setName("Apollo Stats Thread");
        this.setDaemon(true);
        this.start();
    }

    @Override
    public void run() {
        while (true) {
            ServerHeartbeatRequest serverHeartbeatRequest = null;
            try {
                Object object;
                ApolloPlatform apolloPlatform = Apollo.getPlatform();
                Options options = apolloPlatform.getOptions();
                ApolloStats apolloStats = apolloPlatform.getStats();
                Runtime runtime = Runtime.getRuntime();
                if (!((Boolean)options.get(ApolloStatsManager.SEND_STATS)).booleanValue()) break;
                boolean bl = (Boolean)options.get(ApolloStatsManager.HEARTBEAT_PERFORMANCE);
                boolean bl2 = (Boolean)options.get(ApolloStatsManager.HEARTBEAT_COUNTS);
                boolean bl3 = (Boolean)options.get(ApolloStatsManager.HEARTBEAT_USER_METADATA);
                if (!bl && !bl2 && !bl3) break;
                ServerHeartbeatRequest.ServerHeartbeatRequestBuilder serverHeartbeatRequestBuilder = ServerHeartbeatRequest.builder().serverInstallationId(((UUID)options.get(ApolloStatsManager.INSTALLATION_ID)).toString()).serverSessionId(ApolloStatsManager.SESSION_ID);
                if (bl) {
                    serverHeartbeatRequestBuilder.cpuUsage(MX_BEAN.getSystemLoadAverage()).ramMax((int)(runtime.maxMemory() / 0x100000L)).ramUsed((int)((runtime.maxMemory() - runtime.freeMemory()) / 0x100000L));
                }
                if (bl2) {
                    serverHeartbeatRequestBuilder.totalPlayers(apolloStats.getTotalPlayers());
                }
                if (bl3) {
                    object = ApolloManager.getMetadataManager();
                    serverHeartbeatRequestBuilder.metadata(object.extract());
                    object.clear();
                }
                serverHeartbeatRequest = serverHeartbeatRequestBuilder.build();
                object = serverHeartbeatRequest;
                ApolloManager.getHttpManager().request(serverHeartbeatRequest).onFailure(arg_0 -> ApolloStatsThread.lambda$run$0((ServerHeartbeatRequest)object, arg_0));
            }
            catch (Throwable throwable) {
                ApolloHttpManager.handleError("Failed to create heartbeat!", throwable, serverHeartbeatRequest);
            }
            try {
                Thread.sleep(HEARTBEAT_INTERVAL);
            }
            catch (InterruptedException interruptedException) {
                ApolloHttpManager.handleError("Failed to sleep stats thread!", interruptedException, null);
            }
        }
    }

    private static /* synthetic */ void lambda$run$0(ServerHeartbeatRequest serverHeartbeatRequest, Throwable throwable) {
        ApolloHttpManager.handleError("Failed to send heartbeat!", throwable, serverHeartbeatRequest);
    }

    static {
    }
}

