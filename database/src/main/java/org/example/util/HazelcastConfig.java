package org.example.util;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.config.Config;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;

public class HazelcastConfig {
    public static void start() {
        Config config = new Config();
        config.setClusterName("dev");

        config.getNetworkConfig().getJoin().getMulticastConfig().setEnabled(false);
        config.getNetworkConfig().getJoin().getTcpIpConfig()
                .setEnabled(true)
                .addMember("127.0.0.1:5701");

        config.getMapConfig("default")
                .setBackupCount(10)
                .setTimeToLiveSeconds(3600);

        HazelcastInstance hazelcastInstance = Hazelcast.newHazelcastInstance(config);
    }

    static {
        start();
    }
}