package config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.Sources;

@Sources("classpath:${env}.properties")
public interface WebConfig extends Config {

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("version")
    @DefaultValue("127")
    String version();

    @Key("remote")
    @DefaultValue("false")
    boolean isRemote();

    @Key("remote.url")
    String remoteUrl();
}
