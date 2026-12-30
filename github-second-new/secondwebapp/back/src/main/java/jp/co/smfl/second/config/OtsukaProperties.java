package jp.co.smfl.second.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * 大塚商会与信連携設定プロパティクラス
 */
@Data
@Component
@ConfigurationProperties(prefix = "otsuka")
public class OtsukaProperties {

    /** ESB連携設定 */
    private Esb esb = new Esb();

    /** PoC動作確認設定 */
    private Poc poc = new Poc();

    /**
     * ESB接続設定クラス
     */
    @Data
    public static class Esb {
    	private boolean enabled = true;
        private String username = "ESB_USER";
        private String password = "";
        private String endpointUrl = "";
        private int connectTimeoutMs = 5000;
        private int readTimeoutMs = 15000;
    }

    /**
     * PoCモック設定クラス
     */
    @Data
    public static class Poc {
        private boolean enabled = true;
        private String allowedIps = "127.0.0.1,0:0:0:0:0:0:0:1";
        private boolean tableLocked = false;
        private boolean simulateDbInsertFail = false;
        private boolean simulateEsbFail = false;
    }
}
